📢 Notification Service (Multicanal)

Un servicio extensible de notificaciones multicanal en Java, diseñado para enviar mensajes a través de diferentes proveedores como Email, SMS, WhatsApp y Push Notifications, usando una arquitectura desacoplada basada en interfaces.

🚀 Features

✅ Envío de notificaciones por múltiples canales
✅ Soporte para múltiples proveedores por canal
✅ Arquitectura extensible (Open/Closed Principle)
✅ Fácil integración en proyectos Spring Boot
✅ Manejo seguro de credenciales mediante configuración externa

📦 Instalación
Requisitos

-Java 17+

-Maven o Gradle

-Spring Boot (opcional, recomendado)

-Maven

Agrega la dependencia:

<dependency>
    <groupId>com.company</groupId>
    <artifactId>notification-service</artifactId>
    <version>1.0.0</version>
</dependency>

Gradle
implementation 'com.company:notification-service:1.0.0'

⚡ Quick Start

Ejemplo básico enviando un correo:

NotificationService service =
        new NotificationService(new SendGridEmailProvider());

service.send(
    NotificationRequest.builder()
        .channel(Channel.EMAIL)
        .to("user@example.com")
        .message("Hola! Bienvenido a nuestra plataforma 🚀")
        .build()
);

⚙️ Configuración

El sistema funciona con:

Canales → EMAIL, SMS, WHATSAPP, PUSH

Proveedores → SendGrid, Twilio, Firebase, etc.

Configuración en application.yml
📧 Email (SendGrid)
notifications:
  email:
    provider: sendgrid
    apiKey: ${SENDGRID_API_KEY}

📩 SMS (Twilio)
notifications:
  sms:
    provider: twilio
    accountSid: ${TWILIO_SID}
    authToken: ${TWILIO_TOKEN}
    fromNumber: "+51999999999"

💬 WhatsApp (Twilio)
notifications:
  whatsapp:
    provider: twilio
    fromNumber: "whatsapp:+14155238886"

🔔 Push Notifications (Firebase)
notifications:
  push:
    provider: firebase
    serviceAccountFile: ${FIREBASE_CREDENTIALS}

🔌 Proveedores soportados
Canal	Proveedores disponibles
Email	SendGrid, SMTP (futuro)
SMS	Twilio
WhatsApp	Twilio
Push	Firebase Cloud Messaging
🧩 Arquitectura

La librería se basa en el patrón Strategy + Factory.

Interfaces principales
public interface NotificationProvider {
    void send(NotificationRequest request);
}


Cada canal implementa su proveedor:

SendGridEmailProvider

TwilioSmsProvider

TwilioWhatsAppProvider

FirebasePushProvider

📚 API Reference
NotificationService

Clase principal para enviar notificaciones.

public class NotificationService {
    void send(NotificationRequest request);
}

NotificationRequest

Modelo estándar para todos los canales.

NotificationRequest.builder()
    .channel(Channel.EMAIL)
    .to("user@example.com")
    .message("Hola mundo")
    .build();

Enum Channel
EMAIL,
SMS,
WHATSAPP,
PUSH

Providers
SendGridEmailProvider
new SendGridEmailProvider(apiKey);

TwilioSmsProvider
new TwilioSmsProvider(accountSid, authToken, fromNumber);

FirebasePushProvider
new FirebasePushProvider(credentialsFile);

🔐 Seguridad

Buenas prácticas recomendadas:

✅ Nunca hardcodear credenciales

❌ Incorrecto:

new SendGridEmailProvider("MI_API_KEY");


✅ Correcto:

apiKey: ${SENDGRID_API_KEY}

✅ Usar variables de entorno
export SENDGRID_API_KEY="xxxxx"
export TWILIO_TOKEN="xxxxx"

✅ Usar un Secret Manager en producción

Recomendado:

AWS Secrets Manager

Azure Key Vault

Hashicorp Vault

✅ Logging seguro

No registrar tokens o claves:

log.info("Sending SMS to {}", phone);
// NO imprimir authToken

🛠 Roadmap

 Retry + Circuit Breaker

 Plantillas HTML

 Provider SMTP

 Integración con AWS SNS

 Cola asíncrona con Kafka/RabbitMQ

🤝 Contribución

Pull Requests son bienvenidos.

Fork del repositorio

Crear branch feature

PR con descripción clara

📄 Licencia

MIT License © 2026

-------------------------Prueba de la librería--------------------
Probar con el ejemplo incluido (la forma más rápida)

Esta librería ya trae una clase demo:

📌 Archivo:

src/main/java/com/example/notifications/examples/NotificationExamples.java

▶ Paso 1: Compilar el proyecto

Desde la raíz:

mvn clean package


Esto genera el JAR en:

target/notifications-lib-1.0.0.jar

▶ Paso 2: Ejecutar el ejemplo
java -cp target/notifications-lib-1.0.0.jar com.example.notifications.examples.NotificationExamples


✅ Salida esperada
[SendGrid] Email -> user@mail.com
[Twilio] SMS -> +51999988877
[Firebase] Push -> token-xyz

=== Results ===
NotificationResult[success=true, provider=SendGrid, message=Sent successfully]
NotificationResult[success=true, provider=Twilio, message=Sent successfully]
NotificationResult[success=true, provider=Firebase, message=Sent successfully]
----------------------Probar con Unit Tests (JUnit + Mockito)------------------
Los tests están aquí:

src/test/java/com/example/notifications/NotificationClientTest.java

▶ Ejecutar todos los tests
mvn test

Resultado esperado
BUILD SUCCESS
-------------------------------------------------------------------------------