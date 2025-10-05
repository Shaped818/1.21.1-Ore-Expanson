package net.shaped818.oreexpanson.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {
    public static final FoodProperties CANNED_TITANIUMAPPLE = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(1.2F)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200,0),1.0F)
            .effect(new MobEffectInstance(MobEffects.HEAL,100,0),.10F)
            .build();



}
