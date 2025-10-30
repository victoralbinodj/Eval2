package Libreria;

public class ProductoRevista extends ProductoAbstracto{
    private String periodicidad;


    public ProductoRevista(String nombre, double precio, String codigo, String descripcion, String periodicidad) {
        super(nombre, precio, codigo, descripcion);
        this.periodicidad = periodicidad;
    }


    @Override
    public void mostrarProducto() {
        super.mostrarProducto();
        System.out.println("Periodicidad: " + periodicidad);
    }
}
