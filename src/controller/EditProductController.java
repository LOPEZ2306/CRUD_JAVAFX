// === CONTROLADOR DEL DIÁLOGO DE EDICIÓN/AÑADIR ===
// Esta clase maneja el formulario para crear o editar productos
package controller;

import model.Product;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.function.Consumer;

public class EditProductController {

    // === ELEMENTOS DE LA INTERFAZ GRÁFICA ===
    @FXML private TextField txtName;  // Campo de texto para el nombre
    @FXML private TextField txtQuantity;  // Campo de texto para la cantidad
    @FXML private TextField txtPrice;  // Campo de texto para el precio
    @FXML private DatePicker dateExpiry;  // Selector de fecha para vencimiento

    // === VARIABLES DE ESTADO ===
    private Product editing;  // Producto que se está editando (null si es nuevo)
    private Consumer<Product> onSaved;  // Función que se ejecuta al guardar

    // === ESTABLECER FUNCIÓN DE GUARDADO ===
    // Esta función será llamada cuando el usuario presione "Guardar"
    public void setOnSaved(Consumer<Product> c) { 
        this.onSaved = c; 
    }

    // === CONFIGURAR MODO AÑADIR ===
    // Prepara el formulario para crear un producto nuevo
    public void setModeAdd() {
        // Paso 1: No hay producto editándose (es uno nuevo)
        this.editing = null;
        
        // Paso 2: Limpiar el campo de nombre
        txtName.setText("");
        
        // Paso 3: Establecer cantidad inicial en 1
        txtQuantity.setText("1");
        
        // Paso 4: Establecer precio inicial en 0
        txtPrice.setText("0");
        
        // Paso 5: Establecer fecha de vencimiento en 7 días desde hoy
        if (dateExpiry != null) {
            dateExpiry.setValue(LocalDate.now().plusDays(7));
        }
    }

    // === CONFIGURAR MODO EDITAR ===
    // Prepara el formulario con los datos de un producto existente
    public void setModeEdit(Product p) {
        // Paso 1: Guardar referencia al producto que se está editando
        this.editing = p;
        
        // Paso 2: Llenar el campo de nombre con el valor actual
        txtName.setText(p.getName());
        
        // Paso 3: Convertir la cantidad a texto y mostrarla
        txtQuantity.setText(String.valueOf(p.getQuantity()));
        
        // Paso 4: Formatear el precio y mostrarlo
        txtPrice.setText(formatForInput(p.getPrice()));
        
        // Paso 5: Establecer la fecha actual del producto
        if (dateExpiry != null) {
            dateExpiry.setValue(p.getExpiry());
        }
    }

    // === MÉTODO AL PRESIONAR GUARDAR ===
    @FXML
    private void onSave() {
        // --- PASO 1: LEER Y VALIDAR EL NOMBRE ---
        // Obtener el texto del campo de nombre y quitar espacios en blanco
        String name = txtName.getText().trim();
        
        // Si el nombre está vacío, mostrar error y salir
        if (name.isEmpty()) { 
            showError("Nombre vacío"); 
            return; 
        }

        // --- PASO 2: LEER Y VALIDAR LA CANTIDAD ---
        int qty;  // Variable para almacenar la cantidad
        try {
            // Intentar convertir el texto a número entero
            qty = Integer.parseInt(txtQuantity.getText().trim());
            
            // Si la cantidad es negativa, lanzar excepción
            if (qty < 0) {
                throw new NumberFormatException();
            }
        } catch (Exception e) {
            // Si hubo error, mostrar mensaje y salir
            showError("Cantidad inválida"); 
            return; 
        }

        // --- PASO 3: LEER Y VALIDAR EL PRECIO ---
        double price;  // Variable para almacenar el precio
        try {
            // Intentar parsear el precio (acepta varios formatos)
            price = parsePrice(txtPrice.getText().trim());
            
            // Si el precio es negativo, lanzar excepción
            if (price < 0) {
                throw new NumberFormatException();
            }
        } catch (Exception e) {
            // Si hubo error, mostrar mensaje con ejemplos y salir
            showError("Precio inválido. Ejemplos válidos: 2500  2.500  2,5"); 
            return; 
        }

        // --- PASO 4: LEER Y VALIDAR LA FECHA ---
        // Obtener la fecha del selector (puede ser null si no hay fecha)
        LocalDate expiry = (dateExpiry != null) ? dateExpiry.getValue() : null;
        
        // Si no hay fecha seleccionada, mostrar error y salir
        if (expiry == null) { 
            showError("Seleccione fecha de vencimiento"); 
            return; 
        }

        // --- PASO 5: GUARDAR EL PRODUCTO ---
        // Verificar si estamos creando un producto nuevo o editando uno existente
        if (editing == null) {
            // CASO: PRODUCTO NUEVO
            // Crear un nuevo objeto Product con los datos ingresados
            Product newP = new Product(0, name, qty, price, expiry);
            
            // Si hay función de guardado configurada, ejecutarla
            if (onSaved != null) {
                onSaved.accept(newP);
            }
        } else {
            // CASO: EDITAR PRODUCTO EXISTENTE
            // Actualizar el nombre del producto
            editing.setName(name);
            
            // Actualizar la cantidad
            editing.setQuantity(qty);
            
            // Actualizar el precio
            editing.setPrice(price);
            
            // Actualizar la fecha de vencimiento
            editing.setExpiry(expiry);
            
            // Si hay función de guardado configurada, ejecutarla
            if (onSaved != null) {
                onSaved.accept(editing);
            }
        }
        
        // --- PASO 6: CERRAR LA VENTANA ---
        closeWindow();
    }

    // === MÉTODO AL PRESIONAR CANCELAR ===
    @FXML
    private void onCancel() { 
        // Cerrar la ventana sin guardar cambios
        closeWindow(); 
    }

    // === MÉTODO AUXILIAR PARA CERRAR VENTANA ===
    private void closeWindow() {
        // Paso 1: Obtener la ventana actual desde cualquier elemento
        Stage st = (Stage) txtName.getScene().getWindow();
        
        // Paso 2: Cerrar la ventana
        st.close();
    }

    // === MÉTODO AUXILIAR PARA MOSTRAR ERRORES ===
    private void showError(String message) {
        // Paso 1: Crear una alerta de tipo error
        Alert a = new Alert(Alert.AlertType.ERROR);
        
        // Paso 2: Establecer título
        a.setTitle("Error");
        
        // Paso 3: Sin encabezado
        a.setHeaderText(null);
        
        // Paso 4: Establecer el mensaje
        a.setContentText(message);
        
        // Paso 5: Mostrar y esperar
        a.showAndWait();
    }

    // === MÉTODO PARA PARSEAR PRECIO ===
    // Acepta varios formatos: 2500, 2.500, 2500,50, etc.
    private double parsePrice(String input) {
        // Verificar que el texto no esté vacío
        if (input == null || input.isBlank()) {
            throw new NumberFormatException();
        }
        
        // Quitar espacios en blanco
        String s = input.trim();
        
        // --- CASO 1: Tiene tanto punto como coma ---
        // Ejemplo: "1.250,50" (formato europeo)
        if (s.contains(".") && s.contains(",")) {
            // El punto es separador de miles, eliminarlo
            s = s.replace(".", "");
            // La coma es separador decimal, convertir a punto
            s = s.replace(",", ".");
            // Convertir a número
            return Double.parseDouble(s);
        }
        
        // --- CASO 2: Solo tiene punto ---
        if (s.contains(".") && !s.contains(",")) {
            // Contar cuántos puntos hay
            long countPuntos = s.chars().filter(ch -> ch == '.').count();
            
            // Si hay más de un punto, son separadores de miles
            // Ejemplo: "1.250.000"
            if (countPuntos > 1) {
                s = s.replace(".", "");
                return Double.parseDouble(s);
            }
            
            // Si hay un solo punto, verificar su posición
            int idx = s.indexOf('.');
            // Calcular cuántos dígitos hay después del punto
            int digitosDespues = s.length() - idx - 1;
            
            // Si hay exactamente 3 dígitos después, es separador de miles
            // Ejemplo: "1.250" = 1250
            if (digitosDespues == 3) {
                s = s.replace(".", "");
                return Double.parseDouble(s);
            } else {
                // Es separador decimal
                // Ejemplo: "12.50" = 12.50
                return Double.parseDouble(s);
            }
        }
        
        // --- CASO 3: Solo tiene coma ---
        // Ejemplo: "12,50" (coma como decimal)
        if (s.contains(",") && !s.contains(".")) {
            // Reemplazar coma por punto para convertir
            s = s.replace(",", ".");
            return Double.parseDouble(s);
        }
        
        // --- CASO 4: No tiene ni punto ni coma ---
        // Ejemplo: "1250"
        return Double.parseDouble(s);
    }

    // === MÉTODO PARA FORMATEAR PRECIO PARA MOSTRAR ===
    private String formatForInput(double value) {
        // Si el valor es un número entero (sin decimales)
        if (value == Math.rint(value)) {
            // Mostrar sin decimales: "1500"
            return String.format("%.0f", value);
        } else {
            // Mostrar con decimales: "1500.50"
            return String.valueOf(value);
        }
    }
}