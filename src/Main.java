import java.util.ArrayList;

// =======================
// TDA BitacoraStack
// =======================
class BitacoraStack {

    private ArrayList<String> pila;

    public BitacoraStack() {
        pila = new ArrayList<>();
    }

    public void registrar(String evento) {
        pila.add(evento);
    }

    public String consultarUltimo() {
        if (estaVacia()) {
            throw new RuntimeException("Error: la bitácora está vacía, no hay eventos para consultar.");
        }
        return pila.get(pila.size() - 1);
    }

    public String eliminarUltimo() {
        if (estaVacia()) {
            throw new RuntimeException("Error: la bitácora está vacía, no hay eventos para eliminar.");
        }
        return pila.remove(pila.size() - 1);
    }

    public boolean estaVacia() {
        return pila.isEmpty();
    }

    public int totalEventos() {
        return pila.size();
    }
}

public class Main {

    public static void main(String[] args) {

        BitacoraStack bitacora = new BitacoraStack();

        bitacora.registrar("Motor de estribor encendido");
        bitacora.registrar("Velocidad warp alcanzada");
        bitacora.registrar("Señal de comunicación estable");
        bitacora.registrar("Anomalía detectada en sector 7");
        bitacora.registrar("Escudos al 40%");
        bitacora.registrar("ERROR CRÍTICO: fallo en sistema de navegación");

        System.out.println("Último evento registrado:");
        String ultimo = bitacora.consultarUltimo();
        System.out.println(ultimo);

        if (ultimo.contains("ERROR")) {
            System.out.println("\n⚠ Protocolo de revisión activado...");
            System.out.println("Eliminando últimos 3 eventos:");

            for (int i = 0; i < 3; i++) {
                String eliminado = bitacora.eliminarUltimo();
                System.out.println("Eliminado: " + eliminado);
            }
        }

        System.out.println("\nEstado actual de la bitácora:");
        System.out.println("Total de eventos: " + bitacora.totalEventos());

        if (!bitacora.estaVacia()) {
            System.out.println("Evento en la cima: " + bitacora.consultarUltimo());
        }

        /*
        Parte 3 - Reflexión:
        Una pila es ideal porque sigue el principio LIFO (último en entrar, primero en salir),
        lo cual permite revisar inmediatamente los eventos más recientes.
        Si se usara una lista por índice, se perdería el orden natural y podría afectar la lógica.
        */
    }
}
