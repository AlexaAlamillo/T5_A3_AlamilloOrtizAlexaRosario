public class ResultadoOrdenamiento {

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
public class Prueba {

}
