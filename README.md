# Inventario para Tienda - Sistema de Gestión de Productos Electrónicos

## Descripción

Sistema de gestión de inventario para una tienda de productos electrónicos desarrollado en Java. El proyecto implementa conceptos fundamentales de Programación Orientada a Objetos (POO), específicamente **herencia**, **encapsulamiento** y **polimorfismo**.

## Objetivos de Aprendizaje

- ✅ Comprender y aplicar el concepto de **herencia** en POO
- ✅ Practicar la creación de clases base y clases derivadas
- ✅ Implementar **constructores** y **sobrescritura de métodos**
- ✅ Realizar pruebas para verificar el correcto funcionamiento de las clases y sus métodos.
- ✅ Reforzar principios de **encapsulamiento** y **reutilización de código**

## Estructura del Proyecto

```
inventario_para_tienda/
├── src/
│   ├── com/
│   │   ├── Aplicacion.java
│   │   └── clases/
│   │       ├── ProductoElectrodomestico.java
│   │       ├── Televisor.java
│   │       ├── ComputadoraPortatil.java
│   │       └── TiendaElectronica.java
│   └── test/
│       └── com/
│           └── clases/
│               └── TiendaElectronicaTest.java
└── README.md
```

## Clases del Sistema

### 1. `ProductoElectrodomestico` (Clase Base)

Clase padre que representa un producto electrónico genérico.

**Atributos:**
- `nombre`: String - Nombre del producto
- `precio`: double - Precio del producto
- `cantidadDisponible`: int - Cantidad en inventario

**Constructores:**
- `ProductoElectrodomestico(String nombre, double precio, int cantidadDisponible)`
- `ProductoElectrodomestico(String nombre, double precio)` - Inicializa cantidadDisponible en 0

**Métodos:**
- Getters y Setters para todos los atributos
- `mostrarInformacion()`: Muestra los detalles del producto

### 2. `Televisor` (Clase Derivada)

Hereda de `ProductoElectrodomestico` y añade características específicas de televisores.

**Atributos adicionales:**
- `tamanioPantalla`: int - Tamaño en pulgadas
- `resolucion`: String - Resolución (HD, Full HD, 4K, 8K)

**Métodos:**
- Constructor que inicializa todos los atributos
- `mostrarInformacion()` sobrescrito para incluir información del televisor

### 3. `ComputadoraPortatil` (Clase Derivada)

Hereda de `ProductoElectrodomestico` y añade características específicas de computadoras portátiles.

**Atributos adicionales:**
- `marca`: String - Marca de la computadora
- `memoriaRam`: String - Capacidad de RAM (ej: "8GB", "16GB")
- `numeroDeSerie`: String - Número de serie único

**Métodos:**
- Constructor que inicializa todos los atributos
- `mostrarInformacion()` sobrescrito para incluir información de la computadora

### 4. `TiendaElectronica`

Gestiona el inventario de productos de la tienda.

**Atributos:**
- `listaDeProductos`: ArrayList<ProductoElectrodomestico> - Inventario de productos

**Métodos:**
- `agregarProducto(ProductoElectrodomestico producto)`: Añade un producto al inventario
- `mostrarProductos()`: Muestra todos los productos disponibles
- `buscarProducto(String nombre)`: Busca un producto por nombre
- `realizarVenta(String nombre, int cantidad)`: Realiza una venta y actualiza el inventario

## Conceptos de POO Aplicados

### Herencia
```java
public class Televisor extends ProductoElectrodomestico { ... }
```

### Encapsulamiento
```java
private String nombre;
public String getNombre() { return nombre; }
```

### Polimorfismo
```java
ArrayList<ProductoElectrodomestico> lista = new ArrayList<>();
lista.add(new Televisor(...));
lista.add(new ComputadoraPortatil(...));
```

### Sobrescritura de Métodos
```java
@Override
public void mostrarInformacion() {
    super.mostrarInformacion();
    // Información adicional específica
}
```

## 🎓 Aprendizajes Clave

1. **Herencia** permite reutilizar código y crear jerarquías de clases
2. **Constructores** pueden ser sobrecargados para mayor flexibilidad
3. **Polimorfismo** permite tratar objetos de diferentes clases de manera uniforme
4. **Encapsulamiento** protege los datos y controla el acceso a ellos
5. **Pruebas unitarias** garantizan el correcto funcionamiento del sistema

---

**Nota**: Este proyecto es parte de una actividad práctica para comprender los conceptos fundamentales de la Programación Orientada a Objetos en Java.

Bootcamp Full Stack Java Octubre 2025 en alianza con Banco de Chile