# MS Gestión Documentos Autos

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.5-brightgreen)
![Gradle](https://img.shields.io/badge/Gradle-8.x-blue)
![License](https://img.shields.io/badge/License-Proprietary-red)

Microservicio reactivo para la gestión de información de vehículos utilizando Spring Boot 3.4.5 y programación reactiva con WebFlux.

## 📋 Tabla de Contenidos

- [Descripción](#-descripción)
- [Características](#-características)
- [Tecnologías](#-tecnologías)
- [Requisitos Previos](#-requisitos-previos)
- [Instalación](#-instalación)
- [Configuración](#️-configuración)
- [Ejecución](#-ejecución)
- [API Endpoints](#-api-endpoints)
- [Documentación API](#-documentación-api)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Testing](#-testing)
- [Despliegue](#-despliegue)
- [Contribución](#-contribución)
- [Autores](#-autores)

## 📖 Descripción

Microservicio desarrollado con arquitectura reactiva para la gestión y consulta de información de marcas de vehículos. Implementa patrones de diseño modernos y mejores prácticas de desarrollo con Spring Boot 3.x.

## ✨ Características

- 🚀 **Arquitectura Reactiva**: Implementado con Spring WebFlux para alto rendimiento
- 🔄 **Programación No Bloqueante**: Uso de Project Reactor (Mono/Flux)
- 📊 **Persistencia con JPA**: Integración con SQL Server
- 🛡️ **Circuit Breaker**: Implementación de Resilience4j para tolerancia a fallos
- 📝 **Documentación Automática**: Swagger/OpenAPI 3.0
- 🔐 **Validación de Headers**: Filtros de seguridad personalizados
- 🏗️ **Arquitectura en Capas**: Separación clara de responsabilidades (Controller, Delegate, Service, Repository)

## 🛠 Tecnologías

### Core
- **Java**: 17
- **Spring Boot**: 3.4.5
- **Spring WebFlux**: Programación reactiva
- **Spring Data JPA**: Persistencia de datos
- **Project Reactor**: Mono/Flux

### Base de Datos
- **SQL Server**: Base de datos principal
- **Hibernate**: ORM
- **Dialect**: SQL Server

### Dependencias Principales
- **Lombok**: Reducción de código boilerplate
- **Apache Commons Lang3**: Utilidades
- **Resilience4j**: Circuit breaker y patrones de resiliencia
- **Springdoc OpenAPI**: Documentación API (Swagger)
- **Spring Cloud Bootstrap**: Configuración de bootstrap
- **Jakarta Validation**: Validación de datos

### Herramientas de Desarrollo
- **Gradle**: Gestión de dependencias y build
- **Checkstyle**: Análisis estático de código

## 📋 Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- **Java JDK 17** o superior
- **Gradle 8.x** (opcional, incluye Gradle Wrapper)
- **SQL Server** (acceso a la base de datos configurada)
- **IDE** recomendado: IntelliJ IDEA, Eclipse o VS Code

## 📥 Instalación

### Clonar el repositorio

```bash
git clone <repository-url>
cd demo
```

### Compilar el proyecto

```bash
# En Windows
gradlew clean build

# En Linux/Mac
./gradlew clean build
```

### Compilar sin ejecutar tests

```bash
gradlew clean build -x test
```

## ⚙️ Configuración

### application.yaml

El archivo de configuración principal se encuentra en `src/main/resources/application.yaml`:

```yaml
server:
  port: 9091

spring:
  application:
    name: ms-ne-demo
  webflux:
    base-path: /ms-ne-demo/v1
  datasource:
    url: jdbc:sqlserver://<host>:<port>;databaseName=<database>
    username: <username>
    password: <password>
    driverClassName: com.microsoft.sqlserver.jdbc.SQLServerDriver
```

### Variables de Entorno

Puedes sobrescribir la configuración usando variables de entorno:

```bash
export SPRING_DATASOURCE_URL=jdbc:sqlserver://localhost:1433;databaseName=mydb
export SPRING_DATASOURCE_USERNAME=myuser
export SPRING_DATASOURCE_PASSWORD=mypassword
```

### Perfiles de Spring

El proyecto soporta múltiples perfiles:

- `default`: Configuración por defecto
- `dev`: Desarrollo local
- `test`: Ambiente de pruebas
- `prod`: Producción

```bash
java -jar demo.jar --spring.profiles.active=dev
```

## 🚀 Ejecución

### Modo Desarrollo

```bash
# Usando Gradle Wrapper
gradlew bootRun

# Usando el JAR compilado
java -jar build/libs/demo-0.0.1-SNAPSHOT.jar
```

### Puerto por Defecto

La aplicación se ejecuta en: `http://localhost:9091`

### Verificar que está corriendo

```bash
curl http://localhost:9091/actuator/health
```

## 🔌 API Endpoints

### Base URL

```
http://localhost:9091/ms-ne-demo/v1
```

### Endpoints Disponibles

#### 1. Obtener Marcas de Vehículos

**Endpoint**: `GET /marcas`

**Headers Requeridos**:
```
Transaccion-Id: <UUID>
Aplicacion-Id: <string>
Nombre-Aplicacion: <string>
Usuario-Consumidor-Id: <string>
Nombre-Servicio-Consumidor: <string>
Ocp-Apim-Subscription-Key: <string>
Token-Seguridad: <string> (opcional)
```

**Ejemplo con cURL**:
```bash
curl -X GET "http://localhost:9091/ms-ne-demo/v1/marcas" \
  -H "Transaccion-Id: 123e4567-e89b-12d3-a456-426614174000" \
  -H "Aplicacion-Id: APP001" \
  -H "Nombre-Aplicacion: MiApp" \
  -H "Usuario-Consumidor-Id: USER001" \
  -H "Nombre-Servicio-Consumidor: ms-consumer" \
  -H "Ocp-Apim-Subscription-Key: mykey123"
```

**Respuesta Exitosa (200)**:
```json
{
  "datos": [
    {
      "codMarca": "001",
      "desMarca": "Toyota",
      "codMarcaApeSeg": "TOY"
    },
    {
      "codMarca": "002",
      "desMarca": "Honda",
      "codMarcaApeSeg": "HON"
    }
  ]
}
```

**Respuestas de Error**:
- `400 Bad Request`: Headers faltantes o inválidos
- `404 Not Found`: Recurso no encontrado
- `500 Internal Server Error`: Error del servidor

## 📚 Documentación API

### Swagger UI

La documentación interactiva de la API está disponible en:

```
http://localhost:9091/ms-ne-demo/v1/webjars/swagger-ui/index.html
```

O también:

```
http://localhost:9091/ms-ne-demo/v1/swagger-ui.html
```

### OpenAPI JSON

El contrato OpenAPI 3.0 en formato JSON está disponible en:

```
http://localhost:9091/api-docs
```

### Características de Swagger
- ✅ Documentación interactiva
- ✅ Pruebas en vivo de endpoints
- ✅ Modelos de datos detallados
- ✅ Ejemplos de request/response
- ✅ Validación de parámetros

## 📁 Estructura del Proyecto

```
demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── pe/com/proyectobase/demo/
│   │   │       ├── DemoApplication.java           # Clase principal
│   │   │       ├── advice/                        # Manejadores de excepciones globales
│   │   │       │   └── GenericExceptionHandler.java
│   │   │       ├── business/                      # Lógica de negocio
│   │   │       │   ├── BrandService.java
│   │   │       │   ├── exception/                 # Excepciones personalizadas
│   │   │       │   ├── impl/
│   │   │       │   │   └── BrandServiceImpl.java
│   │   │       │   └── mapper/
│   │   │       │       └── BrandMapper.java
│   │   │       ├── delegate/                      # Capa de delegación
│   │   │       │   ├── impl/
│   │   │       │   │   └── BrandDelegateImpl.java
│   │   │       │   └── mapper/
│   │   │       │       └── BrandDelegateMapper.java
│   │   │       ├── expose/                        # Capa de exposición (API)
│   │   │       │   ├── controller/
│   │   │       │   │   ├── MarcasApi.java
│   │   │       │   │   ├── MarcasApiController.java
│   │   │       │   │   └── MarcasApiDelegate.java
│   │   │       │   └── schema/                    # DTOs de entrada/salida
│   │   │       │       ├── DatosMarca.java
│   │   │       │       ├── MarcaRecurso.java
│   │   │       │       └── Error*.java
│   │   │       ├��─ model/                         # Modelos de negocio
│   │   │       │   ├── BrandListResponse.java
│   │   │       │   └── BrandResponse.java
│   │   │       ├── repository/                    # Capa de persistencia
│   │   │       │   ├── BrandJpaRepository.java
│   │   │       │   └── model/
│   │   │       │       └── BrandData.java
│   │   │       └── util/                          # Utilidades
│   │   │           ├── UtilsFunctions.java
│   │   │           └── filter/
│   │   │               └── SecurityHeaderFilter.java
│   │   └── resources/
│   │       ├── application.yaml                   # Configuración principal
│   │       ├── bootstrap.yml                      # Configuración de bootstrap
│   │       └── banner.txt                         # Banner de inicio
│   └── test/                                      # Tests unitarios e integración
│       └── java/
│           └── pe/com/proyectobase/demo/
│               └── DemoApplicationTests.java
├── build.gradle                                   # Configuración de Gradle
├── settings.gradle                                # Configuración del proyecto
├── gradlew                                        # Gradle Wrapper (Linux/Mac)
├── gradlew.bat                                    # Gradle Wrapper (Windows)
├── checkstyle.xml                                 # Configuración de Checkstyle
├── HELP.md                                        # Ayuda de Spring Boot
└── README.md                                      # Este archivo
```

### Arquitectura de Capas

```
┌─────────────────────────────────────────────┐
│          Controller Layer (expose)          │
│  - MarcasApiController                      │
│  - Validación de entrada                    │
│  - Manejo de HTTP/REST                      │
└─────────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────────┐
│          Delegate Layer                     │
│  - BrandDelegateImpl                        │
│  - Transformación de datos                  │
│  - Orquestación                             │
└─────────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────────┐
│          Business Layer                     │
│  - BrandServiceImpl                         │
│  - Lógica de negocio                        │
│  - Reglas de negocio                        │
└─────────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────────┐
│          Repository Layer                   │
│  - BrandJpaRepository                       │
│  - Acceso a datos                           │
│  - Consultas JPA                            │
└─────────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────────┐
│          Database (SQL Server)              │
│  - UAUTOS00.MARCA_VEH_AX                    │
└─────────────────────────────────────────────┘
```

## 🧪 Testing

### Ejecutar todos los tests

```bash
gradlew test
```

### Ejecutar tests específicos

```bash
gradlew test --tests DemoApplicationTests
```

### Reporte de tests

Los reportes se generan en: `build/reports/tests/test/index.html`

### Cobertura de código

```bash
gradlew jacocoTestReport
```

## 🚢 Despliegue

### Generar JAR ejecutable

```bash
gradlew bootJar
```

El JAR se genera en: `build/libs/demo-0.0.1-SNAPSHOT.jar`

### Docker (Opcional)

```dockerfile
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY build/libs/demo-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 9091
ENTRYPOINT ["java", "-jar", "app.jar"]
```

```bash
docker build -t ms-demo:latest .
docker run -p 9091:9091 ms-demo:latest
```

### Kubernetes (Opcional)

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: ms-demo
spec:
  replicas: 3
  selector:
    matchLabels:
      app: ms-demo
  template:
    metadata:
      labels:
        app: ms-demo
    spec:
      containers:
      - name: ms-demo
        image: ms-demo:latest
        ports:
        - containerPort: 9091
```

## 🤝 Contribución

### Guías de Estilo

- Seguir las convenciones de código Java estándar
- Usar Lombok para reducir boilerplate
- Documentar métodos p��blicos con Javadoc
- Mantener la cobertura de tests > 80%
- Seguir las reglas de Checkstyle configuradas

### Proceso de Contribución

1. Fork el repositorio
2. Crear una rama feature (`git checkout -b feature/AmazingFeature`)
3. Commit los cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abrir un Pull Request

## 👥 Autores

- **Pacífico Seguros** - *Proyecto Base* - [La Chakra](https://www.pacifico.com.pe)
- **Soaint Peru SAC** - *Service Provider*
- **Carlos Valenzuela** - *Desarrollo Inicial*
- **John Salazar** - *Desarrollo y Mantenimiento*

## 📄 Licencia

Este proyecto es propiedad de **Pacífico Seguros - La Chakra**. Todos los derechos reservados.

Copyright © 2023-2026 Pacífico Seguros

## 📞 Soporte

Para soporte y consultas:
- **Email**: soporte@pacifico.com.pe
- **Documentación**: [Confluence](https://confluence.pacifico.com.pe)
- **Issues**: Crear un ticket en Jira

## 🔄 Versionado

Este proyecto usa [SemVer](http://semver.org/) para el versionado.

**Versión Actual**: 0.0.1-SNAPSHOT

## 📝 Changelog

### [0.0.1-SNAPSHOT] - 2026-02-17

#### Agregado
- Endpoint GET /marcas para consulta de marcas de vehículos
- Integración con SQL Server
- Documentación Swagger/OpenAPI
- Circuit Breaker con Resilience4j
- Filtros de seguridad para validación de headers
- Arquitectura reactiva con WebFlux

#### Configurado
- Spring Boot 3.4.5
- Java 17
- Gradle 8.x
- Spring Cloud 2024.0.0

## 🔗 Referencias

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring WebFlux](https://docs.spring.io/spring-framework/docs/current/reference/html/web-reactive.html)
- [Project Reactor](https://projectreactor.io/docs)
- [Resilience4j](https://resilience4j.readme.io/)
- [Springdoc OpenAPI](https://springdoc.org/)

---

⭐ **¡Gracias por usar MS Gestión Documentos Autos!** ⭐

