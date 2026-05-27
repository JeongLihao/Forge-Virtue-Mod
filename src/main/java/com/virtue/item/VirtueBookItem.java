package com.virtue.item;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.Nullable;
import com.virtue.player.PlayerVirtue;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;

import java.util.List;
public class VirtueBookItem extends Item {
    public VirtueBookItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack,
                                @Nullable Level level,
                                List<Component> tooltip,
                                TooltipFlag flag) {

        tooltip.add(Component.literal("§6浅野说要有功德"));

        // 读取 NBT
        if (stack.hasTag() && stack.getTag().contains("Virtue")) {

            int virtue = stack.getTag().getInt("Virtue");

            tooltip.add(Component.literal("§e当前功德: " + virtue));
        }
        else {

            tooltip.add(Component.literal("§7尚未记录功德"));
        }

        tooltip.add(Component.literal("§8右键刷新功德薄"));

        super.appendHoverText(stack, level, tooltip, flag);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level,
                                                  Player player,
                                                  InteractionHand hand) {

        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {

            int virtue = PlayerVirtue.getVirtue(serverPlayer);

            // 写入 NBT
            stack.getOrCreateTag().putInt("Virtue", virtue);
        }

        return InteractionResultHolder.success(stack);
    }

}
