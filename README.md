![Home](.github/images/home.jpg)
![Gamepad](.github/images/gamepad.jpg)

# Terraria Controller

Use your phone as a wireless gamepad to play Terraria on your tablet.

Playing Terraria on a tablet with touch controls? Yeah, good luck placing tiles while a slime is chewing your face. This app turns your phone into a dedicated Bluetooth controller with a joystick for moving, a D-pad for precise cursor aim, and buttons for everything you need — Jump, Grapple, Heal, Inventory, the works. No extra hardware, no lag, just connect over Bluetooth and play.

**How it works**: Your phone pretends to be a Bluetooth keyboard + mouse. Terraria on the tablet sees normal keyboard/mouse input — no mods, no root, no setup on the tablet side. Just pair and go.

## Features

- **Wireless over Bluetooth** — no cables, no apps needed on the tablet, just standard Bluetooth pairing
- **Movement Joystick** — 8-directional WASD with dead zone so you don't accidentally walk off cliffs
- **Cursor D-pad** — 8-directional mouse aim that snaps to directions, perfect for placing tiles block-by-block
- **Use Toggle** — lock left-click ON, aim with the D-pad, place a whole row of tiles, toggle off. No more finger gymnastics
- **Tap Button** — quick press-and-hold left-click for swinging your sword or using items
- **Item Scroll** — cycle through your hotbar without opening inventory
- **All the buttons you need**:

| Button | Key/Action | Purpose |
|--------|-----------|---------|
| Jump | Space | Jump |
| Tap | Left Click (hold) | Quick use / attack |
| Use | Left Click (toggle) | Lock left-click for continuous tile placement |
| Grapple | E | Grappling hook |
| Inventory | Escape | Open/close inventory |
| Heal | H | Quick heal |
| Mana | J | Quick mana |
| Mount | R | Mount/dismount |
| Buff | B | Quick buff |
| Map | M | Toggle map |
| Zoom +/- | =/- | Zoom in/out |

- **Stays connected** — runs in the background, doesn't drop when your phone screen dims
- **60 FPS input** — reports sent 60 times per second, feels responsive

## What You Need

- An **Android phone** (Android 11 or newer) — this is your controller
- A **tablet, PC, or any device** running Terraria — this is what you play on
- Both devices need **Bluetooth**

> Most modern phones support Bluetooth HID. If yours doesn't, the app will fail to register — it's a hardware/ROM limitation, not a bug.

## Getting Started

1. **Pair your devices** — Open Bluetooth settings on your phone, pair it with your tablet
2. **Install the app** on your phone — build from source or grab the APK
3. **Open the app** — grant Bluetooth permissions when asked
4. **Tap your tablet** in the device list to connect
5. **Open Terraria** on the tablet and start playing with your new controller

## Controller Layout

```
┌─────────────────────────────────────────────────────────────────┐
│                                                                 │
│   [▲] [▼]                              [Inv] [Map]              │
│                          [Mount]                                │
│  ┌─────────┐                           [Heal] [Mana]           │
│  │         │             [Buff]                                 │
│  │ Joystick│                        ┌─────────┐                 │
│  │ (WASD)  │            [-] [+]     │  D-pad  │ [Grapple]      │
│  │         │                        │ (Cursor)│ [Use]           │
│  └─────────┘                        └─────────┘ [Tap]          │
│                                                  [Jump]         │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
 Left hand                Center              Right hand
```

**Left zone**: WASD joystick for character movement + item scroll buttons (▲/▼)

**Center zone**: Mount, Buff, Zoom in/out

**Right zone**: Inventory, Map, Heal, Mana (top), Cursor D-pad with Grapple, Use (toggle), Tap (press), Jump (bottom)

## Building from Source

```bash
# Clone the repository
git clone https://github.com/omegaui/TerrariaController.git
cd TerrariaController

# Build debug APK
./gradlew assembleDebug

# The APK will be at:
# app/build/outputs/apk/debug/app-debug.apk
```

**Requirements**: Android Studio or JDK 11+ with the Android SDK (compile SDK 36, Gradle 9.1).

## Tips

- **Placing tiles/walls** — tap "Use" to lock left-click on, then aim with the D-pad. Tap "Use" again when you're done. Way easier than trying to hold and aim at the same time.
- **Combat** — use "Tap" (press and hold) for swinging your sword or shooting. Release to stop.
- **Switching items** — hit the ▲/▼ scroll buttons on the left to cycle your hotbar.
- **Buttons are mapped to Terraria's default PC keybinds.** If you've remapped keys in Terraria, the controller will still send the original defaults.
- **Pair first, connect second** — you need to pair your phone with the tablet in system Bluetooth settings before the app can connect.

## How It Works (for nerds)

The app uses Android's `BluetoothHidDevice` API to register as a standard Bluetooth keyboard + mouse combo device. No special drivers or apps needed on the receiving end — if it accepts a Bluetooth keyboard, it'll work.

- **Keyboard reports**: WASD keys, Space, Escape, E, H, J, R, B, M, +/-
- **Mouse reports**: left-click button, cursor X/Y movement, scroll wheel

A background service keeps the Bluetooth connection alive, and a 60 Hz loop sends input reports matching your joystick/button state.

## License

MIT
