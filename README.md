
# FactorialLab-Web

Aplicación académica para calcular factoriales y experimentar con Java, pruebas unitarias, integración continua y Docker.

## Objetivo

Desarrollar una aplicación web que permita calcular factoriales, validar entradas y comprobar el funcionamiento mediante pruebas unitarias automatizadas.

## Tecnologías previstas

- Java 21
- Apache Maven
- Spring Boot
- JUnit 5
- Git y GitHub
- GitHub Actions
- Docker

## Estado actual del proyecto

Se ha incorporado como punto de partida el laboratorio Java de factorial proporcionado en clase.

La versión inicial contiene:

- Programa principal: `src/main/java/edu/laboratorio/Factorial.java`.
- Pruebas unitarias: `src/test/java/edu/laboratorio/FactorialTest.java`.
- Configuración de integración continua: `.github/workflows/java-ci.yml`.
- Administración de dependencias y compilación: `pom.xml`.

La aplicación web y las funcionalidades adicionales se desarrollarán progresivamente.

## Requisitos

- JDK 21.
- Apache Maven 3.9 o compatible.
- Git.
- Visual Studio Code con Extension Pack for Java (recomendado).

## Ejecutar el proyecto base

Compilar:

```powershell
mvn clean compile
```

Ejecutar las pruebas:

```powershell
mvn test
```

## Pruebas unitarias

Las pruebas iniciales verifican los siguientes casos:

- Factorial de 0.
- Factorial de 1.
- Factorial de 3.
- Factorial de 5.
- Factorial de 7.
- Rechazo de números negativos.

## Integración continua

El proyecto incluye un workflow en:

`.github/workflows/java-ci.yml`

Su función es automatizar la compilación y ejecución de pruebas mediante GitHub Actions.

## Control de versiones

El proyecto utilizará las siguientes ramas:

- `main`: versión estable.
- `develop`: integración del desarrollo.

## Evolución del proyecto

La base inicial se ampliará para implementar la aplicación web FactorialLab-Web, incorporar las funcionalidades previstas y documentar las pruebas, la gestión de versiones y la construcción mediante Docker.
