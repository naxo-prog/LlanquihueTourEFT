![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Evaluación Final Transversal – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto

- **Nombre completo:** Ignacio Navarrete
- **Sección:** (Escribe aquí tu sección)
- **Carrera:** Analista En Programacion
- **Sede:** Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la Evaluación Final Transversal de la asignatura **Desarrollo Orientado a Objetos I**.

El sistema desarrollado corresponde a una agencia de turismo llamada **Llanquihue Tour**, cuyo objetivo es administrar información de clientes, guías turísticos y tours disponibles en la Región de Los Lagos.

El proyecto fue desarrollado utilizando Programación Orientada a Objetos en Java, aplicando principios como encapsulamiento, herencia, composición, polimorfismo, interfaces y excepciones personalizadas. Además, el sistema carga información desde un archivo de texto y permite buscar y filtrar tours.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src
├── app          # Clase principal Main
├── model        # Clases Persona, Cliente, Guia y Tour
├── service      # Administración de tours
├── data         # Lectura de archivos de texto
├── utils        # Validación del RUT
├── interfaces   # Interfaz Registrable
└── exceptions   # Excepción RutInvalidoException
```

---

## ⚙️ Funcionalidades implementadas

- Registro de clientes y guías turísticos.
- Validación del RUT mediante una excepción personalizada.
- Carga de tours desde un archivo de texto.
- Visualización de todos los tours disponibles.
- Búsqueda de un tour por nombre.
- Filtrado de tours por precio.
- Uso de listas polimórficas mediante la interfaz `Registrable`.
- Uso del operador `instanceof`.

---

## 💻 Tecnologías utilizadas

- Java
- IntelliJ IDEA
- Maven
- Git
- GitHub

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/TU-USUARIO/LlanquihueTour.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Espera que Maven descargue las dependencias del proyecto.

4. Verifica que el archivo `tours.txt` se encuentre en:

```
src/main/resources
```

5. Ejecuta la clase:

```
app.Main
```

---

**Repositorio GitHub:** (Pega aquí el enlace cuando lo subas)

**Fecha de entrega:** (Completa la fecha)

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal EFT