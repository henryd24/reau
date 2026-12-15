# Moverse por Android Auto con el joystick del tablero

English: [joystick-navigation.md](joystick-navigation.md)

Comprobado en el tablero falso (`scripts/emu/`) con Android Auto 18.3 y su diseño nuevo (mapa a pantalla completa, barra de apps en
el borde derecho). Los códigos del joystick en sí **no están confirmados** en la moto para esta versión.

## Usar la rueda, no las flechas

Android Auto 18.3 mueve su foco de forma fiable con la **rueda** (elemento anterior / siguiente). La página de cuatro flechas salta
entre la barra de apps y el contenido en vez de recorrer las apps. En *Ajustes › Joystick*, dejar la página por defecto o volver a ella.

Con la página por defecto, en el modo mapa del tablero:

| Joystick | Hace |
|---|---|
| Derecha | Elemento siguiente (la primera pulsación entra el foco en la barra de apps) |
| Izquierda | Elemento anterior |
| Abajo | Confirmar |
| Atrás (dos veces rápido) | Inicio |

En el modo multimedia del tablero el centro es reproducir/pausar y abajo es el asistente. El centro y arriba del modo mapa son del tablero.

## Elegir una app

1. Pulsar **Derecha** hasta que el anillo quede en el icono de la cuadrícula (los cuatro puntos) de la barra de apps. Waze, Spotify y la cuadrícula entran en ese orden.
2. Pulsar **Abajo** (Confirmar). Se abre la lista de apps con el anillo en **Salir**.
3. Pulsar **Derecha** para recorrer las apps una a una; el anillo deja **Salir** de inmediato.
4. Pulsar **Abajo** sobre la app elegida.

Una app que ya está en la barra (Waze, Spotify) solo necesita los pasos 1 y 4.

## Cuidado con Salir

**Salir** es el primer elemento de la lista y recibe el foco al abrirla. Un Confirmar que caiga ahí cierra Android Auto. REau rechaza
una salida que llega a menos de 2 segundos de un Confirmar del joystick, pero no hay que pulsar Abajo dos veces seguidas en la lista.

## Lo que no está cubierto

- El preset *Pasar de app en app* no se probó en 18.3.
- No hay acción de zoom: REau no envía ninguna tecla de zoom a Android Auto.
- Google Maps en Android Auto navega solo en auto; no tiene modo bicicleta.
