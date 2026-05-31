# NewGenerationMFL
Trabajo Fin de Ciclo realizado por Martín Fraga Louzán, alumno de 2º DAM Liceo La Paz

# 🎮 New Generation MFL

## 📌 Descripción del proyecto

**New Generation MFL** es una aplicación de **3 en raya desarrollada en JavaFX** orientada a la gestión y desarrollo de partidas de juego, incorporando funcionalidades de autenticación, administración de usuarios y modalidades de juego local y online.

El proyecto ha sido desarrollado aplicando programación orientada a objetos, arquitectura por capas y persistencia de datos mediante MySQL, permitiendo una estructura escalable y preparada para futuras mejoras.

---

## 🚀 Características principales

* ✅ Registro e inicio de sesión de usuarios
* ✅ Gestión de usuarios y roles
* ✅ Juego local (multijugador en el mismo dispositivo)
* ✅ Juego online mediante cliente-servidor
* ✅ Registro automático de movimientos
* ✅ Cálculo y almacenamiento de resultados
* ✅ Sistema de ranking y puntuación
* ✅ Persistencia de datos en MySQL
* ✅ Arquitectura basada en DAO y servicios

---

## 🛠️ Tecnologías utilizadas

### Lenguajes y Frameworks

* **Java**
* **JavaFX**
* **SQL / MySQL**

### Herramientas

* **MySQL Workbench**
* **GitHub**
* **Draw.io / Diagrams.net**
* **IntelliJ IDEA / IDE Java**

---

## 🗄️ Base de datos

La aplicación utiliza una base de datos denominada:

```sql
new_generation_mfl
```

Compuesta por las siguientes tablas:

* **usuarios**
* **partidas**
* **movimientos**
* **resultados**

Estas tablas permiten almacenar información de usuarios, partidas realizadas, movimientos registrados y resultados obtenidos.

---

## 📂 Estructura del proyecto

El proyecto sigue una arquitectura organizada en distintas capas:

```text
src/
├── controller/
├── dao/
├── model/
├── service/
├── network/
└── resources/
```

### Descripción

* **controller/** → Controladores JavaFX y lógica de interfaz.
* **dao/** → Acceso y operaciones con la base de datos.
* **model/** → Entidades del sistema.
* **service/** → Lógica de negocio.
* **network/** → Comunicación online cliente-servidor.
* **resources/** → Recursos gráficos y configuración.

---

## ▶️ Instalación y ejecución

### 1. Clonar repositorio

```bash
git clone [URL_DEL_REPOSITORIO]
```

### 2. Configurar base de datos

Crear la base de datos MySQL:

```sql
CREATE DATABASE new_generation_mfl;
```

Importar posteriormente el script SQL del proyecto.

### 3. Configurar conexión

Modificar los datos de conexión:

```java
url
usuario
password
```

### 4. Ejecutar aplicación

Iniciar el proyecto desde el IDE Java utilizado.

---

## 👥 Modos de juego

### Juego local

Permite disputar partidas en el mismo equipo sin necesidad de conexión externa.

### Juego online

Implementado mediante arquitectura cliente-servidor utilizando:

* **OnlineClient**
* **GameServer**

Permitendo partidas multijugador online.

---

## 📈 Mejoras futuras

Algunas funcionalidades previstas para futuras versiones:

* Estadísticas avanzadas y porcentaje de posiciones iniciales
* Chat entre jugadores online
* Mejoras gráficas y personalización
* Sistema de logros y recompensas
* Clasificaciones globales avanzadas
* Publicación y distribución comercial del juego

---

## 👨‍💻 Autor

**Fraga Louzan Martin**
Proyecto académico DAM – Desarrollo de Aplicaciones Multiplataforma
Liceo La Paz – Curso 2025/2026


## DEMO 
https://drive.google.com/drive/folders/1UXq7ZkOMpJHGqeiHrDtkGwg2sU_m4SyY?usp=drive_link
