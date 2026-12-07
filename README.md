# Sistema Bancario

Aplicación de escritorio de un banco sencillo, hecha con **JavaFX** y conectada a una base de datos **MySQL**. Permite a los clientes registrarse, depositar, transferir y consultar su historial, y a un administrador gestionar a los usuarios y revisar sus movimientos.

> Proyecto académico. Las contraseñas y los códigos se guardan en texto plano para simplificar el inicio de sesión. No es apto para producción.

## Funciones

**Cliente**
- Registro con validaciones: nombre de 3 a 30 letras, correo con `@` y terminación `.com`, `.mx` o `.edu`, teléfono de 10 dígitos, contraseña de mínimo 8 caracteres con mayúscula, minúscula, número y carácter especial, y aceptación de términos.
- Inicio de sesión con nombre y contraseña.
- Cuenta de 16 dígitos generada automáticamente, con saldo inicial en cero.
- Depósitos y transferencias a otras cuentas, confirmados con un código de seguridad de 6 dígitos.
- Historial de depósitos, transferencias enviadas y transferencias recibidas.

**Administrador**
- Inicio de sesión con usuario, contraseña y código de acceso.
- Lista de todos los clientes.
- Perfil de cada cliente: nombre, número de usuario, cuenta, saldo, correo y teléfono.
- Botón **View movements** en el perfil para ver todos los movimientos del cliente.
- Eliminación de clientes, permitida solo si su saldo es cero. Es una baja lógica (`activo = FALSE`), por lo que se conserva el historial.

## Tecnologías

| Parte | Tecnología |
|---|---|
| Lógica | Java 17 y JavaFX 21 |
| Pantallas | FXML |
| Diseño | CSS (estilo blanco y verde) |
| Base de datos | MySQL 8.0.16 o superior |
| Conexión | JDBC con `mysql-connector-j` 9.5.0 |
| Construcción | Maven |

## Estructura del proyecto

```
Project_BankSystem/mi-app-java/
├── pom.xml
├── sql/                         Script de la base de datos
└── src/main/
    ├── java/com/ejemplo/
    │   ├── App.java             Punto de entrada
    │   ├── controllers/         Un controlador por pantalla
    │   ├── dao/                 Un DAO por controlador (acceso a MySQL)
    │   ├── database/            Conexión (DataBaseConnect)
    │   ├── models/              User y Movement
    │   └── tools/               Alerts, Navigator, Session, Validator, RandomNumbers
    └── resources/
        ├── db.properties        Datos de conexión (no se sube a Git)
        ├── pages/               Pantallas FXML
        └── styles/styles.css    Diseño
```

## Base de datos

Tablas principales:

| Tabla | Contenido |
|---|---|
| `usuarios` | Datos de inicio de sesión, rol (`CLIENTE` o `ADMINISTRADOR`) y estado `activo` |
| `cuentas` | Número de cuenta, saldo (no puede ser negativo) y su dueño |
| `depositos` | Depósitos de cada cuenta |
| `transferencias` | Transferencias entre dos cuentas distintas |
| `codigos` | Códigos de seguridad (`SMS_usuario`) y de acceso de administrador (`ingreso_admin`) |

Restricciones principales: `UNIQUE` en nombre, correo, teléfono y número de cuenta; `NOT NULL` en todos los campos obligatorios; `CHECK` para saldo no negativo, montos mayores a cero y transferencias a una cuenta distinta; llaves foráneas entre las tablas.

## Instalación

### Requisitos
- JDK 17 o superior
- Maven 3.9 o superior
- MySQL 8.0.16 o superior

### 1. Crear la base de datos
Abre MySQL Workbench, ejecuta el script `sql/sistema_bancario.sql` completo y verifica que exista la base y sus tablas. El script crea la base de datos, las tablas y los datos de prueba.

### 2. Configurar la conexión
Crea el archivo `mi-app-java/src/main/resources/db.properties` con este contenido y escribe tu contraseña de MySQL:

```properties
db.url=jdbc:mysql://localhost:3307/sistema_bancario
db.user=root
db.password=TU_CONTRASEÑA
```

- Cambia el puerto `3307` si tu MySQL usa otro (por defecto es `3306`).
- El nombre de la base en `db.url` debe coincidir con el que creó el script.
- Este archivo está en `.gitignore`: **nunca lo subas a GitHub**.

### 3. Ejecutar
Desde la carpeta que contiene el `pom.xml`:

```bash
cd Project_BankSystem/mi-app-java
mvn clean javafx:run
```

Al abrir la app, la pantalla de inicio indica si la base de datos está conectada.

## Datos de prueba

| Rol | Usuario | Contraseña | Código de acceso |
|---|---|---|---|
| Cliente | `Mateo` | `123` | — |
| Cliente | `Alonso` | `456` | — |
| Administrador | `Admin` | `admin123` | `si123` |

Los clientes de prueba existen en la base de datos, pero al registrarse desde la app una contraseña nueva debe cumplir las validaciones.

## Problemas frecuentes

| Problema | Solución |
|---|---|
| `no POM in this directory` | Ejecuta Maven dentro de `mi-app-java`, donde está `pom.xml`. |
| La pantalla de inicio muestra "Database problem" | Revisa que MySQL esté encendido, que el puerto y la contraseña de `db.properties` sean correctos y que el script SQL se haya ejecutado. |
| `Falta el archivo db.properties` | Créalo en `src/main/resources/`. |
| Un cambio en un FXML no se refleja | Usa `mvn clean javafx:run` para recompilar. |

## Autor

Francisko — proyecto académico de sistema bancario.
