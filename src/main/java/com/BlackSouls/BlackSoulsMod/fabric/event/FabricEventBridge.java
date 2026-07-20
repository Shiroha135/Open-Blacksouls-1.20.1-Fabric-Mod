package com.BlackSouls.BlackSoulsMod.fabric.event;

import com.BlackSouls.BlackSoulsMod.fabric.event.entity.EntityJoinLevelEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.entity.EntityLeaveLevelEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.level.BlockEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.living.MobSpawnEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.player.AttackEntityEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.player.PlayerEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.player.PlayerInteractEvent;
import com.BlackSouls.BlackSoulsMod.fabric.event.server.ServerAboutToStartEvent;
import com.BlackSouls.BlackSoulsMod.handler.BlackAshDeathKeepHandler;
import com.BlackSouls.BlackSoulsMod.handler.DimensionRuleHandler;
import com.BlackSouls.BlackSoulsMod.handler.ServerEventHandler;
import com.BlackSouls.BlackSoulsMod.handler.SkillEventHandler;
import com.BlackSouls.BlackSoulsMod.handler.StatEventHandler;
import com.BlackSouls.BlackSoulsMod.network.BSScoreboardSync;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Mob;

public final class FabricEventBridge {
    private FabricEventBridge() {
    }

    public static void register() {
        ServerLifecycleEvents.SERVER_STARTING.register(server ->
                ServerEventHandler.onServerAboutToStart(new ServerAboutToStartEvent(server)));

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.getPlayer();
            PlayerEvent.PlayerLoggedInEvent event = new PlayerEvent.PlayerLoggedInEvent(player);
            StatEventHandler.onPlayerLoggedIn(event);
            SkillEventHandler.onPlayerLogin(event);
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            PlayerEvent.PlayerLoggedOutEvent event = new PlayerEvent.PlayerLoggedOutEvent(handler.getPlayer());
            BlackAshDeathKeepHandler.onPlayerLoggedOut(event);
            BSScoreboardSync.onPlayerLogout(event);
        });

        ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
            PlayerEvent.Clone event = new PlayerEvent.Clone(newPlayer, oldPlayer, !alive);
            StatEventHandler.onPlayerClone(event);
            SkillEventHandler.onPlayerClone(event);
            BlackAshDeathKeepHandler.onPlayerClone(event);
        });

        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            PlayerEvent.PlayerRespawnEvent event = new PlayerEvent.PlayerRespawnEvent(newPlayer);
            StatEventHandler.onPlayerRespawn(event);
            SkillEventHandler.onPlayerRespawn(event);
            ServerEventHandler.onPlayerRespawn(event);
        });

        ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.register((player, origin, destination) -> {
            PlayerEvent.PlayerChangedDimensionEvent event = new PlayerEvent.PlayerChangedDimensionEvent(player);
            StatEventHandler.onPlayerChangeDimension(event);
            SkillEventHandler.onPlayerDimensionChange(event);
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                TickEvent.PlayerTickEvent event = new TickEvent.PlayerTickEvent(TickEvent.Phase.END, TickEvent.Side.SERVER, player);
                StatEventHandler.onPlayerTick(event);
                SkillEventHandler.onPlayerTick(event);
                BSScoreboardSync.onPlayerTick(event);
            }
        });

        ServerEntityEvents.ENTITY_LOAD.register((entity, level) -> {
            SkillEventHandler.onMonsterSpawn(new EntityJoinLevelEvent(entity, level));
            if (entity instanceof Mob mob) {
                MobSpawnEvent.FinalizeSpawn spawnEvent = new MobSpawnEvent.FinalizeSpawn(mob, level);
                DimensionRuleHandler.onMobSpawn(spawnEvent);
                if (spawnEvent.isCanceled()) {
                    entity.discard();
                }
            }
        });

        ServerEntityEvents.ENTITY_UNLOAD.register((entity, level) ->
                SkillEventHandler.onMonsterLeave(new EntityLeaveLevelEvent(entity, level)));

        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {
            BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(level, pos, state, player);
            DimensionRuleHandler.onBlockBreak(event);
            if (!event.isCanceled()) {
                StatEventHandler.onBonfireBreak(event);
                StatEventHandler.onPurgeOreBreak(event);
            }
            return !event.isCanceled();
        });

        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
            PlayerInteractEvent.RightClickBlock event = new PlayerInteractEvent.RightClickBlock(player, level, hand, hitResult.getBlockPos());
            SkillEventHandler.onPlayerInteract(event);
            StatEventHandler.onCampfireInteract(event);
            ServerEventHandler.onBonfireInteract(event);
            return event.isCanceled() ? event.getCancellationResult() : InteractionResult.PASS;
        });

        UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            PlayerInteractEvent event = new PlayerInteractEvent(player, level, hand);
            SkillEventHandler.onPlayerInteract(event);
            return event.isCanceled() ? InteractionResult.FAIL : InteractionResult.PASS;
        });

        UseItemCallback.EVENT.register((player, level, hand) -> {
            PlayerInteractEvent event = new PlayerInteractEvent(player, level, hand);
            SkillEventHandler.onPlayerInteract(event);
            return event.isCanceled()
                    ? InteractionResultHolder.fail(player.getItemInHand(hand))
                    : InteractionResultHolder.pass(player.getItemInHand(hand));
        });

        AttackEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            AttackEntityEvent event = new AttackEntityEvent(player, entity);
            SkillEventHandler.onPlayerAttackCheck(event);
            return event.isCanceled() ? InteractionResult.FAIL : InteractionResult.PASS;
        });

        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) ->
                ServerEventHandler.onLootTableLoad(new LootTableLoadEvent(id, tableBuilder)));
    }
}
