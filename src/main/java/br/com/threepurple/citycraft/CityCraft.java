package br.com.threepurple.citycraft;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(CityCraft.MOD_ID)
public class CityCraft {
    public static final String MOD_ID = "citycraft";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CityCraft() {
        var modEventBus = net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        LOGGER.info("CityCraft 0.1.0 initialized. Generator prototype registered.");
    }
}
