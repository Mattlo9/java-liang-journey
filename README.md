# ☕ Java Learning Journey — Y. Daniel Liang

![Java](https://img.shields.io/badge/Java-JDK%2026-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Estado](https://img.shields.io/badge/Estado-En%20Progreso-2ea44f?style=for-the-badge)
![Libro](https://img.shields.io/badge/Libro-Y.%20Daniel%20Liang-007396?style=for-the-badge)

Repositorio de seguimiento personal del libro ***Introduction to Java Programming and Data Structures*** de **Y. Daniel Liang**. Aquí documento mi progreso capítulo por capítulo mediante notas propias, casos de estudio, ejercicios resueltos y un proyecto evolutivo.

---

## 🎯 Objetivo

Construir una base sólida en **Java**, programación orientada a objetos, estructuras de datos y concurrencia a través de práctica constante: lectura activa, resolución de ejercicios sin atajos, depuración con *debugger* y evolución iterativa de un proyecto real.

---

## 📁 Estructura del Repositorio

```text
JavaBook/
├── chapters/                  # Progreso por capítulo del libro
│   ├── ch02/                  # Cap. 2: Programación elemental
│   │   ├── README.md          # Notas y resumen del capítulo
│   │   ├── examples/          # Casos de estudio y ejemplos del libro
│   │   └── exercises/         # Ejercicios resueltos
│   ├── ch03/                  # Cap. 3: Selecciones
│   ├── ch04/                  # Cap. 4: Funciones matemáticas, caracteres y String
│   └── chXX/                  # Próximos capítulos...
├── notes/                     # Plantillas y notas generales / guías rápidas
│   └── CHAPTER_TEMPLATE.md    # Plantilla para notas de cada capítulo
├── projects/                  # Proyecto evolutivo (v1, v2, v3) y mini-proyectos
│   └── README.md
├── .gitignore
└── README.md
```

---

## 📊 Progreso del Libro

> **Avance actual:** `4 / 24` capítulos principales completados (`17%`)

### Base Inicial (Completada)
| Cap. | Tema | Estado | Carpeta |
| :---: | :--- | :---: | :--- |
| 1 | Introducción a las computadoras, programas y Java | ✅ Completado | — |
| 2 | Programación elemental | ✅ Completado | [`chapters/ch02`](chapters/ch02/) |
| 3 | Selecciones | ✅ Completado | [`chapters/ch03`](chapters/ch03/) |

### Fase 1: Modularidad Básica y Control de Complejidad
| Cap. | Tema | Estado | Carpeta |
| :---: | :--- | :---: | :--- |
| 4 | Funciones matemáticas, caracteres y `String` | ✅ Completado | [`chapters/ch04`](chapters/ch04/) |
| 5 | Bucles (*Loops*) | ⏳ Pendiente | — |
| 6 | Métodos (*Methods*) | ⏳ Pendiente | — |
| 7 | Arreglos unidimensionales | ⏳ Pendiente | — |
| 8 | Arreglos multidimensionales | ⏳ Pendiente | — |

### Fase 2: Diseño Orientado a Objetos
| Cap. | Tema | Estado | Carpeta |
| :---: | :--- | :---: | :--- |
| 9 | Objetos y Clases | ⏳ Pendiente | — |
| 10 | Pensamiento Orientado a Objetos | ⏳ Pendiente | — |
| 11 | Herencia y Polimorfismo | ⏳ Pendiente | — |
| 12 | Manejo de Excepciones y Archivos de Texto (I/O) | ⏳ Pendiente | — |
| 13 | Clases Abstractas e Interfaces | ⏳ Pendiente | — |

> *Nota: Los capítulos 14–16 (JavaFX) se omiten por ahora; el capítulo 17 (Binary I/O) queda como opcional.*

### Fase 3: Recursión, Genéricos y Colecciones
| Cap. | Tema | Estado | Carpeta |
| :---: | :--- | :---: | :--- |
| 18 | Recursión | ⏳ Pendiente | — |
| 19 | Genéricos (*Generics*) | ⏳ Pendiente | — |
| 20 | Listas, Pilas y Colas (`List`, `Stack`, `Queue`) | ⏳ Pendiente | — |
| 21 | Conjuntos y Mapas (`Set`, `Map`) | ⏳ Pendiente | — |

### Etapa Posterior: Estructuras de Datos Avanzadas y Concurrencia
| Cap. | Tema | Estado | Carpeta |
| :---: | :--- | :---: | :--- |
| 22 | Desarrollo de algoritmos eficientes (Big-O) | ⏳ Pendiente | — |
| 23 | Ordenamiento (*Sorting*) | ⏳ Pendiente | — |
| 24 | Implementación de Listas, Pilas, Colas y Colas de Prioridad | ⏳ Pendiente | — |
| 25 | Árboles Binarios de Búsqueda (BST) | ⏳ Pendiente | — |
| 26 | Árboles AVL | ⏳ Pendiente | — |
| 27 | Hashing y Tablas Hash | ⏳ Pendiente | — |
| 28 | Grafos y aplicaciones | ⏳ Pendiente | — |
| 32 | Multihilo y programación paralela | ⏳ Pendiente | — |

---

## 🛠️ Proyecto Evolutivo

El aprendizaje del libro se consolida en un proyecto práctico que evoluciona por versiones en [`projects/`](projects/):

- [ ] **v1 (Fase 1):** Aplicación de consola usando métodos bien separados y arreglos.
- [ ] **v2 (Fase 2):** Refactorización a POO con clases, interfaces, excepciones personalizadas y persistencia en archivos de texto/CSV.
- [ ] **v3 (Fase 3):** Migración a colecciones (`List`, `Set`, `Map`), pruebas unitarias con JUnit 5 y persistencia en SQLite (JDBC).

---

## ▶️ Cómo Ejecutar los Ejercicios

Requiere **JDK 25+** (actualmente usando **OpenJDK 26**).

Ejecutar un archivo directamente desde la raíz del repositorio:

```bash
java chapters/ch04/exercises/Exercise4_02.java
```

O compilar y ejecutar desde la raíz del proyecto:

```bash
javac -d out chapters/ch02/exercises/Exercise02_01.java
java -cp out chapters.ch02.exercises.Exercise02_01
```

---

## ✍️ Convenciones del Repositorio

- **Paquetes:** `chapters.chXX.exercises` y `chapters.chXX.examples`.
- **Notas:** Cada capítulo incluye un `README.md` creado a partir de [`notes/CHAPTER_TEMPLATE.md`](notes/CHAPTER_TEMPLATE.md) con resúmenes escritos con mis propias palabras.
- **Commits sugeridos:**
  - `docs(ch05): add chapter 5 notes`
  - `feat(ch05): solve exercises 5.1 and 5.17`
  - `feat(project-v1): implement inventory console menu`
