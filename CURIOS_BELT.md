# Belt slot via Curios

Decisions about adding a "belt" slot where the player can keep a Pouch, a Bundle and (maybe) a Lantern.
Not started yet: this is the plan to pick up later.

## Decisions

### No custom inventory compartment
A belt slot built in ISO (new compartment in `Inventory`) was considered and **dropped**. The costs were
too high for a single slot: new save/load slot range, hardcoded indices in `InventoryMenu.quickMoveStack`,
the creative inventory placing slots by index, `getContainerSize` changing from 41 for other mods, and a
custom packet to sync the slot to tracking players (needed for rendering and dynamic lights).

**Curios** (TheIllusiveC4) is used instead, as an **optional** dependency. Accessories (wisp-forest) has a
Curios compatibility layer, so it should mostly work there too (not verified).

### Allowed items
| Item | Status |
|---|---|
| ISO Pouch | Yes |
| Bundle | Yes (mods update/release bundles in 1.21.1) |
| Lantern / Soul Lantern | **To verify**: only useful if the Dynamic Lights mod reads Curios slots |
| Compass / Recovery Compass / Clock | **No**: no GPS for the player, and Item and Block Info HUD already covers it |
| Totems, tools, weapons | **No**: the belt must not become a 10th hotbar slot or a combat power boost |

### Rejected
- **Belt key** (open the Pouch / use the belt item with a dedicated key): not worth it. Curios already has
  its own key to open the Curios inventory, that's enough.
- **Custom HUD info** from belt items (compass, clock): see above.

## Plan (in order)

### 1. Curios integration for `DeathInventoryPenalty` — do first
Worth it on its own, as Curios is a widely used mod, independently of the belt slot.

- Add Curios as `compileOnly` (+ `localRuntime` to test) in `build.gradle`.
- Subscribe to ISO's own `DeathPenaltyEvent` from a Curios compat class, loaded only if
  `ModList.get().isLoaded("curios")` (keep every Curios class reference out of classes loaded without it).
- `DeathPenaltyEvent.addItemList` takes a `List<ItemStack>`, while Curios stores stacks in its stack
  handlers: pass a `List` view backed by the handlers (`get`/`set` → `getStackInSlot`/`setStackInSlot`), so
  `tryDropItems` applies the same item loss / durability penalties as the vanilla compartments.
- Make Curios **keep** what survives the penalty, otherwise Curios drops all of it by itself on death and the
  percentage penalty is bypassed. To verify in the Curios 1.21.1 API: `DropRulesEvent` (set the remaining
  stacks to always keep) vs. moving them into `KEPT_ON_DEATH` (which restores by inventory slot index, so it
  would need a separate restore path for Curios).
- Respect Curios' own rules: Curse of Vanishing / `DESTROY` drop rules stay destroyed, as in vanilla compartments.
- Check the interaction with Curios' own keep-curios config, if it still exists in 1.21.1.
- Check the case where the whole penalty is skipped (`DeathPenaltyEvent` cancelled, `keepEverything`):
  Curios contents must be kept as well.

### 2. Integrated data pack for the belt slot
Shipped in ISO under `src/main/resources/integrated_packs/curios_belt/`, enabled only if Curios is loaded:
`InsaneSO.addServerPack("curios_belt", ..., () -> ModList.get().isLoaded("curios") && ...)`.

- Slot definition: `data/<ns>/curios/slots/belt.json`.
- Entity assignment: `data/<ns>/curios/entities/<file>.json` with `player` and `belt`.
- Allowed items: tag `data/curios/tags/item/belt.json` with `insanesurvivaloverhaul:pouch` and `minecraft:bundle`
  (+ lanterns once verified).
- Paths/format to verify against the Curios 1.21.1 docs before writing them.
- Toggle: grouped with the other pack toggles (`Packs` or a `<Feature>Common` with `@ConfigType(COMMON)`),
  as packs are found before the SERVER config is loaded.

### 3. Lanterns + Dynamic Lights — to verify
- Check whether the Dynamic Lights mod used in the pack lights up items in Curios slots.
- If yes: add `minecraft:lantern` and `minecraft:soul_lantern` to the belt tag.
- If no: leave lanterns out (a lantern on the belt that doesn't light is just confusing).

## Other notes
- Pouch: its menu is opened from the hand (`openMenu` predicate on `getItemInHand`). As there's no belt key,
  nothing to change there. Bundle/Pouch click interactions work in Curios slots as they're normal menu slots.
- EMI: Curios already shows in the tooltip which slot an item fits in, so no EMI info page should be needed.
- Changelog: describe it in gameplay terms ("Pouches and Bundles can be worn in the Curios belt slot",
  "Death item loss now also applies to Curios slots").

## Open questions
- Pack toggle: in `Packs` or in its own `<Feature>Common`?
- Which Dynamic Lights mod, and does it support Curios?
- Should the belt be available only with the data pack enabled, or should the Curios death integration have
  its own toggle too?
