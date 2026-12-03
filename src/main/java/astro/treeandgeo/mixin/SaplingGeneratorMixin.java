package astro.treeandgeo.mixin;

import astro.treeandgeo.world.tree.TAGSaplingGenerators;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SaplingBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SaplingBlock.class)
public class SaplingGeneratorMixin {
    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void newDarkOakGenerator(ServerWorld world, BlockPos pos, BlockState state, Random random, CallbackInfo ci) {
        Block currentBlock = (Block) (Object) this;

        if (currentBlock == Blocks.DARK_OAK_SAPLING) {
            ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
            TAGSaplingGenerators.NEW_DARK_OAK.generate(world, chunkGenerator, pos, state, random);
            ci.cancel();
        }
    }

    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void newPaleOakGenerator(ServerWorld world, BlockPos pos, BlockState state, Random random, CallbackInfo ci) {
        Block currentBlock = (Block) (Object) this;

        if (currentBlock == Blocks.PALE_OAK_SAPLING) {
            ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
            TAGSaplingGenerators.NEW_PALE_OAK.generate(world, chunkGenerator, pos, state, random);
            ci.cancel();
        }
    }

    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void newAcaciaGenerator(ServerWorld world, BlockPos pos, BlockState state, Random random, CallbackInfo ci) {
        Block currentBlock = (Block) (Object) this;

        if (currentBlock == Blocks.ACACIA_SAPLING) {
            ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
            TAGSaplingGenerators.NEW_ACACIA.generate(world, chunkGenerator, pos, state, random);
            ci.cancel();
        }
    }

    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void newCherryGenerator(ServerWorld world, BlockPos pos, BlockState state, Random random, CallbackInfo ci) {
        Block currentBlock = (Block) (Object) this;

        if (currentBlock == Blocks.CHERRY_SAPLING) {
            ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
            TAGSaplingGenerators.NEW_CHERRY.generate(world, chunkGenerator, pos, state, random);
            ci.cancel();
        }
    }

    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void newJungleGenerator(ServerWorld world, BlockPos pos, BlockState state, Random random, CallbackInfo ci) {
        Block currentBlock = (Block) (Object) this;

        if (currentBlock == Blocks.JUNGLE_SAPLING) {
            ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
            TAGSaplingGenerators.NEW_JUNGLE.generate(world, chunkGenerator, pos, state, random);
            ci.cancel();
        }
    }

    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void newOakGenerator(ServerWorld world, BlockPos pos, BlockState state, Random random, CallbackInfo ci) {
        Block currentBlock = (Block) (Object) this;

        if (currentBlock == Blocks.OAK_SAPLING) {
            ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
            TAGSaplingGenerators.NEW_OAK.generate(world, chunkGenerator, pos, state, random);
            ci.cancel();
        }
    }

    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void newSpruceGenerator(ServerWorld world, BlockPos pos, BlockState state, Random random, CallbackInfo ci) {
        Block currentBlock = (Block) (Object) this;

        if (currentBlock == Blocks.SPRUCE_SAPLING) {
            ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
            TAGSaplingGenerators.NEW_SPRUCE.generate(world, chunkGenerator, pos, state, random);
            ci.cancel();
        }
    }
}