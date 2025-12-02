# 🔐 Proyecto 7 – Validador de Passwords

## 📌 Descripción
Este proyecto consiste en un programa en Java que permite validar la seguridad de una contraseña introducida por el usuario. El sistema analiza diferentes criterios (longitud, uso de mayúsculas, minúsculas, números y caracteres especiales) y determina si la contraseña es **segura, aceptable o débil**.

---

## 🧱 Funcionalidades
- Solicita al usuario una contraseña desde consola.  
- Evalúa si cumple con los siguientes criterios:
  - Longitud mínima de 8 caracteres.  
  - Al menos una letra mayúscula.  
  - Al menos una letra minúscula.  
  - Al menos un número.  
  - Al menos un carácter especial (`!@#$%^&*()-+?¿=~[]{}<>;:,._`).  
- Muestra un informe detallado de la validación.  
- Clasifica la contraseña como:
  - **Segura** ✅ (cumple todos los criterios).  
  - **Aceptable** ⚠️ (cumple 3 o más criterios).  
  - **Débil** ❌ (cumple menos de 3 criterios).  
- Permite validar múltiples contraseñas en una misma ejecución.  

---

## 🧠 Aprendizajes
- Uso de **condiciones múltiples** y validaciones.  
- Manejo de **bucles y métodos auxiliares** para modularizar el código.  
- Aplicación de **caracteres especiales y funciones de la clase `Character`** (`isUpperCase`, `isLowerCase`, `isDigit`).  
- Diseño de un flujo interactivo con repetición controlada por el usuario.  

---

## ▶️ Ejemplo de ejecución
```
----------Validador de Passwords----------
Introduce una password para validarla: Hola123!

Resultados de la validación:
Contiene al menos una letra mayúscula: Sí
Contiene al menos una letra minúscula: Sí
Contiene al menos un número: Sí
Longitud mínima de 8 caracteres: No
Contiene al menos un carácter especial: No

La contraseña es aceptable.
¿Desea validar otra password? (s/n): s
```

---

## 📌 Próximos pasos
- Mostrar qué criterios faltan cuando la contraseña es débil.  
- Añadir un sistema de puntuación (ej. 3/5).  
- Integrar con el **Generador de Contraseñas (Proyecto 2)** para sugerir contraseñas seguras.  
- Guardar contraseñas válidas en un archivo `.txt` (opcional).  
- Usar **expresiones regulares** para simplificar la validación.  

---
