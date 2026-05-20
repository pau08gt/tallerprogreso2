package ec.edu.poo;

import java.util.ArrayList;

public class GestorActivos {

    private ArrayList<ActivoDigital> activos;

    public GestorActivos() {
        // TODO: inicializar el ArrayList
    }

    public void reiniciar() {
        // TODO: limpiar o reiniciar el ArrayList
    }

    public boolean registrarActivo(ActivoDigital activo) {
        // TODO: registrar si el código no existe
        return false;
    }

    public ActivoDigital buscarPorCodigo(String codigo) {
        // TODO: búsqueda secuencial por código
        return null;
    }

    public int contarActivosCriticos() {
        // TODO: contar activos con nivelRiesgo >= 8
        return 0;
    }

    public double calcularPromedioRiesgo() {
        // TODO: calcular promedio de riesgo
        return 0;
    }

    public boolean aplicarParcheActivo(String codigo) {
        // TODO: buscar activo y cambiar parcheAplicado a true
        return false;
    }

    public int obtenerCantidadActivos() {
        // TODO: retornar cantidad de elementos del ArrayList
        return 0;
    }

    public ArrayList<ActivoDigital> obtenerActivos() {
        return activos;
    }
}
