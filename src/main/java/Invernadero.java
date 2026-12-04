// Interfaz de consola para ejecutar la evaluación con datos ingresados por el usuario.
public class Invernadero {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Uso: Invernadero <humedad> <umbral> <deposito: si|no>");
            return;
        }
        try {
            int humedad = Integer.parseInt(args[0]);
            int umbral = Integer.parseInt(args[1]);
            if (!args[2].equalsIgnoreCase("si") && !args[2].equalsIgnoreCase("no")) {
                throw new IllegalArgumentException("Depósito debe ser si o no");
            }
            boolean disponible = args[2].equalsIgnoreCase("si");
            boolean riego = new EvaluadorRiego().necesitaRiego(humedad, umbral, disponible);
            System.out.println(riego ? "ACTIVAR RIEGO" : "NO ACTIVAR RIEGO");
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
    }
}
