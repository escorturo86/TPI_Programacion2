# Trabajo Práctico Integrador – Programación 2
**Universidad Tecnológica Nacional (UTN)**  
**Carrera:** Tecnicatura Universitaria en Programación  
**Modalidad:** A Distancia  

**Alumno:** Alejandro Pereyra  
**Comisión N°15**  
**Grupo:** 127_Producto--CodigoBarras  

---

## Descripción del dominio elegido

El proyecto implementa un sistema de gestión de productos y sus códigos de barras, con una relación **1 a 1** entre ambas entidades.  
Cada producto tiene asociado un único código de barras y cada código de barras pertenece a un único producto.

El sistema permite:

- Alta, baja lógica, modificación y consulta de productos.
- Alta, baja lógica, modificación y consulta de códigos de barras.
- Búsquedas por ID y por valor de código.
- Manejo transaccional al crear producto + código de barras de forma conjunta, garantizando la integridad de los datos.

Este dominio fue elegido porque permite aplicar de forma clara los conceptos solicitados en el TPI:  
**relación 1:1, CRUD completo, arquitectura por capas, persistencia con MySQL, validaciones y manejo de transacciones (commit/rollback).**

---

## Requisitos (Java / BD) y creación de la base de datos

### Requisitos de software

- Java (24)  
- NetBeans (Apache NetBeans IDE 27)  
- MySQL Server 8.x o superior  
- Driver JDBC MySQL versión `mysql-connector-j-9.5.0.jar`  

---

### Archivos SQL provistos

En el repositorio, los archivos SQL se encuentran en la carpeta:

```
database/
├─ 01_Esquema.sql
└─ 02_Poblar_Tablas.sql
```

**01_Esquema.sql:** crea la base de datos, tablas y restricciones (PK, FK, UNIQUE, etc.).  
**02_Poblar_Tablas.sql:** inserta datos de prueba para poder ejecutar el sistema sin cargar todo a mano.

---

## Pasos para crear la base de datos

1. Abrir MySQL Workbench, consola de MySQL o herramienta similar.
2. Ejecutar primero el script de esquema:

   ```sql
   SOURCE database/01_Esquema.sql;
   ```

3. Luego ejecutar el script de datos de prueba:

   ```sql
   SOURCE database/02_Poblar_Tablas.sql;
   ```

4. Verificar que la base de datos creada tenga el mismo nombre configurado en el código (por ejemplo: `tfi_producto`).  
5. Confirmar que las tablas `producto` y `codigo_barras` estén creadas y con datos.

---

## Instalación del driver JDBC (Opción B: no se sube el .jar al repositorio)

El archivo `mysql-connector-j-9.5.0.jar` **no se incluye dentro del repositorio**; debe descargarse e instalarse localmente.

### Pasos para instalar el driver JDBC en NetBeans

1. Descargar el conector desde la página oficial:  
   https://dev.mysql.com/downloads/connector/j/

2. Seleccionar la versión: **9.5.0** (archivo `mysql-connector-j-9.5.0.zip` o similar).  
3. Descomprimir el archivo descargado.  
4. Localizar el archivo `mysql-connector-j-9.5.0.jar`.  
5. En NetBeans:  
   - Clic derecho sobre el proyecto  
   - Seleccionar **Properties**  
   - Ir a la sección **Libraries**  
   - Hacer clic en **Add JAR/Folder**  
   - Buscar y seleccionar `mysql-connector-j-9.5.0.jar`  
   - Aceptar los cambios  

Con esto, el proyecto quedará listo para conectarse a MySQL utilizando el driver JDBC correcto.

---

## Cómo compilar y ejecutar el proyecto

**Configuración de la conexión a la base de datos**

En el código fuente, la configuración de conexión se encuentra en la clase:

```
config/DatabaseConnection.java
```

Allí se deben ajustar:

- URL de conexión (host, puerto y base de datos)  
- Usuario de la base de datos  
- Contraseña de la base de datos  

Ejemplo típico:

```java
private static final String URL = "jdbc:mysql://localhost:3306/tfi_producto?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Argentina/Buenos_Aires";
private static final String USER = "root";
private static final String PASS = "TU_PASSWORD";
```

Reemplazar `TU_PASSWORD` por la contraseña real de MySQL en la máquina local.

---

### Pasos para compilar y ejecutar

1. Abrir NetBeans.  
2. Importar el proyecto desde el repositorio clonado (**File → Open Project**).  
3. Verificar que el driver JDBC esté correctamente agregado a las **Libraries** (ver sección anterior).  
4. Ajustar la configuración de la base de datos en `DatabaseConnection.java` si es necesario.  
5. Limpiar y construir el proyecto (**Clean and Build**).  
6. Ejecutar la clase principal:

```
main.AppMenu
```

---

## Flujo de uso (ejemplo de prueba)

1. Iniciar el programa y seleccionar la opción **1: Crear Producto + Código**.  
2. Verificar la creación listando todos los productos (**opción 2**).  
3. Probar las búsquedas por ID de producto (**opción 3**) y por valor de código (**opción 5**).  
4. Actualizar datos de producto (**opción 6**) y de código de barras (**opción 8**).  
5. Ejecutar baja lógica de producto o código (**opciones 7 y 9**).  
6. Probar la transacción generando un error de código duplicado para comprobar el **rollback**.

---

## UML (imagen .png)

El diagrama UML del sistema se encuentra en la carpeta:

```
docs/uml.png
```

Este diagrama muestra:

- Entidades principales (`Producto`, `CodigoBarras`, `TipoCodigo`)  
- Relación **1 a 1** entre producto y código de barras  
- Arquitectura por capas (`config`, `entities`, `dao`, `service`, `main`)  

---

## Informe (PDF)

El informe del Trabajo Práctico Integrador incluye:

- Integrantes y roles  
- Elección del dominio y justificación  
- Diseño y UML  
- Arquitectura por capas  
- Persistencia y transacciones  
- Validaciones y reglas de negocio  
- Pruebas y capturas  
- Conclusiones y mejoras futuras  

Se encuentra en:

```
docs/Informe_TPI_Programacion2.pdf
```

---

## Enlace al video de presentación

Link: https://youtu.be/ORni3u0q6Hw

---

## Autor

Trabajo realizado de forma individual, asumiendo los siguientes roles:

- Análisis y definición del dominio  
- Diseño UML y arquitectura del sistema  
- Diseño y administración de la base de datos  
- Desarrollo del código fuente y estructura por capas  
- Implementación de validaciones y transacciones  
- Pruebas, corrección de errores y mejoras  
- Elaboración del informe y documentación final 
