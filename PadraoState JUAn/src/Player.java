public class Player {
    private EstadoPlayer estadoAtual;

    public Player() {
        this.estadoAtual = new Parado();
        System.out.println("Player inicializado no estado: Parado");
    }

    public void setEstado(EstadoPlayer novoEstado) {
        this.estadoAtual = novoEstado;
        System.out.println(">>> Estado alterado para: " + novoEstado.getClass().getSimpleName());
    }

    public void apertarBotaoReproduzir() {
        estadoAtual.pressionarReproduzir(this);
    }

    public void apertarBotaoParar() {
        estadoAtual.pressionarParar(this);
    }
}