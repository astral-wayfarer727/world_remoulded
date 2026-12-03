package astro.treeandgeo.world.tree;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.trunk.GiantTrunkPlacer;
import net.minecraft.world.gen.trunk.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;

public class MegaOakTrunkPlacer extends GiantTrunkPlacer {
    public static final MapCodec<MegaOakTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).apply(instance,
            MegaOakTrunkPlacer::new)
    );

    public MegaOakTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    @Override
    protected TrunkPlacerType<?> getType() {
        return TAGTrunkPlacerTypes.MEGA_OAK_TRUNK_PLACER;
    }

    @Override
    public List<FoliagePlacer.TreeNode> generate(
            TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config
    ) {
        List<FoliagePlacer.TreeNode> list = Lists.<FoliagePlacer.TreeNode>newArrayList();
        list.addAll(super.generate(world, replacer, random, height, startPos, config));

        //This is probably disgustingly innefficient but the only way my smooth brain could figure out how to get enough branches
        for (int i = height - 2 - random.nextInt(2); i > height / 1.75; i -= 1 + random.nextInt(1)) {
            float f = random.nextFloat() * (float) (Math.PI * 2);
            int j = 0;
            int k = 0;

            for (int l = 0; l < 6; l++) {
                j = (int) (1.5F + MathHelper.cos(f) * l);
                k = (int) (1.5F + MathHelper.sin(f) * l);
                BlockPos blockPos = startPos.add(j, i - 3 + l / 2, k);
                this.getAndSetState(world, replacer, random, blockPos, config, state -> state.withIfExists(PillarBlock.AXIS, this.getLogAxis(startPos, blockPos)));
            }

            list.add(new FoliagePlacer.TreeNode(startPos.add(j, i, k), 0, false));
        }

        for (int i = height - 2 - random.nextInt(2); i > height / 1.75; i -= 1 + random.nextInt(1)) {
            float f = random.nextFloat() * (float) (Math.PI * 2);
            int j = 0;
            int k = 0;

            for (int l = 0; l < 7; l++) {
                j = (int) (1.5F + MathHelper.cos(f) * l);
                k = (int) (1.5F + MathHelper.sin(f) * l);
                BlockPos blockPos = startPos.add(j, i - 3 + l / 2, k);
                this.getAndSetState(world, replacer, random, blockPos, config, state -> state.withIfExists(PillarBlock.AXIS, this.getLogAxis(startPos, blockPos)));
            }

            list.add(new FoliagePlacer.TreeNode(startPos.add(j, i, k), 0, false));
        }

        for (int i = height - 2 - random.nextInt(2); i > height / 2.25; i -= 1 + random.nextInt(1)) {
            float f = random.nextFloat() * (float) (Math.PI * 2);
            int j = 0;
            int k = 0;

            for (int l = 0; l < 8; l++) {
                j = (int) (1.5F + MathHelper.cos(f) * l);
                k = (int) (1.5F + MathHelper.sin(f) * l);
                BlockPos blockPos = startPos.add(j, i - 4 + l / 2, k);
                this.getAndSetState(world, replacer, random, blockPos, config, state -> state.withIfExists(PillarBlock.AXIS, this.getLogAxis(startPos, blockPos)));
            }

            list.add(new FoliagePlacer.TreeNode(startPos.add(j, i, k), 0, false));
        }

        return list;
    }

    private Direction.Axis getLogAxis(BlockPos branchStart, BlockPos branchEnd) {
        Direction.Axis axis = Direction.Axis.Y;
        int i = Math.abs(branchEnd.getX() - branchStart.getX());
        int j = Math.abs(branchEnd.getZ() - branchStart.getZ());
        int k = Math.max(i, j);
        if (k > 0) {
            if (i == k) {
                axis = Direction.Axis.X;
            } else {
                axis = Direction.Axis.Z;
            }
        }

        return axis;
    }
}
