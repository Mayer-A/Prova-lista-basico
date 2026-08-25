abstract class Eletrodomesticos{ 
    private String marca;
    private String modelo;
    private int voltagem;
    private double preco;

    public Eletrodomesticos(String marca, String modelo, double preco, int voltagem) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
        this.voltagem = voltagem;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getVoltagem() {
        return voltagem;
    }

    public double getPreco() {
        return preco;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setVoltagem(int voltagem) {
        this.voltagem = voltagem;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    abstract void exibir();

    public int getLitros(){
        return 0;
    }

    public int getPolegadas(){
        return 0;
    }

    public int getPotencia(){
        return 0;
    }
}