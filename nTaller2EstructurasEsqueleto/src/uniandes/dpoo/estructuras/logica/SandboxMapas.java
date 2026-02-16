package uniandes.dpoo.estructuras.logica;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre mapas.
 *
 * Todos los métodos operan sobre el atributo mapaCadenas.
 * 
 * En este mapa:
 * - La llave es la cadena invertida
 * - El valor es la cadena original
 */
public class SandboxMapas {

    /**
     * Mapa donde:
     * llave = cadena invertida
     * valor = cadena original
     */
    private Map<String, String> mapaCadenas;

    /**
     * Constructor: inicializa el mapa vacío.
     */
    public SandboxMapas() {
        mapaCadenas = new HashMap<String, String>();
    }

    /**
     * Retorna una lista con los valores del mapa ordenados lexicográficamente.
     */
    public List<String> getValoresComoLista() {
        List<String> valores = new ArrayList<>(mapaCadenas.values());
        Collections.sort(valores);
        return valores;
    }

    /**
     * Retorna una lista con las llaves del mapa ordenadas de mayor a menor.
     */
    public List<String> getLlavesComoListaInvertida() {
        List<String> llaves = new ArrayList<>(mapaCadenas.keySet());
        Collections.sort(llaves, Collections.reverseOrder());
        return llaves;
    }

    /**
     * Retorna la llave lexicográficamente menor.
     * Si el mapa está vacío, retorna null.
     */
    public String getPrimera() {
        if (mapaCadenas.isEmpty()) {
            return null;
        }

        List<String> llaves = new ArrayList<>(mapaCadenas.keySet());
        Collections.sort(llaves);
        return llaves.get(0);
    }

    /**
     * Retorna el valor lexicográficamente mayor.
     * Si el mapa está vacío, retorna null.
     */
    public String getUltima() {
        if (mapaCadenas.isEmpty()) {
            return null;
        }

        List<String> valores = new ArrayList<>(mapaCadenas.values());
        Collections.sort(valores);
        return valores.get(valores.size() - 1);
    }

    /**
     * Retorna una colección con las llaves en mayúsculas.
     * El orden no importa.
     */
    public Collection<String> getLlaves() {
        List<String> resultado = new ArrayList<>();

        for (String llave : mapaCadenas.keySet()) {
            resultado.add(llave.toUpperCase());
        }

        return resultado;
    }

    /**
     * Retorna la cantidad de valores diferentes en el mapa.
     */
    public int getCantidadCadenasDiferentes() {
        // Usamos un HashSet para eliminar duplicados
        HashSet<String> valoresUnicos = new HashSet<>(mapaCadenas.values());
        return valoresUnicos.size();
    }

    /**
     * Agrega una nueva cadena al mapa.
     * La llave será la cadena invertida.
     */
    public void agregarCadena(String cadena) {
        if (cadena != null) {
            String llave = new StringBuilder(cadena).reverse().toString();
            mapaCadenas.put(llave, cadena);
        }
    }

    /**
     * Elimina una entrada del mapa dada la llave.
     */
    public void eliminarCadenaConLLave(String llave) {
        if (llave != null) {
            mapaCadenas.remove(llave);
        }
    }

    /**
     * Elimina una entrada del mapa dado el valor.
     * Debemos buscar qué llave tiene ese valor.
     */
    public void eliminarCadenaConValor(String valor) {
        if (valor == null) return;

        String llaveAEliminar = null;

        for (Map.Entry<String, String> entry : mapaCadenas.entrySet()) {
            if (entry.getValue().equals(valor)) {
                llaveAEliminar = entry.getKey();
                break;
            }
        }

        if (llaveAEliminar != null) {
            mapaCadenas.remove(llaveAEliminar);
        }
    }

    /**
     * Reinicia el mapa usando una lista de objetos.
     * Cada objeto se convierte a String con toString().
     * La llave será la cadena invertida.
     */
    public void reiniciarMapaCadenas(List<Object> objetos) {
        mapaCadenas.clear();

        if (objetos != null) {
            for (Object obj : objetos) {
                if (obj != null) {
                    String valor = obj.toString();
                    String llave = new StringBuilder(valor).reverse().toString();
                    mapaCadenas.put(llave, valor);
                }
            }
        }
    }

    /**
     * Cambia todas las llaves a mayúsculas,
     * conservando los mismos valores.
     */
    public void volverMayusculas() {
        Map<String, String> nuevoMapa = new HashMap<>();

        for (Map.Entry<String, String> entry : mapaCadenas.entrySet()) {
            nuevoMapa.put(entry.getKey().toUpperCase(), entry.getValue());
        }

        mapaCadenas = nuevoMapa;
    }

    /**
     * Verifica si todos los elementos del arreglo están
     * dentro de los valores del mapa.
     */
    public boolean compararValores(String[] otroArreglo) {
        if (otroArreglo == null) return false;

        Collection<String> valores = mapaCadenas.values();

        for (String elemento : otroArreglo) {
            if (!valores.contains(elemento)) {
                return false;
            }
        }

        return true;
    }
}

