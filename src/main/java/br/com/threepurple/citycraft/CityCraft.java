package br.com.threepurple.citycraft;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(CityCraft.MOD_ID)
public class CityCraft {
    public static final String MOD_ID = "citycraft";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CityCraft() {
        ModItems.register(net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus());
        LOGGER.info("CityCraft 0.1.0 initialized. A living city starts here!");
    }
}
