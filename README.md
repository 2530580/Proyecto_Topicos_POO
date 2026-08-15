# Booklyn — Avance (JavaFX)

Aplicación de escritorio en **JavaFX** que simula una red social de lectura
(estilo Goodreads), desarrollada para la actividad de Tópicos de Calidad
para el Diseño de Software. Este avance incluye las 5 pantallas solicitadas,
navegación funcional entre ellas y datos de ejemplo en memoria.

## Pantallas incluidas

1. **Feed principal** (`FeedView`) — actividad reciente de la comunidad.
2. **Perfil de usuario con biblioteca personal** (`PerfilView`) — biblioteca
   agrupada en "Leyendo", "Por leer" y "Leído".
3. **Vista de libro con reseñas** (`LibroDetalleView`).
4. **Formulario para agregar libro y calificación** (`AgregarLibroView`).
5. **Buscador de libros y usuarios** (`BuscadorView`) — filtrado en tiempo real.

## Cómo ejecutar

### Opción A — Con Maven (recomendada)
Requiere tener **Maven** instalado (JavaFX se descarga automáticamente como
dependencia, no necesitas instalar el SDK de JavaFX aparte).

```bash
cd bookapp
mvn clean javafx:run
```

### Opción B — Desde un IDE (IntelliJ / Eclipse / NetBeans)
1. Abre la carpeta `bookapp` como proyecto Maven.
2. Deja que el IDE descargue las dependencias del `pom.xml`.
3. Ejecuta la clase `com.bookapp.Main`.

### Opción C — Sin Maven, con el SDK de JavaFX manual
Si prefieres no usar Maven, descarga el SDK de JavaFX (openjfx.io), compila y
ejecuta apuntando al módulo:

```bash
javac --module-path "RUTA\A\javafx-sdk\lib" --add-modules javafx.controls -d out $(find src -name "*.java")
java --module-path "RUTA\A\javafx-sdk\lib" --add-modules javafx.controls -cp out com.bookapp.Main
```

## Estructura del proyecto

```
bookapp/
  pom.xml
  src/main/java/com/bookapp/
    Main.java                      (arranque de la app JavaFX)
    model/
      Usuario.java
      Libro.java
      Resena.java
      EntradaBiblioteca.java
      ActividadFeed.java
      DataStore.java               (datos en memoria, patrón Singleton)
    ui/
      UIConstants.java             (estilos y componentes compartidos)
      MainView.java                (barra de navegación + intercambio de pantallas)
      FeedView.java                (Pantalla 1)
      PerfilView.java              (Pantalla 2)
      LibroDetalleView.java        (Pantalla 3)
      AgregarLibroView.java        (Pantalla 4)
      BuscadorView.java            (Pantalla 5)
```

## Heurísticas de Nielsen aplicadas

Se cumplen **6 de las 10 heurísticas**:

| # | Heurística | Dónde se aplica |
|---|---|---|
| 1 | **Visibilidad del estado del sistema** | Barra de estado inferior siempre visible con usuario conectado y pantalla actual (`MainView`). Etiqueta "Última actualización: hh:mm:ss" en el Feed (`FeedView`). Contador de resultados en tiempo real en el Buscador (`BuscadorView`). |
| 3 | **Control y libertad del usuario** | Botón "← Volver" en la vista de libro y en el formulario. Botón "Cancelar" que descarta el formulario sin guardar. Botón "← Volver a mi perfil" al visitar el perfil de otra persona (`PerfilView`). |
| 4 | **Consistencia y estándares** | `UIConstants` centraliza colores, tipografías y estilos de botones para que todas las pantallas se vean y comporten igual. La barra de navegación superior es idéntica en las 5 pantallas. |
| 5 | **Prevención de errores** | El formulario de agregar libro valida título, autor y calificación *antes* de guardar; si algo falta, no se envía nada (`AgregarLibroView.guardar()`). |
| 6 | **Reconocer antes que recordar** | La biblioteca del perfil siempre muestra las mismas 3 categorías fijas. El buscador sugiere libros populares cuando el campo está vacío. El formulario llega precargado con el libro si se abrió desde su ficha de detalle. |
| 9 | **Ayudar a reconocer, diagnosticar y recuperarse de errores** | Mensajes de error específicos en rojo junto a cada campo inválido del formulario (ej. "El título es obligatorio."), en vez de un error genérico. |

Adicionalmente se cuida la heurística **#8 (Diseño estético y minimalista)**
evitando texto o controles innecesarios en cada pantalla.

## Datos de ejemplo

La app arranca con 3 usuarios y 5 libros precargados en `DataStore`
(patrón Singleton), simulando una base de datos en memoria. No hay
persistencia real: al cerrar la aplicación se pierden los cambios,
ya que este es solo el avance funcional.
