import java.util.ArrayList;

public class Greedy {

    /*
     * Estrategia Greedy:
     * ------------------
     * - Candidatos: todas las máquinas disponibles.
     * - Criterio de selección: elegir siempre la máquina que produce la mayor cantidad de piezas en cada paso.
     * - Repetir la selección hasta alcanzar o superar la cantidad total de piezas requeridas.
     * - No se garantiza la mejor solucion, pero si una solucion rapida.
     * - Métrica considerada: cantidad de candidatos evaluados durante la ejecución.
     */
    public static void resolverGreedy(Fabrica fabrica) {
        
        ArrayList<Maquina> maquinas = fabrica.getMaquinas();
        int piezasObj = fabrica.getPiezasTotales();

        ArrayList<String> secuencia = new ArrayList<>();
        int piezasProd = 0;
        int candidatosConsiderados = 0;

        Maquina mejor = new Maquina(null, 0);
        Maquina actual = new Maquina(null, 0);

        while (piezasProd < piezasObj) {
            mejor = null;

            // Buscar la máquina que más piezas produce
            for (int i = 0; i < maquinas.size(); i++) {
                actual = maquinas.get(i);
                candidatosConsiderados++;

                if (piezasProd + actual.getPiezas() <= piezasObj) {
                    if (mejor == null || actual.getPiezas() > mejor.getPiezas()) {
                    mejor = actual;
                    }
                }
            }

            if (mejor == null) {
            // No hay ninguna máquina que pueda agregarse sin exceder: Greedy falla en encontrar suma exacta
            System.out.println("Greedy no encontró una solución (no puede completar sin exceder).");
            break;
            }

            // Agregar la mejor máquina a la secuencia
            secuencia.add(mejor.getNombre());
            piezasProd += mejor.getPiezas();
        }

        // Mostrar resultados
        System.out.println("\n--- Greedy ---");
        System.out.println("Secuencia obtenida: " + secuencia);
        System.out.println("Piezas producidas: " + piezasProd);
        System.out.println("Puestas en funcionamiento: " + secuencia.size());
        System.out.println("Candidatos considerados: " + candidatosConsiderados);
    }
}

