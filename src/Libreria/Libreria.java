package Libreria;

import java.util.ArrayList;
import java.util.List;

public class Libreria {
    private String nombre;
    private List<Categoria> categorias;


    public Libreria(String nombre) {
        this.nombre = nombre;
        this.categorias = new ArrayList<>();
    }


    public void agregarCategoria(Categoria categoria) {
        categorias.add(categoria);
    }


    public void mostrarInventario() {
        System.out.println("Inventario: " + nombre);
        for (Categoria c : categorias) {
            System.out.println("Categoria: " + c.getNombre());
            for (Producto p : c.getProductos()) {
                p.mostrarProducto();
                System.out.println("------------------");
            }
        }
    }
}
