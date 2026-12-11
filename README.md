# Taller práctico: Layouts en Android Studio

Proyecto Android (plantilla *Empty Views Activity*, Kotlin) para el taller de layouts.
La pantalla principal es una **botonera**: cada botón abre la ventana de un ejercicio.

## Avance

| Ejercicio | Layout | Estado |
|---|---|---|
| 1. Tarjeta de perfil | LinearLayout | ✅ Hecho |
| 2. Tarjeta de noticia | RelativeLayout | ⏳ Pendiente |
| 3. Pantalla de login | ConstraintLayout | ⏳ Pendiente |
| 4. Ícono con insignia | FrameLayout | ⏳ Pendiente |
| 5. Calculadora básica | GridLayout | ⏳ Pendiente |

## Cómo abrirlo

1. En Android Studio: **File › Open** y elegir la carpeta del repositorio.
2. Esperar a que Gradle sincronice.
3. Ejecutar la app en un emulador y pulsar **Ejercicio 1 · LinearLayout**.

## Estructura

```
app/src/main/
├── java/com/example/tallerlayouts/
│   ├── MainActivity.kt          # botonera principal
│   └── Ejercicio1Activity.kt    # muestra ejercicio1.xml
└── res/layout/
    ├── activity_main.xml        # botonera
    └── ejercicio1.xml           # tarjeta de perfil (LinearLayout)
```

## Ejercicio 1: LinearLayout — Tarjeta de perfil

**Meta:** tarjeta de perfil con foto, nombre, carrera y botones del mismo ancho.
**Conceptos:** `orientation`, `gravity`, `layout_weight`, `layout_marginTop`, layouts anidados.

Archivo: [`app/src/main/res/layout/ejercicio1.xml`](app/src/main/res/layout/ejercicio1.xml)

### Tareas

1. **Verificar que ambos botones ocupan el mismo ancho.**
   Sí. Los dos botones tienen `android:layout_width="0dp"` y `android:layout_weight="1"`.
   Con ancho 0, el LinearLayout horizontal reparte todo el espacio libre según los pesos,
   y como los pesos son iguales, los botones quedan del mismo ancho.

2. **Cambiar el `layout_weight` del segundo botón a 2. ¿Qué ocurre y por qué?**
   El botón "Mensaje" pasa a ocupar el doble de ancho que "Seguir": la suma de pesos es
   1 + 2 = 3, así que "Seguir" recibe 1/3 del espacio y "Mensaje" 2/3.
   `layout_weight` indica qué proporción del espacio sobrante recibe cada vista; como el
   ancho base es `0dp`, todo el ancho se reparte proporcionalmente a los pesos.
   En el XML final el peso se dejó en 1 para que los tres botones queden iguales (tarea 3).

3. **Agregar un tercer botón "Compartir" que ocupe el mismo espacio que "Seguir".**
   Se agregó `btnCompartir` con `layout_width="0dp"`, `layout_weight="1"` y
   `layout_marginStart="8dp"`. Ahora los tres botones miden lo mismo (1/3 cada uno).

4. **Agregar debajo un TextView con una biografía de tres líneas limitado con `maxLines`.**
   Se agregó `tvBiografia` con `android:maxLines="3"` y `android:ellipsize="end"`:
   si el texto es más largo, se corta en la tercera línea y termina con "…".

Además, la tarjeta se envolvió en un `ScrollView` para que siga siendo usable con el
teléfono en horizontal.

### Captura

_Pendiente: agregar la captura del Ejercicio 1 ejecutándose en el emulador._
