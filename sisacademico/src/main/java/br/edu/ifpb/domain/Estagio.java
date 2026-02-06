package br.edu.ifpb.domain;

import java.util.Objects;

public final class Estagio implements ComponenteAcademico {
    private final int id;
    private final String nome;
    private final Professor orientador;

    public Estagio(int id, String nome, Professor orientador) {
        this.id = id;
        this.nome = Objects.requireNonNull(nome).trim();
        if (this.nome.isEmpty()) throw new IllegalArgumentException("Nome do estágio é obrigatório.");
        this.orientador = Objects.requireNonNull(orientador);
    }

    @Override public int getId() { return id; }
    @Override public String getNome() { return nome; }
    @Override public TipoComponente getTipo() { return TipoComponente.ESTAGIO; }

    public Professor getOrientador() { return orientador; }

    @Override
    public String toString() {
        return "Estagio{id=%d, nome='%s', orientador='%s'}"
                .formatted(id, nome, orientador.getNome());
    }
}
