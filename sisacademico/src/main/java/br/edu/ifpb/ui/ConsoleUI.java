package br.edu.ifpb.ui;

import java.util.Scanner;

import br.edu.ifpb.domain.TipoComponente;
import br.edu.ifpb.service.CadastroService;
import br.edu.ifpb.service.ConsultaService;
import br.edu.ifpb.service.LancamentoService;
import br.edu.ifpb.service.MatriculaService;

public final class ConsoleUI {
    private final CadastroService cadastro;
    private final MatriculaService matricula;
    private final LancamentoService lancamento;
    private final ConsultaService consulta;

    public ConsoleUI(CadastroService cadastro, MatriculaService matricula, LancamentoService lancamento, ConsultaService consulta) {
        this.cadastro = cadastro;
        this.matricula = matricula;
        this.lancamento = lancamento;
        this.consulta = consulta;
    }

    public void run() {
        try (var sc = new Scanner(System.in)) {
            while (true) {
                printMenu();
                int op = readInt(sc, "Opção: ");
                try {
                    switch (op) {
                        case 0 -> { System.out.println("Saindo..."); return; }
                        case 1 -> uc01(sc);
                        case 2 -> uc02(sc);
                        case 3 -> uc03(sc);
                        case 4 -> uc04(sc);
                        case 5 -> uc05(sc);
                        case 6 -> uc06(sc);
                        case 7 -> uc07(sc);
                        case 8 -> uc08(sc);
                        case 9 -> uc09(sc);
                        case 10 -> uc10(sc);
                        case 11 -> uc11();
                        case 12 -> uc12(sc);
                        case 13 -> uc13();
                        default -> System.out.println("Opção inválida.");
                    }
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
                System.out.println();
            }
        }
    }

    private void printMenu() {
        System.out.println("=== SisAcadêmico ===");
        System.out.println("0) Sair");
        System.out.println("1) Cadastrar aluno");
        System.out.println("2) Cadastrar professor");
        System.out.println("3) Cadastrar disciplina");
        System.out.println("4) Cadastrar estágio");
        System.out.println("5) Matricular aluno em disciplina");
        System.out.println("6) Matricular aluno em estágio");
        System.out.println("7) Registrar nota em disciplina");
        System.out.println("8) Registrar média em estágio");
        System.out.println("9) Calcular resultado do aluno (todos componentes)");
        System.out.println("10) Consultar situação do aluno (todos componentes)");
        System.out.println("11) Listar componentes (disciplina/estágio)");
        System.out.println("12) Detalhar aluno/disciplina (notas, média, situação)");
        System.out.println("13) Situação (calculável) de todos os alunos");
    }

    private void uc01(Scanner sc) {
        String nome = readStr(sc, "Nome do aluno: ");
        var a = cadastro.cadastrarAluno(nome);
        System.out.println("Cadastrado: " + a);
    }

    private void uc02(Scanner sc) {
        String nome = readStr(sc, "Nome do professor: ");
        var p = cadastro.cadastrarProfessor(nome);
        System.out.println("Cadastrado: " + p);
    }

    private void uc03(Scanner sc) {
        String nome = readStr(sc, "Nome da disciplina: ");
        int profId = pickProfessor(sc);
        var d = cadastro.cadastrarDisciplina(nome, profId);
        System.out.println("Cadastrado: " + d);
    }

    private void uc04(Scanner sc) {
        String nome = readStr(sc, "Nome do estágio: ");
        int profId = pickProfessor(sc);
        var e = cadastro.cadastrarEstagio(nome, profId);
        System.out.println("Cadastrado: " + e);
    }

    private void uc05(Scanner sc) {
        int mat = pickAluno(sc);
        int disciplinaId = pickComponente(sc, TipoComponente.DISCIPLINA);
        matricula.matricularAlunoEmDisciplina(mat, disciplinaId);
        System.out.println("Matrícula em disciplina realizada.");
    }

    private void uc06(Scanner sc) {
        int mat = pickAluno(sc);
        int estagioId = pickComponente(sc, TipoComponente.ESTAGIO);
        matricula.matricularAlunoEmEstagio(mat, estagioId);
        System.out.println("Matrícula em estágio realizada.");
    }

    private void uc07(Scanner sc) {
        int mat = pickAluno(sc);
        int disciplinaId = pickComponente(sc, TipoComponente.DISCIPLINA);
        int idx = readInt(sc, "Número da nota (1,2,3...): ");
        double valor = readDouble(sc, "Valor (0..10): ");
        var md = lancamento.registrarNotaDisciplina(mat, disciplinaId, idx, valor);
        System.out.println("Notas atuais: " + md.getNotas());
    }

    private void uc08(Scanner sc) {
        int mat = pickAluno(sc);
        int estagioId = pickComponente(sc, TipoComponente.ESTAGIO);
        double media = readDouble(sc, "Média do estágio (0..10): ");
        var me = lancamento.registrarMediaEstagio(mat, estagioId, media);
        System.out.println("Média registrada: " + me.getMediaRaw());
    }

    private void uc09(Scanner sc) {
        int mat = pickAluno(sc);
        var itens = consulta.calcularResultadosAluno(mat);
        printResultados(itens, true);
    }

    private void uc10(Scanner sc) {
        int mat = pickAluno(sc);
        var itens = consulta.consultarSituacaoAluno(mat);
        printResultados(itens, false);
    }

    private void uc11() {
        var comps = consulta.listarComponentes();
        if (comps.isEmpty()) {
            System.out.println("Nenhum componente cadastrado.");
            return;
        }
        for (var c : comps) {
            System.out.println("[%d] (%s) %s".formatted(c.getId(), c.getTipo(), c.getNome()));
        }
    }

    private void uc12(Scanner sc) {
        int mat = pickAluno(sc);
        int discId = pickComponente(sc, TipoComponente.DISCIPLINA);
        var opt = consulta.detalharAlunoDisciplina(mat, discId);

        if (opt.isEmpty()) {
            System.out.println("Sem notas suficientes ou aluno não matriculado.");
            return;
        }

        var i = opt.get();
        System.out.println("Aluno: [" + i.alunoMatricula() + "] " + i.alunoNome());
        System.out.println("Disciplina: " + i.componenteNome());
        System.out.println("Notas: " + i.notas());
        System.out.println("Média: " + i.media());
        System.out.println("Situação: " + i.situacao());
    }

    private void uc13() {
        var itens = consulta.situacaoTodosAlunosCalculavel();
        if (itens.isEmpty()) {
            System.out.println("Nenhum resultado calculável.");
            return;
        }
        printResultados(itens, false);
    }

    private void printResultados(java.util.List<ConsultaService.ResultadoItem> itens, boolean alertarNaoCalculavel) {
        if (itens.isEmpty()) {
            System.out.println("Nenhuma matrícula encontrada.");
            return;
        }

        for (var i : itens) {
            String head = "Aluno [%d] %s | [%d] (%s) %s"
                    .formatted(i.alunoMatricula(), i.alunoNome(), i.componenteId(), i.tipo(), i.componenteNome());

            if (!i.calculavel()) {
                System.out.println(head + " => INDEFINIDO");
                if (alertarNaoCalculavel) System.out.println("  * Faltam dados para cálculo.");
                continue;
            }

            System.out.println(head + " => média=" + i.media() + " situação=" + i.situacao());
        }
    }

    private int pickAluno(Scanner sc) {
        var alunos = cadastro.listarAlunos();
        if (alunos.isEmpty()) throw new IllegalStateException("Nenhum aluno cadastrado.");

        System.out.println("Alunos:");
        for (var a : alunos) System.out.println("[" + a.getMatricula() + "] " + a.getNome());
        return readInt(sc, "Matrícula do aluno: ");
    }

    private int pickProfessor(Scanner sc) {
        var profs = cadastro.listarProfessores();
        if (profs.isEmpty()) throw new IllegalStateException("Nenhum professor cadastrado.");

        System.out.println("Professores:");
        for (var p : profs) System.out.println("[" + p.getId() + "] " + p.getNome());
        return readInt(sc, "ID do professor: ");
    }

    private int pickComponente(Scanner sc, TipoComponente tipo) {
        var comps = cadastro.listarComponentes().stream().filter(c -> c.getTipo() == tipo).toList();
        if (comps.isEmpty()) throw new IllegalStateException("Nenhum componente do tipo " + tipo + " cadastrado.");

        System.out.println("Componentes (" + tipo + "):");
        for (var c : comps) System.out.println("[" + c.getId() + "] " + c.getNome());
        return readInt(sc, "ID do componente: ");
    }

    private static int readInt(Scanner sc, String label) {
        System.out.print(label);
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Valor inválido. " + label);
        }
        int v = sc.nextInt();
        sc.nextLine();
        return v;
    }

    private static double readDouble(Scanner sc, String label) {
        System.out.print(label);
        while (!sc.hasNextDouble()) {
            sc.nextLine();
            System.out.print("Valor inválido. " + label);
        }
        double v = sc.nextDouble();
        sc.nextLine();
        return v;
    }

    private static String readStr(Scanner sc, String label) {
        System.out.print(label);
        String s = sc.nextLine();
        if (s == null || s.trim().isEmpty()) throw new IllegalArgumentException("Campo obrigatório.");
        return s.trim();
    }
}
