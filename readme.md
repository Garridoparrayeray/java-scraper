# 🚀 Web Scraper Java

![alt text](image.png)

- [🚀 Web Scraper Java](#-web-scraper-java)
  - [Descripción del Proyecto](#descripción-del-proyecto)
  - [Funcionalidad de `Scraper.java`](#funcionalidad-de-scraperjava)
  - [Ejecutar el proyecto en local (Recomendado)](#ejecutar-el-proyecto-en-local-recomendado)
    - [Requisitos Previos](#requisitos-previos)
    - [Compilar el Proyecto](#compilar-el-proyecto)
    - [Ejecutar el Scraper](#ejecutar-el-scraper)
  - [Cómo Ejecutar el Proyecto (Entorno de Desarrollo) con DOCKER](#cómo-ejecutar-el-proyecto-entorno-de-desarrollo-con-docker)
    - [1. Construir y Levantar el Contenedor](#1-construir-y-levantar-el-contenedor)
    - [2. Ejecutar y Probar el Código](#2-ejecutar-y-probar-el-código)
  - [Resultado](#resultado)
- [🎯 TAREA: El Scraper del Mundo Real](#-tarea-el-scraper-del-mundo-real)
  - [Fase A: Entendiendo la Complejidad Real](#fase-a-entendiendo-la-complejidad-real)
  - [Fase B: Adaptando `Scraper.java` para Internet](#fase-b-adaptando-scraperjava-para-internet)


## Descripción del Proyecto

Este proyecto es una aplicación Java simple diseñada para extraer datos de una página web estática (`index.html`) y sentar las bases de la **Recopilación de Datos** para sistemas de IA. Utiliza la biblioteca `Jsoup` para analizar el contenido HTML, extraer información específica de productos (título y precio), limpiar los datos y guardarlos en un archivo CSV estructurado.

El proyecto está contenedorizado usando Docker, lo que permite un entorno de desarrollo y ejecución consistente.

## Funcionalidad de `Scraper.java`

El archivo principal `Scraper.java` realiza las siguientes acciones:

1. **Carga del HTML:** Lee y analiza un archivo local llamado `index.html`.
2. **Selección de Elementos:** Busca en el documento todos los elementos que tienen la clase CSS `producto`.
3. **Extracción de Datos:** Para cada producto encontrado, extrae el **título** y el **precio**.
4. **Limpieza de Datos:** Procesa el texto del precio para hacerlo apto para formatos numéricos (elimina símbolos y reemplaza comas por puntos).
5. **Generación de CSV:** Construye una cadena de texto en formato CSV con las cabeceras `Titulo;Precio_Euros`.
6. **Guardado de Archivo:** Escribe los datos estructurados en un nuevo archivo llamado `productos_limpios.csv` en el directorio raíz del proyecto.


## Ejecutar el proyecto en local (Recomendado)

### Requisitos Previos
- Instala la siguiente extensión, si no la tienes ya instalada:

![alt text](image-1.png)

- Asegúrate de tener Java 25 instalado en tu máquina local. Puedes descargarlo desde: https://www.oracle.com/java/technologies/javase/jdk25-archive-downloads.html

- Instala maven en tu máquina local siguiendo las instrucciones oficiales: https://maven.apache.org/install.html
  - 1. Agrega la carpeta de maven a Archivos de Programa
  - 2. Configura las variables de entorno `PATH` para que apunten a la carpeta de maven bin.
  - 3. Reinicia VS Code para que reconozca las nuevas variables de entorno.
  
### Compilar el Proyecto

- Abre una terminal en la carpeta raíz del proyecto y ejecuta el siguiente comando para compilar el proyecto y que maven descargue las dependencias necesarias:

```bash
mvn compile
```

### Ejecutar el Scraper

Gracias a a la extensión de Java para VS Code, puedes ejecutar/debuggear el archivo `Scraper.java` directamente desde el editor
![alt text](image-2.png)

## Cómo Ejecutar el Proyecto (Entorno de Desarrollo) con DOCKER

Para ejecutar la aplicación, es necesario tener Docker instalado. El proceso se realiza en dos pasos principales:

### 1. Construir y Levantar el Contenedor

Este comando construye la imagen de Docker y mantiene el entorno Java/Maven en ejecución en segundo plano (`-d`) para que puedas trabajar e iterar.

```bash
docker-compose up --build -d

```

### 2. Ejecutar y Probar el Código

Una vez que el contenedor (`java-scraper-dev`) esté en funcionamiento, usa estos comandos para entrar y ejecutar tu aplicación.

1. **Entrar al Contenedor:**
```bash
docker exec -it java-scraper-dev bash

```


2. **Ejecutar el Script de Scraper:**
*Este script compila (`mvn compile`) y ejecuta (`mvn exec:java`) tu código Java en un solo paso rápido.*
```bash
./run.sh

```


## Resultado

Después de ejecutar el script, se creará un archivo llamado `productos_limpios.csv` en el directorio del proyecto (gracias al mapeo de volumen de Docker). Este archivo contendrá los datos **estructurados** extraídos del `index.html` **no estructurado**.

---

# 🎯 TAREA: El Scraper del Mundo Real

El objetivo principal del *scraping* en la **Recopilación de Datos** (Sección 4.3) es obtener la información que la IA necesita. En la práctica, las páginas web reales son más complejas que nuestro `index.html`.

La tarea es extrear la información de esta pagina web, que libros hay y cuales son los precios, no te limites a una sola página, haz un scraper que recorra todas las páginas del sitio web.

https://books.toscrape.com/


## Fase A: Entendiendo la Complejidad Real

Ahora que el `Scraper.java` funciona, tu reto es adaptarlo para extraer datos de una página real de internet.

**⚠️ Advertencia Importante:**

Las páginas web modernas pueden ser complicadas de "scrapear" por varias razones:

1. **Bloqueo:** El sitio web puede detectar que eres un bot (por el User-Agent de Java) y bloquear la conexión.
2. **JavaScript:** Gran parte del contenido (como los precios) puede cargarse dinámicamente con JavaScript, y Jsoup (por defecto) solo lee el HTML inicial.
3. **Selectores Variables:** Las clases CSS (`.titulo-producto`, `.precio`) pueden cambiar con frecuencia.

## Fase B: Adaptando `Scraper.java` para Internet

Modifica tu archivo `Scraper.java` para que, en lugar de leer el `index.html` local, se conecte a una URL externa.

* **Pista de Jsoup:** Para conectarte a una URL, debes reemplazar la línea:
```java
File input = new File("index.html");
Document doc = Jsoup.parse(input, "UTF-8", "");

```

...por un comando de conexión y *fetch*:
```java
Document doc = Jsoup.connect("URL_DE_LA_PÁGINA").get();

```
