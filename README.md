# 📱 AppPuntoTicket – Aplicación Android con Microservicios

## 🧑‍💻 Integrantes
- Eduardo Salgado
- Genesis Adasme
- Michelle Oyarce

## 📌 Descripción general
AppPuntoTicket es una aplicación Android desarrollada en **Kotlin con Jetpack Compose**, que permite a los usuarios registrarse, iniciar sesión, visualizar eventos, registrarse en ellos y consultar información adicional mediante una **API externa**, todo integrado con **microservicios propios en Spring Boot**.

La aplicación sigue una arquitectura **MVVM**, con persistencia local usando **Room**, consumo de servicios REST mediante **Retrofit**, y soporte para **roles de usuario**.

---

## 🎯 Funcionalidades principales
- Registro de usuarios
- Inicio de sesión
- Visualización de eventos
- Registro a eventos
- Persistencia local de datos (Room)
- Sincronización con backend (CRUD completo)
- Visualización de mapas (Google Maps)
- Consumo de API externa de clima
- Animaciones y validaciones visuales
- Notificaciones (permiso POST_NOTIFICATIONS)

---

## 🧱 Arquitectura
- **Frontend**: Android (Kotlin + Jetpack Compose)
- **Backend**: Spring Boot (Java)
- **Arquitectura**: MVVM
- **Persistencia local**: Room
- **Networking**: Retrofit + OkHttp
- **Base de datos backend**: JPA + H2 / MySQL (según configuración)
- **Túnel público**: Ngrok

---

## 🌐 Endpoints utilizados

### 🔹 Microservicios propios (Spring Boot)

Base URL (https://branchless-tressa-isogeothermic.ngrok-free.dev -> http://localhost:8080)



---


| Método | Endpoint          | Descripción |
| POST   | `/auth/register`  | Registro de usuario |
| POST   | `/auth/login`     | Login de usuario |
| GET    | `/registros`      | Obtener registros |
| POST   | `/registros`      | Crear registro |
| PUT    | `/registros/{id}` | Actualizar registro |
| DELETE | `/registros/{id}` | Eliminar registro |

---

### 🔹 API externa

| API             | Uso |
| OpenWeather API | Obtener información del clima |
| Google Maps API | Mostrar ubicación de eventos |

---

## 🧪 Pruebas unitarias
- Pruebas implementadas en:
  - ViewModel
  - Repository
- Frameworks usados:
  - JUnit
  - MockK
- Cobertura aproximada: **≥ 80% de la lógica**

---

## 📦 APK firmado

- APK firmado incluido en: AVA

