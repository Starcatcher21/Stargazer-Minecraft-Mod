package com.github.starcatcher21.stargazer.block.clases.eyes.eyejar;

import com.github.starcatcher21.stargazer.block.BlockTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
//? if >= 26.1.2 {
/*import software.bernie.geckolib.animatable.manager.AnimatableManager;
*///? } else {
import software.bernie.geckolib.animation.AnimatableManager;
//? }
import software.bernie.geckolib.util.GeckoLibUtil;

public class EyeJarEntity extends BlockEntity implements GeoBlockEntity {

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public EyeJarEntity(BlockPos pos, BlockState state) {
        super(BlockTypes.EYE_JAR.get(), pos, state);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {

    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
