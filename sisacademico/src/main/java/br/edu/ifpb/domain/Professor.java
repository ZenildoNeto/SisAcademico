package br.edu.ifpb.domain;

import java.util.Objects;

public final class Professor {
    private final int id;
    private final String nome;

    public Professor(int id, String nome) {
        this.id = id;
        this.nome = Objects.requireNonNull(nome).trim();
        if (this.nome.isEmpty()) throw new IllegalArgumentException("Nome do professor é obrigatório.");
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    @Override
    public String toString() {
        return "Professor{id=%d, nome='%s'}".formatted(id, nome);
    }
}
