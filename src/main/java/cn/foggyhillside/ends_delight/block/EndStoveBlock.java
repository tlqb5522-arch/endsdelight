package cn.foggyhillside.ends_delight.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import vectorwing.farmersdelight.common.block.StoveBlock;

// Bếp End: dùng nguyên StoveBlock của FD (khói, lửa, tiếng lách tách, StoveBlockEntity 6 ô); khác model và ánh sáng.
public class EndStoveBlock extends StoveBlock {
    public EndStoveBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}
