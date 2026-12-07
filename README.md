# Project Expansion — Minecraft 26.1.2 port (Equivox edition)

An unofficial port of [DonovanDMC/ProjectExpansion](https://github.com/DonovanDMC/ProjectExpansion) (upstream last
supported 1.21.1) to **Minecraft 26.1.2 / NeoForge**, retargeted from
[ProjectE](https://github.com/sinkillerj/ProjectE) to [Yaskulsky/Equivox](https://github.com/Yaskulsky/Equivox), which
is the ProjectE port for 26.1.2.

This is not affiliated with or endorsed by the ProjectE or Project Expansion authors.

中文说明见 [docs/安装说明.md](docs/安装说明.md)。

## Requirements

| Component | Version |
| --- | --- |
| Minecraft | 26.1.2 |
| NeoForge | 26.1.2.21-beta or newer (built against 26.1.2.76) |
| Equivox | 1.4.0 (hard dependency, `[1.4.0,)`) |
| Jade | 26.1.x (optional — only needed for the tooltip integration) |

## Building

The two third-party jars are not committed. Put them in `libs/`:

```
libs/Equivox-26.1.2-1.4.0.jar          # required, https://github.com/Yaskulsky/Equivox
libs/Jade-mc26.1-NeoForge-26.1.12.jar  # optional, https://modrinth.com/mod/jade
```

Then:

```
./gradlew build          # gradlew.bat on Windows
```

The first build lets NeoForm download and decompile Minecraft, which takes a while and wants 4 GB+ of RAM.

## What the port covers

Blocks, items, GUIs, recipes, advancements and EMC all match the 1.21.1 release: every tier of Collector, Relay,
Power Flower, EMC Link, the MK3 Energy Condenser, Transmutation Interface, Compact Sun, Advanced Alchemical Chest,
all matter/fuel tiers, Alchemical Books, Arcane Transmutation Tablet, Knowledge Sharing Book, etc. — 106 blocks,
174 items, 1918 recipes (including vanilla and Equivox ones).

EMC values are still computed by Equivox. This mod only registers the EMC relations for its own matter and fuel tiers
and hooks its fuels into Equivox's fuel map (the `equivox:collector_fuel` tag, 37 tiers from charcoal at 32 EMC up to
the White Fuel Block at ~309 B).

Optional integrations: **Jade** is wired up (EMC storage, generation/transfer rates, tier, filter state and the bound
owner are shown in the tooltip). JEI / EMI / Curios / TOP / WTHIT are still excluded — none of them had a 26.1.2 build
when this was ported. Remove the matching `exclude` lines in `build.gradle` to re-enable one once it exists.

Languages: `en_us` and `zh_cn`.

## Porting notes (1.21.1 → 26.1.2)

Things that had to change and are easy to trip over again:

- `data/projecte/` had to become `data/equivox/` — the folder name is the namespace, and ProjectE's id changed.
  Left as `projecte` it breaks every fuel advancement and the `curios:transmutation_tablet` tag reference.
- Since 1.21.4 a `BlockItem` no longer defaults to the `block.` translation prefix; block items need
  `Item.Properties#useBlockDescriptionPrefix()` or they render their raw translation key. See `ItemProps.block()`.
- Item models that still had `"parent": "projecte:block/base_chest"` produced the purple/black missing model icon
  (the Advanced Alchemical Chest and the MK3 Condenser). They point at `equivox:block/base_chest` now.
- `ResourceLocation` is `Identifier` in 26.1, and `Registry#get(Identifier)` returns an `Optional<Reference<T>>`
  (`getValue` gives the raw value).
- `BlockEntityEMCLink`'s item handler used to reject `slot == 0`. Vanilla hoppers try every slot, so they worked, but
  pipe mods that only push into the first slot (e.g. Mekanism) were refused outright. Slot 0 now accepts imports too;
  imported items are converted to EMC immediately either way.
- Equivox only computes EMC values on a datapack sync (player login or `/reload`). On a headless server with no players
  every item reads 0 EMC — that is normal, not a bug.

## Credits

- [Project Expansion](https://github.com/DonovanDMC/ProjectExpansion) by Donovan_DMC — this port is derived from it.
- [Equivox](https://github.com/Yaskulsky/Equivox) by Yaskulsky — the 26.1.2 ProjectE port this mod depends on.
- [Jade](https://github.com/Snownee/Jade) by Snownee — tooltip integration.

## License

MIT, same as upstream. See [LICENSE](LICENSE).
