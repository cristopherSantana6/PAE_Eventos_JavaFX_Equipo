# PAE_Eventos_JavaFX_Equipo

## Integrantes
- Cristopher Santana
- Daris Mayorga

## Descripción
Aplicación JavaFX desarrollada para demostrar el manejo de eventos en una aplicación empresarial.

La aplicación integra tres escenarios:
1. Inventario de una pulpería.
2. Recepción de lotes de café.
3. Catálogo de artesanías nicaragüenses.

## Funcionalidades

### Reto 1 - Inventario de pulpería
- Registro de código, nombre, precio y cantidad.
- `ActionEvent` para guardar.
- `KeyEvent` para buscar mediante ENTER.
- Validación de campos vacíos.
- Validación de valores numéricos.
- `TableView` para visualizar productos.

### Reto 2 - Recepción de café
- Visualización de lotes mediante `TableView`.
- `MouseEvent` para mostrar detalles.
- `ContextMenu` con Editar y Eliminar.
- Edición de los datos del lote.
- Confirmación antes de eliminar.

### Reto 3 - Tienda de artesanías
- `MenuBar` con Catálogo, Ventas y Ayuda.
- `ToolBar` con Nuevo, Guardar y Buscar.
- `TableView` de productos.
- Imagen de cada artesanía.
- Eventos para las acciones principales.

## Tecnologías
- Java 17
- JavaFX 21
- Maven
- IntelliJ IDEA
- Git y GitHub

## Ejecución
1. Abrir el proyecto como proyecto Maven.
2. Esperar a que Maven descargue las dependencias.
3. Ejecutar `Main.java`.
4. La aplicación abre una interfaz con pestañas para Inventario, Recepción de café y Tienda de artesanías.

## Eventos demostrados
- `ActionEvent`
- `KeyEvent`
- `MouseEvent`
- `ContextMenu`
- `MenuBar`
- `ToolBar`
