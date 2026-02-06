package br.edu.ifpb.domain;

public interface MatriculaComponente {
    int getComponenteId();
    TipoComponente getTipo();

    boolean podeCalcular();
    double calcularMedia();
    Situacao calcularSituacao();
}
