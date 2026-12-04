import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

// Una prueba inicial del comportamiento pendiente. Al implementar la regla,
// actualiza o elimina esta prueba: ya no se espera la excepción de pendiente.
class InicialTest {
    @Test void inicialmenteLaReglaEstaPendiente() {
        assertThrows(UnsupportedOperationException.class,
                () -> new EvaluadorRiego().necesitaRiego(20, 30, true));
    }
}
