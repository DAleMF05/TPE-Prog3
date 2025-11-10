public class Main {
    public static void main(String[] args) {

        Fabrica fabrica = LectorArchivo.cargarFabrica("configMaquinas.txt");
        
        if (fabrica == null) {
            System.out.println("No se pudo cargar la configuración de la fábrica.");
            return;
        }

        System.out.println(fabrica);

        Greedy.resolverGreedy(fabrica);
        Backtracking.resolverBacktracking(fabrica);
    }
}
