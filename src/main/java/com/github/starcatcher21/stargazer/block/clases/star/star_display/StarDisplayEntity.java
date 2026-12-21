package com.github.starcatcher21.stargazer.block.clases.star.star_display;

import com.github.starcatcher21.stargazer.block.BlockTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
//? if >= 26.1.2 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import software.bernie.geckolib.animatable.manager.AnimatableManager;
import software.bernie.geckolib.animation.object.PlayState;
import software.bernie.geckolib.animation.state.AnimationTest;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.AnimationController;
*///?} else {
import software.bernie.geckolib.animation.*;
//? }
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;

public class StarDisplayEntity extends BlockEntity implements GeoBlockEntity {

    private NonNullList<ItemStack> inventory = NonNullList.withSize(1, ItemStack.EMPTY);
    protected static final RawAnimation ROTATO = RawAnimation.begin().thenLoop("star.rotate");
    private float rotation = 360;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public StarDisplayEntity(BlockPos pos, BlockState state) {
        super(BlockTypes.STAR_DISPLAY.get(), pos, state);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<GeoAnimatable>(/*? if < 26.1.2 { */ this, /*? } */"MovementController", 5, this::AnimControler));
    }

    public float getRotation() {
        rotation -= 0.5f;
        if (rotation <= 0) {
            rotation = 360;
        }
        return rotation;
    }

    public NonNullList<ItemStack> getItems() {
        return inventory;
    }

    public void setItems(NonNullList<ItemStack> stack) {
        this.inventory = stack;
        setChanged();

        if (this.level != null) {
            this.level.sendBlockUpdated(this.worldPosition,
                    this.getBlockState(),
                    this.getBlockState(), 3);
        }
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registryLookup) {
        return this.saveWithoutMetadata(registryLookup);
    }

    /* ---------------- serialization ---------------------------------- */
    //? if >= 26.1.2 {
    /*@Override
    protected void loadAdditional(ValueInput view) {
        super.loadAdditional(view);
        ContainerHelper.loadAllItems(view, inventory);
    }

    @Override
    protected void saveAdditional(ValueOutput view) {
        super.saveAdditional(view);
        ContainerHelper.saveAllItems(view, inventory);
    }
    *///?} else {
    @Override
    protected void loadAdditional(CompoundTag view, HolderLookup.Provider registries) {
        super.loadAdditional(view, registries);
        ContainerHelper.loadAllItems(view, inventory, registries);
    }

    @Override
    protected void saveAdditional(CompoundTag view, HolderLookup.Provider registries) {
        super.saveAdditional(view, registries);
        ContainerHelper.saveAllItems(view, inventory, registries);
    }
    //?}

    public ItemStack getItem() {
        return inventory.getFirst();
    }

    //? if >= 26.1.2 {
    /*protected PlayState AnimControler(final AnimationTest<?> animTest) {
     *///? } else {
    protected PlayState AnimControler(final AnimationState<GeoAnimatable> animTest) {
        //? }
        return animTest.setAndContinue(ROTATO);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
