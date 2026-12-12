# FactorialLab-Web

Aplicación web académica para calcular el factorial de un número entero entre **0 y 20** y contrastar tres implementaciones: iterativa, recursiva y funcional. El proyecto utiliza Java 21, Spring Boot, JUnit 5, GitHub Actions, Docker y GitHub Container Registry (GHCR).

Repositorio: <https://github.com/Ander-Cont/FactorialLab-Web>

## 1. Funcionalidades

- Calcula el factorial con tres enfoques y presenta sus resultados en una sola interfaz.
- Valida que la entrada sea un entero dentro del intervalo `[0, 20]`.
- Expone una API REST para el cálculo.
- Devuelve HTTP 400 y un cuerpo JSON descriptivo cuando el backend recibe un número fuera del rango.
- Incluye una interfaz web adaptable, con recursos estáticos servidos por Spring Boot.
- Incluye pruebas de las funciones base, del servicio y del controlador REST.
- Automatiza integración continua (CI) y publicación de imagen Docker (CD).

## 2. Tecnologías

| Tecnología | Uso |
|---|---|
| Java 21 (Temurin) | Lenguaje y ejecución |
| Spring Boot 4.2.0 | Aplicación web y API REST |
| Apache Maven | Compilación y empaquetado |
| JUnit 5 | Pruebas automatizadas |
| HTML, CSS y JavaScript | Interfaz de usuario |
| Git y GitHub | Versionamiento y colaboración |
| GitHub Actions | CI y CD |
| Docker / Docker Desktop | Construcción y ejecución de contenedores |
| GHCR | Registro público de imágenes |

## 3. Arquitectura

```text
Navegador (index.html, styles.css, app.js)
                 |
                 | GET /api/factorial/{numero}
                 v
       FactorialController
                 |
                 v
         FactorialService
        /       |        \
   Iterativo  Recursivo  Funcional
        \       |        /
         FactorialResponse
                 |
                 v
       Respuesta JSON al navegador
```

El servicio `FactorialService` contiene las tres implementaciones y la validación de rango. `GlobalExceptionHandler` convierte `IllegalArgumentException` en una respuesta HTTP 400. La clase `Factorial.java` se conserva como programa de consola del laboratorio inicial.

## 4. Estructura principal

```text
FactorialLab-Web/
├── .github/
│   └── workflows/
│       ├── java-ci.yml
│       └── cd.yml
├── src/
│   ├── main/
│   │   ├── java/edu/laboratorio/
│   │   │   ├── Factorial.java
│   │   │   ├── FactorialLabWebApplication.java
│   │   │   ├── FactorialController.java
│   │   │   ├── FactorialService.java
│   │   │   ├── FactorialResponse.java
│   │   │   └── GlobalExceptionHandler.java
│   │   └── resources/static/
│   │       ├── index.html
│   │       ├── styles.css
│   │       ├── app.js
│   │       └── universidad-continental.png
│   └── test/java/edu/laboratorio/
│       ├── FactorialTest.java
│       ├── FactorialServiceTest.java
│       └── FactorialControllerTest.java
├── Dockerfile
├── pom.xml
└── README.md
```

## 5. Requisitos previos

- JDK 21.
- Apache Maven compatible con el `pom.xml` del proyecto.
- Git.
- Para contenerizar: Docker Desktop con el motor en ejecución. En Windows se utilizó Docker Desktop con backend WSL 2.

## 6. Ejecutar localmente con Maven

Desde la carpeta raíz del repositorio:

```powershell
mvn clean test
mvn spring-boot:run
```

Abrir <http://localhost:8080>.

La ejecución verificada de `mvn clean test` reportó **15 pruebas, 0 fallos, 0 errores y 0 omitidas**. Distribución:

| Clase | Pruebas |
|---|---:|
| `FactorialTest` | 6 |
| `FactorialServiceTest` | 5 |
| `FactorialControllerTest` | 4 |
| **Total** | **15** |

## 7. API REST

### Solicitud válida

```http
GET http://localhost:8080/api/factorial/5
```

Respuesta de ejemplo:

```json
{
  "numero": 5,
  "iterativo": "120",
  "recursivo": "120",
  "funcional": "120"
}
```

Los resultados se serializan como cadenas para conservar la representación decimal exacta de `20!` en clientes JavaScript.

### Solicitud inválida

```http
GET http://localhost:8080/api/factorial/21
```

El backend responde HTTP 400 con una estructura equivalente a:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "El número debe estar entre 0 y 20"
}
```

El rango se limita a 0–20 porque `20!` cabe en `long` y `21!` excede la capacidad de ese tipo.

## 8. Pruebas

Ejecutar:

```powershell
mvn clean test
```

Cobertura funcional probada:

- `FactorialTest`: factoriales de 0, 1, 3, 5 y 7; rechazo de un número negativo.
- `FactorialServiceTest`: equivalencia de los tres métodos para 0, 5 y 20; rechazo de -1 y 21.
- `FactorialControllerTest`: respuestas HTTP 200 para 0 y 5; respuestas HTTP 400 para -1 y 21.

Además, en navegador se verificaron manualmente 0, 5 y 20, y el rechazo de -1, 21 y 2.5.

## 9. Git y ramas

- `main`: línea estable integrada.
- `develop`: línea de desarrollo.
- Pull Request #1: `develop` → `main`, fusionado después de superar las comprobaciones de CI.

Repositorio: <https://github.com/Ander-Cont/FactorialLab-Web>

## 10. Docker local

El Dockerfile utiliza dos etapas: Maven/JDK 21 para ejecutar `mvn -B clean package`, y una imagen JRE 21 para ejecutar el JAR.

Construir la imagen:

```powershell
docker build -t factoriallab-web:1.0.0 .
```

Ejecutar el contenedor local:

```powershell
docker run -d --name factoriallab-web -p 8080:8080 factoriallab-web:1.0.0
docker ps
```

Abrir <http://localhost:8080>.

Detener y eliminar el contenedor cuando ya no se utilice:

```powershell
docker stop factoriallab-web
docker rm factoriallab-web
```

## 11. Integración continua y despliegue continuo

### CI — `.github/workflows/java-ci.yml`

Se ejecuta en `push` a `main` y `develop`, y en `pull_request` dirigido a `main`. Configura Java 21, compila el proyecto, ejecuta `mvn test` y ejecuta el programa de consola base mediante el plugin Maven.

### CD — `.github/workflows/cd.yml`

Se ejecuta con `push` a `main` o manualmente mediante `workflow_dispatch`. Usa Docker Buildx, inicia sesión en GHCR mediante `GITHUB_TOKEN` y publica dos etiquetas:

```text
ghcr.io/ander-cont/factoriallab-web:latest
ghcr.io/ander-cont/factoriallab-web:sha-ac50cf520486ad406aba5fb48c239c84423d95f8
```

El job de publicación declara `packages: write`; no requiere guardar una contraseña personal de Docker Hub.

## 12. Descargar y ejecutar la imagen pública de GHCR

Descargar:

```powershell
docker pull ghcr.io/ander-cont/factoriallab-web:latest
```

Ejecutar en el puerto 8081 (por si el puerto 8080 ya está ocupado):

```powershell
docker run -d --name factoriallab-ghcr -p 8081:8080 ghcr.io/ander-cont/factoriallab-web:latest
docker ps
```

Abrir <http://localhost:8081>. La prueba realizada con la imagen descargada calculó `20!` y mostró el mismo resultado en los tres algoritmos: `2432902008176640000`.

Detener y eliminar el contenedor:

```powershell
docker stop factoriallab-ghcr
docker rm factoriallab-ghcr
```

## 13. Evidencias y alcance experimental

El experimento documentado compara **correctitud funcional y validación de entradas**. No se ejecutó un benchmark controlado de rendimiento; por tanto, el proyecto no afirma que un algoritmo sea más rápido que otro. Las diferencias de complejidad y memoria se describen cualitativamente en el informe técnico.

Las capturas de la evaluación deben organizarse en la carpeta de evidencias con sus nombres E01–E30 y vincularse al informe. Las capturas no se incluyen automáticamente en este README.

## 14. Estado verificado

- Aplicación web y API REST ejecutadas correctamente.
- 15 pruebas automatizadas aprobadas en Maven.
- Dockerfile multietapa construido localmente.
- Contenedor local ejecutándose en el puerto 8080.
- CI y CD de GitHub Actions completados correctamente tras la fusión a `main`.
- Imagen `factoriallab-web` publicada como paquete público en GHCR.
- Imagen descargada desde GHCR y ejecutada en el puerto 8081.

## 15. Referencias

- Java 21: <https://docs.oracle.com/en/java/javase/21/>
- Spring Boot: <https://docs.spring.io/spring-boot/reference/>
- JUnit 5: <https://junit.org/junit5/docs/current/user-guide/>
- Maven: <https://maven.apache.org/guides/>
- GitHub Actions: <https://docs.github.com/en/actions>
- GitHub Container Registry: <https://docs.github.com/en/packages/working-with-a-github-packages-registry/working-with-the-container-registry>
- Docker: <https://docs.docker.com/>
