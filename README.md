📚 API REST de Gestión de Cursos y Temas

Este proyecto es una API REST desarrollada con Spring Boot que permite gestionar cursos y sus temas asociados, implementando una relación OneToMany / ManyToOne entre ambas entidades.
Fue creada como parte de mi práctica y aprendizaje en desarrollo backend con Java y Spring Boot.

🚀 Tecnologías utilizadas

Java 17

Spring Boot

Spring Data JPA

Lombok

MySQL

⚙️ Funcionalidades principales

Cursos

Crear un curso nuevo

Listar todos los cursos

Editar o eliminar un curso existente

Temas

Crear un tema vinculado a un curso existente

Consultar los temas de un curso mediante un DTO personalizado

🧩 Estructura del proyecto

El proyecto sigue una arquitectura por capas:

models/ → Entidades JPA (Curso, Tema)

repository/ → Interfaces que extienden JpaRepository

service/ → Lógica de negocio (servicios para Curso y Tema)

controller/ → Endpoints REST para acceder a la API

dto/ → Objetos de transferencia de datos (como DTOCursoTema)

🔗 Relación entre entidades

Un Curso puede tener varios Temas (@OneToMany)

Un Tema pertenece a un Curso (@ManyToOne)

Se utiliza:

@JsonManagedReference
@JsonBackReference


para evitar recursividad infinita al convertir las entidades a JSON.

📬 Endpoints principales
🔸 Cursos
Método	Endpoint	Descripción
GET	/cursos	Lista todos los cursos
POST	/cursos	Crea un nuevo curso
PUT	/cursos/{id}	Edita un curso existente
DELETE	/cursos/{id}	Elimina un curso
🔸 Temas
Método	Endpoint	Descripción
POST	/temas/{id_curso}	Crea un tema y lo asocia a un curso
GET	/temas/curso/{id}	Devuelve un curso con su lista de temas (DTO)
📘 Ejemplo de respuesta (GET /temas/curso/1)
{
  "id_curso": 1,
  "nombre": "Programación en Python 1",
  "listaTemaDeCurso": [
    {
      "id_tema": 1,
      "nombre": "Inteligencia Artificial con Python",
      "descripcion": "Sección avanzada de programación con Python"
    },
    {
      "id_tema": 2,
      "nombre": "Automatización con Python",
      "descripcion": "Uso de librerías para automatizar tareas"
    }
  ]
}

💡 Aprendizajes

Durante el desarrollo de esta API aprendí a:

Implementar relaciones entre entidades en JPA

Manejar la serialización JSON evitando recursividad

Usar DTOs para mejorar la comunicación entre backend y frontend

Estructurar un proyecto Spring Boot de forma limpia y mantenible
