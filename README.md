
# Llanquihue Tour App

## Descripción

Aplicación desarrollada en Java para gestionar tours y servicios turísticos de la agencia Llanquihue Tour.

El sistema permite cargar tours desde un archivo de texto, almacenarlos en colecciones genéricas, asignar guías turísticos, mostrar y filtrar tours por tipo de actividad y gestionar diferentes servicios turísticos mediante herencia y polimorfismo.

## Estructura del proyecto

### Paquete model

- Tour.java
- GuiaTuristico.java
- ServicioTuristico.java
- RutaGastronomica.java
- PaseoLacustre.java
- ExcursionCultural.java

### Paquete data

- GestorDatos.java
- GestorServicios.java

### Paquete ui

- Main.java

### Carpeta resources

- Tours.txt: archivo con los datos de los tours.

## Tecnologías y conceptos utilizados

- Java.
- Apache NetBeans.
- Programación orientada a objetos (POO).
- Encapsulamiento.
- Composición entre clases.
- Herencia simple.
- Sobrescritura de métodos.
- Polimorfismo.
- Colecciones genéricas List y ArrayList.
- Lectura de archivos de texto.
- Manejo de excepciones con try-catch.
- Control de versiones con Git y GitHub.

---

## Semana 6 - Herencia Simple

### Objetivo

Implementar una jerarquía de clases mediante herencia simple, reutilizando atributos y métodos comunes para representar diferentes tipos de servicios turísticos.

### Clases implementadas

- ServicioTuristico: clase base que contiene el nombre y la duración del servicio.
- RutaGastronomica: subclase que incorpora el número de paradas.
- PaseoLacustre: subclase que incorpora el tipo de embarcación.
- ExcursionCultural: subclase que incorpora el lugar histórico.
- GestorServicios: clase encargada de crear seis instancias de prueba.
- Main: clase principal actualizada para mostrar los servicios turísticos.

### Conceptos aplicados

- Herencia simple mediante extends.
- Encapsulamiento de atributos.
- Uso de super() en los constructores.
- Sobrescritura del método toString().
- Polimorfismo mediante un arreglo de la superclase.

---

## Semana 7 - Polimorfismo y Colecciones Genéricas

### Objetivo

Ampliar la jerarquía de clases desarrollada durante la semana anterior, incorporando colecciones genéricas, sobrescritura de métodos y polimorfismo para gestionar diferentes tipos de servicios turísticos.

### Funcionalidades implementadas

- Incorporación del método mostrarInformacion() en la superclase ServicioTuristico.
- Sobrescritura del método mostrarInformacion() en las tres subclases mediante la anotación @Override.
- Reutilización del método de la superclase mediante super.mostrarInformacion().
- Reemplazo del arreglo de servicios turísticos por una colección genérica List<ServicioTuristico>, implementada mediante ArrayList.
- Almacenamiento de seis servicios turísticos en una misma colección.
- Recorrido de la colección mediante un bucle for-each.
- Invocación polimórfica del método mostrarInformacion().
- Visualización de información específica según el tipo de servicio turístico.

### Servicios turísticos incorporados

| Servicio | Tipo | Duración |
|---|---|---|
| Sabores de Frutillar | Ruta Gastronómica | 3.0 horas |
| Sabores de Puerto Varas | Ruta Gastronómica | 4.0 horas |
| Navegación Llanquihue | Paseo Lacustre | 2.5 horas |
| Paseo por Todos los Santos | Paseo Lacustre | 3.0 horas |
| Historia de Frutillar | Excursión Cultural | 2.0 horas |
| Patrimonio de Puerto Varas | Excursión Cultural | 1.5 horas |

### Conceptos aplicados

- Polimorfismo mediante referencias de la superclase.
- Sobrescritura de métodos con @Override.
- Reutilización de código mediante super.
- Colecciones genéricas List y ArrayList.
- Recorrido de colecciones mediante for-each.
- Ejecución dinámica de métodos según el tipo de objeto.

### Resultados obtenidos

El sistema permite almacenar y recorrer objetos de diferentes subclases dentro de una misma colección, ejecutando automáticamente el método mostrarInformacion() correspondiente a cada tipo de servicio, sin necesidad de utilizar estructuras condicionales para identificarlo.

Se mantienen las funcionalidades desarrolladas durante las semanas anteriores.

---

## Instrucciones de compilación y ejecución

1. Descargar o clonar el repositorio desde GitHub.
2. Abrir el proyecto Llanquihue Tour App en Apache NetBeans.
3. Verificar que Java JDK esté instalado y configurado.
4. Verificar que el archivo Tours.txt esté disponible en src/resources.
5. Hacer clic derecho sobre el proyecto y seleccionar Clean and Build.
6. Ejecutar la clase ui.Main o presionar F6 si está configurada como clase principal.
7. Revisar los resultados en la consola.

## Resultados esperados en consola

- Carga exitosa de cinco tours desde el archivo de texto.
- Listado completo de tours disponibles.
- Asignación de guías turísticos.
- Filtrado de tours por tipo de actividad Trekking.
- Visualización de seis servicios turísticos mediante polimorfismo.
- Finalización correcta del programa.

## Estado del proyecto

Proyecto compilado y ejecutado correctamente en Apache NetBeans.

Resultado de ejecución: BUILD SUCCESSFUL.
