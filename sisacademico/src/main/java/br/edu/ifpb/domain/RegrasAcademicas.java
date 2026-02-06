package br.edu.ifpb.domain;

public final class RegrasAcademicas {
    private RegrasAcademicas() {}

    public static final double NOTA_MINIMA_APROVACAO = 7.0;
    public static final int MIN_NOTAS_DISCIPLINA = 2;

    public static Situacao situacaoPorMedia(double media) {
        return media >= NOTA_MINIMA_APROVACAO ? Situacao.APROVADO : Situacao.REPROVADO;
    }
}
