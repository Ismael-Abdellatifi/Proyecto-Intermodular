# ⚽ Fuchebol Champagne

Aplicación web para seguir la liga española de fútbol: resultados, clasificación, información de equipos, comentarios de la comunidad y apuestas con **monedas virtuales** que se canjean en una tienda. Tiene tres tipos de usuario: **Base**, **Premium (suscrito)** y **Administrador**.

Proyecto Intermodular de 2.º DAW · IES Velázquez · Ismael Abdellatifi Castillo

## Tecnologías

| Parte | Tecnología |
| --- | --- |
| Front-end | Angular 22 (TypeScript, SCSS, Angular Router) |
| Back-end | Spring Boot 4.1 (Java 21, Maven, Spring MVC) |
| Base de datos (prevista) | PostgreSQL |
| Control de versiones | Git + GitHub |

## Estructura del repositorio

```
fuchebol-champagne/
├── frontend/   → aplicación Angular
├── backend/    → API REST con Spring Boot
├── .gitignore
└── README.md
```

## Requisitos

- Node.js 22 o superior y npm
- Angular CLI: `npm install -g @angular/cli`
- JDK 21
- Maven 3.9+ (o IntelliJ IDEA, que ya lo incluye)

## Cómo ejecutar el proyecto

### Front-end (Angular)

```bash
cd frontend
npm install
ng serve
```

Abre <http://localhost:4200>.

### Back-end (Spring Boot)

```bash
cd backend
mvn spring-boot:run
```

También se puede abrir la carpeta `backend` en IntelliJ IDEA y ejecutar la clase `BackendApplication`.

Comprueba que funciona en <http://localhost:8080/api/estado>.

### Variables de entorno

El back-end leerá las credenciales de la base de datos desde variables de entorno. Copia `backend/.env.example` como `backend/.env` y rellena tus datos. El archivo `.env` está excluido en el `.gitignore` y no se sube al repositorio.

## Estado

Entrega 5: entorno de desarrollo configurado. Las funcionalidades y la conexión entre front-end y back-end se implementarán en las siguientes entregas.
