public class Azucarero {
    private int cantidadAzucar;

    public Azucarero(int cantidadAzucar) {
        this.cantidadAzucar = cantidadAzucar;
    }

    public boolean hayAzucarSuficiente(int cucharadas) {
        return cantidadAzucar >= cucharadas;
    }

    public void usarAzucar(int cucharadas) {
        cantidadAzucar -= cucharadas;
    }

    public int getCantidadAzucar() {
        return cantidadAzucar;
    }
}