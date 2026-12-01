package mekanism.fabric.client.bridge;

import mekanism.neoshim.bus.api.IEventBus;
import mekanism.neoshim.neoforge.event.level.LevelEvent;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;

/**
 * Fires {@link LevelEvent.Load} for client levels, as NeoForge does.
 * <p>
 * The common bridge only forwards Fabric's server level events, so on a client connected to a dedicated server no level load event was ever posted and
 * {@code Mekanism.playerState} stayed uninitialised. The first client tick in the world then crashed with "Player state level has not been initialized"
 * (the player gets disconnected, which players saw as the server crashing when they join). Single player hid this because the integrated server's level
 * load initialised the shared state.
 */
public final class ClientLevelEventBridge {

    private ClientLevelEventBridge() {
    }

    public static void init(IEventBus bus) {
        // Joining a server (or single player world): the client level exists once the login packet has been handled
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            if (client.level != null) {
                bus.post(new LevelEvent.Load(client.level));
            }
        });
        // Respawn / dimension change replaces the client level
        ClientLevelEvents.AFTER_CLIENT_LEVEL_CHANGE.register((client, level) -> bus.post(new LevelEvent.Load(level)));
    }
}
