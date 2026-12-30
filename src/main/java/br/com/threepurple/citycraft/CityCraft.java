package br.com.threepurple.citycraft;

import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(CityCraft.MOD_ID)
public class CityCraft {
    public static final String MOD_ID = "citycraft";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CityCraft() {
        LOGGER.info("CityCraft 0.1.0 initialized. A living city starts here!");
    }
}
