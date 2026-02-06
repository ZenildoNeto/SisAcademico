package br.edu.ifpb.domain;

public final class MatriculaEstagio implements MatriculaComponente {
    private final int estagioId;
    private Double media;

    public MatriculaEstagio(int estagioId) {
        this.estagioId = estagioId;
    }

    @Override public int getComponenteId() { return estagioId; }
    @Override public TipoComponente getTipo() { return TipoComponente.ESTAGIO; }

    public Double getMediaRaw() { return media; }

    public void setMedia(double valor) {
        if (valor < 0.0 || valor > 10.0) throw new IllegalArgumentException("Média deve estar entre 0 e 10.");
        this.media = valor;
    }

    @Override
    public boolean podeCalcular() {
        return media != null;
    }

    @Override
    public double calcularMedia() {
        if (media == null) throw new IllegalStateException("Estágio sem média registrada.");
        return media;
    }

    @Override
    public Situacao calcularSituacao() {
        return podeCalcular()
                ? RegrasAcademicas.situacaoPorMedia(calcularMedia())
                : Situacao.INDEFINIDO;
    }
}
