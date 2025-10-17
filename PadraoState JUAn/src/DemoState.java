public class DemoState {
    public static void main(String[] args) {
        Player player = new Player();

        System.out.println("\n--- Ação 1: Pressionar Reproduzir ---");
        player.apertarBotaoReproduzir();

        System.out.println("\n--- Ação 2: Pressionar Reproduzir novamente (Pausar) ---");
        player.apertarBotaoReproduzir();

        System.out.println("\n--- Ação 3: Pressionar Reproduzir (Retomar) ---");
        player.apertarBotaoReproduzir();

        System.out.println("\n--- Ação 4: Pressionar Parar ---");
        player.apertarBotaoParar();
    }
}