import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

// Comprueba solo que la regla está pendiente; se reemplaza al implementar el reto.
class InicialTest {
    @Test void inicialmenteLaClasificacionEstaPendiente() {
        assertThrows(UnsupportedOperationException.class,
                () -> new ClasificadorSolicitudes().clasificar(1, true, false));
    }
}
