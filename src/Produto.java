public class Produto {
    // 1. Atributo
    // public TIPO NOME;
    // tamanho, preco, cor, unidade, marca, nome
    public String nome;
    public double tamanho;
    public double preco;
    public String cor;
    public int unidade;
    public String marca;
    public String modelo;



    // 2. Método
    // public static void mostrarInformacoes() {}
    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: " + preco);
        System.out.println("Marca: " + marca);
    }
}
