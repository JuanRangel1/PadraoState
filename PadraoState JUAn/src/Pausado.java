public class Pausado implements EstadoPlayer {
    @Override
    public void pressionarReproduzir(Player player) {
        System.out.println("Retomando a música.");
        player.setEstado(new Tocando());
    }

    @Override
    public void pressionarParar(Player player) {
        System.out.println("Parando a música a partir da pausa.");
        player.setEstado(new Parado());
    }
}