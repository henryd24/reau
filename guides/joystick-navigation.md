# Moving around Android Auto with the dash joystick

Español: [joystick-navigation.es.md](joystick-navigation.es.md)

Checked on the fake dash (`scripts/emu/`) with Android Auto 18.3 and its new layout (full-screen map, app bar on the right edge).
The joystick codes themselves are **unconfirmed** on the bike for this version.

## Use the wheel, not the arrows

Android Auto 18.3 moves its focus reliably with the **wheel** (previous / next item). The four-arrows page jumps between the app
bar and the content instead of walking through the apps. In *Settings › Joystick*, keep the default page, or go back to it.

With the default page, in the dash's map mode:

| Joystick | Does |
|---|---|
| Right | Next item (the focus enters the app bar on the first press) |
| Left | Previous item |
| Down | Confirm |
| Back (twice quickly) | Home |

In the dash's media mode the middle is play/pause and down is the assistant. The middle and up of the map mode belong to the dash.

## Choose an app

1. Press **Right** until the ring sits on the grid icon (the four dots) of the app bar. Waze, Spotify and the grid come in that order.
2. Press **Down** (Confirm). The list of apps opens with the ring on **Exit**.
3. Press **Right** to walk through the apps one by one; the ring leaves **Exit** at once.
4. Press **Down** on the app you want.

An app already on the bar (Waze, Spotify) needs only steps 1 and 4.

## Careful with Exit

**Exit** is the first item of the list and takes the focus when the list opens. A Confirm that lands on it closes Android Auto. REau
refuses an Exit that comes within 2 seconds of a joystick Confirm, but do not press Down twice in a row on the list.

## What is not covered

- The preset *Go from app to app* was not tried on 18.3.
- There is no zoom action: Android Auto gets no zoom key from REau.
- Google Maps in Android Auto navigates by car only; there is no bicycle mode.
