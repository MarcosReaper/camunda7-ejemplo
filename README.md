# Camunda 7 + MongoDB (Proyecto de Ejemplo) 🚀

¡Hola! Este es un pequeño proyecto de prueba donde combinamos la potencia de **Camunda 7** (BPMN) con **MongoDB** para guardar logs de ejecución de forma externa. 

La idea es simple: cada vez que un proceso de Camunda pasa por una tarea automática, guardamos un registro en Mongo con lo que ha pasado.

## 🛠️ Requisitos
* **Java 21** (o superior)
* **Maven** (usar el de IntelliJ si no tienes el `PATH` configurado)
* **Docker** y **Docker Compose** (para la base de datos)

## 🚀 Cómo ponerlo en marcha

1. **Levanta la base de datos:**
   ```bash
   docker-compose up -d
   ```
   *Esto arranca MongoDB en el puerto `27017` y un panel web (Mongo Express) en el `8081`.*

2. **Ejecuta la aplicación:**
   ```bash
   mvn spring-boot:run
   ```
   *Si no tienes Maven en el path, usa la ruta completa del binario de tu IDE.*

3. **Accede a Camunda:**
   Entra en [http://localhost:8080](http://localhost:8080) con el usuario `root` y contraseña `toor`.

## 📂 ¿Qué hay dentro?

* **`hola-mundo.bpmn`**: Un proceso básico que lanza un log a Mongo.
* **`solicitud-aprobacion.bpmn`**: Un flujo más real con una tarea de usuario (User Task) y una decisión (Gateway).
* **`SaludarDelegate.java`**: El "cerebro" que conecta Camunda con nuestro servicio de logs.
* **`LogService.java`**: Servicio de Spring Data que persiste los datos en la colección `process_logs`.

## 🔍 Ver los resultados
Para ver qué se ha guardado en Mongo sin usar la consola, entra en:
👉 [http://localhost:8081](http://localhost:8081)

---
Hecho con ☕ y ganas de aprender BPM.
