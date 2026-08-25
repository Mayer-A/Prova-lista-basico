public class Televisao extends Eletrodomesticos{
    private int polegadas;
    private boolean smartTv;

    public Televisao(int polegadas, boolean smartTv, String marca, String modelo, double preco, int voltagem) {
        super(marca, modelo, preco, voltagem);
        this.polegadas = polegadas;
        this.smartTv = smartTv;
    }

    public int getPolegadas() {
        return polegadas;
    }

    public boolean isSmartTv() {
        return smartTv;
    }

    public void setPolegadas(int polegadas) {
        this.polegadas = polegadas;
    }

    public void setSmartTv(boolean smartTv) {
        this.smartTv = smartTv;
    }

    public void exibir(){
        System.out.println("\n- Televisao -");
        System.out.println("\nMarca: "+super.getMarca()+" - ");
        System.out.println("Modelo: "+super.getModelo()+" - ");
        System.out.println("Voltagem: "+super.getVoltagem()+"V - ");
        System.out.println("Preco: "+super.getPreco()+" - ");
        System.out.println("Polegadas: "+polegadas+" - ");
        System.out.println("Smart Tv: "+smartTv+" - ");
    }
}