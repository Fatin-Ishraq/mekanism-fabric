package mekanism.fabric.client;

import mekanism.client.MekanismClient;
import mekanism.fabric.EventBusSubscribers;
import mekanism.fabric.MekanismFabric;
import mekanism.fabric.client.bridge.ClientBridge;
import mekanism.fabric.client.bridge.ClientLevelEventBridge;
import mekanism.neoshim.neoforge.common.NeoForge;
import net.fabricmc.api.ClientModInitializer;

/** Fabric client entrypoint: constructs Mekanism's client mod class and drives the client-side mod-bus events. */
public class MekanismFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        new MekanismClient(MekanismFabric.container(), MekanismFabric.container().getEventBus());
        EventBusSubscribers.registerClient(MekanismFabric.container().getEventBus());
        mekanism.fabric.ModuleLoader.constructClientModules();
        // Before ClientBridge so the client level is known when its LoggingIn event reaches Mekanism
        ClientLevelEventBridge.init(NeoForge.EVENT_BUS);
        ClientBridge.init(MekanismFabric.container());
    }
}
