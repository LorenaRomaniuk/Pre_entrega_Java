# 📦 Sistema de Gestión de Productos y Pedidos en Java

## 📌 Descripción
Este proyecto es una aplicación de consola en Java que permite gestionar productos y pedidos.  
Incluye funcionalidades para agregar, listar, buscar, actualizar y eliminar productos, así como crear y listar pedidos.  
Se implementan **validaciones** y **excepciones personalizadas** para mejorar la comunicación de errores.

## 📂 Estructura del proyecto

├── exception/
│    ├── ProductoNoEncontradoException.java
│    └── StockInsuficienteException.java
│
├── util/
│    └── Validador.java
│
├── productos/
│    ├── Productos.java
│    ├── Tecnologia.java
│    └── LineaBlanca.java
│
├── pedidos/
│    ├── Pedido.java
│    └── LineaPedido.java
│
├── service/
│    └── Service.java
│
├── main/
│    └── Main.java
│
README.md
.gitignore

## ⚙️ Funcionalidades principales

- **[Agregar producto]**  
- **[Listar productos]**  
- **[Buscar producto]**  
- **[Actualizar producto]**  
- **[Eliminar producto]**  
- **[Crear pedido]**  
- **[Listar pedidos]**  


## 🛠️ Validaciones
La clase `Validador` asegura:
- Nombre no vacío.  
- Precio no negativo.  
- Stock no negativo.  
- Cantidad mayor a cero.  
- Stock suficiente al crear pedidos.  


## 🚨 Excepciones personalizadas
- **ProductoNoEncontradoException**: se lanza cuando un producto buscado por ID no existe.  
- **StockInsuficienteException**: se lanza cuando la cantidad solicitada supera el stock disponible.  


## ▶️ Ejecución

Compilar y ejecutar desde la clase `Main`:

En mi entorno de desarrollo Visual Studio Code, la ejecucion la realizo desde la clase `Main`, dandole play y seleccionando la opcion "Run Java".

## Ejemplo de salida
-------- MENÚ ----------
Bienvenido al sistema de gestión de productos
Seleccione una opción:
1. Agregar producto
2. Listar productos
3. Buscar producto
4. Actualizar producto
5. Eliminar producto
6. Crear pedido
7. Listar pedidos
8. Salir

## Ejemplo de pedido
Pedido #1
Smartphone Motorola x1 = $800000.00
Smartwatch Lenovo x2 = $180000.00
Total: $980000.00

####################################################################################################################

## EXPLICACION BREVE DEL PROCESO DE DESARROLLO

Primero comence definiendo la idea de un sistema de gestión de productos y pedidos con un menu interactivo por consola; Luego fui creando las clases:
Cree la clase Productos con atributos comunes (id,nombre,precio,stock,etc), luego implemente dos subclases (Tecnologia y Linea Blanca) con atributos propios en cada una de ellas y métodos;esto me permitio aplicar herencia.
Implemente la clase Pedido que contiene varias Linea de Pedido, cada linea es un producto con cantidad solicitada; el pedido calcula el total y descuenta el stock de los productos.
Posteriormete cree la clase Validador en el paquete util, que asegura que los datos ingresados sean correctos antges de ser agregados a la lista (ej: que el usuario no ingrese nombre vacío,precio y stock no negativos,cantidad mayor a 0 y stock suficiente al crear un pedido).
Luego de ello,implemente Excepciones personalizadas dentro del paquete exception que evitan  que el programa se corte abruptamente.
Luego en la clase Service centralice toda la logica en los Case 1 al 7 
*Agregar, listar, buscar, actualizar, eliminar productos.
*Crear y listar pedidos.
En la clase Service manipulo las listas de productos y pedidos, aplicando validaciones y lanzando excepciones cuando corresponde.
En la clase Main implemente el menu interactivo con opciones del 1 al 8; esta clase captura la opción del usuario y delega al Service; si ocurre un error, Main captura la excepcion y arroja el mensaje por consola.

CONCLUSION:
El proyecto lo construi paso a paso aplicando POO (Programación Orientada a Objetos), modularidad, validaciones  y excepciones personalizadas.
La interacción entre Main y Service asegura que el usuario tenga un menú simple, mientras que la lógica compleja se mantiene encapsulada en Service.
La herramienta soporte utilizada fue Copilot Microsoft.