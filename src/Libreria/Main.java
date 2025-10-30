package Libreria;

public class Main {
    public static void main(String[] args) {
        Producto libro1 = new ProductoLibro("El Quijote", 250, "L001", "Novela clásica", "Cervantes");
        Producto libro2 = new ProductoLibro("Dracula", 200, "L002", "Terror Gotico", "Bran stoker");
        Producto revista1 = new ProductoRevista("Milenio", 90, "R001", "Noticias", "Mensual");


        Categoria categoriaLibros = new Categoria("Libros");
        Categoria categoriaRevistas = new Categoria("Revistas");


        categoriaLibros.agregarProducto(libro1);
        categoriaLibros.agregarProducto(libro2);
        categoriaRevistas.agregarProducto(revista1);


        Libreria libreria = new Libreria("Librería");
        libreria.agregarCategoria(categoriaLibros);
        libreria.agregarCategoria(categoriaRevistas);


        Inventario<Producto> inventario = new Inventario<Producto>();
        inventario.agregar(libro1);
        inventario.agregar(libro2);
        inventario.agregar(revista1);


        libreria.mostrarInventario();
        System.out.println("Inventario Genéral");
        inventario.mostrar();
    }
}
