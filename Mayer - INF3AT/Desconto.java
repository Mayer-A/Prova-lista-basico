public class Desconto{

    public double calcularDesconto(Eletrodomesticos e, int valor){
        double desconto = e.getPreco() * valor / 100;
        return e.getPreco() - desconto;
    }

    public double calcularDesconto(Eletrodomesticos e, double valor){
        return e.getPreco() - valor;
    }
}
