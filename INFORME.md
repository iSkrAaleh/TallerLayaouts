# Informe: Taller práctico de Layouts en Android Studio

**Estudiante:** Alex Serrano · **Carrera:** Computación, UTPL
**Proyecto:** Clasesita2Android (Kotlin, paquete `com.example.clasesita2android`)
**Fecha:** 11 de diciembre de 2026

## 1. Objetivo

Investigar y aplicar los principales layouts de Android (LinearLayout, RelativeLayout, ConstraintLayout, FrameLayout y GridLayout) para construir interfaces funcionales, ordenadas y adaptables. Tal como pide el taller, se usó el proyecto desarrollado en clases y a cada ejercicio se le asignó una ventana desde la botonera principal.

## 2. Estructura del proyecto

La pantalla principal (`activity_main.xml` / `MainActivity.kt`) conserva los botones de clase (Home, Perfil, Ajustes) y suma cinco botones nuevos, uno por ejercicio. La botonera se colocó dentro de un `ScrollView` para que todos los botones quepan en cualquier pantalla.

| Botón | Activity | Layout |
|---|---|---|
| Ejercicio 1 · LinearLayout | `Ejercicio1Activity.kt` | `ejercicio1.xml` |
| Ejercicio 2 · RelativeLayout | `Ejercicio2Activity.kt` | `ejercicio2.xml` |
| Ejercicio 3 · ConstraintLayout | `Ejercicio3Activity.kt` | `ejercicio3.xml` |
| Ejercicio 4 · FrameLayout | `Ejercicio4Activity.kt` | `ejercicio4.xml` |
| Ejercicio 5 · GridLayout | `Ejercicio5Activity.kt` | `ejercicio5.xml` |

Cada ventana tiene un botón **Regresar** que vuelve a la botonera, igual que las ventanas hechas en clase. Los textos están en `strings.xml` y cada activity está registrada en `AndroidManifest.xml`.

**Código de la botonera** (`MainActivity.kt`): cada botón abre su ventana con un `Intent`.
![Código de la botonera](capturas/codigo_botonera.png)

## 3. Ejercicios resueltos

### Ejercicio 1: LinearLayout (tarjeta de perfil)
Un `LinearLayout` vertical centrado con foto, nombre y carrera, y una fila horizontal anidada de botones.
- **Tarea 1:** los botones usan `layout_width="0dp"` y `layout_weight="1"`, así que ocupan el mismo ancho.
- **Tarea 2:** se probó `layout_weight="2"` en "Mensaje" (ver la reflexión en la sección 5).
- **Tarea 3:** se agregó el botón "Compartir" con el mismo peso (1) que "Seguir".
- **Tarea 4:** se agregó una biografía con `android:maxLines="3"` y `ellipsize="end"`, que muestra "..." si el texto no cabe.

**Código** (`ejercicio1.xml`): fila de botones con `0dp` + `layout_weight` y biografía con `maxLines`.
![Código ejercicio 1](capturas/codigo_ejercicio1.png)

### Ejercicio 2: RelativeLayout (tarjeta de noticia)
Imagen a la izquierda, título y fecha a su derecha (`layout_toEndOf`, `layout_below`) y el botón "Leer más" al final (`layout_alignParentEnd`).
- **Tarea 1:** se agregó `tvAutor` debajo de la fecha con `layout_below="@id/tvFecha"`.
- **Tarea 2:** "Leer más" usa `layout_alignBottom="@id/imgNoticia"`. Se le quitó el `layout_below` para que las dos reglas no choquen. La fecha y el autor usan `layout_toStartOf="@id/btnLeer"` para no quedar debajo del botón, y el título se limita con `toEndOf` + `alignParentEnd` para que no se desborde.
- **Tarea 3:** reflexión sobre el id de la imagen (sección 5).

**Código** (`ejercicio2.xml`): reglas `layout_below`, `toEndOf`, `toStartOf` y `alignBottom`.
![Código ejercicio 2](capturas/codigo_ejercicio2.png)

### Ejercicio 3: ConstraintLayout (pantalla de login)
Título, correo, contraseña, botones y enlace de registro centrados con restricciones y anchos `0dp` (match constraint).
- **Tarea 1:** en horizontal la pantalla original se cortaba. Se bajó el margen superior de 64dp a 32dp y se envolvió en un `ScrollView`; ahora se puede usar en horizontal.
- **Tarea 2:** se agregó el `CheckBox` "Recordarme" entre la contraseña y los botones, y los botones ahora se restringen a él (`constraintTop_toBottomOf="@id/cbRecordarme"`).
- **Tarea 3:** una `Guideline` vertical al 50 % divide la pantalla. "Ingresar" va de `parent` a la guía y "Cancelar" de la guía a `parent`, así quedan lado a lado con el mismo ancho. "Ingresar" valida los campos y muestra un saludo; "Cancelar" los limpia.
- **Tarea 4:** reflexión sobre quitar una restricción (sección 5).

**Código** (`ejercicio3.xml`): CheckBox, `Guideline` al 50 % y botones restringidos a ella.
![Código ejercicio 3](capturas/codigo_ejercicio3.png)

**Código** (`Ejercicio3Activity.kt`): validación de "Ingresar" y limpieza de "Cancelar".
![Código Ejercicio3Activity](capturas/codigo_ejercicio3_activity.png)

### Ejercicio 4: FrameLayout (ícono con insignia)
- **Tarea 1:** la insignia roja "3" se movió a la esquina inferior derecha con `layout_gravity="bottom|end"`.
- **Tarea 2:** se agregó un segundo ejemplo con el orden invertido (insignia primero, imagen después) para ver qué vista queda al frente (sección 5).
- **Tarea 3:** un banner de 160dp con una imagen de fondo (`scaleType="centerCrop"`) y el texto "Bienvenido UTPL" centrado encima (`layout_gravity="center"`).

**Código** (`ejercicio4.xml`): insignia con `layout_gravity="bottom|end"` y banner con texto centrado.
![Código ejercicio 4](capturas/codigo_ejercicio4.png)

### Ejercicio 5: GridLayout (calculadora)
Un `GridLayout` de `columnCount="4"` donde cada tecla usa `layout_width="0dp"` y `layout_columnWeight="1"`.
- **Tarea 1:** teclado completo: filas 7-9, 4-6, 1-3, 0 y las teclas C, =, +, -, ×, ÷. Se agregaron "." y "⌫" para completar la cuadrícula de 4 × 5.
- **Tarea 2:** el botón "=" ocupa dos columnas con `layout_columnSpan="2"` y `layout_columnWeight="2"` (lo mismo que el "0").
- **Tarea 3:** encima del teclado hay un `TextView` de pantalla con `gravity="end"` y `textSize="40sp"`. La calculadora funciona: opera de izquierda a derecha y muestra "Error" al dividir entre 0.

**Código** (`ejercicio5.xml`): pantalla con `gravity="end"`, `columnCount="4"`, `columnWeight` y `columnSpan`.
![Código ejercicio 5](capturas/codigo_ejercicio5.png)

**Código** (`Ejercicio5Activity.kt`): operación con `when` y "Error" al dividir entre 0.
![Código Ejercicio5Activity](capturas/codigo_ejercicio5_activity.png)

## 4. Preguntas de verificación

1. **¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?**
   Permite construir pantallas complejas con una jerarquía plana: todas las vistas cuelgan de un solo padre y se ubican con restricciones. Así hay menos niveles que medir y dibujar, la pantalla carga más rápido y se adapta mejor a distintos tamaños (guías, porcentajes, cadenas).

2. **¿Para qué sirve usar 0dp junto con layout_weight?**
   Con `0dp` la vista no reserva un tamaño propio y el espacio disponible se reparte solo según los pesos. Así se logran proporciones exactas (por ejemplo, tres botones iguales) y se evita que Android mida la vista dos veces.

3. **¿Cuál es la diferencia entre gravity y layout_gravity?**
   `gravity` alinea el **contenido** dentro de la vista (por ejemplo, el texto dentro de un TextView). `layout_gravity` alinea la **vista misma** dentro de su padre (por ejemplo, la insignia en la esquina del FrameLayout).

4. **¿Por qué se recomienda usar dp para medidas y sp para texto?**
   `dp` (píxeles independientes de la densidad) hace que las vistas midan lo mismo físicamente en pantallas de distinta densidad. `sp` funciona igual, pero además respeta el tamaño de letra que el usuario elige en la configuración del teléfono, lo cual es importante para la accesibilidad.

5. **¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
   Cada nivel extra obliga a Android a medir y dibujar más veces (sobre todo con pesos anidados), lo que hace la interfaz más lenta y el XML más difícil de mantener. Se evita usando ConstraintLayout para jerarquías planas, eligiendo el layout adecuado para cada caso y revisando la jerarquía con el Layout Inspector.

## 5. Reflexiones de las tareas

- **Ejercicio 1, peso 2:** al poner `layout_weight="2"` en "Mensaje" (con solo "Seguir" y "Mensaje"), "Mensaje" ocupa 2/3 del ancho y "Seguir" 1/3. El espacio sobrante se reparte en proporción a los pesos: 2 / (1 + 2) y 1 / (1 + 2). En la versión final se dejó en 1 para cumplir la tarea 3.
- **Ejercicio 2, quitar el id de la imagen:** en un RelativeLayout cada vista se ubica en relación con otra mediante su id. Si se elimina el id, `layout_toEndOf="@id/imgNoticia"` y `layout_alignBottom="@id/imgNoticia"` ya no tienen a quién referirse: el proyecto no compila porque el recurso no existe. Si además se borran esas referencias, todas las vistas se apilan en la esquina superior izquierda, encima de la imagen.
- **Ejercicio 3, quitar una restricción horizontal:** si a `tvTitulo` se le quita `constraintEnd_toEndOf`, solo queda anclado al borde izquierdo y deja de estar centrado. Si se quitan las dos restricciones horizontales, el editor muestra "missing constraints" y en el emulador la vista salta a x = 0, porque ConstraintLayout no sabe dónde ponerla.
- **Ejercicio 4, orden de las vistas:** FrameLayout dibuja sus hijos en el orden del XML, así que la última vista queda al frente. Con la insignia primero y la imagen después, la imagen tapa la insignia. (Una vista con elevación, como un botón de Material, puede quedar al frente aunque vaya antes.)

## 6. Capturas

> Las capturas de ejecución se tomaron en el emulador (Medium Phone, API 37). Las capturas de código están junto a cada ejercicio en la sección 3.

- **Botonera principal**
  ![Botonera](capturas/botonera.png)
- **Ejercicio 1: LinearLayout**
  ![Ejercicio 1](capturas/ejercicio1.png)
- **Ejercicio 1, prueba con peso 2** (opcional)
  ![Ejercicio 1 con peso 2](capturas/ejercicio1_peso2.png)
- **Ejercicio 2: RelativeLayout**
  ![Ejercicio 2](capturas/ejercicio2.png)
- **Ejercicio 3: ConstraintLayout (vertical)**
  ![Ejercicio 3 vertical](capturas/ejercicio3.png)
- **Ejercicio 3: ConstraintLayout (horizontal)**
  ![Ejercicio 3 horizontal](capturas/ejercicio3_horizontal.png)
- **Ejercicio 4: FrameLayout**
  ![Ejercicio 4](capturas/ejercicio4.png)
- **Ejercicio 5: GridLayout**
  ![Ejercicio 5](capturas/ejercicio5.png)

## 7. Conclusiones y recomendaciones

**Conclusiones**
- Cada layout resuelve un tipo de problema: LinearLayout para apilar y repartir espacio, RelativeLayout para relaciones simples entre vistas, ConstraintLayout para pantallas complejas y adaptables, FrameLayout para superponer y GridLayout para cuadrículas.
- `0dp` junto con pesos (`layout_weight`, `layout_columnWeight`) o restricciones es la forma más fiable de lograr proporciones exactas en cualquier tamaño de pantalla.
- Los ids son la base de RelativeLayout y ConstraintLayout: si una referencia se rompe, todo el diseño se desordena.
- Integrar los ejercicios en el proyecto de clase con una botonera ayudó a practicar también la navegación entre activities con `Intent`.

**Recomendaciones**
- Preferir ConstraintLayout en pantallas nuevas para mantener una jerarquía plana.
- Probar siempre en vertical y horizontal, y usar `ScrollView` cuando el contenido pueda no caber.
- Usar `dp` para medidas, `sp` para texto y guardar los textos en `strings.xml`.
- Revisar los avisos del editor de diseño (por ejemplo, "missing constraints") antes de ejecutar.
