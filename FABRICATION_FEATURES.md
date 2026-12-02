# Fabrication / Forgery — Feature List

Source: https://falsehoodmc.github.io/ (Fabrication for Fabric, Forgery for Forge). 247 features listed on the page; Fabrication's own meta/config-screen options (Config Screen, Config Command, Atlas Viewer, Dark Mode, Reduced Motion, Limit Runtime Configs, category toggles) are left out.

## How sides are mapped

| This report | Fabrication label | Meaning for ISO |
|---|---|---|
| **Client** | Client Only | `<Feature>Client` (`@ConfigType(CLIENT)`) or client-only mixins |
| **Common** | Server & Client, Server & Client (Client Optional), Server or Client | Logic on the server, but the client needs it too (tooltips, prediction, keybinds, rendering of synced data) |
| **Server** | Server Only | Plain SERVER feature, vanilla clients work |

**ISO** column: an existing ISO feature that touches the same mechanic. It's only a hint from a quick name/code search, not a verified overlap.

---

## Server (161)

### Minor Mechanics

| Feature | Description | ISO |
|---|---|---|
| Spiders Can't Climb While Wet | Wet spiders can't climb. | `BetterClimbable` |

### Mechanics

| Feature | Description | ISO |
|---|---|---|
| Enhanced Moistness | Entities stay "wet" 5s after leaving water; water splash potions wet; lava dries. | |

### Balance

| Feature | Description | ISO |
|---|---|---|
| Disable Storing Thrown Ender Pearls | Pearls forget their owner when unloaded (no stasis chambers). |Non si puo' fare con la gamerule? |
| Mobs Drop Less Metal | Ingot mob drops become nuggets. |Non l'avevo già disattivato con mob_drop_changes?|

### Weird Tweaks

| Feature | Description | ISO |
|---|---|---|
| Source Dependent Invulnerability Frames | I-frames are per damage source. | `AttackSpeedBasedInvincibility` |
| Item Safe Cactus | Cactus doesn't destroy items. | |
