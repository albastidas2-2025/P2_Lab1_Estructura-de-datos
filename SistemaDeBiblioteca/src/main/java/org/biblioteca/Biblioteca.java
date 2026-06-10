package org.biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Libro> inventario;
    private boolean estaOrdenada;   // bandera para validar búsqueda binaria

    public Biblioteca() {
        inventario   = new ArrayList<>();
        estaOrdenada = false;
    }

    // agregar
    public boolean agregarLibro(Libro libro) {
        for (Libro l : inventario) {
            if (l.getIdLibro() == libro.getIdLibro()) {
                return false;   // ID duplicado
            }
        }
        inventario.add(libro);
        estaOrdenada = false;   // nueva inserción
        return true;
    }

    //ELIMINAR
    public boolean eliminarLibro(int idLibro) {
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getIdLibro() == idLibro) {
                inventario.remove(i);
                estaOrdenada = false;
                return true;
            }
        }
        return false;
    }

    // ORDENAR POR ID - BURBUJA
    public void ordenarPorId() {
        int n = inventario.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (inventario.get(j).getIdLibro() > inventario.get(j + 1).getIdLibro()) {
                    // intercambiar
                    Libro temp = inventario.get(j);
                    inventario.set(j, inventario.get(j + 1));
                    inventario.set(j + 1, temp);
                }
            }
        }
        estaOrdenada = true;
    }

    //BUSQueda lineal por ID
    public Object[] busquedaLinealPorTitulo(String titulo) {
        int iteraciones = 0;
        for (Libro l : inventario) {
            iteraciones++;
            if (l.getTitulo().equalsIgnoreCase(titulo)) {
                return new Object[]{ l, iteraciones };
            }
        }
        return new Object[]{ null, iteraciones };
    }

    //busqueda binaria por ID
    public Object[] busquedaBinariaPorId(int id) {
        if (!estaOrdenada) {
            throw new IllegalStateException(
                    "La lista no está ordenada. Ordene el inventario antes de usar la búsqueda binaria.");
        }
        int inicio     = 0;
        int fin        = inventario.size() - 1;
        int iteraciones = 0;

        while (inicio <= fin) {
            iteraciones++;
            int medio     = (inicio + fin) / 2;
            int idMedio   = inventario.get(medio).getIdLibro();

            if (idMedio == id) {
                return new Object[]{ inventario.get(medio), iteraciones };
            } else if (idMedio < id) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return new Object[]{ null, iteraciones };
    }
    //getters de apoyo
    public List<Libro> getInventario()  { return inventario;   }
    public boolean     estaOrdenada()   { return estaOrdenada; }
}