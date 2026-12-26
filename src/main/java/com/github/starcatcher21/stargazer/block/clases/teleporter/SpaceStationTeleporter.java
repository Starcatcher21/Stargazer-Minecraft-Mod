package com.github.starcatcher21.stargazer.block.clases.teleporter;

import com.github.starcatcher21.stargazer.CustomWorlds;
import com.github.starcatcher21.stargazer.Stargazer;
import com.github.starcatcher21.stargazer.block.ModBlock;
import com.github.starcatcher21.stargazer.block.register.Chess;
import com.github.starcatcher21.stargazer.block.register.Wander;
import com.github.starcatcher21.stargazer.mechanics.PointOfIntrests;
import com.github.starcatcher21.stargazer.particle.Particles;
import com.github.starcatcher21.stargazer.world.SpaceStationDimensions;
import com.github.starcatcher21.stargazer.world.SpaceStationMapping;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Optional;

//? if >= 26.1.2 {
/*import net.minecraft.world.entity.Relative;
import net.minecraft.world.level.portal.TeleportTransition;
*///?} else {
import net.minecraft.world.level.portal.DimensionTransition;
//?}

public class SpaceStationTeleporter extends Block {
    public static VoxelShape MIDDLESHAPE = Shapes.or(
            Shapes.box(0, 0, 0, 1, 1, 0.0625),
            Shapes.box(0, 0, 0.9375, 1, 1, 1),
            Shapes.box(0, 0, 0.0625, 0.0625, 1, 0.9375),
            Shapes.box(0.9375, 0, 0.0625, 1, 1, 0.9375),
            Shapes.box(0.0625, 0, 0.0625, 0.9375, 0.0625, 0.9375),
            Shapes.box(0.0625, 0.875, 0.0625, 0.9375, 0.9375, 0.9375),
            Shapes.box(0.0625, 0.9375, 0.8125, 0.1875, 1, 0.9375),
            Shapes.box(0.0625, 0.9375, 0.0625, 0.1875, 1, 0.1875),
            Shapes.box(0.8125, 0.9375, 0.0625, 0.9375, 1, 0.1875),
            Shapes.box(0.8125, 0.9375, 0.8125, 0.9375, 1, 0.9375)
    );
    public static VoxelShape CORNERSHAPE = Shapes.or(
            Shapes.box(0, 0, 0, 1, 0.625, 1),
            Shapes.box(0.25, 0.625, 0, 1, 0.9375, 0.75)
    );
    public static VoxelShape SIDESHAPE = Shapes.or(
            Shapes.box(0, 0, 0, 1, 0.3125, 1),
            Shapes.box(0, 0.3125, 0.3125, 1, 0.625, 1),
            Shapes.box(0, 0.625, 0.625, 1, 0.9375, 1)
    );

    public static final EnumProperty<SpaceStationTeleporterState> STATE = EnumProperty.create("state", SpaceStationTeleporterState.class);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public SpaceStationTeleporter(Properties settings) {
        super(settings);
        this.registerDefaultState(
                this.stateDefinition.any().setValue(STATE, SpaceStationTeleporterState.middle).setValue(WATERLOGGED, Boolean.FALSE)
        );
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
            for (int i = 0; i < 4; i++) {
                double d = pos.above().getX() + 0.5;
                double e = pos.above().getY();
                double f = pos.above().getZ() + 0.5;
                double g = (random.nextFloat() - 0.5) / 50.0f;
                double h = (random.nextFloat() / 50.0f);
                double j = (random.nextFloat() - 0.5) / 50.0f;

                world.addParticle(Particles.STAR.get(), d, e, f, g, h, j);
            }
        }
    }

    @Override
    public BlockState playerWillDestroy(Level world, BlockPos pos, BlockState state, Player player) {
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
            breakPortal(world, pos);
        }
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.north)) {
            BlockState state2 = world.getBlockState(pos.south());
            if (state2.hasProperty(STATE) && state2.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
                breakPortal(world, pos.south());
            }
        }
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.south)) {
            BlockState state2 = world.getBlockState(pos.north());
            if (state2.hasProperty(STATE) && state2.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
                breakPortal(world, pos.north());
            }
        }
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.west)) {
            BlockState state2 = world.getBlockState(pos.east());
            if (state2.hasProperty(STATE) && state2.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
                breakPortal(world, pos.east());
            }
        }
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.east)) {
            BlockState state2 = world.getBlockState(pos.west());
            if (state2.hasProperty(STATE) && state2.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
                breakPortal(world, pos.west());
            }
        }
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.north_west)) {
            BlockState state2 = world.getBlockState(pos.south().east());
            if (state2.hasProperty(STATE) && state2.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
                breakPortal(world, pos.south().east());
            }
        }
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.north_east)) {
            BlockState state2 = world.getBlockState(pos.south().west());
            if (state2.hasProperty(STATE) && state2.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
                breakPortal(world, pos.south().west());
            }
        }
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.south_west)) {
            BlockState state2 = world.getBlockState(pos.north().east());
            if (state2.hasProperty(STATE) && state2.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
                breakPortal(world, pos.north().east());
            }
        }
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.south_east)) {
            BlockState state2 = world.getBlockState(pos.north().west());
            if (state2.hasProperty(STATE) && state2.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
                breakPortal(world, pos.north().west());
            }
        }
        return super.playerWillDestroy(world, pos, world.getBlockState(pos), player);
    }

    public void breakPortal(LevelAccessor world, BlockPos root) {
        boolean hasFrame = isTeleporter(world, root.north())
                && isTeleporter(world, root.south())
                && isTeleporter(world, root.east())
                && isTeleporter(world, root.west());

        if (hasFrame) {
            world.setBlock(root, Wander.MARBLE_PILLAR.get().defaultBlockState(), Block.UPDATE_ALL);
            world.setBlock(root.north(), Blocks.CHISELED_QUARTZ_BLOCK.defaultBlockState(), Block.UPDATE_ALL);
            world.setBlock(root.south(), Blocks.CHISELED_QUARTZ_BLOCK.defaultBlockState(), Block.UPDATE_ALL);
            world.setBlock(root.west(), Blocks.CHISELED_QUARTZ_BLOCK.defaultBlockState(), Block.UPDATE_ALL);
            world.setBlock(root.east(), Blocks.CHISELED_QUARTZ_BLOCK.defaultBlockState(), Block.UPDATE_ALL);
            world.setBlock(root.north().west(), Wander.MARBLE.get().defaultBlockState(), Block.UPDATE_ALL);
            world.setBlock(root.north().east(), Wander.MARBLE.get().defaultBlockState(), Block.UPDATE_ALL);
            world.setBlock(root.south().west(), Wander.MARBLE.get().defaultBlockState(), Block.UPDATE_ALL);
            world.setBlock(root.south().east(), Wander.MARBLE.get().defaultBlockState(), Block.UPDATE_ALL);
        } else {
            world.setBlock(root, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        }
    }

    private static boolean isTeleporter(LevelAccessor world, BlockPos pos) {
        return world.getBlockState(pos).is(ModBlock.SPACE_STATION_TELEPORTER.get());
    }

    //? if >= 26.1.2 {
    /*@Override
    protected ItemStack getCloneItemStack(LevelReader world, BlockPos pos, BlockState state, boolean includeData) {
        SpaceStationTeleporterState cts = state.getValue(STATE);
        if (cts.equals(SpaceStationTeleporterState.middle)) {
            return Wander.MARBLE_PILLAR.get().asItem().getDefaultInstance();
        }
        if (cts.equals(SpaceStationTeleporterState.north) || cts.equals(DarkTeleporterState.south) || cts.equals(DarkTeleporterState.west) || cts.equals(DarkTeleporterState.east)) {
            return Blocks.CHISELED_QUARTZ_BLOCK.asItem().getDefaultInstance();
        }
        return Wander.MARBLE.get().asItem().getDefaultInstance();
    }
    *///?} else {
    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
        SpaceStationTeleporterState cts = state.getValue(STATE);
        if (cts.equals(SpaceStationTeleporterState.middle)) {
            return Blocks.OBSIDIAN.asItem().getDefaultInstance();
        }
        if (cts.equals(SpaceStationTeleporterState.north) || cts.equals(DarkTeleporterState.south) || cts.equals(DarkTeleporterState.west) || cts.equals(DarkTeleporterState.east)) {
            return Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS.asItem().getDefaultInstance();
        }
        return Chess.BLACK_BRICKS.get().asItem().getDefaultInstance();
    }
    //?}

    //? if >= 26.1.2 {
    /*@Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader world,
            ScheduledTickAccess tickView,
            BlockPos pos,
            Direction direction,
            BlockPos neighborPos,
            BlockState neighborState,
            RandomSource random
    ) {
        if ((Boolean)state.getValue(WATERLOGGED)) {
            tickView.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(world));
        }

        return state;
    }
    *///?} else {
    @Override
    protected BlockState updateShape(
            BlockState state,
            Direction direction,
            BlockState neighborState,
            LevelAccessor world,
            BlockPos pos,
            BlockPos neighborPos
    ) {
        if (state.getValue(WATERLOGGED)) {
            world.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(world));
        }
        return state;
    }
    //?}

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (state.getValue(STATE).equals(SpaceStationTeleporterState.middle)) {
            if (world instanceof ServerLevel sw) {
                //? if >= 26.1.2 {
                /*TeleportTransition target = createTeleportTarget(sw, player, pos);
                if (target != null) player.teleport(target);
                *///?} else {
                DimensionTransition target = createTeleportTarget(sw, player, pos);
                if (target != null) player.changeDimension(target);
                //?}
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    public void stepOn(Level world, BlockPos pos, BlockState state, Entity entity) {
        if (!(entity instanceof Player)
                && state.getValue(STATE).equals(SpaceStationTeleporterState.middle)
                && world instanceof ServerLevel sw) {
            if (entity.isOnPortalCooldown()) return;
            entity.setPortalCooldown(500);
            //? if >= 26.1.2 {
            /*TeleportTransition target = createTeleportTarget(sw, entity, pos);
            if (target != null) entity.teleport(target);
            *///?} else {
            DimensionTransition target = createTeleportTarget(sw, entity, pos);
            if (target != null) entity.changeDimension(target);
            //?}
        }
        super.stepOn(world, pos, state, entity);
    }

    //? if >= 26.1.2 {
    /*@Nullable
    public TeleportTransition createTeleportTarget(ServerLevel world, Entity entity, BlockPos pos) {
        var log = Stargazer.LOGGER;
        ResourceKey<Level> srcKey = world.dimension();
        log.info("[SpaceStationTP] attempt from {} at {}", srcKey.location(), pos);

        ResourceKey<Level> destKey;
        if (srcKey.equals(Level.OVERWORLD)) {
            SpaceStationMapping mapping = SpaceStationMapping.get(world);
            int index = mapping.getOrAllocate(pos);
            log.info("[SpaceStationTP] allocated index {} for {}", index, pos);
            destKey = SpaceStationDimensions.keyFor(index);
        } else if (SpaceStationDimensions.isPocketDimension(srcKey)) {
            destKey = Level.OVERWORLD;
        } else {
            log.info("[SpaceStationTP] source {} not overworld or pocket — aborting", srcKey.location());
            return null;
        }

        log.info("[SpaceStationTP] looking for {}", destKey.location());
        ServerLevel destWorld = world.getServer().getLevel(destKey);
        if (destWorld == null) {
            log.error("[SpaceStationTP] DIMENSION {} NOT REGISTERED — no teleport", destKey.location());
            return null;
        }

        BlockPos destPos = getDestinationPos(destWorld, destKey, pos);
        ensureLandingSpot(destWorld, destPos);
        log.info("[SpaceStationTP] {} -> {} at {}", srcKey.location(), destKey.location(), destPos);

        return new TeleportTransition(
                destWorld,
                Vec3.atCenterOf(destPos.above()),
                Vec3.ZERO,
                entity.getYRot(),
                entity.getXRot(),
                Relative.union(Relative.DELTA, Relative.ROTATION),
                TeleportTransition.PLAY_PORTAL_SOUND.then(TeleportTransition.PLACE_PORTAL_TICKET)
        );
    }
    *///?} else {
    @Nullable
    public DimensionTransition createTeleportTarget(ServerLevel world, Entity entity, BlockPos pos) {
        var log = Stargazer.LOGGER;
        ResourceKey<Level> srcKey = world.dimension();
        log.info("[SpaceStationTP] attempt from {} at {}", srcKey.location(), pos);

        ResourceKey<Level> destKey;
        if (srcKey.equals(Level.OVERWORLD)) {
            SpaceStationMapping mapping = SpaceStationMapping.get(world);
            int index = mapping.getOrAllocate(pos);
            log.info("[SpaceStationTP] allocated index {} for {}", index, pos);
            destKey = SpaceStationDimensions.keyFor(index);
        } else if (SpaceStationDimensions.isPocketDimension(srcKey)) {
            destKey = Level.OVERWORLD;
        } else {
            log.info("[SpaceStationTP] source {} not overworld or pocket — aborting", srcKey.location());
            return null;
        }

        log.info("[SpaceStationTP] looking for {}", destKey.location());
        ServerLevel destWorld = world.getServer().getLevel(destKey);
        if (destWorld == null) {
            log.error("[SpaceStationTP] DIMENSION {} NOT REGISTERED — no teleport", destKey.location());
            return null;
        }

        BlockPos destPos = getDestinationPos(destWorld, destKey, pos);
        ensureLandingSpot(destWorld, destPos);
        log.info("[SpaceStationTP] {} -> {} at {}", srcKey.location(), destKey.location(), destPos);

        return new DimensionTransition(
                destWorld,
                Vec3.atCenterOf(destPos.above()),
                Vec3.ZERO,
                entity.getYRot(),
                entity.getXRot(),
                DimensionTransition.PLAY_PORTAL_SOUND.then(DimensionTransition.PLACE_PORTAL_TICKET)
        );
    }
//?}
    private BlockPos getDestinationPos(ServerLevel serverWorld, ResourceKey<Level> key, BlockPos pos) {
        if (SpaceStationDimensions.isPocketDimension(key)) {
            // Pocket dimension: same X/Z, fixed safe Y.
            BlockPos raw = new BlockPos(pos.getX(), 64, pos.getZ());
            return serverWorld.getWorldBorder().clampToBounds(raw);
        } else {
            // Overworld: surface at same X/Z.
            int y = serverWorld.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ());
            return new BlockPos(pos.getX(), y, pos.getZ());
        }
    }

    private void ensureLandingSpot(ServerLevel world, BlockPos pos) {
        // Single teleporter block (middle state) — keeps the pocket dimension "empty".
        if (!world.getBlockState(pos).is(ModBlock.SPACE_STATION_TELEPORTER.get())) {
            world.setBlockAndUpdate(pos, ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState()
                    .setValue(STATE, SpaceStationTeleporterState.middle));
        }
        // One floor block so the entity doesn't fall into the void.
        if (world.getBlockState(pos.below()).isAir()) {
            world.setBlockAndUpdate(pos.below(), Blocks.BLACKSTONE.defaultBlockState());
        }
        // Clear 2 blocks above so the entity doesn't spawn inside a block.
        for (int dy = 1; dy <= 2; dy++) {
            BlockPos above = pos.above(dy);
            if (!world.getBlockState(above).isAir()) {
                world.setBlockAndUpdate(above, Blocks.AIR.defaultBlockState());
            }
        }
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return collision(state, world, pos, context);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return collision(state, world, pos, context);
    }

    protected VoxelShape collision(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        //? if >= 26.1.2 {
        /*Map<Direction, VoxelShape> SIDEMAP = Shapes.rotateAll(SIDESHAPE);
        Map<Direction, VoxelShape> CORNERMAP = Shapes.rotateAll(CORNERSHAPE);
        *///?} else {
        Map<Direction, VoxelShape> SIDEMAP = Map.of(
                Direction.NORTH, SIDESHAPE,
                Direction.SOUTH, com.github.starcatcher21.stargazer.helpers.Shapes.rotateShape(Direction.NORTH, Direction.SOUTH, SIDESHAPE),
                Direction.EAST, com.github.starcatcher21.stargazer.helpers.Shapes.rotateShape(Direction.NORTH, Direction.EAST, SIDESHAPE),
                Direction.WEST, com.github.starcatcher21.stargazer.helpers.Shapes.rotateShape(Direction.NORTH, Direction.WEST, SIDESHAPE)
        );
        Map<Direction, VoxelShape> CORNERMAP = Map.of(
                Direction.NORTH, CORNERSHAPE,
                Direction.SOUTH, com.github.starcatcher21.stargazer.helpers.Shapes.rotateShape(Direction.NORTH, Direction.SOUTH, CORNERSHAPE),
                Direction.EAST, com.github.starcatcher21.stargazer.helpers.Shapes.rotateShape(Direction.NORTH, Direction.EAST, CORNERSHAPE),
                Direction.WEST, com.github.starcatcher21.stargazer.helpers.Shapes.rotateShape(Direction.NORTH, Direction.WEST, CORNERSHAPE)
        );
        //?}
        SpaceStationTeleporterState cts = state.getValue(STATE);
        if (cts == SpaceStationTeleporterState.north) return SIDEMAP.get(Direction.NORTH);
        if (cts == SpaceStationTeleporterState.south) return SIDEMAP.get(Direction.SOUTH);
        if (cts == SpaceStationTeleporterState.east)  return SIDEMAP.get(Direction.EAST);
        if (cts == SpaceStationTeleporterState.west)  return SIDEMAP.get(Direction.WEST);
        if (cts == SpaceStationTeleporterState.north_east) return CORNERMAP.get(Direction.NORTH);
        if (cts == SpaceStationTeleporterState.north_west) return CORNERMAP.get(Direction.WEST);
        if (cts == SpaceStationTeleporterState.south_east) return CORNERMAP.get(Direction.EAST);
        if (cts == SpaceStationTeleporterState.south_west) return CORNERMAP.get(Direction.SOUTH);
        return MIDDLESHAPE;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STATE, WATERLOGGED);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        FluidState fluidState = ctx.getLevel().getFluidState(ctx.getClickedPos());
        BlockState blockState = this.defaultBlockState()
                .setValue(STATE, SpaceStationTeleporterState.middle)
                .setValue(WATERLOGGED, Boolean.valueOf(fluidState.getType() == Fluids.WATER));
        return blockState;
    }

    @Override
    public void setPlacedBy(Level world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
        portalPlace(world, pos, false, false);
    }

    public static void portalPlace(Level world, BlockPos root, Boolean isAir, Boolean isPlatform) {
        world.setBlockAndUpdate(root, ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState().setValue(SpaceStationTeleporter.STATE, SpaceStationTeleporterState.middle));
        world.setBlockAndUpdate(root.north(), ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState().setValue(SpaceStationTeleporter.STATE, SpaceStationTeleporterState.north));
        world.setBlockAndUpdate(root.south(), ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState().setValue(SpaceStationTeleporter.STATE, SpaceStationTeleporterState.south));
        world.setBlockAndUpdate(root.west(), ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState().setValue(SpaceStationTeleporter.STATE, SpaceStationTeleporterState.west));
        world.setBlockAndUpdate(root.east(), ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState().setValue(SpaceStationTeleporter.STATE, SpaceStationTeleporterState.east));
        world.setBlockAndUpdate(root.north().west(), ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState().setValue(SpaceStationTeleporter.STATE, SpaceStationTeleporterState.north_west));
        world.setBlockAndUpdate(root.north().east(), ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState().setValue(SpaceStationTeleporter.STATE, SpaceStationTeleporterState.north_east));
        world.setBlockAndUpdate(root.south().west(), ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState().setValue(SpaceStationTeleporter.STATE, SpaceStationTeleporterState.south_west));
        world.setBlockAndUpdate(root.south().east(), ModBlock.SPACE_STATION_TELEPORTER.get().defaultBlockState().setValue(SpaceStationTeleporter.STATE, SpaceStationTeleporterState.south_east));

        if (isAir) {
            world.setBlockAndUpdate(root.above(), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.north().above(), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.south().above(), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.west().above(), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.east().above(), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.north().east().above(2), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.south().west().above(2), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.west().north().above(2), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.east().south().above(2), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.above(2), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.north().above(2), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.south().above(2), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.west().above(2), Blocks.AIR.defaultBlockState());
            world.setBlockAndUpdate(root.east().above(2), Blocks.AIR.defaultBlockState());
        }
        if (isPlatform) {
            checkAndPlace(world, root.below(), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(2), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(3), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(1).north(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(2).north(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(-1).north(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(-2).north(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(2), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(3), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(1).south(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(2).south(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(-1).south(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(-2).south(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(2), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(3), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(1).west(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(2).west(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(-1).west(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(-2).west(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(2), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(3), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(1).east(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(2).east(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(-1).east(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(-2).east(4), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(1).east(1), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(2).east(1), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(1).east(2), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(1).west(1), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(2).west(1), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(1).west(2), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(1).south(1), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(2).south(1), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(1).south(2), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(1).north(1), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(2).north(1), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(1).north(2), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().north(3).east(3), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().south(3).west(3), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().east(3).south(3), Blocks.BLACKSTONE.defaultBlockState());
            checkAndPlace(world, root.below().west(3).north(3), Blocks.BLACKSTONE.defaultBlockState());
        }
    }

    public static boolean checkAndPlace(Level world, BlockPos pos, BlockState state) {
        if (world.getBlockState(pos).isAir()) {
            world.setBlockAndUpdate(pos, state);
            return true;
        }
        return false;
    }
}
