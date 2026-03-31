package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SpawnEffect extends AprilEvent {
    private final List<PotionEffectType> EFFECTS = Arrays.stream(PotionEffectType.values())
            .filter(e -> e != PotionEffectType.HARM)
            .toList();

    public SpawnEffect() {
        super("spawnEffect");
    }

    @Override
    public boolean trigger() {
        if (Util.getOnlinePlayers().isEmpty()) return false;
        List<PotionEffectType> effects = new ArrayList<>(EFFECTS);

        for (Player player : Util.getOnlinePlayers()) {
            Collections.shuffle(effects);
            PotionEffectType effect = effects.get(0);
            player.addPotionEffect(new PotionEffect(effect, 20 * 30, 0, false, true, true));
        }

        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Effekte wurden verteilt!");
        return true;
    }
}
