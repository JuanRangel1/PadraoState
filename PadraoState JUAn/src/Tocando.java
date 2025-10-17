public class Tocando implements EstadoPlayer {
    @Override
    public void pressionarReproduzir(Player player) {
        System.out.println("Pausando a música.");
        player.setEstado(new Pausado());
    }

    @Override
    public void pressionarParar(Player player) {
        System.out.println("Parando a reprodução.");
        player.setEstado(new Parado());
    }
}