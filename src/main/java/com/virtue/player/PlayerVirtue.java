package com.virtue.player;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.nbt.CompoundTag;

public class PlayerVirtue {

    private static final String VIRTUE_TAG = "virtue";

    // 获取功德值
    public static int getVirtue(ServerPlayer player) {

        CompoundTag data = player.getPersistentData();

        return data.getInt(VIRTUE_TAG);
    }

    // 增加功德值
    public static void addVirtue(ServerPlayer player, int amount) {

        CompoundTag data = player.getPersistentData();

        int current = data.getInt(VIRTUE_TAG);

        data.putInt(VIRTUE_TAG, current + amount);
    }
}
