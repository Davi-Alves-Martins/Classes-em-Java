public class Acessorio extends Produto {
    private String material;

    public Acessorio(int codigo, String nome, double preco, Categoria categoria, String material) {
        super(codigo, nome, preco, categoria);
        this.material = material;
    }

    @Override
    public void exibirDetalhes() {
        System.out.printf(
                "Exibindo detalhes:\n" +
                        "Código: %d\n" +
                        "Nome: %s\n" +
                        "Preço: %.2f\n" +
                        "Categoria: %s\n" +
                        "Material: %s\n",
                this.getCodigo(), this.getNome(), this.getPreco(), this.getCategoria(), material);
    }

}
