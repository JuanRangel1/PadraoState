public class Parado implements EstadoPlayer {
    @Override
    public void pressionarReproduzir(Player player) {
        System.out.println("Começando a tocar...");
        player.setEstado(new Tocando());
    }

    @Override
    public void pressionarParar(Player player) {
        System.out.println("Ação inválida: O player já está parado.");
    }
}