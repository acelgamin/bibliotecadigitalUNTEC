# Proyecto: Biblioteca Digital UNTEC 📚

Este proyecto es una aplicación web dinámica desarrollada en **Java EE** para la gestión de libros, utilizando el patrón de diseño **MVC** (Modelo-Vista-Controlador).

## 🚀 Tecnologías Utilizadas
* **Lenguaje:** Java 17
* **Servidor de Aplicaciones:** Apache Tomcat 10.0
* **Base de Datos:** H2 Database (Modo embebido)
* **Tecnologías Web:** JSP, Servlets, JSTL, HTML5, CSS3
* **Persistencia:** JDBC con patrón DAO y Singleton

## 📋 Requerimientos Implementados
* **MVC:** Separación de lógica en paquetes `model`, `view` y `controller`.
* **Seguridad:** Login de usuario con gestión de **HttpSession**.
* **Capa de Datos:** Implementación de **DAO** para el CRUD de libros.
* **Vistas Dinámicas:** Uso de etiquetas **JSTL** (`c:forEach`) para mostrar el catálogo.
* **Despliegue:** Proyecto listo para ser exportado como archivo **.WAR**.

## 🛠️ Instrucciones de Instalación
1. Importar el proyecto en **Eclipse IDE**.
2. Asegurarse de que el servidor **Tomcat 10** esté configurado.
3. El proyecto incluye las librerías necesarias en `WEB-INF/lib` (H2 y JSTL).
4. Ejecutar el archivo `index.jsp` en el servidor.

## 🔑 Credenciales de Acceso
* **Usuario:** admin
* **Contraseña:** 1234
