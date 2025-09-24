
public class Instrumento extends Produto {
    private String tipo;
    private String marca;

    public Instrumento(int codigo, String nome, double preco, Categoria categoria, String tipo, String marca) {
        super(codigo, nome, preco, categoria);
        this.tipo = tipo;
        this.marca = marca;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMarca() {
        return marca;
    }

    @Override
    public void exibirDetalhes() {
        System.out.printf(
                "Exibindo detalhes:\n" +
                        "Código: %d\n" +
                        "Nome: %s\n" +
                        "Preço: %.2f\n" +
                        "Categoria: %s\n" +
                        "Tipo: %s\n" +
                        "Marca: %s\n",
                this.getCodigo(), this.getNome(), this.getPreco(), this.getCategoria(), tipo, marca);
    }
}