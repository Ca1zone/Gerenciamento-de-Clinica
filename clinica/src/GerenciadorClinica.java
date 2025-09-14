import java.util.Scanner;

public class GerenciadorClinica {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        FilaDeAtendimento fila = new FilaDeAtendimento();
        PilhaHistoricoAtendimentos historico = new PilhaHistoricoAtendimentos();
        int seletor;

        do {
            exibirMenu();

            while (!leitor.hasNextInt()) {
                System.out.println("Entrada inválida. por favor, dijite um número.");
                leitor.next();
                exibirMenu();
            }
            seletor = leitor.nextInt();
            leitor.nextLine();

            if (seletor == 1) {
                System.out.println("\nAdicionar Novo Paciente");
                System.out.print("Nome: ");
                String nome = leitor.nextLine();

                System.out.print("Idade: ");
                while (!leitor.hasNextInt()) {
                    System.out.println("entrada inválida. Por favor, dijite uma idade válida.");
                    leitor.next();
                    System.out.print("Idade: ");
                }
                int idade = leitor.nextInt();
                leitor.nextLine();

                System.out.print("Sintoma: ");
                String sintoma = leitor.nextLine();

                Paciente novoPaciente = new Paciente(nome, idade, sintoma);
                fila.adicionarPaciente(novoPaciente);

            } else if (seletor == 2) {
                System.out.println("\n Atendendo próximo paciente");
                Paciente pacienteAtendido = fila.atenderPaciente();
                if (pacienteAtendido != null) {
                    historico.adicionarAoHistorico(pacienteAtendido);
                }

            } else if (seletor == 3) {
                fila.mostrarFila();

            } else if (seletor == 4) {
                historico.mostrarHistorico();

            } else if (seletor == 0) {
                System.out.println("Finalizando o Programa. Até mais!");
            } else {
                System.out.println("Opção inválida. Por favor, escolha uma opção entre 0 e 4.");
            }

            System.out.println("\naperte enter pra continuar...");
            leitor.nextLine();

        } while (seletor != 0);

        leitor.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===================================================");
        System.out.println("Sistema de Gerenciamento de Clínica");
        System.out.println("===================================================");
        System.out.println("1. Adicionar novo paciente a fila");
        System.out.println("2. Atender próximo paciente");
        System.out.println("3. Exibir fila de atendimento");
        System.out.println("4. Exibir Histórico de atendimentos");
        System.out.println("0. Sair");
        System.out.println("===================================================");
        System.out.print("Escolha uma opção: ");
    }
}