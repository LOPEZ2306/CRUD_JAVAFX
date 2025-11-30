// === CLASE PRINCIPAL DE LA APLICACIÓN ===
// Esta clase inicia toda la aplicación JavaFX
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    
    // === MÉTODO START - SE EJECUTA AUTOMÁTICAMENTE AL INICIAR ===
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Paso 1: Crear un cargador para leer el archivo FXML que contiene el diseño visual
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/MainView.fxml"));
        
        // Paso 2: Cargar el contenido del archivo FXML y crear la escena (pantalla)
        Scene scene = new Scene(loader.load());
        
        // Paso 3: Configurar el título que aparecerá en la barra superior de la ventana
        primaryStage.setTitle("Inventario - Panadería El Dorado");
        
        // Paso 4: Asignar la escena que creamos a la ventana principal
        primaryStage.setScene(scene);
        
        // Paso 5: Establecer el ancho de la ventana en 900 píxeles
        primaryStage.setWidth(900);
        
        // Paso 6: Establecer la altura de la ventana en 600 píxeles
        primaryStage.setHeight(600);
        
        // Paso 7: Mostrar la ventana en la pantalla
        primaryStage.show();
    }

    // === MÉTODO MAIN - PUNTO DE ENTRADA DEL PROGRAMA ===
    public static void main(String[] args) {
        // Ejecutar la aplicación JavaFX pasando los argumentos de línea de comandos
        launch(args);
    }
}