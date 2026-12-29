package com.itassistant.service;

import com.itassistant.model.Document;
import com.itassistant.repository.DocumentRepository;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * RAG simplificado: divide os documentos em trechos e escolhe os que
 * têm mais palavras em comum com a pergunta.
 */
@Service
public class KnowledgeService {

    private static final Set<String> STOPWORDS = Set.of(
            "que", "com", "para", "por", "uma", "meu", "minha", "nao", "como", "esta",
            "estou", "consigo", "preciso", "fazer", "dos", "das", "mas", "ser", "tem");

    private final DocumentRepository documents;

    /** Recebe o repositório de documentos. */
    public KnowledgeService(DocumentRepository documents) {
        this.documents = documents;
    }

    /** Trecho encontrado em um documento. */
    public record Snippet(String title, String text, long score) {
    }

    /** Devolve até três trechos relevantes para a pergunta. */
    public List<Snippet> search(String question) {
        Set<String> terms = terms(question);
        long minimum = Math.min(2, terms.size());
        if (minimum == 0) {
            return List.of();
        }
        return documents.findAll().stream()
                .flatMap(doc -> split(doc).stream()
                        .map(text -> new Snippet(doc.getTitle(), text, score(terms, doc.getTitle() + " " + text))))
                .filter(s -> s.score() >= minimum)
                .sorted(Comparator.comparingLong(Snippet::score).reversed())
                .limit(3)
                .toList();
    }

    /** Divide o documento em trechos curtos com o LangChain4j. */
    private List<String> split(Document doc) {
        return DocumentSplitters.recursive(600, 60)
                .split(dev.langchain4j.data.document.Document.from(doc.getContent()))
                .stream()
                .map(TextSegment::text)
                .toList();
    }

    /** Conta quantas palavras da pergunta aparecem no trecho. */
    private long score(Set<String> terms, String text) {
        Set<String> words = terms(text);
        return terms.stream().filter(words::contains).count();
    }

    /** Extrai palavras relevantes, sem acentos e em minúsculas. */
    private Set<String> terms(String text) {
        String plain = Normalizer.normalize(text.toLowerCase(), Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return Arrays.stream(plain.split("[^a-z0-9]+"))
                .filter(w -> w.length() > 2 && !STOPWORDS.contains(w))
                .collect(Collectors.toSet());
    }
}
