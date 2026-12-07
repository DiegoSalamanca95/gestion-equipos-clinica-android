# Evidencia GA7-220501096-AA3-EV01 — módulo móvil

Este proyecto parte de la aplicación Android Java de Gestión de Equipos de la Clínica. Se conservan las pantallas existentes y se reemplaza la lista de registros en memoria por una consulta a SQLite local.

## Cambios incorporados
- `EquipoDatabaseHelper.java`: creación de tabla SQLite, carga inicial de datos de demostración y consulta ordenada.
- `ListaEquiposActivity.java`: lectura de equipos desde SQLite y navegación al detalle.
- Comentarios en código para explicar las responsabilidades y decisiones relevantes.
- `LISTA_CHEQUEO_GA7-AA3-EV01.md`: lista de chequeo solicitada, con verificación pendiente.
- `ENLACE_REPOSITORIO.txt`: marcador para el enlace del repositorio remoto.

## Cómo verificar
1. Abrir la carpeta raíz en Android Studio.
2. Sincronizar Gradle y compilar.
3. Ejecutar en emulador o dispositivo.
4. Entrar a Consultar equipos y comprobar que aparecen los tres registros.
5. Abrir cada registro y revisar nombre, placa, serial, área y estado.
6. Cerrar y volver a abrir la pantalla para comprobar la persistencia local.
7. Completar la lista de chequeo con resultados observados y capturas reales.

Los registros iniciales son datos de demostración. El módulo no se conecta a un servidor ni contiene datos reales de la clínica. La compilación y las pruebas deben ejecutarse en Android Studio antes de afirmar que fueron aprobadas.
