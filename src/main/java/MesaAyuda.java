// Interfaz de consola: recibe datos y muestra la clasificación.
public class MesaAyuda {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Uso: MesaAyuda <personas> <servicio-caido: si|no> <alternativa: si|no>");
            return;
        }
        try {
            int personas = Integer.parseInt(args[0]);
            boolean caido = leerSiNo(args[1]);
            boolean alternativa = leerSiNo(args[2]);
            System.out.println(new ClasificadorSolicitudes().clasificar(personas, caido, alternativa));
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
    }

    private static boolean leerSiNo(String dato) {
        if (dato.equalsIgnoreCase("si")) return true;
        if (dato.equalsIgnoreCase("no")) return false;
        throw new IllegalArgumentException("Las opciones deben ser si o no");
    }
}
