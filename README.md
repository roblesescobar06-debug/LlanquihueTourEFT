# LlanquihueTourEFT

Sistema de gestión modular para la agencia de turismo Llanquihue Tour, desarrollado en Java aplicando los principios de la Programación Orientada a Objetos.

## Descripción general

Prototipo de software que digitaliza las operaciones de una agencia de turismo de la Región de Los Lagos. El sistema gestiona clientes, guías turísticos, proveedores, tours y reservas, cargando los datos desde archivos de texto externos y organizando la información en colecciones especializadas.

Resuelve las problemáticas detectadas en el caso: información duplicada y sin validación, gestión manual de reservas con riesgo de sobreventa, ausencia de categorización de personas, y falta de trazabilidad de las operaciones.

## Estructura de paquetes

- **model/**: clases del dominio y la interfaz de contrato común.
- **utils/**: herramientas de apoyo (lectura de archivos y excepción personalizada).
- **data/**: gestión de las colecciones de objetos del sistema.
- **app/**: punto de entrada e interfaz de usuario por consola.
- **datos/**: archivos .txt con los datos de prueba (fuera de src).

## Clases principales

### Interfaz
- **Registrable**: contrato común con los métodos `registrar()` y `mostrarDatos()`.

### Jerarquía de personas
- **Persona** (abstracta): superclase con nombre, RUT, correo y dirección. Implementa Registrable.
- **Cliente**: hereda de Persona. Agrega teléfono y preferencia turística.
- **Guia**: hereda de Persona. Agrega idioma, especialidad y años de experiencia.
- **Proveedor**: hereda de Persona. Agrega empresa y tipo de servicio.

### Clases de apoyo y negocio
- **Rut**: valida el formato y el dígito verificador mediante el algoritmo módulo 11.
- **Direccion**: representa la dirección física, usada por composición dentro de Persona.
- **Tour**: paquete turístico con control de cupos disponibles.
- **Reserva**: vincula por composición un Cliente, un Tour y un Guia. Calcula el total.

### Utilitarias y gestión
- **RutInvalidoException**: excepción personalizada para RUT inválidos.
- **LectorArchivos**: lee los archivos .txt y los convierte en objetos del dominio.
- **GestorAgencia**: administra las colecciones (ArrayList, HashMap, Stack) y las operaciones de búsqueda, filtrado y registro.

### Interfaz de usuario
- **MenuConsola**: menú interactivo con 10 operaciones disponibles.
- **Main**: punto de entrada de la aplicación.

## Principios de POO aplicados

- **Encapsulamiento**: atributos privados con getters y setters.
- **Composición**: Persona contiene Rut y Direccion; Reserva contiene Cliente, Tour y Guia.
- **Herencia**: jerarquía Persona → Cliente, Guia, Proveedor.
- **Polimorfismo**: método `mostrarDatos()` sobrescrito en cada subclase.
- **Interfaces**: contrato Registrable implementado por cinco clases distintas.
- **Abstracción**: clase Persona declarada como abstracta.
- **Excepciones personalizadas**: RutInvalidoException para validar el RUT.

## Colecciones utilizadas

- **ArrayList**: listas de clientes, guías, proveedores y reservas.
- **HashMap**: catálogo de tours indexado por código, para búsquedas directas.
- **Stack**: historial de operaciones, mostrando la más reciente primero.

## Cómo clonar y ejecutar

1. Clonar el repositorio: