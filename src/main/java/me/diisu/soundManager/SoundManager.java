package me.diisu.soundManager;

import me.diisu.soundManager.listeners.BroadcastSoundListener;
import me.diisu.soundManager.listeners.PrivMessageListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class SoundManager extends JavaPlugin {
   public void onEnable() {
      this.getServer().getPluginManager().registerEvents(new BroadcastSoundListener(), this);
      this.getServer().getPluginManager().registerEvents(new PrivMessageListener(), this);
   }

   public void onDisable() {
   }
}
