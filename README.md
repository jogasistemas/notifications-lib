# notifications-lib

Librería Java para el envío de notificaciones a través de distintos canales
(email, SMS, push, etc.), diseñada para ser extensible y fácil de integrar.

---

## Requisitos

- Java 21+
- Maven 3.8+
- (Opcional) Docker

---

## Instalación

### Clonar el proyecto

```bash
git clone <repo-url>
cd notifications-lib
```

### Compilar la librería

```bash
mvn clean package
```

El JAR se generará en:

```
target/
```

---

## Cómo probar la librería

1.- compilar

mvn clean package

2.-verificar que se crea la carpeta target
3.- ejecutar el siguiente comando

java -cp target\notifications-lib-1.0.0.jar com.notifications.lib.examples.Demo

4.-Resultado esperado del DEMO

Verás algo similar a:

Fake PUSH sent to user-123: Title
true


---

## Ejecutar tests unitarios

La librería incluye tests unitarios con **JUnit 5**.

### Ejecutar todos los tests

```bash
mvn test
```

Si todos los tests pasan, Maven mostrará:

```
BUILD SUCCESS
```

### Estructura de tests

```
src/test/java
└── com.notifications.lib
    └── NotificationServiceTest.java
```

---

## Probar con Docker

También puedes validar el build usando Docker:

```bash
docker build -t notifications-lib .
```

Este comando:
- Compila la librería
- Ejecuta los tests
- Falla si algo no funciona correctamente

---

## Próximos pasos sugeridos

- Agregar Mockito para mockear proveedores externos
- Separar tests unitarios e integración
- Medir cobertura con JaCoCo
- Publicar la librería en Maven Local / Nexus

---

## Autor

notifications-lib – Proyecto educativo / demostrativo
---

## 🛠️ Requisitos Técnicos

### Obligatorios

- **Java 21 o superior**
- **Build tool:** Maven
- **Canales soportados obligatorios:**
  - Email
  - Push Notification
  - SMS
- **Principios SOLID** aplicados correctamente
- **Arquitectura extensible**
  - Permite agregar nuevos canales sin modificar el código existente
- **Tests unitarios**
  - No se realizan conexiones reales
  - Se usan implementaciones fake / mocks
- **Código limpio**
  - Clases con responsabilidades claras
  - Fácil de leer, entender y mantener

---

### Enfoque de diseño

Esta librería sigue una **arquitectura hexagonal (Ports & Adapters)**:

- El **dominio** no depende de frameworks ni infraestructura
- Los **canales** se agregan mediante nuevos adapters
- Los **providers externos** se abstraen mediante puertos
- El core permanece estable ante cambios

Este enfoque permite escalar la librería sin introducir deuda técnica.
