package Libreria;

public class ProductoLibro extends ProductoAbstracto{
    private String autor;


    public ProductoLibro(String nombre, double precio, String codigo, String descripcion, String autor) {
        super(nombre, precio, codigo, descripcion);
        this.autor = autor;
    }


    @Override
    public void mostrarProducto() {
        super.mostrarProducto();
        System.out.println("Autor: " + autor);
    }
}
