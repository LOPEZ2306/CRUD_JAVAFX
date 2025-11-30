# Sistema de Inventario (JavaFX)

Este proyecto es una aplicación de escritorio desarrollada en Java (NetBeans / Maven) + JavaFX, diseñada para llevar el registro de productos en una panadería: nombre, cantidad, precio, fecha de vencimiento y total.
Incluye una tabla dinámica, un formulario de edición y persistencia básica en memoria (o archivable si decides ampliarlo).

---

# 🚀 Requisitos para ejecutar el proyecto
**Software necesario**
Antes de ejecutar el programa, asegúrate de tener instalado:

1. Java Development Kit (JDK) 17 o superior
Recomendado: Zulu OpenJDK 17 o Oracle JDK 17

2.Apache Maven
Verifica con:
```
mvn -v
```

3.NetBeans 12+, IntelliJ IDEA o VS Code
Si usas NetBeans, se recomienda tener instalada la extensión JavaFX.

# 📁 Estructura del proyecto

```
/src
  /main
    /java
      /controller
        MainController.java
        EditProductController.java
      /model
        Product.java
      Main.java
    /resources
      /view
        MainView.fxml
        EditProduct.fxml
      application.css (opcional)
README.md
pom.xml
```

# ▶️ Cómo ejecutar el proyecto
 1. Clona el repositorio:

```
git clone <https://github.com/LOPEZ2306/CRUD_JAVAFX.git>
```
 2. Abre NetBeans → File → Open Project

 3. Selecciona la carpeta del proyecto (la que contiene pom.xml)

 4. Espera a que Maven descargue dependencias automáticamente

 5. Ejecuta con:

   Run Project (F6)

🎉 ¡La aplicación JavaFX debería abrirse sin errores!

# 🧩 Tecnologías usadas
Java 17
JavaFX 20
FXML
Maven
MVC (Model–View–Controller)
CSS para estilos


# 📝 Funcionamiento del sistema
✔️ Permite:

Agregar productos

Editar productos

Eliminar productos

Mostrar el total general del inventario

Validar campos antes de guardar

Mostrar alerta en caso de error
