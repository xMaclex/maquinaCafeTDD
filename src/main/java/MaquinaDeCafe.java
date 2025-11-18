public class MaquinaDeCafe {
    private Cafetera cafetera;
    private Azucarero azucarero;
    private Vaso vaso;

    public MaquinaDeCafe(Cafetera cafetera, Azucarero azucarero, Vaso vaso) {
        this.cafetera = cafetera;
        this.azucarero = azucarero;
        this.vaso = vaso;
    }

    public String servirCafe(String tamano, int cucharadasAzucar) {
        if (!vaso.hayVasos())
            return "No hay vasos disponibles";

        int onzas = obtenerOnzasPorTamano(tamano);

        if (!cafetera.hayCafeSuficiente(onzas))
            return "No hay café suficiente";

        if (!azucarero.hayAzucarSuficiente(cucharadasAzucar))
            return "No hay azúcar suficiente";

        cafetera.usarCafe(onzas);
        azucarero.usarAzucar(cucharadasAzucar);
        vaso.usarVaso();

        return "Café servido";
    }

    private int obtenerOnzasPorTamano(String tamano) {
        switch (tamano.toLowerCase()) {
            case "pequeño":
                return 3;
            case "mediano":
                return 5;
            case "grande":
                return 7;
            default:
                return 0;
        }
    }
} 