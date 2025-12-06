# Gestión de Cursos - Laboratorio de Pruebas Unitarias (JUnit 5)

Este proyecto implementa un sistema básico de gestión de cursos (presenciales y online)
y pruebas unitarias utilizando **JUnit 5**, como parte del laboratorio del curso.

## 👨‍🏫 Clases incluidas

### `Course`
Representa un curso general e incluye:
- Título
- Duración
- Profesor (o "Unassigned")
- Método `showInformation()` que devuelve un String formateado

### `OnlineCourse`
Extiende a `Course` y agrega:
- Plataforma del curso

### `OnSiteCourse`
Extiende a `Course` y agrega:
- Aula
- Cupo máximo

---

## 🧪 Pruebas Unitarias (JUnit 5)

Se implementaron las siguientes clases de prueba:

- `CourseTest`
- `OnlineCourseTest`
- `OnSiteCourseTest`

Cada una verifica:

✔ Constructores  
✔ Setters / getters  
✔ Formato devuelto por `showInformation()`  
✔ Validación de campos especiales (profesor vacío, cupo negativo, etc.)

---

## ▶️ Ejecución del programa

El archivo `Main.java` permite:

1. Registrar cursos desde la consola  
2. Crear cursos Online o Presenciales  
3. Mostrar toda la información con `showInformation()`  

---

## 🔧 Dependencias

El proyecto usa Maven.  
Las dependencias están en el archivo `pom.xml`.

Incluye JUnit 5:

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.0</version>
    <scope>test</scope>
</dependency>
