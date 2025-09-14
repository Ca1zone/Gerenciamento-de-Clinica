import java.util.Stack;

public class PilhaHistoricoAtendimentos {

    private Stack<Paciente> historico;

    public PilhaHistoricoAtendimentos() {
        this.historico = new Stack<>();
    }

    public void adicionarAoHistorico(Paciente paciente) {
        System.out.println("Adicionando ao histórico: " + paciente.getNome());
        historico.push(paciente);
    }

    public Paciente verUltimoAtendido() {
        if (historico.isEmpty()) {
            System.out.println("O histórico está vazio.");
            return null;
        }
        return historico.peek();
    }

    public void mostrarHistorico() {
        System.out.println("\nHistórico de Atendimentos (Último atendido no topo) ");
        if (historico.isEmpty()) {
            System.out.println("Nenhum paciente no histórico.");
        } else {
            for (int i = historico.size() - 1; i >= 0; i--) {
                System.out.println("- " + historico.get(i).exibirInfo());
            }
        }
    }
}