# Evaluación Técnica - Jhon Jimenez
## Banco del Austro - Spring Boot Application

### Descripción
Aplicación Spring Boot que implementa 3 ejercicios algorítmicos y 2 integraciones con APIs externas.

### Tecnologías Utilizadas
- Java 21
- Spring Boot 4.0.2
- Spring Data JPA
- H2 Database
- Maven
- JUnit 5 + Mockito
- JMeter

### Estructura del Proyecto
```
evaluacionjhonjimenez/
├── src/
│   ├── main/
│   │   ├── java/com/project/evaluacionjhonjimenez/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── domain/
│   │   │   ├── dto/
│   │   │   └── ejercicios/
│   │   └── resources/
│   └── test/
└── pom.xml
```

### Ejecución

#### Requisitos Previos
- Java 21
- Maven 3.6+

#### Pasos para Ejecutar
1. Clonar el repositorio
2. Ejecutar: `mvn spring-boot:run`
3. La aplicación estará disponible en: `http://localhost:8080`

### Endpoints

#### Ejercicios
- **Ejercicio 1 (SOMOS BA):** `GET /api/ejercicios/1`
- **Ejercicio 2 (Anagramas):** `GET /api/ejercicios/2?palabra1=ACUERDO&palabra2=ECUADOR`
- **Ejercicio 3 (Ordenar):** `GET /api/ejercicios/3`

#### Implementaciones
- **Posts Títulos:** `GET /api/v1/posts/titles/{userId}`
- **Recargar Posts:** `GET /api/v1/posts/reload`
- **Usuarios Externos:** `GET /api/external/users`

#### Base de Datos H2
- **Consola H2:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:evaluacionDB`
- **Usuario:** `sa`
- **Password:** `password`

### Tests Unitarios
Ejecutar tests: `mvn test`

**Resultados:**
- Total: 15 tests
- Pasados: 15 ✓
- Fallidos: 0

### Pruebas de Carga (JMeter)
- **Archivo:** `pruebas_carga.jmx`
- **Configuración:** 50 usuarios, 10 iteraciones
- **Total Peticiones:** 500
- **Resultado:** 100% exitosas

### Autor
Jhon Jimenez

### Fecha
08 de Febrero de 2026