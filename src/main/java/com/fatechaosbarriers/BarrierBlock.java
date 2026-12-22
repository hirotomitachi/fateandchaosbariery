package com.fatechaosbarriers;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.RegistryObject;

public class BarrierBlock extends Block {
    private final RegistryObject<? extends Attribute> attribute;

    public BarrierBlock(Properties properties, RegistryObject<? extends Attribute> attribute) {
        super(properties);
        this.attribute = attribute;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (context instanceof EntityCollisionContext entityContext) {
            Entity entity = entityContext.getEntity();
            if (entity instanceof Player player) {
                AttributeInstance instance = player.getAttribute(attribute.get());
                if (instance != null) {
                    double resistance = instance.getValue();
                    if (resistance >= 1.0D) {
                        return Shapes.empty();
                    }
                }
            }
        }
        return super.getCollisionShape(state, level, pos, context);
    }
}
