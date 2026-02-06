package br.edu.ifpb.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MatriculaDisciplina implements MatriculaComponente {
    private final int disciplinaId;
    private final List<Double> notas = new ArrayList<>();

    public MatriculaDisciplina(int disciplinaId) {
        this.disciplinaId = disciplinaId;
    }

    @Override public int getComponenteId() { return disciplinaId; }
    @Override public TipoComponente getTipo() { return TipoComponente.DISCIPLINA; }

    public List<Double> getNotas() {
        return Collections.unmodifiableList(notas);
    }

    public void setNota(int indice1Base, double valor) {
        if (indice1Base <= 0) throw new IllegalArgumentException("Índice da nota deve ser >= 1.");
        if (valor < 0.0 || valor > 10.0) throw new IllegalArgumentException("Nota deve estar entre 0 e 10.");

        int idx = indice1Base - 1;
        while (notas.size() <= idx) notas.add(null);
        notas.set(idx, valor);
    }

    @Override
    public boolean podeCalcular() {
        if (notas.size() < RegrasAcademicas.MIN_NOTAS_DISCIPLINA) return false;
        for (int i = 0; i < RegrasAcademicas.MIN_NOTAS_DISCIPLINA; i++) {
            if (notas.get(i) == null) return false;
        }
        return true;
    }

    @Override
    public double calcularMedia() {
        if (!podeCalcular()) throw new IllegalStateException("Disciplina sem notas suficientes.");

        double soma = 0.0;
        int count = 0;
        for (Double n : notas) {
            if (n != null) {
                soma += n;
                count++;
            }
        }
        return count == 0 ? 0.0 : soma / count;
    }

    @Override
    public Situacao calcularSituacao() {
        return podeCalcular()
                ? RegrasAcademicas.situacaoPorMedia(calcularMedia())
                : Situacao.INDEFINIDO;
    }
}
