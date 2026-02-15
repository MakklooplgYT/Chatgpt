im working on a hackathon project and we got pretty far me and you, right now i need to code a minecraft mod for nofalldamage, i already have the file NoFallCheat.java i just need the code for it, below is my attempt at it but it doesnt work

package com.mark.hackathon.cheats;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class NoFallCheat extends Cheat {

    private Thread tickThread;
    private boolean running = false;

    @Override
    public void onEnable() {
        super.onEnable();
        running = true;

        tickThread = new Thread(() -> {
            MinecraftClient client = MinecraftClient.getInstance();
            while (running) {
                ClientPlayerEntity player = client.player;
                if (player != null) {
                    player.fallDistance = 0f; // reset fall distance
                    if (player.isOnGround()) {
                        player.setVelocity(player.getVelocity().x, 0, player.getVelocity().z);
                    }
                }

                try {
                    Thread.sleep(10); // 10ms tick (~100 TPS)
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        tickThread.start();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        running = false;
        if (tickThread != null && tickThread.isAlive()) {
            tickThread.interrupt();
        }
    }
}
