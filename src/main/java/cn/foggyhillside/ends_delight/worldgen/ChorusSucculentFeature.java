package cn.foggyhillside.ends_delight.worldgen;

import cn.foggyhillside.ends_delight.block.ChorusSucculentBlock;
import cn.foggyhillside.ends_delight.registry.ModBlocks;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

// Một đám Cây mọng nước chorus quanh điểm gốc (20 lần thử, mỗi cây 1-3 nhánh).
// 26.3: Feature thành interface không cấu hình, đăng ký MapCodec vào FEATURE_TYPE (như WildRiceFeature của FD).
public class ChorusSucculentFeature implements Feature {
    public static final MapCodec<ChorusSucculentFeature> CODEC = MapCodec.unit(new ChorusSucculentFeature());
    private static final int TRIES = 20;

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        int placed = 0;
        for (int k = 0; k < TRIES; ++k) {
            int dx = random.nextInt(8) - random.nextInt(8);
            int dz = random.nextInt(8) - random.nextInt(8);
            int y = level.getHeight(Heightmap.Types.WORLD_SURFACE, origin.getX() + dx, origin.getZ() + dz);
            BlockPos pos = new BlockPos(origin.getX() + dx, y, origin.getZ() + dz);
            BlockState state = ModBlocks.CHORUS_SUCCULENT.defaultBlockState().setValue(ChorusSucculentBlock.SUCCULENT, random.nextInt(3) + 1);
            if (state.canSurvive(level, pos)) {
                level.setBlock(pos, state, 2);
                ++placed;
            }
        }
        return placed > 0;
    }
}
