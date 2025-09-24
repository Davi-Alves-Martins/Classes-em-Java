public class Main {
    public static void main(String[] args) {
        Instrumento i = new Instrumento(
                1, "Violão", 1000.00, Categoria.CORDAS, "Madeira", "Janine"
                );

        Acessorio a = new Acessorio(
                2, "Corda", 50.00, Categoria.CORDAS, "Aço"
                );

        System.out.println("Exibindo Detalhes dos Instrumentos:");
        i.exibirDetalhes();

        System.out.println("\nExibindo Detalhes dos Acessórios:");
        a.exibirDetalhes();
    }
}