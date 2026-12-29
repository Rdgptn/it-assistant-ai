package com.itassistant.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categorias")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, unique = true)
    private String name;

    /** Construtor exigido pelo JPA. */
    protected Category() {
    }

    /** Cria uma categoria. */
    public Category(String name) {
        this.name = name;
    }

    /** Identificador. */
    public Long getId() { return id; }

    /** Nome da categoria. */
    public String getName() { return name; }
}
