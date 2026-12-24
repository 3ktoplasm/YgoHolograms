# Ygo Holograms
**Ygo Holograms** is a Minecraft mod that extends CAS_ual_TY's <a href=https://github.com/CAS-ual-TY/YgoDuelingMod>Ygo Dueling Mod (YDM)</a> by bringing Yu-Gi-Oh duels into Minecraft's 3D world through holographic projections of cards and monsters as depicted in the manga. <a href=https://github.com/3ktoplasm/YH-Models>Default models</a> for monster holograms were made by <a href=https://github.com/iconmaster5326/YGOMCModels>iconmaster</a> and total 600+ monsters. They are not directly included in the mod: they are downloaded when Minecraft is launched. Note that most Yu-Gi-Oh monsters do not have a corresponding model and thus do not induce the appearance of a hologram (apart from the hologram of the card itself) when played.

## How to duel with holograms like in the manga ##
The main feature is the addition of a new block called **hologram duel table**. It is a copy of YDM's **duel table** that was modified to cast holograms of the cards and monsters as they are played throughout the duel.

To start a "holographic" duel, it is required to place two hologram duel tables (one per player):
* They must be exactly 18 blocks apart in the sense that there are 17 spaces between them (it doesn't matter if these spaces are empty or solid blocks).
* They need to be "facing" each other. Just like wood blocks or stairs, hologram duel tables are oriented depending on the direction of the player placing them. So a hologram duel table must be placed while looking in the general direction where the other one is/will be placed.

Each player can then right-click on their corresponding table and proceed to the duel as usual with the duel table interface, the difference being that players can exit the interface (without ending the duel) to watch the holograms appear and disappear in the Minecraft world. Life points of players are also displayed on top of the tables.

> [!WARNING]
> When Minecraft is first launched with this mod, holograms of monsters will probably not be visible right away even after they have been fully downloaded. To fix it, it is necessary to reload the resource packs by hitting F3 + T or by restarting Minecraft. Similarly, when new models are added or old models are edited in the repository, reloading the resource packs is necessary for these to take effect.

## Further features of hologram entities ##
* By looking straight at the hologram of a card, its information is displayed on the top-left side of the screen.
* Holograms spawn at ground level.
* Holograms are unaffected by a lot of things but can be one-hit-killed by a player.
* Players can switch sides and holograms follow suit as soon as they both right-click on their new table.

## Testing holograms in single player mode ##
Ygo Holograms adds another block called **hologram projector** which allows to easily cast holograms without needing to start a duel. By right-clicking on it, a simple interface with slots for cards shows up and enables a player to spawn holograms by placing card items.

## Config file ##
The config file has a total of 3 entries:
* modelsDbSourceUrl is a url to the .json file of the database of models to be used, in the same way YDM retrieves the database of cards. By default, it points to a <a href=https://github.com/3ktoplasm/YH-Models>repository</a> of models created by <a href=https://github.com/iconmaster5326/YGOMCModels>iconmaster</a> but anyone is free to use their own repository with other models.
* useMonsterModels: if set to false, no model is downloaded nor used when summoning monsters in a duel.
* useSpecCardTextures: if set to false, generic card templates are used as textures for card holograms instead of images of the specific cards being played.

## Other information ##
This project is NOT vibe-coded. LLMs were only used to obtain documentation-like information about Minecraft Forge's code, and to debug errors during development.
