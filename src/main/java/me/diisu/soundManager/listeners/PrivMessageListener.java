package me.diisu.soundManager.listeners;

import com.earth2me.essentials.messaging.IMessageRecipient;
import net.ess3.api.events.PrivateMessageSentEvent;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class PrivMessageListener implements Listener {
   @EventHandler
   public void pingRecipient(PrivateMessageSentEvent event) {
      IMessageRecipient recipient = event.getRecipient();
      Player player = Bukkit.getPlayerExact(recipient.getName());
      if (player != null) {
         player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BELL, SoundCategory.MASTER, 1.3F, 1.0F);
      }
   }
}
