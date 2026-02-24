public class LogicaCaja {

    private int[][] caja;
    private int[] valores = {100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};

    public LogicaCaja() {

        caja = new int[valores.length][3];

        for (int i = 0; i < valores.length; i++) {
            caja[i][0] = valores[i]; // valor denominación
            caja[i][1] = 0;          // disponible
            caja[i][2] = 0;          // usar
        }
    }

    public int[] getValores() {
        return valores;
    }

    public void setDisponible(int fila, int cantidad) {
        caja[fila][1] = cantidad;
        caja[fila][2] = 0; // reinicia usar
    }

    public int getDisponible(int fila) {
        return caja[fila][1];
    }

    public int getUsar(int fila) {
        return caja[fila][2];
    }

    public boolean esNumeroValido(String texto) {
        try {
            int n = Integer.parseInt(texto);
            if (n < 0) return false;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean calcular(int monto) {

        int i = 0;

        while (monto > 0 && i < valores.length) {

            if (monto >= caja[i][0] && caja[i][1] > 0) {

                monto -= caja[i][0];
                caja[i][1]--;
                caja[i][2]++;

            } else {
                i++;
            }
        }

        if (monto > 0) {
            return false;
        }

        return true;
    }
}