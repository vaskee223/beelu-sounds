package com.beelusounds;

import com.google.inject.Provides;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.Player;
import net.runelite.api.events.ActorDeath;
import net.runelite.api.events.SoundEffectPlayed;
import net.runelite.client.audio.AudioPlayer;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

import javax.inject.Inject;
import java.io.BufferedInputStream;
import java.io.InputStream;

@Slf4j
@PluginDescriptor(
    name = "Beelu Sounds",
    description = "Replace in-game sounds with custom audio files",
    tags = {"sound", "audio", "death", "custom", "music"}
)
public class BeeluSoundsPlugin extends Plugin
{
    @Inject
    private Client client;

    @Inject
    private BeeluSoundsConfig config;

    @Inject
    private AudioPlayer audioPlayer;

    private boolean playerJustDied = false;

    @Provides
    BeeluSoundsConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(BeeluSoundsConfig.class);
    }

    @Override
    protected void startUp()
    {
        log.info("Beelu Sounds plugin started");
        playerJustDied = false;
    }

    @Override
    protected void shutDown()
    {
        log.info("Beelu Sounds plugin stopped");
        playerJustDied = false;
    }

    @Subscribe
    public void onActorDeath(ActorDeath actorDeath)
    {
        if (!(actorDeath.getActor() instanceof Player))
        {
            return;
        }

        Player player = (Player) actorDeath.getActor();
        if (player == client.getLocalPlayer())
        {
            log.debug("Local player died, playing custom death sound");
            playerJustDied = true;
            playCustomDeathSound();
        }
    }

    @Subscribe
    public void onSoundEffectPlayed(SoundEffectPlayed soundEffectPlayed)
    {
        int soundId = soundEffectPlayed.getSoundId();

        // Mute original death sound if player just died
        if (playerJustDied && config.muteOriginal())
        {
            soundEffectPlayed.consume();
            log.debug("Muted original death sound (ID: {})", soundId);
            return;
        }

        // Replace blood sacrifice sound (ID 2911)
        if (soundId == 2911 && config.replaceBloodSacrifice())
        {
            soundEffectPlayed.consume();
            log.debug("Replacing blood sacrifice sound");
            playCustomSound(config.bloodSacrificeFile());
        }
    }

    private void playCustomDeathSound()
    {
        playCustomSound(config.deathSoundFile());

        // Reset flag after delay to prevent multiple triggers
        new Thread(() ->
        {
            try
            {
                Thread.sleep(2000);
                playerJustDied = false;
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                log.warn("Death sound reset interrupted", e);
            }
        }).start();
    }

    private void playCustomSound(String fileName)
    {
        try
        {
            String resourcePath = "/data/" + fileName;
            InputStream soundStream = BeeluSoundsPlugin.class.getResourceAsStream(resourcePath);

            if (soundStream == null)
            {
                log.warn("Sound file not found: {}", resourcePath);
                return;
            }

            // Wrap in BufferedInputStream to support mark/reset operations
            BufferedInputStream bufferedStream = new BufferedInputStream(soundStream);

            // Convert volume percentage to decibels
            float volume = Math.max(0.01f, Math.min(1.0f, config.volume() / 100f));
            float gainDB = (float) (Math.log10(volume) * 20);

            audioPlayer.play(bufferedStream, gainDB);
            log.debug("Playing custom sound: {}", fileName);
        }
        catch (Exception e)
        {
            log.error("Failed to play sound '{}': {}", fileName, e.getMessage());
        }
    }
}

