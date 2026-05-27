package com.virtue.event;

import com.virtue.VirtueMod;
import com.virtue.player.PlayerVirtue;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.network.chat.Component;
import net.minecraftforge.event.TickEvent;

@Mod.EventBusSubscriber(modid = VirtueMod.MODID)
public class KillEventHandler {

    @SubscribeEvent
    public static void onEntityKilled(LivingDeathEvent event) {

        LivingEntity target = event.getEntity();

        DamageSource source = event.getSource();

        // 必须是玩家击杀
        if (!(source.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        // 玩家 UUID
        var uuid = player.getUUID();

        // 击杀动物：-2
        if (target instanceof Animal) {
            //功德值临时测试数值
            PlayerVirtue.addVirtue(player, -2);

            int virtue = PlayerVirtue.getVirtue(player);

            updateEffects(player,virtue);
            //将功德值显示在聊天栏（仅测试用已废弃）
//            player.sendSystemMessage(
//                    Component.literal("当前功德值: " + virtue)
//            );
        }

        // 击杀怪物：+2
        else if (target instanceof Monster) {
            //功德值临时测试数值
            PlayerVirtue.addVirtue(player, 2);

            int virtue = PlayerVirtue.getVirtue(player);
            updateEffects(player,virtue);

            //将功德值显示在聊天栏（仅测试用已废弃）
//            player.sendSystemMessage(
//                    Component.literal("当前功德值: " + virtue)
//            );
        }
    }
    private static void updateEffects(ServerPlayer player, int virtue) {

        // 先移除旧效果
        player.removeEffect(MobEffects.WEAKNESS);
        player.removeEffect(MobEffects.DAMAGE_BOOST);

        // 功德值 <= -100
        if (virtue <= -100) {

            player.addEffect(new MobEffectInstance(
                    MobEffects.WEAKNESS,
                    220,
                    0
            ));
        }

        // 功德值 >= 100
        else if (virtue >= 100) {

            player.addEffect(new MobEffectInstance(
                    MobEffects.DAMAGE_BOOST,
                    220,
                    1
            ));
        }
    }
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {

        // 只在服务端执行
        if (!(event.player instanceof ServerPlayer player)) {
            return;
        }

        // 只在 Tick 结束阶段执行
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        int virtue = PlayerVirtue.getVirtue(player.connection.getPlayer());

        updateEffects(player, virtue);
    }
}
