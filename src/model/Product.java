// === CLASE PRODUCTO - MODELO DE DATOS ===
package model;

import java.time.LocalDate;
import javafx.beans.property.*;

public class Product {
    // === PROPIEDADES OBSERVABLES ===
    // Estas propiedades permiten que JavaFX detecte automáticamente cuando cambian
    // y actualice la interfaz gráfica sin código adicional
    
    // Propiedad para el ID del producto (número entero)
    private final IntegerProperty id = new SimpleIntegerProperty();
    
    // Propiedad para el nombre del producto (texto)
    private final StringProperty name = new SimpleStringProperty();
    
    // Propiedad para la cantidad en inventario (número entero)
    private final IntegerProperty quantity = new SimpleIntegerProperty();
    
    // Propiedad para el precio unitario (número decimal)
    private final DoubleProperty price = new SimpleDoubleProperty();
    
    // Propiedad para la fecha de vencimiento (objeto LocalDate)
    private final ObjectProperty<LocalDate> expiry = new SimpleObjectProperty<>();

    // === CONSTRUCTOR ===
    // Este método se ejecuta al crear un nuevo producto
    public Product(int id, String name, int quantity, double price, LocalDate expiry) {
        // Asignar el valor del ID a la propiedad
        this.id.set(id);
        
        // Asignar el nombre del producto a la propiedad
        this.name.set(name);
        
        // Asignar la cantidad a la propiedad
        this.quantity.set(quantity);
        
        // Asignar el precio a la propiedad
        this.price.set(price);
        
        // Asignar la fecha de vencimiento a la propiedad
        this.expiry.set(expiry);
    }

    // === MÉTODOS GETTER, SETTER Y PROPERTY PARA ID ===
    
    // Obtener el valor actual del ID
    public int getId() { 
        return id.get(); 
    }
    
    // Modificar el valor del ID
    public void setId(int v) { 
        id.set(v); 
    }
    
    // Obtener la propiedad completa (necesaria para enlace con JavaFX)
    public IntegerProperty idProperty() { 
        return id; 
    }

    // === MÉTODOS GETTER, SETTER Y PROPERTY PARA NOMBRE ===
    
    // Obtener el nombre del producto
    public String getName() { 
        return name.get(); 
    }
    
    // Modificar el nombre del producto
    public void setName(String v) { 
        name.set(v); 
    }
    
    // Obtener la propiedad completa del nombre
    public StringProperty nameProperty() { 
        return name; 
    }

    // === MÉTODOS GETTER, SETTER Y PROPERTY PARA CANTIDAD ===
    
    // Obtener la cantidad en inventario
    public int getQuantity() { 
        return quantity.get(); 
    }
    
    // Modificar la cantidad en inventario
    public void setQuantity(int v) { 
        quantity.set(v); 
    }
    
    // Obtener la propiedad completa de cantidad
    public IntegerProperty quantityProperty() { 
        return quantity; 
    }

    // === MÉTODOS GETTER, SETTER Y PROPERTY PARA PRECIO ===
    
    // Obtener el precio unitario del producto
    public double getPrice() { 
        return price.get(); 
    }
    
    // Modificar el precio del producto
    public void setPrice(double v) { 
        price.set(v); 
    }
    
    // Obtener la propiedad completa del precio
    public DoubleProperty priceProperty() { 
        return price; 
    }

    // === MÉTODOS GETTER, SETTER Y PROPERTY PARA FECHA DE VENCIMIENTO ===
    
    // Obtener la fecha de vencimiento
    public LocalDate getExpiry() { 
        return expiry.get(); 
    }
    
    // Modificar la fecha de vencimiento
    public void setExpiry(LocalDate d) { 
        expiry.set(d); 
    }
    
    // Obtener la propiedad completa de la fecha
    public ObjectProperty<LocalDate> expiryProperty() { 
        return expiry; 
    }

    // === MÉTODO PARA CALCULAR EL TOTAL ===
    // Calcula el valor total del inventario de este producto
    public double getTotal() {
        // Multiplicar cantidad por precio para obtener el valor total
        return getQuantity() * getPrice();
    }
}