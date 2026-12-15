![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧭 Llanquihue Tour App

## 👤 Autora del proyecto

- **Nombre completo:** Tabata Zuleta Lazo
- **Carrera:** Analista Programador Computacional

---

## 📘 Descripción general

Llanquihue Tour es una aplicación desarrollada en Java para la asignatura **Desarrollo Orientado a Objetos I**. Representa una agencia turística ficticia de la Región de Los Lagos y permite gestionar servicios turísticos, tours, trabajadores y entidades relacionadas con la agencia.

El proyecto aplica clases, herencia, composición, interfaces y polimorfismo. Para la actividad de la semana 8, incorpora una interfaz gráfica con `JFrame` y `JOptionPane` que permite registrar clientes, guías turísticos, vehículos y colaboradores externos, además de consultar sus resúmenes.

---

## 🧱 Estructura del proyecto

```text
LlanquihueTourApp/
├── src/
│   └── main/
│       ├── java/
│       │   ├── data/
│       │   │   ├── GestorEntidades.java
│       │   │   ├── GestorServicios.java
│       │   │   ├── GestorTours.java
│       │   │   └── GestorTrabajadores.java
│       │   ├── model/
│       │   │   ├── Registrable.java
│       │   │   ├── ServicioTuristico.java
│       │   │   ├── RutaGastronomica.java
│       │   │   ├── PaseoLacustre.java
│       │   │   ├── ExcursionCultural.java
│       │   │   ├── Tour.java
│       │   │   ├── Trabajadores.java
│       │   │   └── entidades/
│       │   │       ├── Cliente.java
│       │   │       ├── ColaboradorExterno.java
│       │   │       ├── Direccion.java
│       │   │       ├── GuiaTuristico.java
│       │   │       ├── Persona.java
│       │   │       ├── RecursoAgencia.java
│       │   │       └── Vehiculo.java
│       │   └── ui/
│       │       ├── Main.java
│       │       ├── MainVentana.java
│       │       ├── Menu.java
│       │       └── Ventana.java
│       └── resources/
│           ├── tours.txt
│           └── trabajadores.txt
├── pom.xml
└── README.md
```

### Descripción breve de las clases

| Clase | Paquete | Descripción |
|---|---|---|
| `MainVentana` | `ui` | Inicia la interfaz gráfica de la semana 8. |
| `Ventana` | `ui` | Muestra la ventana principal, permite registrar entidades y consultar sus resúmenes. |
| `Main` | `ui` | Inicia la aplicación de consola de las semanas anteriores. |
| `Menu` | `ui` | Presenta las opciones de consola para tours y trabajadores. |
| `Registrable` | `model` | Define el método `mostrarResumen()` para las entidades que se pueden registrar. |
| `Persona` | `model.entidades` | Clase base para personas; contiene nombre, RUT y una dirección. |
| `Direccion` | `model.entidades` | Representa la dirección asociada a una persona. |
| `Cliente` | `model.entidades` | Representa un cliente y entrega su resumen mediante `Registrable`. |
| `GuiaTuristico` | `model.entidades` | Representa un guía turístico y entrega su resumen mediante `Registrable`. |
| `RecursoAgencia` | `model.entidades` | Clase base para los recursos de la agencia. |
| `Vehiculo` | `model.entidades` | Representa un vehículo de la agencia y entrega su resumen mediante `Registrable`. |
| `ColaboradorExterno` | `model.entidades` | Representa un colaborador externo y entrega su resumen mediante `Registrable`. |
| `GestorEntidades` | `data` | Administra una colección `ArrayList<Registrable>`, distingue los tipos con `instanceof` y prepara sus resúmenes. |
| `ServicioTuristico` | `model` | Clase base de la jerarquía de servicios turísticos. |
| `RutaGastronomica` | `model` | Servicio turístico con número de paradas. |
| `PaseoLacustre` | `model` | Servicio turístico con tipo de embarcación. |
| `ExcursionCultural` | `model` | Servicio turístico con lugar histórico. |
| `Tour` | `model` | Representa un tour con nombre, ciudad, tipo y precio. |
| `Trabajadores` | `model` | Representa a un trabajador con nombre, rol y RUT. |
| `GestorServicios` | `data` | Crea y muestra servicios turísticos de prueba. |
| `GestorTours` | `data` | Lee tours desde `tours.txt` y guarda nuevos registros. |
| `GestorTrabajadores` | `data` | Lee, agrega y elimina trabajadores en `trabajadores.txt`. |

---

## ✨ Funcionalidades

### Entidades de la agencia

- Registrar clientes y guías turísticos.
- Registrar vehículos y colaboradores externos.
- Mostrar el resumen de la entidad recién ingresada en la ventana principal.
- Consultar la lista completa de entidades.
- Guardar las entidades en una colección `ArrayList<Registrable>`.
- Diferenciar tipos de entidades usando `instanceof`.

### Servicios turísticos

- Representar rutas gastronómicas, paseos lacustres y excursiones culturales mediante una jerarquía de clases.
- Crear servicios de prueba en `GestorServicios`.
- Recorrer los servicios y mostrar su información mediante `mostrarInformacion()`.

### Tours

- Mostrar el listado completo de tours.
- Filtrar por tipo, destino o precio.
- Buscar tours por precio exacto o por rango.
- Agregar tours y guardar los datos en `tours.txt`.

### Trabajadores y entidades relacionadas

- Mostrar el listado de trabajadores y sus roles.
- Agregar trabajadores a `trabajadores.txt`.
- Eliminar trabajadores mediante su RUT.

---

## ⚙️ Requisitos y ejecución

- JDK compatible con la versión configurada en `pom.xml`.
- IntelliJ IDEA u otro entorno compatible con Maven.

Para ejecutar la interfaz gráfica de la semana 8:

1. Abre la carpeta del proyecto en IntelliJ IDEA y espera a que Maven cargue la configuración.
2. Ejecuta `MainVentana.java`, ubicado en el paquete `ui`.
3. Usa los botones de la ventana para agregar personas o recursos y consultar la lista completa.

Para ejecutar la aplicación de consola de las semanas anteriores, ejecuta `Main.java`, ubicado en el paquete `ui`.

---

## 📄 Formato de los archivos

### `tours.txt`

Cada línea contiene cuatro campos separados por punto y coma:

```text
nombre del tour;ciudad;tipo;precio
```

Ejemplo:

```text
Ruta Costanera;Llanquihue;Cultural;25000
```

El precio debe ser un número entero positivo, sin puntos ni signo `$`. Los tipos permitidos son `Cultural`, `Lacustre`, `Naturaleza` y `Gastronomico`.

### `trabajadores.txt`

Cada línea contiene tres campos separados por punto y coma:

```text
nombre;rol;rut
```

Ejemplo:

```text
Fernando Fernandez;Guía turístico;15765768-7
```

El nombre y el rol no pueden estar vacíos. El RUT debe respetar el formato validado por la aplicación.

---

## 🔗 Repositorio y entrega

**Repositorio GitHub:** https://github.com/Taa-aaT/Llanquihue-Tour2

**Fecha de entrega:** 14/12/2026

---

© Duoc UC | Desarrollo Orientado a Objetos I
