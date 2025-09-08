==============================LA CASA EMBRUJADA========================================


Este es un reto especial por Halloween.
Te encuentras explorando una mansión abandonada llena de habitaciones.
En cada habitación tendrás que resolver un acertijo para poder avanzar a la siguiente.
Tu misión es encontrar la habitación de los dulces.

Se trata de implementar un juego interactivo de preguntas y respuestas por terminal.
(Tienes total libertad para ser creativo con los textos).

🏠 Casa:

La mansión se corresponde con una estructura cuadrada 4 × 4 que deberás modelar.
Las habitaciones de puerta y dulces no tienen enigma.

(16 habitaciones, siendo una de entrada y otra donde están los dulces).
Esta podría ser una representación:

⬛⬛⬛⬛
⬛⬛⬛⬛
⬛⬛⬛⬛
🚪⬛⬛🍬
👻

❓ Enigmas:

Cada habitación propone un enigma aleatorio que deberás responder con texto.
Si no lo aciertas no podrás desplazarte.

🧭 Movimiento:

Si resuelves el enigma se te preguntará a dónde quieres desplazarte.
(Ejemplo: norte/sur/este/oeste. Sólo deben proporcionarse las opciones posibles).

🚪 Salida:

Sales de la casa si encuentras la habitación de los dulces.

👻 (Bonus) Fantasmas:

Existe un 10% de probabilidad de que en una habitación aparezca un fantasma y tengas que responder dos preguntas para salir de ella.


1. 📐 Modelado de la mansión

Representar la mansión como una matriz 4x4 (lista de listas en Python, por ejemplo).
Cada celda = una habitación.
Habitación especial:
Entrada 🚪 (posición aleatoria).
Dulces 🍬 (posición aleatoria distinta a la entrada).
Otras habitaciones con enigmas.

2. ❓ Enigmas

Preparar una lista de acertijos con sus respuestas.
En cada habitación (excepto entrada y dulces):
Se elige un enigma aleatorio.
El jugador escribe su respuesta → se compara con la correcta.
Si falla → no puede moverse.

3. 🧭 Movimiento del jugador

El jugador tiene una posición (x, y) en la mansión.
Según su ubicación, sólo se le deben mostrar direcciones válidas (ejemplo: si está en (0,0), no puede ir más al norte ni al oeste).
Entrada de usuario: norte/sur/este/oeste → actualiza posición.

4. 👻 Eventos especiales (fantasmas)

Cada vez que entres a una habitación hay un 10% de probabilidad de que aparezca un fantasma.
Si aparece, el jugador debe resolver dos enigmas seguidos para poder moverse.

5. 🎯 Condición de victoria

El juego termina cuando la posición del jugador = posición de los dulces.
Mensaje de victoria y salida del juego.

6. 🔄 Bucle principal del juego

El juego sigue este ciclo:
Mostrar posición actual.
Lanzar enigma (si aplica).
Revisar si hay fantasma (probabilidad 10%).
Preguntar movimiento (norte/sur/este/oeste).
Actualizar posición.
Verificar si encontró los dulces.