package org.example;

import entities.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws ParseException {
        Scanner s = new Scanner(System.in);

        ClinicaMedica clinica = new ClinicaMedica();
        FilaPaciente filaPaciente = new FilaPaciente();

        Restaurante restaurante = new Restaurante();
        FilaRestaurante filaRestaurante = new FilaRestaurante();

        LinkedList<Evento> listaEventos = new LinkedList<>();
        PriorityQueue<ParticipanteEvento> filaParticipantes = new PriorityQueue<>(
        );

        clinica.addMedico(new Medico("Carlos", "Cardiologista", true, 5521));
        clinica.addMedico(new Medico("Maria", "Cirurgiã Geral", true, 4215));
        clinica.addMedico(new Medico("André", "Neurologista", true, 5432));
        clinica.addMedico(new Medico("Helena", "Oftalmologista", true, 4412));
        boolean running = true;

        while (running) {
            System.out.println("\n=== SISTEMA INTEGRADO ===");
            System.out.println("1. Gerenciar Clínica Médica");
            System.out.println("2. Gerenciar Eventos");
            System.out.println("3. Gerenciar Restaurante");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int op = s.nextInt();
            s.nextLine();
            switch (op) {
                case 1:
                    clinicaMenu(s, clinica, filaPaciente);
                    break;
                case 2:
                    eventosMenu(s, listaEventos, filaParticipantes);
                    break;
                case 3:
                    restauranteMenu(s, restaurante, filaRestaurante, clinica);
                    break;
                case 0:
                    running = false;
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
        s.close();
    }


    public static void clinicaMenu(Scanner s, ClinicaMedica clinica, FilaPaciente filaPaciente) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        boolean clinicRunning = true;

        while (clinicRunning) {
            System.out.println("\n--- CLÍNICA MÉDICA ---");
            System.out.println("1. Adicionar Paciente");
            System.out.println("2. Atender Próximo Paciente");
            System.out.println("3. Catálogo de Médicos");
            System.out.println("4. Exibir Fila de Espera");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha: ");

            int op = s.nextInt(); s.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Nome do paciente: ");
                    String nome = s.nextLine();
                    System.out.print("Histórico: ");
                    String historico = s.nextLine();
                    System.out.print("Idade: ");
                    int idade = s.nextInt();
                    System.out.print("Grau de risco (1 a 5 - Maior atende antes): ");
                    int grau = s.nextInt();
                    System.out.print("Última consulta (dd/MM/yyyy): ");
                    Date ultimaConsulta = sdf.parse(s.next());

                    Paciente p = new Paciente(nome, historico, idade, ultimaConsulta, grau);
                    filaPaciente.adicionarPaciente(p);
                    break;
                case 2:
                    filaPaciente.atenderPaciente();
                    break;
                case 3:
                    System.out.println("\nCatálogo de Médicos:");
                    clinica.imprimirCatalogo();
                    break;
                case 4:
                    System.out.println("\nFila de Espera Atual:");
                    filaPaciente.exibirFila();
                    break;
                case 0:
                    clinicRunning = false;
                    break;
            }
        }
    }


    public static void eventosMenu(Scanner s, LinkedList<Evento> listaEventos, PriorityQueue<ParticipanteEvento> filaParticipantes) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        boolean eventosRunning = true;

        while (eventosRunning) {
            System.out.println("\n--- GERENCIADOR DE EVENTOS ---");
            System.out.println("1. Criar Evento");
            System.out.println("2. Inscrever Participante");
            System.out.println("3. Processar Entrada");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            int op = s.nextInt(); s.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Nome do Evento: ");
                    String nomeEvento = s.nextLine();
                    System.out.print("Data (dd/MM/yyyy): ");
                    Date data = sdf.parse(s.next()); s.nextLine();
                    System.out.print("Local: ");
                    String local = s.nextLine();
                    System.out.print("Capacidade: ");
                    int cap = s.nextInt();

                    listaEventos.add(new Evento(nomeEvento, data, local, cap));
                    System.out.println("Evento adicionado com sucesso!");
                    break;
                case 2:
                    System.out.print("Nome do Participante: ");
                    String nomeP = s.nextLine();
                    System.out.print("Inscrição (Nº): ");
                    int inscricao = s.nextInt(); s.nextLine();
                    System.out.print("Nome do Evento: ");
                    String nomeEv = s.nextLine();
                    System.out.print("É VIP? (1 - Sim / 2 - Não): ");
                    int vip = s.nextInt();

                    filaParticipantes.add(new ParticipanteEvento(nomeP, inscricao, nomeEv, vip));
                    System.out.println("Participante na fila de entrada!");
                    break;
                case 3:
                    if (!filaParticipantes.isEmpty()) {
                        ParticipanteEvento entra = filaParticipantes.poll();
                        System.out.println("Entrando no evento: " + entra.getNome() + (entra.getVip() == 1 ? " [VIP]" : ""));
                    } else {
                        System.out.println("Fila de entrada vazia.");
                    }
                    break;
                case 0:
                    eventosRunning = false;
                    break;
            }
        }
    }

    public static void restauranteMenu(Scanner s, Restaurante restaurante, FilaRestaurante filaRestaurante, ClinicaMedica clinica) {
        boolean restRunning = true;

        while (restRunning) {
            System.out.println("\n--- RESTAURANTE ---");
            System.out.println("1. Reservar Mesa");
            System.out.println("2. Fazer Pedido");
            System.out.println("3. Buscar Mesa");
            System.out.println("4. Desfazer Último Pedido");
            System.out.println("5. Processar Pedido na Cozinha");
            System.out.println("6. Fechar Conta");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            int op = s.nextInt(); s.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Número da Mesa: ");
                    int numMesa = s.nextInt(); s.nextLine();
                    System.out.print("Nome do Cliente: ");
                    String cliente = s.nextLine();

                    if (restaurante.buscarMesa(numMesa) == null) {
                        restaurante.addMesa(new Mesa(numMesa, cliente, true));
                        System.out.println("Mesa " + numMesa + " reservada para " + cliente + "!");
                    } else {
                        System.out.println("Mesa já está ocupada!");
                    }
                    break;

                case 2:
                    System.out.print("Número da Mesa: ");
                    int mesaPed = s.nextInt();
                    s.nextLine();
                    Mesa m = restaurante.buscarMesa(mesaPed);
                    if (m != null) {
                        System.out.println("Selecione um pedido do cardápio:");
                        System.out.println("1. Pizza - R$30.00(100s)");
                        System.out.println("2. Hambúrguer - R$20.00(60s)");
                        System.out.println("3. Refrigerante - R$5.00(10s)");
                        System.out.println("0. Sair");
                        int opcaoPedido = s.nextInt();
                        s.nextLine();
                        int tempo = 0;
                        int quantidadePedido = 0;
                        double precoPedido = 0;
                        String nomePedido = "";
                        switch (opcaoPedido){
                            case 1:
                                nomePedido = "Pizza";
                                precoPedido = 30.00;
                                tempo = 100;
                                System.out.println("Digite a quantidade do pedido");
                                quantidadePedido = s.nextInt();
                                Pedido pedido = new Pedido(nomePedido, tempo, quantidadePedido, precoPedido,mesaPed);
                                m.addPedido(pedido);
                                filaRestaurante.adicionarPedido(pedido);
                                System.out.println("Pedido de " + pedido + " enviado para a cozinha!");
                                break;

                            case 2:
                                nomePedido = "Hambúrguer";
                                precoPedido = 20.00;
                                tempo = 60;
                                System.out.println("Digite a quantidade do pedido");
                                quantidadePedido = s.nextInt();
                                pedido = new Pedido(nomePedido, tempo, quantidadePedido, precoPedido,mesaPed);
                                m.addPedido(pedido);
                                filaRestaurante.adicionarPedido(pedido);
                                System.out.println("Pedido de " + pedido + " enviado para a cozinha!");
                                break;
                            case 3:
                                nomePedido = "Refrigerante";
                                precoPedido = 5.00;
                                tempo = 10;
                                System.out.println("Digite a quantidade do pedido");
                                quantidadePedido = s.nextInt();
                                pedido = new Pedido(nomePedido, tempo, quantidadePedido, precoPedido,mesaPed);
                                m.addPedido(pedido);
                                filaRestaurante.adicionarPedido(pedido);
                                System.out.println("Pedido de " + pedido + " enviado para a cozinha!");
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Opção Inválida");
                                break;
                        }
                    } else {
                        System.out.println("Mesa não encontrada ou vazia.");
                    }
                    break;
                case 3:
                    System.out.println("Digite o número da mesa:");
                    int numeroMesa = s.nextInt();
                    s.nextLine();
                    Mesa buscarMesa = restaurante.buscarMesa(numeroMesa);
                    if(buscarMesa != null) {
                        System.out.println(buscarMesa);
                    }else{
                        System.out.println("Mesa Desocupada");
                        }
                    break;
                case 4:
                    System.out.println("\nAcionando operação Desfazer (Pilha)...");

                    Pedido pedidoCancelado = filaRestaurante.desfazerUltimaOperacao();

                    if (pedidoCancelado != null) {

                        Mesa mesaDoPedido = restaurante.buscarMesa(pedidoCancelado.getMesa());

                        if (mesaDoPedido != null) {

                            mesaDoPedido.removerPedido(pedidoCancelado);
                            System.out.println("Sucesso: Valor estornado da conta da mesa " + mesaDoPedido.getNumero() + "!");

                        } else {
                            System.out.println("Mesa não encontrada!");
                        }
                    }
                    break;

                case 5:
                    filaRestaurante.processarPedido();
                    break;

                case 6:
                    System.out.print("Número da Mesa para fechar conta: ");
                    int mesaConta = s.nextInt(); s.nextLine();
                    Mesa mesaFechamento = restaurante.buscarMesa(mesaConta);

                    if (mesaFechamento != null) {
                        double total = mesaFechamento.getTotalPedido();
                        System.out.println("Total da mesa consumido: R$" + total);

                        System.out.print("Cliente é Médico da Clínica? (Digite o CRM ou 0 para Não): ");
                        int crm = s.nextInt();
                        Medico medico = null;
                        if (crm != 0) {
                             medico = clinica.buscarCRM(crm);
                            if (medico != null) {
                                System.out.println("Dr(a). " + medico.getNome() + " identificado(a)! Desconto será aplicado.");
                            } else {
                                System.out.println("CRM não encontrado. Cobrança integral.");
                            }
                        }
                        double valorFinal = restaurante.fecharContaMesa(mesaConta, medico);
                        System.out.println("Conta paga. Liberando mesa " + valorFinal + "...");
                        restaurante.limparMesa(mesaConta);
                    } else {
                        System.out.println("Mesa não encontrada.");
                    }
                    break;

                case 0:
                    restRunning = false;
                    break;
            }
        }
    }
}