import java.util.ArrayList;

public class Fabrica {
    private int piezasTotales;
    private ArrayList<Maquina> maquinas;

    public Fabrica(int piezasTotales, ArrayList<Maquina> maquinas) {
        this.piezasTotales = piezasTotales;
        this.maquinas = maquinas;
    }

    public int getPiezasTotales() {
        return piezasTotales;
    }

    public ArrayList<Maquina> getMaquinas() {
        return maquinas;
    }

    @Override
    public String toString() {
        String texto = "Piezas totales a producir: " + piezasTotales + "\n";
        texto = texto + "Máquinas disponibles:\n";
        for (int i = 0; i < maquinas.size(); i++) {
            texto = texto + "  " + maquinas.get(i).toString() + "\n";
        }
        return texto;
    }
}
