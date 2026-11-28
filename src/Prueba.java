import java.util.Arrays;

class ResultadoOrdenamiento {

    private int[] datos;
    private long recorridos;
    private long comparaciones;
    private long intercambios;
    private double tiempoMs;

    public ResultadoOrdenamiento(int[] datos, long recorridos,
            long comparaciones, long intercambios) {

        this.datos = datos;
        this.recorridos = recorridos;
        this.comparaciones = comparaciones;
        this.intercambios = intercambios;
    }

    public int[] getDatos() {
        return datos;
    }

    public long getRecorridos() {
        return recorridos;
    }

    public long getComparaciones() {
        return comparaciones;
    }

    public long getIntercambios() {
        return intercambios;
    }

    public double getTiempoMs() {
        return tiempoMs;
    }

    public void setTiempoMs(double tiempoMs) {
        this.tiempoMs = tiempoMs;
    }
}

class PruebaAlgoritmoOrdenamientoExterno {

    private long recorridos;
    private long comparaciones;
    private long intercambios;

    // Reiniciar contadores
    private void reiniciarContadores() {
        recorridos = 0;
        comparaciones = 0;
        intercambios = 0;
    }

   
    // ==========================================

    public ResultadoOrdenamiento intercalar(
            int[] lista_a, int[] lista_b) {

        reiniciarContadores();

        int[] resultado = new int[lista_a.length + lista_b.length];

        int i = 0;
        int j = 0;
        int k = 0;

        recorridos++;

        while (i < lista_a.length && j < lista_b.length) {

            comparaciones++;

            if (lista_a[i] <= lista_b[j]) {
                resultado[k++] = lista_a[i++];
            } else {
                resultado[k++] = lista_b[j++];
            }

            intercambios++;
        }

        while (i < lista_a.length) {
            resultado[k++] = lista_a[i++];
            intercambios++;
        }

        while (j < lista_b.length) {
            resultado[k++] = lista_b[j++];
            intercambios++;
        }

        return new ResultadoOrdenamiento(
                resultado, recorridos, comparaciones, intercambios);
    }

   
    // ==========================================

    public ResultadoOrdenamiento ordenarMezclaDirecta(int[] numeros) {

        reiniciarContadores();

        int[] auxiliar = new int[numeros.length];

        mezclaDirecta(numeros, auxiliar, 0, numeros.length - 1);

        return new ResultadoOrdenamiento(
                numeros, recorridos, comparaciones, intercambios);
    }

    private void mezclaDirecta(int[] numeros, int[] auxiliar,
            int inicio, int fin) {

        if (inicio >= fin) {
            return;
        }

        int mitad = (inicio + fin) / 2;

        mezclaDirecta(numeros, auxiliar, inicio, mitad);

        mezclaDirecta(numeros, auxiliar, mitad + 1, fin);

        mezclar(numeros, auxiliar, inicio, mitad, fin);
    }

    private void mezclar(int[] numeros, int[] auxiliar,
            int inicio, int mitad, int fin) {

        recorridos++;

        int i = inicio;
        int j = mitad + 1;
        int k = inicio;

        while (i <= mitad && j <= fin) {

            comparaciones++;

            if (numeros[i] <= numeros[j]) {
                auxiliar[k++] = numeros[i++];
            } else {
                auxiliar[k++] = numeros[j++];
            }
        }

        while (i <= mitad) {
            auxiliar[k++] = numeros[i++];
        }

        while (j <= fin) {
            auxiliar[k++] = numeros[j++];
        }

        // Regresar los elementos ordenados al vector original

        for (int x = inicio; x <= fin; x++) {
            numeros[x] = auxiliar[x];
            intercambios++;
        }
    }

   
    // ==========================================

    public ResultadoOrdenamiento ordenarMezclaNatural(int[] datos) {

        reiniciarContadores();

        if (datos.length <= 1) {
            return new ResultadoOrdenamiento(
                    datos, recorridos, comparaciones, intercambios);
        }

        int[] auxiliar = new int[datos.length];

        boolean continuar;

        do {

            recorridos++;

            int inicio = 0;
            int paresMezclados = 0;

            while (inicio < datos.length) {

                // Primera secuencia ordenada

                int fin1 = encontrarFinSecuencia(datos, inicio);

                if (fin1 == datos.length - 1) {

                    while (inicio <= fin1) {
                        auxiliar[inicio] = datos[inicio];
                        inicio++;
                    }

                    break;
                }

                // Segunda secuencia ordenada

                int inicio2 = fin1 + 1;

                int fin2 = encontrarFinSecuencia(datos, inicio2);

                // Mezclar las dos secuencias

                mezclarNatural(datos, auxiliar,
                        inicio, fin1, inicio2, fin2);

                paresMezclados++;

                inicio = fin2 + 1;
            }

            // Copiar el resultado al vector original

            System.arraycopy(auxiliar, 0, datos, 0, datos.length);

            intercambios += datos.length;

            // Si no se mezclaron pares, ya está ordenado

            continuar = paresMezclados > 0;

        } while (continuar);

        return new ResultadoOrdenamiento(
                datos, recorridos, comparaciones, intercambios);
    }

    private int encontrarFinSecuencia(int[] datos, int inicio) {

        while (inicio < datos.length - 1) {

            comparaciones++;

            if (datos[inicio] <= datos[inicio + 1]) {
                inicio++;
            } else {
                break;
            }
        }

        return inicio;
    }

    private void mezclarNatural(int[] datos, int[] auxiliar,
            int inicio1, int fin1, int inicio2, int fin2) {

        int i = inicio1;
        int j = inicio2;
        int k = inicio1;

        while (i <= fin1 && j <= fin2) {

            comparaciones++;

            if (datos[i] <= datos[j]) {
                auxiliar[k++] = datos[i++];
            } else {
                auxiliar[k++] = datos[j++];
            }
        }

        while (i <= fin1) {
            auxiliar[k++] = datos[i++];
        }

        while (j <= fin2) {
            auxiliar[k++] = datos[j++];
        }
    }

}
public class Prueba {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
