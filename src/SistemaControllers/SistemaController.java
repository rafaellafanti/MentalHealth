package SistemaControllers;

import models.*;
import SolicitacaoServices.SolicitacaoService;

import java.util.Scanner;

public class SistemaController {

    private SolicitacaoService service;
    private Scanner sc = new Scanner(System.in);

    public SistemaController(SolicitacaoService service) {
        this.service = service;
    }

    public void menu() {

        int op;

        do {
            System.out.println("\n=== MentalHealth ===");
            System.out.println("1 - Nova solicitação");
            System.out.println("2 - Listar");
            System.out.println("3 - Buscar");
            System.out.println("4 - Atualizar status (gestor)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> criar();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> atualizar();
            }

        } while (op != 0);
    }

    private void criar() {

        System.out.println("\nCategorias disponíveis:");

        CategoriaModel[] categorias = CategoriaModel.values();

        for (int i = 0; i < categorias.length; i++) {
            System.out.println((i + 1) + " - " + categorias[i]);
        }

        System.out.print("Escolha o número da categoria: ");
        int opCat = Integer.parseInt(sc.nextLine());

        if (opCat < 1 || opCat > categorias.length) {
            System.out.println("Categoria inválida!");
            return;
        }

        CategoriaModel categoria = categorias[opCat - 1];

        System.out.print("Descrição: ");
        String desc = sc.nextLine();

        if (desc == null || desc.isEmpty()) {
            System.out.println("Descrição obrigatória!");
            return;
        }

        System.out.print("Localização: ");
        String loc = sc.nextLine();

        System.out.print("Deseja anonimato? (sim/nao): ");
        String entrada = sc.nextLine().toLowerCase();

        boolean anon = entrada.equals("sim");

        String nome = "Anônimo";
        String email = null;

        if (!anon) {
            System.out.print("Digite seu nome: ");
            nome = sc.nextLine();

            System.out.print("Digite seu email: ");
            email = sc.nextLine();
        }

        System.out.println("\nPrioridades disponíveis:");

        PrioridadeModel[] prioridades = PrioridadeModel.values();

        for (int i = 0; i < prioridades.length; i++) {
            System.out.println(
                    (i + 1) + " - " + prioridades[i] +
                            " (" + prioridades[i].getSlaDias() + " dias)"
            );
        }

        System.out.print("Escolha o número da prioridade: ");
        int opPrio = Integer.parseInt(sc.nextLine());

        if (opPrio < 1 || opPrio > prioridades.length) {
            System.out.println("Prioridade inválida!");
            return;
        }

        PrioridadeModel prioridade = prioridades[opPrio - 1];

        service.criar(categoria, desc, loc, anon, nome, email, prioridade);

        System.out.println("\nSolicitação criada com sucesso!");
    }

    private void listar() {
        System.out.println("\n=== LISTA DE SOLICITAÇÕES ===");

        service.listar().forEach(s ->
                System.out.println(
                        "Protocolo: " + s.getProtocolo()
                                + " | " + s.getCategoria()
                                + " | " + s.getStatus()
                                + " | Prazo: " + s.getPrazo()
                )
        );
    }

    private void buscar() {
        System.out.print("\nDigite o protocolo: ");
        int p = Integer.parseInt(sc.nextLine());

        SolicitacaoModel s = service.buscar(p);

        if (s != null) {
            System.out.println("\nDescrição: " + s.getDescricao());
            System.out.println("Status: " + s.getStatus());
            System.out.println("Prazo: " + s.getPrazo());

            System.out.println("\nHistórico:");
            s.getHistorico().forEach(System.out::println);
        } else {
            System.out.println("Solicitação não encontrada!");
        }
    }

    private void atualizar() {
        System.out.print("\nDigite o protocolo: ");
        int p = Integer.parseInt(sc.nextLine());

        System.out.println("\nStatus disponíveis:");

        StatusModel[] statusList = StatusModel.values();

        for (int i = 0; i < statusList.length; i++) {
            System.out.println((i + 1) + " - " + statusList[i]);
        }

        System.out.print("Escolha o número do status: ");
        int opStatus = Integer.parseInt(sc.nextLine());

        if (opStatus < 1 || opStatus > statusList.length) {
            System.out.println("Status inválido!");
            return;
        }

        StatusModel status = statusList[opStatus - 1];

        System.out.print("Comentário: ");
        String com = sc.nextLine();

        System.out.print("Responsável: ");
        String resp = sc.nextLine();

        boolean ok = service.atualizar(p, status, com, resp);

        if (ok) {
            System.out.println("\nStatus atualizado com sucesso!");
        } else {
            System.out.println("Erro ao atualizar!");
        }
    }
}