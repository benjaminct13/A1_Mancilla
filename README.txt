E1_Mancilla
Guia de ejecucion y despliegue por entornos

==================================================
1. Objetivo
==================================================
Este documento describe como ejecutar el sistema en entornos de:
- Desarrollo local
- Staging (pruebas)
- Produccion

La aplicacion esta construida con Spring Boot, Java 17, JPA y PostgreSQL.


==================================================
2. Prerrequisitos
==================================================
- Java 17 instalado y disponible en PATH
- Maven 3.9+ (o uso del wrapper: ./mvnw)
- PostgreSQL accesible desde la aplicacion
- Credenciales SMTP validas para envio de correo

Comandos de validacion rapida:
- java -version
- ./mvnw -v


==================================================
3. Configuracion recomendada (segura)
==================================================
No se recomienda mantener credenciales en archivos versionados.
Para cada entorno, configure los valores sensibles por variables de entorno.

Variables sugeridas:
- SPRING_DATASOURCE_URL
- SPRING_DATASOURCE_USERNAME
- SPRING_DATASOURCE_PASSWORD
- SPRING_MAIL_USERNAME
- SPRING_MAIL_PASSWORD

Ejemplo en Linux/macOS:
export SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/A1_MAncilla"
export SPRING_DATASOURCE_USERNAME="postgres"
export SPRING_DATASOURCE_PASSWORD="<password_bd>"
export SPRING_MAIL_USERNAME="<correo_smtp>"
export SPRING_MAIL_PASSWORD="<password_app_smtp>"


==================================================
4. Ejecucion por entorno
==================================================

4.1 Desarrollo local
Uso recomendado para programacion y pruebas manuales.

Pasos:
1) Configurar variables de entorno.
2) Ejecutar:
	./mvnw spring-boot:run

Resultado esperado:
- Aplicacion disponible en http://localhost:8080/


4.2 Staging (pruebas)
Uso recomendado para validaciones previas a produccion.

Pasos:
1) Configurar variables con datos del entorno de pruebas.
2) Generar artefacto:
	./mvnw clean package -DskipTests
3) Ejecutar con perfil staging:
	java -jar target/demo-0.0.1-SNAPSHOT.jar --spring.profiles.active=staging

Nota:
- Mantenga base de datos y SMTP de pruebas separados de produccion.


4.3 Produccion
Uso recomendado para operacion final del sistema.

Pasos:
1) Configurar variables con credenciales productivas.
2) Compilar:
	./mvnw clean package
3) Ejecutar con perfil productivo:
	java -jar target/demo-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod

Recomendaciones operativas:
- Ejecutar el proceso con un gestor de servicios (systemd, supervisor, etc.).
- Configurar reinicio automatico ante fallos.
- Centralizar logs para monitoreo.


==================================================
5. Verificacion posterior al despliegue
==================================================
Validar al menos:
1) Disponibilidad HTTP:
	http://localhost:8080/
2) Conexion a base de datos sin errores en arranque.
3) Flujo de correo SMTP (si aplica al caso de uso).


==================================================
6. Comandos utiles
==================================================
- Ejecutar pruebas:
  ./mvnw test

- Empaquetar sin pruebas:
  ./mvnw clean package -DskipTests

- Empaquetar con pruebas:
  ./mvnw clean package
