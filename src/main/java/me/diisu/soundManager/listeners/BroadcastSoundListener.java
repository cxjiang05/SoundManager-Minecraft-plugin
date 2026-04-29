package me.diisu.soundManager.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class BroadcastSoundListener implements Listener {
   @EventHandler
   public void onBroadcast(PlayerCommandPreprocessEvent event) {
      String msg = event.getMessage().toLowerCase();
      if (msg.startsWith("/broadcast ") || msg.startsWith("/shout ") || msg.startsWith("/bc ") || msg.startsWith("/bcast ")) {
         for(Player player : Bukkit.getOnlinePlayers()) {
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BELL, SoundCategory.MASTER, 1.3F, 0.5F);
         }
      }

   }
}
