# Changelog

## 10.8.0+fabric.1 (Minecraft 26.3)

Bug-fix release for the Fabric 26.3 build.

* Fixed the server crashing at startup when Farmer's Delight Refabricated is installed ("No key ingredient"). The Precision Sawmill recipes
  for Farmer's Delight (12) and the Oh The Biomes We've Gone compat recipes (430) used the old 1.21.1 recipe format.
* Fixed a crash caused by a conflict with Fabric API on `getCraftingRemainder()` (IncompatibleClassChangeError: Conflicting default methods).
  It happened when crafting, and on startup with Farmer's Delight Refabricated installed (GitHub issue #2).
* Fixed the game crashing right after joining a multiplayer server ("Player state level has not been initialized").
* Removed the JEI, EMI and Jade plugin registrations. Those integrations are not included in the 26.x builds yet, so JEI and Jade
  logged "invalid entrypoint" / "Failed to load plugin" errors for Mekanism on every launch.

## 10.8.0+fabric.0

First 26.x release (26.1.2, 26.2 and 26.3).
