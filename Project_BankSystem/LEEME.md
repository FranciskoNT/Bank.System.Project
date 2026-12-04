# Project_BankSystem

## 1. Qué fallaba en el proyecto que enviaste

| Dónde | Problema | Efecto |
|---|---|---|
| `module-info.java` | `opens com.ejemplo.Controllers` y `.Models`, pero las carpetas ahora van en minúsculas | Error de compilación |
| Los 10 archivos `.fxml` | `fx:controller="com.ejemplo.Controllers..."` | Ninguna pantalla carga |
| `Navigator.java` | Busca `/pages/styles.css`; el archivo está en `/styles/` | La app abre sin diseño y sin avisar |
| `pom.xml` | No declara `javafx-maven-plugin` | `mvn javafx:run` no está configurado |
| `resources` | No venía `db.properties` | No hay conexión a la base |
| `.vscode/settings.json` | `onBuildFailureProceed: true` | Ejecuta aunque la compilación falle |

El orden de carpetas que armaste está bien. Java distingue mayúsculas en los nombres de paquete.

## 2. Instalación

1. Haz una copia de tu carpeta `Project_BankSystem`.
2. En tu carpeta actual **borra `mi-app-java/src` y `mi-app-java/target`**, para que no queden archivos viejos.
3. Copia encima el contenido de este paquete. Así conservas tu carpeta `.git`, si la tienes.
4. Escribe tu contraseña de MySQL en `mi-app-java/src/main/resources/db.properties`.
5. Prepara la base (solo uno de estos casos):

   | Tu situación | Archivo en `mi-app-java/sql` |
   |---|---|
   | Ya tienes la base de tu script original | `actualizar_base_existente.sql` |
   | No tienes la base | `sistema_bancario.sql` |
   | Creaste la del script anterior del chat (columna `contrasena_hash`) | `sistema_bancario.sql`, activando la línea `DROP DATABASE` (borra sus datos) |

6. Ejecuta:
   ```
   cd mi-app-java
   mvn clean compile
   mvn clean javafx:run
   ```

La pantalla inicial indica **Database connected** o explica qué falta.

### Usuarios de prueba (de tu script)
| Tipo | Usuario | Contraseña | Código |
|---|---|---|---|
| Admin | Admin | admin123 | si123 |
| Cliente | Mateo | 123 | |
| Cliente | Alonso | 456 | |

## 3. Cada pantalla, su controller y su DAO

| Pantalla | Controller | DAO | Tablas |
|---|---|---|---|
| Start | StartController | StartDAO (revisa la base) | todas |
| LogIn | LogInController | LogInDAO | usuarios, cuentas |
| SignUp | SignUpController | SignUpDAO | usuarios, cuentas |
| AdminLogIn | AdminLogInController | AdminLogInDAO | usuarios, codigos |
| UserHome | UserHomeController | UserHomeDAO | usuarios, cuentas |
| Transference | TransferenceController | TransferenceDAO | usuarios, codigos, cuentas, transferencias |
| Deposit | DepositController | DepositDAO | usuarios, codigos, cuentas, depositos |
| History | HistoryController | HistoryDAO | cuentas, depositos, transferencias |
| AdminHome | AdminHomeController | AdminHomeDAO | usuarios, cuentas |
| UserDetail | UserDetailController | UserDetailDAO | usuarios, cuentas |

`BaseDAO` (conexión, transacciones y consulta de clientes) y `OperationDAO` (códigos y saldos)
guardan lo común para no repetir código.

## 4. Relación con tu base de datos

- Se usan tus tablas y columnas con sus nombres originales, incluida `contraseña`.
- **Único cambio de estructura:** la columna `usuarios.activo`. Tus llaves foráneas no permiten
  borrar un usuario con cuenta, y borrar sus movimientos quitaría historial a otras personas.
  Un usuario eliminado conserva ocupados su nombre, correo y teléfono.
- Contraseñas y códigos se guardan tal como se escriben.
- El código de 6 dígitos se guarda en `codigos` como `SMS_usuario`, se reemplaza por uno nuevo
  y se borra al usarse.
- El formulario limita el correo a 50 caracteres, como la columna `correo`.
- En los teléfonos de prueba se quitaron los espacios.

## 5. Archivos que cambian

- **Nuevos:** un DAO por controller, `BaseDAO` y `OperationDAO`.
- **Ya no existen:** `UserDAO`, `AccountDAO` y `PasswordHasher`.
- **Rutas:** las de recursos están en `Navigator.java`. Pantallas en `/pages/`, estilo en `/styles/styles.css`.
- **Diseño:** blanco y verde; los colores se cambian al inicio de `styles.css`.
- **pom.xml:** se quitaron las dependencias de pruebas (JUnit), porque no había pruebas, y el
  bloque `pluginManagement`.

`target/` se genera solo al compilar. La carpeta `.github/modernize` no forma parte de la app.
