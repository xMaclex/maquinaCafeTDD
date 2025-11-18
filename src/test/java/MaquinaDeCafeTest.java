import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MaquinaDeCafeTest {

    @Test
    public void debeServirCafeSiHayRecursos() {
        MaquinaDeCafe maquina = new MaquinaDeCafe(
                new Cafetera(10),
                new Azucarero(10),
                new Vaso(5, 3)
        );

        String resultado = maquina.servirCafe("pequeño", 2);
        assertEquals("Café servido", resultado);
    }

    @Test
    public void noDebeServirCafeSiNoHayVasos() {
        MaquinaDeCafe maquina = new MaquinaDeCafe(
                new Cafetera(10),
                new Azucarero(10),
                new Vaso(0, 3)
        );

        String resultado = maquina.servirCafe("pequeño", 2);
        assertEquals("No hay vasos disponibles", resultado);
    }

    @Test
    public void noDebeServirCafeSiNoHayCafeSuficiente() {
        MaquinaDeCafe maquina = new MaquinaDeCafe(
                new Cafetera(1),
                new Azucarero(10),
                new Vaso(5, 3)
        );

        String resultado = maquina.servirCafe("pequeño", 2);
        assertEquals("No hay café suficiente", resultado);
    }

    @Test
    public void noDebeServirCafeSiNoHayAzucarSuficiente() {
        MaquinaDeCafe maquina = new MaquinaDeCafe(
                new Cafetera(10),
                new Azucarero(0),
                new Vaso(5, 3)
        );

        String resultado = maquina.servirCafe("pequeño", 2);
        assertEquals("No hay azúcar suficiente", resultado);
    }
}