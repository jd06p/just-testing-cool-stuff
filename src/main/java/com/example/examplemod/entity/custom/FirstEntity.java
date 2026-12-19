package com.example.examplemod.entity.custom;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class FirstEntity extends PathfinderMob implements GeoEntity {

    public FirstEntity(EntityType<? extends PathfinderMob>type,
                       Level level){
        super(type,level);
    }

    private final AnimatableInstanceCache cache =
            GeckoLibUtil.createInstanceCache(this);

    private static final RawAnimation IDLE=
            RawAnimation.begin().thenLoop("idle");

    private static final RawAnimation WALK=
            RawAnimation.begin().thenLoop("walk");

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH,20.0)
                .add(Attributes.MOVEMENT_SPEED,0.25)
                .add(Attributes.FOLLOW_RANGE, 16.0);
    }

    @Override
    protected void registerGoals(){
        super.registerGoals();

        this.goalSelector.addGoal(0, new FloatGoal(this));

        this.goalSelector.addGoal(1,
                new WaterAvoidingRandomStrollGoal(this,1.0));

        this.goalSelector.addGoal(2,
                new LookAtPlayerGoal(this, Player.class, 8.0f));

        this.goalSelector.addGoal(3,
                new RandomLookAroundGoal(this));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache(){
        return this.cache;
    }

    @Override
    public void registerControllers(
            AnimatableManager.ControllerRegistrar controllers) {

        controllers.add(new AnimationController<>(
                this,
                "movement_controller",
                5,
                state -> {
                    if (state.isMoving()) {
                        return state.setAndContinue(WALK);
                    }

                    return state.setAndContinue(IDLE);
                }
        ));
    }

}
