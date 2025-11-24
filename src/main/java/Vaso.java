public class Vaso {
    private int cantidadVasos;
    private int capacidadOnzas;

    public Vaso(int cantidadVasos, int capacidadOnzas) {
        this.cantidadVasos = cantidadVasos;
        this.capacidadOnzas = capacidadOnzas;
    }

    public boolean hayVasos() {
        return cantidadVasos > 0;
    }

    public void usarVaso() {
        if (hayVasos()) cantidadVasos--;
    }

    public int getCapacidad() {
        return capacidadOnzas;
    }
}  