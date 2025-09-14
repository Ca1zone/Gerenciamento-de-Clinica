import java.util.LinkedList;

public class FilaDeAtendimento {

    private LinkedList<Paciente> fila;

    public FilaDeAtendimento() {
        this.fila = new LinkedList<>();
    }

    public void adicionarPaciente(Paciente paciente) {
        System.out.println("Adicionando à fila: " + paciente.getNome());
        fila.addLast(paciente);
    }

    public Paciente atenderPaciente() {
        if (estaVazia()) {
            System.out.println("A fila de atendimento está vazia.");
            return null;
        }
        Paciente proximo = fila.removeFirst();
        System.out.println("Chamando o próximo: " + proximo.getNome());
        return proximo;
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public void mostrarFila() {
        System.out.println("\n--- Fila de Atendimento ---");
        if (estaVazia()) {
            System.out.println("Nenhum paciente na fila.");
        } else {
            for (Paciente p : fila) {
                System.out.println("- " + p.exibirInfo());
            }
        }
    }
}