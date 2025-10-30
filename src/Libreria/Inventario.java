package Libreria;

import java.util.ArrayList;
import java.util.List;

public class Inventario <T>{
    private List<T> elementos = new ArrayList<>();
    public void agregar(T elemento) { elementos.add(elemento); }
    public void mostrar() {
        for (T elemento : elementos) {
            if (elemento instanceof Producto p) {
                p.mostrarProducto();
                System.out.println("-------------------");
            }
        }
    }
}
