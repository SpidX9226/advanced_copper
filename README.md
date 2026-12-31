# Link for Installation
* https://modrinth.com/mod/copper-plus-plus


# Project layout (Minecraft 1.21.1)
* `common` - almost all code, assets and data, shared by both loaders
* `fabric` - Fabric entrypoints and oxidation/waxing registration
* `neoforge` - NeoForge entrypoints and the oxidation/waxing data maps

`gradlew build` creates `fabric/build/libs/advanced_copper-fabric-<version>.jar` and
`neoforge/build/libs/advanced_copper-neoforge-<version>.jar`.
`gradlew :fabric:runClient` and `gradlew :neoforge:runClient` start the game.
Players also need [Architectury API](https://modrinth.com/mod/architectury-api), and Fabric API on Fabric.

# Copper battery
Stores up to 60 charge and keeps it when mined. A comparator reads how full it is.
* **Charging:** a lightning strike on a lightning rod attached to the battery fills it. Sneaking and using copper ingots on it
  oxidizes them by one stage and gives 1 charge per ingot.
* **Restoring:** using an oxidized copper ingot, nugget or tool on it turns the item back by one stage for 1 charge each.
  Enchantments, names and damage stay.
* **Smelting:** production furnaces next to it run on it when they have no fuel. 1 charge lasts 200 ticks (2 items by default).
* **Water:** a charged battery touching water shocks everything (players and pets too) in the connected water up to 5 blocks away,
  2 hearts per second for 1 charge per shock. It does nothing while nobody is in the water.
* **Electromagnet:** with a redstone signal it pulls dropped items from up to 8 blocks away. 1 charge moves items for 5 seconds.

# Adding production furnace recipes
Create a JSON file in `common/src/main/resources/data/advanced_copper/recipe/`, for example `my_recipe.json`. No Java code is needed:
```json
{
  "type": "advanced_copper:fusion",
  "ingredient": { "item": "minecraft:cobblestone" },
  "result": { "id": "minecraft:stone" }
}
```

| Field | Required | Default | Description |
|---|---|---|---|
| `ingredient` | yes | | `{ "item": "<id>" }`, `{ "tag": "minecraft:logs" }` or a list of these |
| `result` | yes | | Item `id`, plus an optional `count` |
| `cookingtime` | no | `100` | Time in ticks, at least 1 (20 ticks = 1 second) |
| `experience` | no | `0` | Experience per smelted item |
| `category` | no | `misc` | `blocks`, `food` or `misc` |
| `group` | no | | Recipes with the same group share one recipe book entry |

File names may only contain `a-z`, `0-9`, `_`, `-` and `.`, otherwise the game ignores the recipe.
Datapacks can add recipes the same way in `data/<namespace>/recipe/`. The recipes appear in the recipe book after opening a production furnace.
