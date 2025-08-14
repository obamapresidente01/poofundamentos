//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //STATIC - NAO USA PROGRAMACAO ORIENTADA A OBJETOS
    public static void main(String[] args) {
        //TIPO NOME = NEW tipo()'
        Produto prod1 = new Produto();
        //             Instanciar a CLASSE
        prod1.nome = "Monitor";
        prod1.preco = 850.00;
        prod1.marca = "Dell";

        prod1.mostrarInformacoes();

        Produto prod2 = new Produto();
        prod2.nome = "Monitor";
        prod2.preco = 3000.00;
        prod2.marca = "Dell";

        prod2.mostrarInformacoes();

        Carro carro1 = new Carro();
        carro1.marca = "Fiat";
        carro1.modelo = "Argo";

        carro1.mostrarinformacoes();

        Carro carro2 = new Carro();
        carro2.marca = "Hyundai";
        carro2.modelo = "HB20";
        carro2.mostrarinformacoes();
    }
}