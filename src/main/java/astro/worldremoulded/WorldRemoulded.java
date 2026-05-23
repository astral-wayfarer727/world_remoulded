package astro.worldremoulded;

import net.fabricmc.api.ModInitializer;
import astro.worldremoulded.blocks.ModBlocks;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WorldRemoulded implements ModInitializer {
	public static final String MOD_ID = "world_remoulded";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.registerBlocks();
	}
}