![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# Llanquihue Tour – Lista de Tours desde Archivo (Semana 4)

## Autor del proyecto
- **Nombre completo:** Olga Rivas Ahumada
- **Carrera:** Analista Programador Computacional
- **Asignatura:** Desarrollo Orientado a Objetos I

---

## Descripción general del sistema

**Llanquihue Tour** es una agencia de turismo de la Región de Los Lagos que necesita gestionar de manera eficiente la información de sus tours, clasificados por tipo, para mostrarlos en catálogos según las preferencias de sus clientes.

Este proyecto, correspondiente a la actividad de la **Semana 4** de *Desarrollo Orientado a Objetos I*, da un paso más allá del modelado de objetos individuales: ahora los datos se leen desde un **archivo de texto externo**, se convierten en objetos y se almacenan en una **colección dinámica** (`ArrayList`). Sobre esa colección se aplican operaciones de **recorrido**, **búsqueda** y **filtrado**, sentando las bases para un sistema de gestión mayor.

---

## Estructura del proyecto

El código se organiza en paquetes que separan el modelo, el acceso a datos, la interfaz y los recursos:

```plaintext
📁 src/
├── model/        # Clases del dominio
│   └── Tour.java         # Representa un tour (nombre, tipo, precio, cupos)
├── data/         # Acceso a datos
│   └── GestorDatos.java  # Lee el archivo y crea los objetos en un ArrayList
├── ui/           # Interfaz de usuario
│   └── Main.java         # Recorre la colección y aplica filtros
└── resources/    # Recursos del proyecto
    └── tours.txt         # Archivo de datos (6 tours separados por ;)
```

---

## Clases y responsabilidades

| Clase | Paquete | Rol en el sistema |
|-------|---------|-------------------|
| `Tour` | `model` | Representa un tour con sus atributos: nombre, tipo, precio y cupos. Incluye getters, setters y `toString()`. |
| `GestorDatos` | `data` | Lee `tours.txt` línea por línea, separa los campos con `split(";")`, valida el formato y construye los objetos `Tour` en un `ArrayList`. |
| `Main` | `ui` | Punto de entrada. Carga los tours, muestra el catálogo completo y aplica tres filtros (por tipo, precio y cupos). |

### Conceptos aplicados

- **Colecciones:** uso de `ArrayList` para almacenar dinámicamente los objetos `Tour`.
- **Lectura de archivos:** `BufferedReader` para recorrer el archivo línea por línea.
- **Conversión de texto a objetos:** `split(";")` separa los campos y se construye cada objeto.
- **Recorrido:** bucles `for-each` para recorrer la colección completa.
- **Filtrado:** condiciones `if` para mostrar subconjuntos según tipo, precio o cupos.
- **Validación:** se verifica que cada línea tenga el número correcto de campos antes de crear el objeto.
- **Documentación:** todas las clases están comentadas con **Javadoc**.

---

## Formato del archivo `tours.txt`

Cada línea representa un tour con sus campos separados por punto y coma (`;`):

```plaintext
nombre;tipo;precio;cupos
```

Ejemplo:
```plaintext
Ruta Gastronomica Llanquihue;gastronomico;25000;12
```

---

## Cómo clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

   ```bash
   git clone https://github.com/Milkysturm/llanquihue-tour-app.git
   ```

2. Abre el proyecto en **IntelliJ IDEA** o **VS Code**.

3. Verifica que la carpeta `src` esté marcada como *Sources Root*.

4. Ejecuta la clase `Main.java`, ubicada en el paquete `ui`, **desde la raíz del proyecto** para que encuentre correctamente la ruta `src/resources/tours.txt`.

> **Alternativa por línea de comandos** (desde la raíz del proyecto):
> ```bash
> javac -d out src/model/Tour.java src/data/GestorDatos.java src/ui/Main.java
> java -cp out ui.Main
> ```

---

## Salida esperada por consola

```text
=== CATALOGO COMPLETO DE TOURS ===
Tour{nombre='Ruta Gastronomica Llanquihue', tipo='gastronomico', precio=$25000, cupos=12}
Tour{nombre='Paseo Lacustre Lago Llanquihue', tipo='lacustre', precio=$18000, cupos=20}
Tour{nombre='Excursion Volcan Osorno', tipo='cultural', precio=$35000, cupos=8}
Tour{nombre='City Tour Puerto Varas', tipo='cultural', precio=$15000, cupos=25}
Tour{nombre='Tour Cervecero Artesanal', tipo='gastronomico', precio=$22000, cupos=10}
Tour{nombre='Navegacion Saltos del Petrohue', tipo='lacustre', precio=$28000, cupos=15}

Total de tours cargados: 6

=== TOURS GASTRONOMICOS ===
Tour{nombre='Ruta Gastronomica Llanquihue', tipo='gastronomico', precio=$25000, cupos=12}
Tour{nombre='Tour Cervecero Artesanal', tipo='gastronomico', precio=$22000, cupos=10}

=== TOURS ECONOMICOS (precio <= $20.000) ===
Tour{nombre='Paseo Lacustre Lago Llanquihue', tipo='lacustre', precio=$18000, cupos=20}
Tour{nombre='City Tour Puerto Varas', tipo='cultural', precio=$15000, cupos=25}

=== TOURS CON AMPLIA DISPONIBILIDAD (mas de 15 cupos) ===
Tour{nombre='Paseo Lacustre Lago Llanquihue', tipo='lacustre', precio=$18000, cupos=20}
Tour{nombre='City Tour Puerto Varas', tipo='cultural', precio=$15000, cupos=25}
```

---

**Repositorio GitHub:**https://github.com/Milkysturm/llanquihue-tour-app.git
**Fecha de entrega:** [09-06-2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Desarrollo Orientado a Objetos I