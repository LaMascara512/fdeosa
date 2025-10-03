// Proyecto completo para mod Fabric 1.21.8 que coloca Invisible Lights para un campo de fútbol
// Estructura de carpetas sugerida:
// 
// invisible-light-mod/
// ├─ src/main/java/com/invisiblelightmod/
// │  ├─ InvisibleLightMod.java
// │  ├─ InvisibleLightBlock.java
// │  └─ LightPlacerItem.java
// └─ src/main/resources/fabric.mod.json

// -------------------- InvisibleLightBlock.java --------------------
package com.invisiblelightmod;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class InvisibleLightBlock extends Block {
    public InvisibleLightBlock() {
        super(Settings.of(Material.AIR)
                .noCollision()
                .luminance(state -> 15)
                .strength(0.0f, 0.0f));
    }

    @Override
    public boolean isAir(BlockState state) {
        return true;
    }

    @Override
    public int getOpacity(BlockState state, BlockView world, BlockPos pos) {
        return 0;
    }
}

// -------------------- LightPlacerItem.java --------------------
package com.invisiblelightmod;

import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class LightPlacerItem extends Item {
    public LightPlacerItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos startPos = context.getBlockPos().up();

        // Cubrir un área aproximada de campo de fútbol (100x70)
        for (int x = 0; x < 100; x++) {
            for (int z = 0; z < 70; z++) {
                BlockPos pos = startPos.add(x, 0, z);
                world.setBlockState(pos, InvisibleLightMod.INVISIBLE_LIGHT_BLOCK.getDefaultState());
            }
        }

        return ActionResult.SUCCESS;
    }
}

// -------------------- InvisibleLightMod.java --------------------
package com.invisiblelightmod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class InvisibleLightMod implements ModInitializer {

    public static final Block INVISIBLE_LIGHT_BLOCK = new InvisibleLightBlock();
    public static final Item LIGHT_PLACER_ITEM = new LightPlacerItem(new Item.Settings().group(ItemGroup.MISC));

    @Override
    public void onInitialize() {
        Registry.register(Registries.BLOCK, new Identifier("invisiblelight", "invisible_light"), INVISIBLE_LIGHT_BLOCK);
        Registry.register(Registries.ITEM, new Identifier("invisiblelight", "light_placer"), LIGHT_PLACER_ITEM);
    }
}

// -------------------- fabric.mod.json --------------------
/*
{
  "schemaVersion": 1,
  "id": "invisiblelight",
  "version": "1.0.0",
  "name": "Invisible Light Mod",
  "description": "Bloques de luz invisibles para iluminar grandes áreas como un campo de fútbol.",
  "authors": ["TuNombre"],
  "license": "MIT",
  "environment": "*",
  "depends": {
    "fabricloader": ">=0.14.0",
    "fabric": "*"
  }
}
*/
