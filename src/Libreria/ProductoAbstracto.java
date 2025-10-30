package Libreria;

abstract public class ProductoAbstracto implements Producto{
    private String nombre;
    private double precio;
    private String codigo;
    private String descripcion;

    public ProductoAbstracto(String nombre, double precio, String codigo, String descripcion) {
        this.nombre = nombre;
        this.precio = precio;
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    @Override
    public double getPrecio() {
        return precio;
    }

    public void mostrarProducto() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Codigo: " + codigo);
        System.out.println("Descripcion: " + descripcion);
    }
}
