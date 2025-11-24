public class Cafetera {
    private int cantidadCafe;

    public Cafetera(int cantidadCafe) {
        this.cantidadCafe = cantidadCafe;
    }

    public boolean hayCafeSuficiente(int cantidadNecesaria) {
        return cantidadCafe >= cantidadNecesaria;
    }

    public void usarCafe(int cantidad) {
        cantidadCafe -= cantidad;
    }
}
 