package com.beelusounds;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

@ConfigGroup("beelusounds")
public interface BeeluSoundsConfig extends Config
{
    @ConfigItem(
        keyName = "deathSoundFile",
        name = "Death Sound File",
        description = "Filename of the custom death sound (e.g., death.wav)"
    )
    default String deathSoundFile()
    {
        return "death.wav";
    }

    @ConfigItem(
        keyName = "muteOriginal",
        name = "Mute Original Death Sound",
        description = "Prevent the original death sound from playing"
    )
    default boolean muteOriginal()
    {
        return true;
    }

    @ConfigItem(
        keyName = "bloodSacrificeFile",
        name = "Blood Sacrifice Sound File",
        description = "Filename for the blood sacrifice spell sound (e.g., blood_sacrifice.wav)"
    )
    default String bloodSacrificeFile()
    {
        return "blood_sacrifice.wav";
    }

    @ConfigItem(
        keyName = "replaceBloodSacrifice",
        name = "Replace Blood Sacrifice Sound",
        description = "Replace the blood sacrifice spell sound effect"
    )
    default boolean replaceBloodSacrifice()
    {
        return true;
    }

    @ConfigItem(
        keyName = "volume",
        name = "Volume",
        description = "Custom sound playback volume (1-100)"
    )
    @Range(min = 1, max = 100)
    default int volume()
    {
        return 50;
    }
}

