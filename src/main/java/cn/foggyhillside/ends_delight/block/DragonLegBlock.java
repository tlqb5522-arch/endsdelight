package cn.foggyhillside.ends_delight.block;

import cn.foggyhillside.ends_delight.registry.ModItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;
import vectorwing.farmersdelight.common.utility.TextUtils;

// Đùi rồng sốt: món tiệc 2 ô (như giường), 6 phần, múc bằng Bát. 26.3: useItemOn trả InteractionResult,
// updateShape đổi chữ ký, thông báo trên thanh hành động qua sendOverlayMessage.
public class DragonLegBlock extends HorizontalDirectionalBlock {
    public static final MapCodec<DragonLegBlock> CODEC = simpleCodec(DragonLegBlock::new);
    public static final EnumProperty<BedPart> PART = BlockStateProperties.BED_PART;
    public static final IntegerProperty SERVINGS = IntegerProperty.create("servings", 0, 6);

    protected static final VoxelShape[] SHAPES_NORTH_HEAD = new VoxelShape[]{
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(6.0D, 2.0D, 0.0D, 10.0D, 6.0D, 5.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 5.0D, 5.0D), Block.box(6.0D, 5.0D, 0.0D, 10.0D, 15.0D, 1.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 8.0D, 5.0D), Block.box(6.0D, 8.0D, 0.0D, 10.0D, 15.0D, 1.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 13.0D,3.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 13.0D,6.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 13.0D, 9.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 13.0D, 12.0D)),
    };

    protected static final VoxelShape[] SHAPES_NORTH_FOOT = new VoxelShape[]{
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(6.0D, 2.0D, 11.0D, 10.0D, 6.0D, 16.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 10.0D, 14.0D, 5.0D, 16.0D), Block.box(6.0D, 5.0D, 13.0D, 10.0D, 15.0D, 16.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 10.0D, 14.0D, 8.0D, 16.0D), Block.box(6.0D, 8.0D, 13.0D, 10.0D, 15.0D, 16.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 10.0D, 14.0D, 13.0D, 16.0D), Block.box(6.0D, 5.0D, 3.0D, 10.0D, 9.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 10.0D, 14.0D, 13.0D, 16.0D), Block.box(6.0D, 5.0D, 3.0D, 10.0D, 9.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 10.0D, 14.0D, 13.0D, 16.0D), Block.box(6.0D, 5.0D, 3.0D, 10.0D, 9.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 10.0D, 14.0D, 13.0D, 16.0D), Block.box(6.0D, 5.0D, 3.0D, 10.0D, 9.0D, 10.0D))
    };

    protected static final VoxelShape[] SHAPES_SOUTH_HEAD = new VoxelShape[]{
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(6.0D, 2.0D, 11.0D, 10.0D, 6.0D, 16.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 11.0D, 14.0D, 5.0D, 16.0D), Block.box(6.0D, 5.0D, 15.0D, 10.0D, 15.0D, 16.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 11.0D, 14.0D, 8.0D, 16.0D), Block.box(6.0D, 8.0D, 15.0D, 10.0D, 15.0D, 16.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 13.0D, 14.0D, 13.0D,16.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 10.0D, 14.0D, 13.0D,16.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 7.0D, 14.0D, 13.0D, 16.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 4.0D, 14.0D, 13.0D, 16.0D)),
    };

    protected static final VoxelShape[] SHAPES_SOUTH_FOOT = new VoxelShape[]{
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(6.0D, 2.0D, 0.0D, 10.0D, 6.0D, 5.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 5.0D, 6.0D), Block.box(6.0D, 5.0D, 0.0D, 10.0D, 15.0D, 3.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 8.0D, 6.0D), Block.box(6.0D, 8.0D, 0.0D, 10.0D, 15.0D, 3.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 13.0D, 6.0D), Block.box(6.0D, 5.0D, 6.0D, 10.0D, 9.0D, 13.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 13.0D, 6.0D), Block.box(6.0D, 5.0D, 6.0D, 10.0D, 9.0D, 13.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 13.0D, 6.0D), Block.box(6.0D, 5.0D, 6.0D, 10.0D, 9.0D, 13.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(2.0D, 2.0D, 0.0D, 14.0D, 13.0D, 6.0D), Block.box(6.0D, 5.0D, 6.0D, 10.0D, 9.0D, 13.0D))
    };

    protected static final VoxelShape[] SHAPES_WEST_HEAD = new VoxelShape[]{
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 6.0D, 5.0D, 6.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 5.0D, 5.0D, 14.0D), Block.box(0.0D, 5.0D, 6.0D, 1.0D, 15.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 5.0D, 8.0D, 14.0D), Block.box(0.0D, 8.0D, 6.0D, 1.0D, 15.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 3.0D, 13.0D,14.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 6.0D, 13.0D,14.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 9.0D, 13.0D, 14.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 12.0D, 13.0D, 14.0D)),
    };

    protected static final VoxelShape[] SHAPES_WEST_FOOT = new VoxelShape[]{
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(11.0D, 2.0D, 6.0D, 16.0D, 6.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(10.0D, 2.0D, 2.0D, 16.0D, 5.0D, 14.0D), Block.box(13.0D, 5.0D, 6.0D, 16.0D, 15.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(10.0D, 2.0D, 2.0D, 16.0D, 8.0D, 14.0D), Block.box(13.0D, 8.0D, 6.0D, 16.0D, 15.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(10.0D, 2.0D, 2.0D, 16.0D, 13.0D, 14.0D), Block.box(3.0D, 5.0D, 6.0D, 10.0D, 9.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(10.0D, 2.0D, 2.0D, 16.0D, 13.0D, 14.0D), Block.box(3.0D, 5.0D, 6.0D, 10.0D, 9.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(10.0D, 2.0D, 2.0D, 16.0D, 13.0D, 14.0D), Block.box(3.0D, 5.0D, 6.0D, 10.0D, 9.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(10.0D, 2.0D, 2.0D, 16.0D, 13.0D, 14.0D), Block.box(3.0D, 5.0D, 6.0D, 10.0D, 9.0D, 10.0D))
    };

    protected static final VoxelShape[] SHAPES_EAST_HEAD = new VoxelShape[]{
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(11.0D, 2.0D, 6.0D, 16.0D, 6.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(11.0D, 2.0D, 2.0D, 16.0D, 5.0D, 14.0D), Block.box(15.0D, 5.0D, 6.0D, 16.0D, 15.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(11.0D, 2.0D, 2.0D, 16.0D, 8.0D, 14.0D), Block.box(15.0D, 8.0D, 6.0D, 16.0D, 15.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(13.0D, 2.0D, 2.0D, 16.0D, 13.0D,14.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(10.0D, 2.0D, 2.0D, 16.0D, 13.0D,14.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(7.0D, 2.0D, 2.0D, 16.0D, 13.0D, 14.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(4.0D, 2.0D, 2.0D, 16.0D, 13.0D, 14.0D)),
    };

    protected static final VoxelShape[] SHAPES_EAST_FOOT = new VoxelShape[]{
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 6.0D, 5.0D, 6.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 6.0D, 5.0D, 14.0D), Block.box(0.0D, 5.0D, 6.0D, 3.0D, 15.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 6.0D, 8.0D, 14.0D), Block.box(0.0D, 8.0D, 6.0D, 3.0D, 15.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 6.0D, 13.0D, 14.0D), Block.box(6.0D, 5.0D, 6.0D, 13.0D, 9.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 6.0D, 13.0D, 14.0D), Block.box(6.0D, 5.0D, 6.0D, 13.0D, 9.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 6.0D, 13.0D, 14.0D), Block.box(6.0D, 5.0D, 6.0D, 13.0D, 9.0D, 10.0D)),
            Shapes.or(Block.box(0.0D, 0.0D, 0.0D, 16.0D, 2.0D, 16.0D), Block.box(0.0D, 2.0D, 2.0D, 6.0D, 13.0D, 14.0D), Block.box(6.0D, 5.0D, 6.0D, 13.0D, 9.0D, 10.0D))
    };


    public DragonLegBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.getStateDefinition().any().setValue(FACING, Direction.NORTH).setValue(SERVINGS, 6).setValue(PART, BedPart.HEAD));
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int servings = state.getValue(SERVINGS);
        boolean head = state.getValue(PART) == BedPart.HEAD;
        return switch (state.getValue(FACING)) {
            case SOUTH -> head ? SHAPES_SOUTH_HEAD[servings] : SHAPES_SOUTH_FOOT[servings];
            case WEST -> head ? SHAPES_WEST_HEAD[servings] : SHAPES_WEST_FOOT[servings];
            case EAST -> head ? SHAPES_EAST_HEAD[servings] : SHAPES_EAST_FOOT[servings];
            default -> head ? SHAPES_NORTH_HEAD[servings] : SHAPES_NORTH_FOOT[servings];
        };
    }

    private static Direction getNeighbourDirection(BedPart part, Direction direction) {
        return part == BedPart.HEAD ? direction : direction.getOpposite();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, SERVINGS, PART);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
            Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        if (direction == getNeighbourDirection(state.getValue(PART), state.getValue(FACING))) {
            return state.canSurvive(level, pos) && neighborState.is(this) && neighborState.getValue(PART) != state.getValue(PART)
                    ? state : Blocks.AIR.defaultBlockState();
        }
        return !state.canSurvive(level, pos) ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide() && player.isCreative()) {
            BedPart part = state.getValue(PART);
            if (part == BedPart.FOOT) {
                BlockPos headPos = pos.relative(getNeighbourDirection(part, state.getValue(FACING)));
                BlockState headState = level.getBlockState(headPos);
                if (headState.is(this) && headState.getValue(PART) == BedPart.HEAD) {
                    level.setBlock(headPos, Blocks.AIR.defaultBlockState(), 35);
                    level.levelEvent(player, 2001, headPos, Block.getId(headState));
                }
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction direction = context.getHorizontalDirection();
        BlockPos pos = context.getClickedPos();
        BlockPos other = pos.relative(direction);
        Level level = context.getLevel();
        return level.getBlockState(other).canBeReplaced(context) && level.getWorldBorder().isWithinBounds(other)
                ? this.defaultBlockState().setValue(FACING, direction) : null;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide()) {
            BlockPos footPos = pos.relative(state.getValue(FACING));
            level.setBlock(footPos, state.setValue(PART, BedPart.FOOT), 3);
            level.updateNeighborsAt(pos, Blocks.AIR);
            state.updateNeighbourShapes(level, pos, 3);
        }
    }

    @Override
    protected InteractionResult useItemOn(ItemStack heldStack, BlockState state, Level level, BlockPos pos, Player player,
            InteractionHand hand, BlockHitResult hit) {
        int servings = state.getValue(SERVINGS);
        if (servings == 0) {
            level.playSound(null, pos, SoundEvents.WOOD_BREAK, SoundSource.PLAYERS, 1.0F, 1.0F);
            level.destroyBlock(pos, true);
            return InteractionResult.SUCCESS;
        }
        if (heldStack.is(Items.BOWL)) {
            return takeServing(level, pos, state, player, hand);
        }
        player.sendOverlayMessage(TextUtils.block("feast.use_container", new ItemStack(Items.BOWL).getHoverName()));
        return InteractionResult.SUCCESS;
    }

    protected InteractionResult takeServing(Level level, BlockPos pos, BlockState state, Player player, InteractionHand hand) {
        int servings = state.getValue(SERVINGS);
        BlockPos pairPos = pos.relative(getNeighbourDirection(state.getValue(PART), state.getValue(FACING)));
        BlockState pairState = level.getBlockState(pairPos);
        ItemStack held = player.getItemInHand(hand);
        if (pairState.is(this)) {
            level.setBlock(pairPos, pairState.setValue(SERVINGS, servings - 1), 3);
        }
        level.setBlock(pos, state.setValue(SERVINGS, servings - 1), 3);
        if (!player.isCreative()) {
            held.shrink(1);
        }
        ItemStack serving = new ItemStack(ModItems.DRAGON_LEG_WITH_SAUCE);
        if (!player.getInventory().add(serving)) {
            player.drop(serving, false, Prediction.PREDICTED);
        }
        level.playSound(null, pos, SoundEvents.ARMOR_EQUIP_GENERIC.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
        return InteractionResult.SUCCESS;
    }
}
