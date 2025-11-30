// === CONTROLADOR PRINCIPAL ===
// Esta clase maneja toda la lógica de la ventana principal
package controller;

import dao.ProductDAO;
import model.Product;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Optional;

public class MainController {

    // === ELEMENTOS DE LA INTERFAZ GRÁFICA ===
    // La anotación @FXML conecta estos elementos con el archivo FXML
    
    @FXML private TableView<Product> tableProducts;  // Tabla que muestra los productos
    @FXML private TableColumn<Product, Number> colId;  // Columna del ID
    @FXML private TableColumn<Product, String> colName;  // Columna del nombre
    @FXML private TableColumn<Product, Number> colQuantity;  // Columna de cantidad
    @FXML private TableColumn<Product, Number> colPrice;  // Columna de precio
    @FXML private TableColumn<Product, LocalDate> colExpiry;  // Columna de fecha vencimiento
    @FXML private TableColumn<Product, Number> colTotal;  // Columna del total
    @FXML private Label lblTotalGeneral;  // Etiqueta que muestra el total general

    // === OBJETOS DE APOYO ===
    private final ProductDAO dao = new ProductDAO();  // Objeto para manejar los datos
    private final NumberFormat currencyFormat;  // Formateador para mostrar precios en pesos colombianos
    private final DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");  // Formato de fecha

    // === CONSTRUCTOR ===
    public MainController() {
        // Crear configuración regional para Colombia
        Locale colombia = new Locale("es", "CO");
        
        // Crear formateador de moneda para pesos colombianos
        currencyFormat = NumberFormat.getCurrencyInstance(colombia);
        
        // Configurar para mostrar sin decimales 
        currencyFormat.setMaximumFractionDigits(0);
    }

    // === MÉTODO INITIALIZE - SE EJECUTA DESPUÉS DE CARGAR EL FXML ===
    @FXML
    public void initialize() {
        // --- CONFIGURAR COLUMNA DE ID ---
        // Conectar esta columna con la propiedad 'id' de cada producto
        colId.setCellValueFactory(cell -> cell.getValue().idProperty());
        
        // --- CONFIGURAR COLUMNA DE NOMBRE ---
        // Conectar esta columna con la propiedad 'name' de cada producto
        colName.setCellValueFactory(cell -> cell.getValue().nameProperty());
        
        // --- CONFIGURAR COLUMNA DE CANTIDAD ---
        // Conectar esta columna con la propiedad 'quantity' de cada producto
        colQuantity.setCellValueFactory(cell -> cell.getValue().quantityProperty());

        // --- CONFIGURAR COLUMNA DE PRECIO ---
        //  Conectar con la propiedad 'price' del producto
        colPrice.setCellValueFactory(cell -> cell.getValue().priceProperty());
        
        //  Personalizar cómo se muestra cada celda de precio
        colPrice.setCellFactory(col -> new TableCell<Product, Number>() {
            @Override
            protected void updateItem(Number item, boolean empty) {
                // Llamar al método original para mantener funcionalidad base
                super.updateItem(item, empty);
                
                // Si la celda está vacía o no tiene valor, no mostrar nada
                if (empty || item == null) {
                    setText(null);
                } else {
                    // Formatear el número como moneda colombiana
                    setText(currencyFormat.format(item.doubleValue()));
                }
            }
        });

        // --- CONFIGURAR COLUMNA DE FECHA DE VENCIMIENTO ---
        // Conectar con la propiedad 'expiry' del producto
        colExpiry.setCellValueFactory(cell -> cell.getValue().expiryProperty());
        
        //  Personalizar cómo se muestra cada celda de fecha
        colExpiry.setCellFactory(column -> new TableCell<Product, LocalDate>() {
            @Override
            protected void updateItem(LocalDate item, boolean empty) {
                // Llamar al método original
                super.updateItem(item, empty);
                
                // Si la celda está vacía o no tiene fecha, no mostrar nada
                if (empty || item == null) {
                    setText(null);
                } else {
                    // Formatear la fecha según el patrón yyyy-MM-dd
                    setText(dateFmt.format(item));
                }
            }
        });

        // --- CONFIGURAR COLUMNA DE TOTAL ---
        //  Crear un cálculo que se actualiza automáticamente
        // cuando cambian la cantidad o el precio
        colTotal.setCellValueFactory(cell -> {
            return Bindings.createDoubleBinding(
                () -> cell.getValue().getTotal(),  // Qué calcular
                cell.getValue().quantityProperty(),  // Observar cambios en cantidad
                cell.getValue().priceProperty()  // Observar cambios en precio
            );
        });
        
        // Personalizar cómo se muestra cada celda de total
        colTotal.setCellFactory(col -> new TableCell<Product, Number>() {
            @Override
            protected void updateItem(Number item, boolean empty) {
                super.updateItem(item, empty);
                
                if (empty || item == null) {
                    setText(null);
                } else {
                    // Formatear el total como moneda
                    setText(currencyFormat.format(item.doubleValue()));
                }
            }
        });

        // --- LLENAR LA TABLA CON PRODUCTOS ---
        // Conectar la tabla con la lista de productos del DAO
        tableProducts.setItems(dao.getAll());

        // --- CONFIGURAR TOTAL GENERAL ---
        // Crear un enlace que calcula automáticamente la suma de todos los productos
        lblTotalGeneral.textProperty().bind(
            Bindings.createStringBinding(() -> {
                //  Obtener todos los productos
                //  Convertir a stream para procesamiento
                //  Mapear cada producto a su total
                //  Sumar todos los totales
                double suma = dao.getAll().stream()
                    .mapToDouble(Product::getTotal)
                    .sum();
                
                //  Formatear la suma como moneda
                return currencyFormat.format(suma);
            },
            dao.getAll()  // Observar cambios en la lista de productos
        ));

        // --- CONFIGURAR SELECCIÓN EN LA TABLA ---
        // Permitir seleccionar solo una fila a la vez
        tableProducts.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    }

    // === MÉTODO PARA AÑADIR PRODUCTO ===
    @FXML
    private void onAdd() {
        try {
            //  Cargar el archivo FXML del diálogo de edición
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EditProductDialog.fxml"));
            
            // Crear una nueva ventana (diálogo)
            Stage dialog = new Stage();
            
            //  Establecer el título de la ventana
            dialog.setTitle("Añadir producto");
            
            //  Hacer que sea modal (bloquea la ventana principal)
            dialog.initModality(Modality.APPLICATION_MODAL);
            
            //  Cargar el contenido del FXML y crear la escena
            dialog.setScene(new Scene(loader.load()));
            
            //  Obtener el controlador del diálogo
            EditProductController ctrl = loader.getController();
            
            // Configurar el diálogo en modo "añadir"
            ctrl.setModeAdd();
            
            // Definir qué hacer cuando se guarde el producto
            ctrl.setOnSaved(product -> {
                // Agregar el producto al DAO
                dao.add(product);
            });
            
            //  Mostrar el diálogo y esperar a que se cierre
            dialog.showAndWait();
            
        } catch (IOException e) {
            // Si hay un error al cargar el FXML, imprimir el error
            e.printStackTrace();
            // Mostrar un mensaje de error al usuario
            showError("Error al abrir diálogo", e.getMessage());
        }
    }

    // === MÉTODO PARA EDITAR PRODUCTO ===
    @FXML
    private void onEdit() {
        //  Obtener el producto seleccionado en la tabla
        Product selected = tableProducts.getSelectionModel().getSelectedItem();
        
        //  Verificar si hay un producto seleccionado
        if (selected == null) { 
            showInfo("Seleccione un producto", "Por favor seleccione un producto para editar."); 
            return; 
        }

        try {
            // Cargar el archivo FXML del diálogo
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EditProductDialog.fxml"));
            
            // Crear una nueva ventana
            Stage dialog = new Stage();
            
            //  Establecer título
            dialog.setTitle("Editar producto");
            
            //  Hacer modal
            dialog.initModality(Modality.APPLICATION_MODAL);
            
            // Crear escena con el contenido cargado
            dialog.setScene(new Scene(loader.load()));
            
            //  Obtener el controlador
            EditProductController ctrl = loader.getController();
            
            //  Configurar en modo "editar" pasando el producto seleccionado
            ctrl.setModeEdit(selected);
            
            // Definir qué hacer al guardar
            ctrl.setOnSaved(product -> {
                // Actualizar el producto en el DAO
                dao.update(product);
                // Refrescar la tabla para mostrar los cambios
                tableProducts.refresh();
            });
            
            //  Mostrar y esperar
            dialog.showAndWait();
            
        } catch (IOException e) {
            e.printStackTrace();
            showError("Error al abrir diálogo", e.getMessage());
        }
    }

    // === MÉTODO PARA ELIMINAR PRODUCTO ===
    @FXML
    private void onDelete() {
        //  Obtener el producto seleccionado
        Product selected = tableProducts.getSelectionModel().getSelectedItem();
        
        //  Verificar si hay selección
        if (selected == null) { 
            showInfo("Seleccione un producto", "Por favor seleccione un producto para eliminar."); 
            return; 
        }

        //  Crear un diálogo de confirmación
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        
        //  Configurar título del diálogo
        confirm.setTitle("Confirmar eliminación");
        
        //  Configurar encabezado
        confirm.setHeaderText("Eliminar producto");
        
        // Configurar mensaje preguntando al usuario
        confirm.setContentText("¿Seguro que desea eliminar el producto \"" + selected.getName() + "\"?");
        
        // Paso 7: Mostrar diálogo y esperar respuesta del usuario
        Optional<ButtonType> opt = confirm.showAndWait();
        
        //  Verificar si el usuario presionó OK
        if (opt.isPresent() && opt.get() == ButtonType.OK) {
            // Eliminar el producto del DAO
            dao.delete(selected);
        }
    }

    // === MÉTODO AUXILIAR PARA MOSTRAR INFORMACIÓN ===
    private void showInfo(String title, String message) {
        // Crear alerta de tipo información
        Alert a = new Alert(Alert.AlertType.INFORMATION); 
        // Establecer título
        a.setTitle(title); 
        // Sin encabezado
        a.setHeaderText(null); 
        // Establecer mensaje
        a.setContentText(message); 
        // Mostrar y esperar
        a.showAndWait();
    }
    
    // === MÉTODO AUXILIAR PARA MOSTRAR ERRORES ===
    private void showError(String title, String message) {
        // Crear alerta de tipo error
        Alert a = new Alert(Alert.AlertType.ERROR); 
        // Establecer título
        a.setTitle(title); 
        // Sin encabezado
        a.setHeaderText(null); 
        // Establecer mensaje
        a.setContentText(message); 
        // Mostrar y esperar
        a.showAndWait();
    }
}