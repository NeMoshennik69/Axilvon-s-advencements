package com.axilvon.advancements;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.client.gui.advancements.AdvancementTabType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.Resource;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class AdvancementTabs {
    public static final ResourceKey<AdvancementTabType> CRAZY_TAB_KEY = ResourceKey.create(
        Registries.ADVANCEMENT_TAB_TYPE, new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "crazy"));
    
    public static final ResourceKey<AdvancementTabType> LIGHT_TAB_KEY = ResourceKey.create(
        Registries.ADVANCEMENT_TAB_TYPE, new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "light"));

    public static void register() {
        // Register custom advancement tab types
        Registry.register(Registries.ADVANCEMENT_TAB_TYPE, CRAZY_TAB_KEY, createCrazyTabType());
        Registry.register(Registries.ADVANCEMENT_TAB_TYPE, LIGHT_TAB_KEY, createLightTabType());
    }

    private static AdvancementTabType createCrazyTabType() {
        return new AdvancementTabType(
            new ItemStack(Items.BEDROCK),
            Component.translatable("advancements.axilvonadvancements.crazy.root.title"),
            Component.translatable("advancements.axilvonadvancements.crazy.root.description"),
            new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "textures/gui/advancements/backgrounds/crazy.png"),
            AdvancementTabType.TabLayout.GRID
        );
    }

    private static AdvancementTabType createLightTabType() {
        return new AdvancementTabType(
            new ItemStack(Items.GLOWSTONE),
            Component.translatable("advancements.axilvonadvancements.light.root.title"),
            Component.translatable("advancements.axilvonadvancements.light.root.description"),
            new ResourceLocation(AxilvonAdvancementsClient.MOD_ID, "textures/gui/advancements/backgrounds/light.png"),
            AdvancementTabType.TabLayout.GRID
        );
    }
}