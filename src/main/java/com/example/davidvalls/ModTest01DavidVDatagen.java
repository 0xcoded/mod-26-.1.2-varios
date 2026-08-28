package com.example.davidvalls;

import com.example.davidvalls.datagen.ModModelProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = ModTest01DavidV.MOD_ID)
public class ModTest01DavidVDatagen {
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutPut = generator.getPackOutput();

        generator.addProvider(true, new ModModelProvider(packOutPut));
    }
}
