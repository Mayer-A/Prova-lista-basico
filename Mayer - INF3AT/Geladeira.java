public class Geladeira extends Eletrodomesticos{
    private int litros;
    private boolean frostFree;

    public Geladeira(boolean frostFree, int litros, String marca, String modelo, double preco, int voltagem) {
        super(marca, modelo, preco, voltagem);
        this.frostFree = frostFree;
        this.litros = litros;
    }

    public int getLitros() {
        return litros;
    }

    public boolean isFrostFree() {
        return frostFree;
    }

    public void setLitros(int litros) {
        this.litros = litros;
    }

    public void setFrostFree(boolean frostFree) {
        this.frostFree = frostFree;
    }

    public void exibir(){
        System.out.println("\n- Geladeira -");
        System.out.println("\nMarca: "+super.getMarca()+" - ");
        System.out.println("Modelo: "+super.getModelo()+" - ");
        System.out.println("Voltagem: "+super.getVoltagem()+"V - ");
        System.out.println("Preco: "+super.getPreco()+" - ");
        System.out.println("Litros: "+litros+" - ");
        System.out.println("Frost Free: "+frostFree+" - ");
    }
}