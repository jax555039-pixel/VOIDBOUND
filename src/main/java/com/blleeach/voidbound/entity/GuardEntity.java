package com.blleeach.voidbound.entity;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
//import;
//import;
//import;
//import;
//import;

public class GuardEntity extends Monster {

    public GuardEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    //ATTRIBUTES
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
        .add(Attributes.MAX_HEALTH, 40.0)
        .add(Attributes.MOVEMENT_SPEED, 0.30)
        .add(Attributes.ATTACK_DAMAGE, 6.0)
        .add(Attributes.FOLLOW_RANGE, 80.0);
    }



    //BEHAVIOR

    @Override
    protected void registerGoals() {
        super.registerGoals();

        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this,Player.class, 80.0F));

        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));

        this.goalSelector.addGoal(2, new OpenDoorGoal(this, true));

        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2D, true));
    } 
}
