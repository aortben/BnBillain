# BnBillains

Aplicación web de alquiler de guaridas secretas para villanos, al estilo de Airbnb. La hicimos en equipo durante el ciclo de Desarrollo de Aplicaciones Web en el IES Alixar, entre noviembre de 2025 y enero de 2026.

![Página de inicio de BnBillains](docs/inicio.jpg)

## Qué permite hacer

- Consultar el catálogo de guaridas, filtrarlo por nombre y precio, y ordenarlo.
- Reservar una guarida. La aplicación comprueba que las fechas estén libres, calcula el coste y genera la factura.
- Publicar reseñas y consultar las reservas y facturas propias.
- Gestionar guaridas, salas secretas, comodidades, villanos, reservas, facturas y reseñas, solo con el rol de administrador o gestor.
- Subir imágenes de las guaridas.
- Entrar con usuario y contraseña, o con Google, Discord o GitLab si la cuenta ya existe.
- Usar la web en español o inglés.

El registro de usuarios nuevos está pendiente: por ahora se trabaja con las cuentas de ejemplo.

## Tecnologías

- Java 21 y Spring Boot 3.5 (Spring MVC, Spring Security, Spring Data JPA, OAuth2 Client)
- Thymeleaf, Bootstrap 5 y JavaScript
- MariaDB
- Maven y Docker

## Ejecutarlo en local

Necesitas Java 21, Maven y Docker. Desde la raíz del proyecto:

```bash
# Base de datos, con los valores del archivo .env
source .env
docker run -d --name bnbillains-db -p 3307:3306 \
  -e MARIADB_ROOT_PASSWORD="$DB_ROOT_PASSWORD" \
  -e MARIADB_DATABASE="$DB_DATABASE" \
  mariadb:latest

# Aplicación
mvn spring-boot:run
```

La web queda en http://localhost:8080. Cada arranque vuelve a crear las tablas con los datos de ejemplo.

Para entrar con Google, Discord o GitLab hay que añadir al `.env` las credenciales de cada servicio (`GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET` y equivalentes) y poner tu email en uno de los villanos de `data.sql`.

## Estructura

```
src/main/java/com/bnbillains/
  controllers/    Rutas de la web
  services/       Lógica de reservas, facturas y archivos
  repositories/   Acceso a datos
  entities/       Modelo
  config/         Seguridad, idiomas y recursos
src/main/resources/templates/   Vistas Thymeleaf
```

## Equipo

- [Álvaro Ortega Benítez](https://github.com/aortben)
- [lopeconlacope13](https://github.com/lopeconlacope13)
- [JesusManuelGC](https://github.com/JesusManuelGC)
