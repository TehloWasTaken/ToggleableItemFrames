package net.iamaprogrammer.toggleableitemframes.test;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;

public class ToggleableItemFramesGameTest {
    private static final BlockPos SUPPORT = new BlockPos(2, 2, 2);

    @GameTest
    public void emptyHandTogglesVisibility(GameTestHelper helper) {
        ItemFrame frame = spawnFrame(helper);
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);

        use(player, frame, ItemStack.EMPTY, true);
        helper.assertTrue(frame.isInvisible(), "sneaking with an empty hand should hide the frame");
        helper.assertTrue(frame.getRotation() == 0, "toggling should not rotate the item");

        use(player, frame, ItemStack.EMPTY, true);
        helper.assertTrue(!frame.isInvisible(), "toggling twice should show the frame again");
        helper.succeed();
    }

    @GameTest
    public void otherInteractionsStayVanilla(GameTestHelper helper) {
        ItemFrame frame = spawnFrame(helper);
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);

        use(player, frame, ItemStack.EMPTY, false);
        use(player, frame, new ItemStack(Items.STICK), true);
        helper.assertTrue(!frame.isInvisible(), "only sneaking with an empty hand should hide the frame");
        helper.assertTrue(frame.getRotation() == 2, "other interactions should rotate the item");
        helper.succeed();
    }

    @GameTest
    public void fixedFramesCannotBeToggled(GameTestHelper helper) {
        ItemFrame frame = spawnFrame(helper);
        runCommand(helper, "data merge entity " + frame.getStringUUID() + " {Fixed:1b}");

        use(helper.makeMockPlayer(GameType.SURVIVAL), frame, ItemStack.EMPTY, true);
        helper.assertTrue(!frame.isInvisible(), "fixed frames should stay unchanged");
        helper.succeed();
    }

    private static ItemFrame spawnFrame(GameTestHelper helper) {
        helper.setBlock(SUPPORT, Blocks.STONE);
        ItemFrame frame = new ItemFrame(helper.getLevel(), helper.absolutePos(SUPPORT.north()), Direction.NORTH);
        frame.setItem(new ItemStack(Items.DIAMOND));
        helper.getLevel().addFreshEntity(frame);
        return frame;
    }

    private static void use(Player player, ItemFrame frame, ItemStack stack, boolean sneaking) {
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        player.setShiftKeyDown(sneaking);
        frame.interact(player, InteractionHand.MAIN_HAND, frame.position());
    }

    private static void runCommand(GameTestHelper helper, String command) {
        MinecraftServer server = helper.getLevel().getServer();
        server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), command);
    }
}
