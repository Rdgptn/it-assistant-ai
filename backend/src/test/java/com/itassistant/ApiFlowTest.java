package com.itassistant;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itassistant.model.Category;
import com.itassistant.model.Document;
import com.itassistant.model.Role;
import com.itassistant.model.User;
import com.itassistant.repository.CategoryRepository;
import com.itassistant.repository.DocumentRepository;
import com.itassistant.repository.UserRepository;
import com.itassistant.service.KnowledgeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Testa os fluxos principais da API com um banco em memória. */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ApiFlowTest {

    @Autowired private MockMvc mvc;
    @Autowired private ObjectMapper mapper;
    @Autowired private PasswordEncoder encoder;
    @Autowired private UserRepository users;
    @Autowired private CategoryRepository categories;
    @Autowired private DocumentRepository documents;
    @Autowired private KnowledgeService knowledge;

    /** Rotas protegidas exigem token. */
    @Test
    void recusaAcessoSemToken() throws Exception {
        mvc.perform(get("/api/tickets")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/health")).andExpect(status().isOk());
    }

    /** Cadastro público grava o funcionário como usuário comum e mantém seu setor. */
    @Test
    void registraFuncionarioComDepartamento() throws Exception {
        String response = mvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Rafa RH","email":"rafa@empresa.test","password":"senha-forte-123","department":"RH"} """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.department").value("RH"))
                .andExpect(jsonPath("$.role").value("FUNCIONARIO"))
                .andReturn().getResponse().getContentAsString();

        assertEquals(true, users.findByEmailIgnoreCase("rafa@empresa.test").isPresent());
        assertEquals("RH", users.findByEmailIgnoreCase("rafa@empresa.test").orElseThrow().getDepartment());
    }

    /** O funcionário abre o chamado e só o administrador muda o status. */
    @Test
    void fluxoDeChamado() throws Exception {
        String employee = loginAs("f@empresa.test", Role.FUNCIONARIO);
        String admin = loginAs("a@empresa.test", Role.ADMIN);
        Long categoryId = categories.save(new Category("Rede")).getId();

        String body = """
                {"title":"Sem internet","description":"Wi-Fi conectado","categoryId":%d}""".formatted(categoryId);
        String created = mvc.perform(post("/api/tickets").header("Authorization", employee)
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        long id = mapper.readTree(created).get("id").asLong();

        String update = """
                {"status":"RESOLVIDO"}""";
        mvc.perform(put("/api/tickets/" + id).header("Authorization", employee)
                        .contentType(MediaType.APPLICATION_JSON).content(update))
                .andExpect(status().isForbidden());
        mvc.perform(put("/api/tickets/" + id).header("Authorization", admin)
                        .contentType(MediaType.APPLICATION_JSON).content(update))
                .andExpect(status().isOk());
        mvc.perform(get("/api/admin/dashboard").header("Authorization", admin))
                .andExpect(jsonPath("$.resolved").value(1));
    }

    /** Sem chave, a nuvem é informada como indisponível. */
    @Test
    void informaMecanismoIndisponivel() throws Exception {
        String token = loginAs("f@empresa.test", Role.FUNCIONARIO);
        mvc.perform(post("/api/ai/chat").header("Authorization", token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"message":"Oi","engine":"CLOUD","useKnowledgeBase":false}"""))
                .andExpect(status().isServiceUnavailable());
    }

    /** A busca encontra o documento relacionado à pergunta. */
    @Test
    void encontraDocumentoRelacionado() {
        documents.save(new Document("Impressoras", "Como instalar a impressora de rede.", null));
        documents.save(new Document("Senhas", "Redefinição de senha do Windows.", null));
        assertEquals("Impressoras", knowledge.search("instalar impressora").getFirst().title());
    }

    /** Cria um usuário e devolve o cabeçalho de autorização. */
    private String loginAs(String email, Role role) throws Exception {
        users.save(new User("Teste", email, encoder.encode("senha-teste"), role));
        String body = """
                {"email":"%s","password":"senha-teste"}""".formatted(email);
        String response = mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return "Bearer " + mapper.readTree(response).get("token").asText();
    }
}
