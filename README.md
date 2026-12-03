# SmartFiscal MYPE – Proyecto final UTP (5 integrantes)

Java 21 · Spring Boot 3.5.7 · Maven · Spring Data JPA · H2 · HTML/CSS/JS.
Versión ampliada del ZIP anterior: 25 entidades JPA y 25 repositorios, cuatro patrones de diseño, tres interfaces de servicio, interfaz web y pruebas. No requiere MySQL, Node.js ni instalación de H2 por separado.

## 1. Abrir y ejecutar en IntelliJ IDEA (Windows)
1. Extrae TODO el ZIP a una carpeta local (por ejemplo C:\Proyectos\SmartFiscal-MYPE). No ejecutes el ZIP ni abras archivos Java sueltos.
2. Abre IntelliJ IDEA → File → Open → selecciona la carpeta que contiene `pom.xml` → Open as Project → Trust Project si aparece.
3. File → Project Structure → Project SDK → JDK 21. Si no lo tienes, Download JDK → versión 21. Project language level: SDK default.
4. Settings → Build, Execution, Deployment → Build Tools → Maven: Maven home path = Bundled (Maven 3). En Importing y Runner, utiliza JDK 21 si el IDE lo solicita.
5. Abre el panel Maven (a la derecha o View → Tool Windows → Maven) → Reload All Maven Projects. Necesitarás Internet la primera vez para descargar dependencias.
6. En Maven → Lifecycle, ejecuta `clean`, luego `verify`. Si termina con BUILD SUCCESS, las pruebas han pasado y se generó la cobertura. Si falla, copia el primer error completo; no continúes hasta corregirlo.
7. Abre `src/main/java/com/facturafacil/facturafacil/FacturafacilApplication.java`. Pulsa el triángulo verde junto a `main` → Run. Alternativa: Maven → Plugins → spring-boot → spring-boot:run.
8. Busca `Started FacturafacilApplication` y `Tomcat started on port 8080` en la consola. Abre http://localhost:8080 en Chrome o Edge. No abras index.html directamente. Si el puerto está ocupado, detén el proceso anterior o cambia `server.port=8081` en application.properties y usa http://localhost:8081.

## 2. Demostración rápida
1. Los catálogos iniciales contienen una ferretería ficticia, dos clientes y dos productos. Puedes registrar clientes nuevos (DNI de 8 dígitos o RUC de 11, solo validación de formato) y productos con precio base sin IGV. Se permite editar productos y clientes sin comprobantes; los clientes con comprobantes se conservan para proteger sus datos históricos.
2. Selecciona Cliente demo (DNI), serie B001, PEN, Martillo (25.00), cantidad 2, IGV 18%, Agregar ítem y Emitir comprobante. Esperado: base 50.00, IGV 9.00, total 59.00. El número correlativo depende de los registros previos.
3. Pulsa Enviar simulado. Debe aparecer ticket SIM-...; selecciona esa venta y pulsa Ver respuesta simulada. Resultado esperado: SIM-OK. No es una aceptación real de SUNAT.
4. Selecciona el comprobante, 2 cuotas y fecha de hoy. Pulsa Programar cuotas. Deben aparecer 29.50 y 29.50. Registra pago de 29.50 en efectivo y pulsa Ver cuotas: primera PAGADA, segunda PENDIENTE. Registra otro pago de 29.50 para completar el saldo. Las notas internas se realizan antes de crear cuotas y solo sobre saldo disponible.
5. Pulsa Ver detalle para mostrar subtotales e IGV. En Reportes internos, elige la fecha de hoy para resumen de boletas y el mes actual para IGV bruto. Los resultados incluyen otras ventas guardadas si existen.
6. Para factura, selecciona Empresa cliente demo (RUC), serie F001 y agrega los productos. Para demostrar la otra estrategia, puedes emitir una operación de ejemplo sin IGV; el sistema no valida si fiscalmente corresponde.

## 3. Base de datos H2
URL navegador: http://localhost:8080/h2-console
Driver: org.h2.Driver
JDBC URL: jdbc:h2:file:./data/smartfiscal25
User Name: sa
Password: (vacío)
Usa el mismo directorio de trabajo de la aplicación. No cambies la ruta. Pulsa Connect. Prueba `SELECT * FROM SF_COMPROBANTE_PAGO;`, `SELECT * FROM SF_CUOTA_PAGO;` o `SELECT * FROM SF_RESPUESTA_SUNAT;`.
Los datos del prototipo se guardan en `data/`. La base se crea automáticamente; las pruebas usan H2 en memoria independiente. Para reiniciar datos ficticios, detén el servidor, haz copia del directorio data si deseas conservarlo y elimina únicamente los archivos de la base demo. No borres datos reales. No publiques la consola H2 fuera del equipo local.

## 4. Evidencias exigidas
Desde el panel Maven o una terminal que tenga Maven instalado (en IntelliJ, el Maven integrado puede ejecutar objetivos aunque `mvn` no esté en PATH):
- `mvn clean verify` → resultados de JUnit en `target/surefire-reports`, cobertura en `target/site/jacoco/index.html`.
- `mvn javadoc:javadoc` → `target/site/apidocs/index.html`.
- `mvn pmd:pmd` → `target/site/pmd.html`. Revisar hallazgos y corregirlos, no asumir que el resultado es cero.
- SonarQube requiere un servidor local instalado o un proyecto SonarCloud. Para SonarQube local, crear proyecto, obtener token y definirlo en PowerShell: `$env:SONAR_TOKEN = 'TU_TOKEN'`. Después ejecutar `mvn clean verify sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.projectKey=smartfiscal-mype`. No guardar el token en el código ni compartirlo.
- Adjunta capturas reales de la aplicación, pruebas, H2, Javadoc, PMD, JaCoCo y SonarQube. En `docs/diagramas` se incluyen los UML de dominio, paquetes y patrones. El dominio fue regenerado desde las entidades Java; el esquema resumido agrupa los cinco módulos para exponer.
- En GitHub, crea un repositorio para el equipo, sube el proyecto (excepto data/, target/, .idea/ y secretos), distribuye commits según aportes reales y copia el enlace al Word.

## 5. Qué está implementado y qué debes conocer
- Singleton: ConfiguracionSistema.
- Factory Method: ComprobanteFactory, FacturaFactory, BoletaFactory.
- Adapter: ProveedorEnvio, OseAdapter, OseSimulado.
- Strategy: CalculoImpuesto, IgvGeneral, SinIgv.
- 25 entidades: cinco módulos de cinco clases. Nuevas: Permiso, TipoDocumento, TipoImpuesto, CuotaPago, RespuestaSunat. Permisos/roles se almacenan como datos de demostración; no existe autenticación ni autorización efectiva.
- Una empresa demo con sucursal y catálogos iniciales. Operaciones de clientes, productos, facturación, pagos, cuotas, notas internas y reportes. La bitácora registra algunas operaciones asociadas al usuario demo. No es auditoría de usuarios autenticados. Los comprobantes y respuestas son simulados; no existe conexión SUNAT/OSE, firma electrónica, XML tributario, pasarela de pagos, multiempresa real ni despliegue comercial. Reportes brutos internos, sin ajustes fiscales. El prototipo no incluye eliminación de registros desde la interfaz.

## 6. Verificación y guía rápida

Consulta LEEME_PRIMERO.txt para la demostración y docs/verificacion-local.txt para el alcance de las comprobaciones aisladas. Ejecuta verify con las dependencias reales antes de la presentación.
