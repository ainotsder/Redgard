package de.redstonia.ravengard.commands;

import com.mojang.brigadier.CommandDispatcher;
import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.tag.RavengardClass;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class ForceSelectClassCommand {
    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
        var cmd = literal("forceselectclass");
        for(int i = 0; i < RavengardClass.values().length; i++) {
            final int iCopy = i;
            cmd.then(literal(RavengardClass.values()[i].toString()).executes(_ -> setClass(iCopy)));
        }
        dispatcher.register(cmd);
    }

    private static int setClass(int i) {
        Redgard.forceSetSelectedClass(RavengardClass.values()[i]);
        return 0;
    }
}
