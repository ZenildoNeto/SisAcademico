package br.edu.ifpb.domain;

import java.util.Objects;

public final class Disciplina implements ComponenteAcademico {
    private final int id;
    private final String nome;
    private final Professor professor;

    public Disciplina(int id, String nome, Professor professor) {
        this.id = id;
        this.nome = Objects.requireNonNull(nome).trim();
        if (this.nome.isEmpty()) throw new IllegalArgumentException("Nome da disciplina é obrigatório.");
        this.professor = Objects.requireNonNull(professor);
    }

    @Override public int getId() { return id; }
    @Override public String getNome() { return nome; }
    @Override public TipoComponente getTipo() { return TipoComponente.DISCIPLINA; }

    public Professor getProfessor() { return professor; }

    @Override
    public String toString() {
        return "Disciplina{id=%d, nome='%s', professor='%s'}"
                .formatted(id, nome, professor.getNome());
    }
}
