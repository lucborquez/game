# Cuentas de prueba por rol

Al iniciar `auth-service` con el perfil `local-admin`, se crean las siguientes cuentas si sus correos no existen en la base de datos:

| Correo | Rol |
| --- | --- |
| prueba.admin@rankforge.cl | ADMIN |
| prueba.organizador@rankforge.cl | ORGANIZADOR |
| prueba.jugador@rankforge.cl | JUGADOR |

La contraseña de demostración es `Prueba123`. Puede configurarse mediante `RANKFORGE_DEMO_PASSWORD` antes del primer arranque. Las contraseñas se guardan cifradas con BCrypt.

Las cuentas persisten en MySQL. Los siguientes arranques conservan las contraseñas, los roles y el estado de cualquier cuenta existente; cambiar la variable de entorno tampoco los modifica. El registro público continúa creando únicamente jugadores.

Este inicializador está limitado al perfil de desarrollo `local-admin`: no se ejecuta con el perfil `render` ni con el perfil predeterminado. Las credenciales de demostración son públicas y deben utilizarse únicamente en pruebas locales.

Para iniciar el backend, sigue [EP3_ARRANQUE_LOCAL.md](EP3_ARRANQUE_LOCAL.md), que configura Java, MySQL, JWT y el perfil local. No copies secretos JWT ni contraseñas de bases de datos al repositorio.

Validación: `CuentasPruebaInicializadorTest` comprueba los tres roles, las contraseñas cifradas y que reiniciar no sobrescriba cuentas existentes.
