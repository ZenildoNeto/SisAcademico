package br.edu.ifpb.service;

import br.edu.ifpb.domain.*;
import br.edu.ifpb.repository.*;

import java.util.*;

public final class ConsultaService {

    public record ResultadoItem(
            int alunoMatricula,
            String alunoNome,
            int componenteId,
            String componenteNome,
            TipoComponente tipo,
            boolean calculavel,
            List<Double> notas,
            Double media,
            Situacao situacao
    ) {}

    private final InMemoryAlunoRepository alunoRepo;
    private final InMemoryComponenteRepository componenteRepo;

    public ConsultaService(InMemoryAlunoRepository alunoRepo, InMemoryComponenteRepository componenteRepo) {
        this.alunoRepo = alunoRepo;
        this.componenteRepo = componenteRepo;
    }

    public List<ComponenteAcademico> listarComponentes() { // UC11
        return componenteRepo.listar();
    }

    public List<ResultadoItem> calcularResultadosAluno(int matriculaAluno) { // UC09
        var aluno = alunoRepo.buscarPorMatricula(matriculaAluno)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado."));

        return aluno.getMatriculas().stream()
                .map(m -> toItem(aluno, m))
                .sorted(Comparator.comparingInt(ResultadoItem::componenteId))
                .toList();
    }

    public List<ResultadoItem> consultarSituacaoAluno(int matriculaAluno) { // UC10
        return calcularResultadosAluno(matriculaAluno);
    }

    public Optional<ResultadoItem> detalharAlunoDisciplina(int matriculaAluno, int disciplinaId) { // UC12
        var aluno = alunoRepo.buscarPorMatricula(matriculaAluno)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado."));

        var matOpt = aluno.getMatriculaDoComponente(disciplinaId);
        if (matOpt.isEmpty()) return Optional.empty();
        if (!(matOpt.get() instanceof MatriculaDisciplina)) return Optional.empty();

        var item = toItem(aluno, matOpt.get());
        return item.calculavel() ? Optional.of(item) : Optional.empty();
    }

    public List<ResultadoItem> situacaoTodosAlunosCalculavel() { // UC13
        var itens = new ArrayList<ResultadoItem>();

        for (var aluno : alunoRepo.listar()) {
            for (var m : aluno.getMatriculas()) {
                var item = toItem(aluno, m);
                if (item.calculavel()) itens.add(item);
            }
        }

        itens.sort(Comparator
                .comparingInt(ResultadoItem::alunoMatricula)
                .thenComparingInt(ResultadoItem::componenteId));
        return itens;
    }

    private ResultadoItem toItem(Aluno aluno, MatriculaComponente m) {
        var comp = componenteRepo.buscarPorId(m.getComponenteId())
                .orElseThrow(() -> new IllegalStateException("Componente inexistente para matrícula."));

        boolean calc = m.podeCalcular();
        List<Double> notas = List.of();
        Double media = null;
        Situacao sit = Situacao.INDEFINIDO;

        if (m instanceof MatriculaDisciplina md) {
            notas = md.getNotas();
            if (calc) {
                media = md.calcularMedia();
                sit = md.calcularSituacao();
            }
        } else if (m instanceof MatriculaEstagio me) {
            media = me.getMediaRaw();
            if (calc) sit = me.calcularSituacao();
        }

        return new ResultadoItem(
                aluno.getMatricula(),
                aluno.getNome(),
                comp.getId(),
                comp.getNome(),
                comp.getTipo(),
                calc,
                notas,
                media,
                sit
        );
    }
}
