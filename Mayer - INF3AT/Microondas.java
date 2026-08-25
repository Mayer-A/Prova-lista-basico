public class Microondas extends Eletrodomesticos{
    private int potencia;
    private boolean grill;

    public Microondas(boolean grill, int potencia, String marca, String modelo, double preco, int voltagem) {
        super(marca, modelo, preco, voltagem);
        this.grill = grill;
        this.potencia = potencia;
    }

    public int getPotencia() {
        return potencia;
    }

    public boolean isGrill() {
        return grill;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public void setGrill(boolean grill) {
        this.grill = grill;
    }

    public void exibir(){
        System.out.println("\n- Microondas -");
        System.out.println("\nMarca: "+super.getMarca()+" - ");
        System.out.println("Modelo: "+super.getModelo()+" - ");
        System.out.println("Voltagem: "+super.getVoltagem()+"V - ");
        System.out.println("Preco: "+super.getPreco()+" - ");
        System.out.println("Potencia: "+potencia+" - ");
        System.out.println("Grill: "+grill+" - ");
    }
}