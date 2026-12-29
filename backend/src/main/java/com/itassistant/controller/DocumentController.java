package com.itassistant.controller;

import com.itassistant.dto.DocumentRequest;
import com.itassistant.dto.DocumentResponse;
import com.itassistant.model.Document;
import com.itassistant.repository.DocumentRepository;
import com.itassistant.security.CurrentUser;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentRepository documents;

    /** Cadastro simples, sem regra de negócio. */
    public DocumentController(DocumentRepository documents) {
        this.documents = documents;
    }

    /** Cadastra um documento (somente administrador). */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentResponse create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody DocumentRequest request) {
        Document document = new Document(request.title().strip(), request.content().strip(), CurrentUser.id(jwt));
        return DocumentResponse.from(documents.save(document));
    }

    /** Lista os documentos. */
    @GetMapping
    public List<DocumentResponse> list() {
        return documents.findAll().stream().map(DocumentResponse::from).toList();
    }
}
