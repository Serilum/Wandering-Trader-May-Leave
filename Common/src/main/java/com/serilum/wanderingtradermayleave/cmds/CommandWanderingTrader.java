package com.serilum.wanderingtradermayleave.cmds;

import com.mojang.brigadier.CommandDispatcher;
import com.serilum.collective.functions.MessageFunctions;
import com.serilum.wanderingtradermayleave.mixin.WanderingTraderSpawnerInvoker;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.npc.wanderingtrader.WanderingTraderSpawner;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class CommandWanderingTrader {
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("wandering-trader").requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
			.then(Commands.literal("spawn")
			.executes((command) -> {
				CommandSourceStack source = command.getSource();
				Player player = source.getPlayer();
				if (player == null) {
					MessageFunctions.sendTranslatableMessage(source, "collective.shared.message.playeronly", ChatFormatting.RED);
					return 0;
				}

				Level level = player.level();

				if (level.isClientSide()) {
					return 0;
				}

				//noinspection ConstantValue
				for (int triesLeft = 20; triesLeft > 0; triesLeft--) {
					WanderingTraderSpawner wanderingTraderSpawner = new WanderingTraderSpawner(level.getServer().getDataStorage());
					if (((WanderingTraderSpawnerInvoker)wanderingTraderSpawner).invokeSpawn((ServerLevel)level)) {
						MessageFunctions.sendTranslatableMessage(player, "collective.shared.message.wanderingtraderspawnsuccesful", ChatFormatting.DARK_GREEN);
						return 1;
					}
				}

				MessageFunctions.sendTranslatableMessage(player, "collective.shared.message.wanderingtraderspawnfailed", ChatFormatting.RED);
				return 1;
			}))
		);
	}
}
