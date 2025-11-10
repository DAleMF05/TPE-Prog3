import java.util.ArrayList;
public class Backtracking {
/*
 *Estrategia Backtracking:
 ------------------------
 * - Estado: (piezas producidas hasta ahora, lista de máquinas elegidas).
 * - Estado solución: cuando la cantidad de piezas producidas alcanza o supera el objetivo.
 * - Criterio de optimización: minimizar la cantidad de máquinas usadas.
 * - Podas:
    * Si las piezas producidas superan el objetivo y la secuencia actual es más larga que la mejor encontrada, no seguir.
    * Si ya se alcanzó una cantidad igual o menor a la mejor longitud, no explorar más.
 *Métrica: cantidad de estados generados (llamadas recursivas totales).
 */

    private static ArrayList<Maquina> mejorSolucion;
    private static int mejorCantidad;
    private static int estadosGenerados;

    public static void resolverBacktracking(Fabrica fabrica) {
        
        ArrayList<Maquina> maquinas = fabrica.getMaquinas();
        int objetivo = fabrica.getPiezasTotales();

        mejorSolucion = new ArrayList<Maquina>();
        mejorCantidad = Integer.MAX_VALUE;
        estadosGenerados = 0;

        ArrayList<Maquina> secuenciaActual = new ArrayList<Maquina>();

        backtracking(maquinas, objetivo, 0, secuenciaActual);

        // Mostrar resultados
        System.out.println("\n--- Backtracking ---");

        if (mejorSolucion.isEmpty()) {
            System.out.println("No se encontró una solución.");
        } else {
            System.out.print("Secuencia óptima: ");
            for (int i = 0; i < mejorSolucion.size(); i++) {
                System.out.print(mejorSolucion.get(i).getNombre());
                if (i < mejorSolucion.size() - 1) System.out.print(" - ");
            }
            System.out.println("\nPiezas producidas: " + totalPiezas(mejorSolucion));
            System.out.println("Puestas en funcionamiento: " + mejorSolucion.size());
            System.out.println("Estados generados: " + estadosGenerados);
        }
    }

    private static void backtracking(ArrayList<Maquina> maquinas, int objetivo, int piezasActuales, ArrayList<Maquina> secuenciaActual) {

        estadosGenerados++;

        // Si superó el objetivo, podar (no aceptamos soluciones que excedan)
        if (piezasActuales > objetivo) {
            return;
        }

        // Caso base: alcanzó exactamente el objetivo
        if (piezasActuales == objetivo) {
            if (secuenciaActual.size() < mejorCantidad) {
                mejorCantidad = secuenciaActual.size();
                mejorSolucion = new ArrayList<Maquina>(secuenciaActual);
            }
            return;
        }

        // Poda: si ya usamos tantas o más máquinas que la mejor solución, no seguir
        if (secuenciaActual.size() >= mejorCantidad) {
            return;
        }

        // Explorar todas las máquinas
        for (int i = 0; i < maquinas.size(); i++) {
            Maquina m = maquinas.get(i);
            secuenciaActual.add(m);
            backtracking(maquinas, objetivo, piezasActuales + m.getPiezas(), secuenciaActual);
            secuenciaActual.remove(secuenciaActual.size() - 1); // deshacer elección
        }
    }


    // Método auxiliar para contar las piezas producidas por una secuencia
    private static int totalPiezas(ArrayList<Maquina> lista) {
        int suma = 0;
        for (int i = 0; i < lista.size(); i++) {
            suma += lista.get(i).getPiezas();
        }
        return suma;
    }

}
