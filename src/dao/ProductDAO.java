// === CLASE DAO (DATA ACCESS OBJECT) ===
// Esta clase maneja todos los datos de productos en memoria
package dao;

import model.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class ProductDAO {
    // === LISTA OBSERVABLE DE PRODUCTOS ===
    // Esta lista especial notifica automáticamente a JavaFX cuando se agregan o eliminan elementos
    private final ObservableList<Product> products = FXCollections.observableArrayList();
    
    // === CONTADOR PARA GENERAR IDs ÚNICOS ===
    // Cada vez que agregamos un producto, usamos este número y lo incrementamos
    private int nextId = 1;

    // === CONSTRUCTOR - INICIALIZA DATOS DE EJEMPLO ===
    public ProductDAO() {
        // Crear y agregar 5 productos de ejemplo al iniciar
        
        // Producto 1
        add(new Product(0, "Pan integral", 20, 1500, LocalDate.now().plusDays(2)));
        
        // Producto 2
        add(new Product(0, "Brownie", 10, 900, LocalDate.now().plusDays(1)));
        
        // Producto 3
        add(new Product(0, "Helado", 40, 600, LocalDate.now().plusDays(3)));
        
        // Producto 4
        add(new Product(0, "Pastel", 5, 7250, LocalDate.now().plusDays(10)));
        
        // Producto 5
        add(new Product(0, "Gomitas", 12, 1200, LocalDate.now().plusDays(5)));
    }

    // === OBTENER TODOS LOS PRODUCTOS ===
    // Retorna la lista completa de productos
    public ObservableList<Product> getAll() { 
        return products; 
    }

    // === AGREGAR UN NUEVO PRODUCTO ===
    public Product add(Product p) {
        // Paso 1: Asignar un ID único al producto usando el contador
        p.setId(nextId);
        
        // Paso 2: Incrementar el contador para el próximo producto
        nextId = nextId + 1;
        
        // Paso 3: Agregar el producto a la lista
        products.add(p);
        
        // Paso 4: Retornar el producto con su nuevo ID
        return p;
    }

    // === ELIMINAR UN PRODUCTO ===
    public boolean delete(Product p) { 
        // Intentar eliminar el producto de la lista
        // Retorna true si se eliminó, false si no se encontró
        return products.remove(p); 
    }

    // === ACTUALIZAR UN PRODUCTO ===
    public void update(Product p) { 
        // En memoria, no necesitamos hacer nada aquí
        // Los cambios al objeto Product se reflejan automáticamente
        // porque la lista contiene referencias al mismo objeto
        // Este método existe por si en el futuro usamos base de datos
    }
}