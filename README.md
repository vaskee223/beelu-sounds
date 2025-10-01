# Beelu Sounds

A RuneLite plugin that replaces in-game sounds with custom audio files.

## Features

- Replace death sounds with custom audio
- Replace Blood Sacrifice spell sound (ID 2911)
- Adjustable volume control
- Option to mute original sounds
- Easy configuration through RuneLite settings

## Installation

### From Plugin Hub (Recommended)

1. Open RuneLite
2. Click on the Plugin Hub icon (puzzle piece)
3. Search for "Beelu Sounds"
4. Click "Install"

### Manual Installation (Developers)

1. Clone this repository
2. Place your `.wav` files in `src/main/resources/data/`
3. Build with Maven:
   ```bash
   mvn clean package
   ```
4. Copy `target/beelu-sounds-1.0-SNAPSHOT.jar` to `%USERPROFILE%\.runelite\sideloaded-plugins\`
5. Launch RuneLite with `--developer-mode` flag

## Configuration

After installation, configure the plugin in RuneLite settings:

- **Death Sound File**: Filename of your custom death sound (default: `death.wav`)
- **Blood Sacrifice Sound File**: Filename for blood sacrifice spell (default: `blood_sacrifice.wav`)
- **Volume**: Playback volume from 1-100 (default: 50)
- **Mute Original Death Sound**: Mute the original in-game death sound (default: enabled)
- **Replace Blood Sacrifice Sound**: Replace the blood sacrifice spell sound (default: enabled)

## Supported Audio Formats

The plugin uses Java's built-in audio system and supports:
- **WAV** (recommended)
- AU (Sun/NeXT audio)
- AIFF (Audio Interchange File Format)

**Note:** OGG and MP3 formats are NOT supported. Convert your audio files to WAV format first.

### Converting Audio Files

- **Online**: [CloudConvert](https://cloudconvert.com/ogg-to-wav)
- **FFmpeg**: `ffmpeg -i input.ogg output.wav`
- **Audacity**: Free audio editor with export to WAV

## Building from Source

Requirements:
- JDK 11 or higher
- Maven 3.6+

```bash
git clone https://github.com/YOUR_USERNAME/beelu-sounds.git
cd beelu-sounds
mvn clean package
```

The compiled JAR will be in `target/beelu-sounds-1.0-SNAPSHOT.jar`

## Adding Custom Sounds

To create your own version with custom sounds:

1. Fork this repository
2. Place your `.wav` files in `src/main/resources/data/`
3. Update the default filenames in `BeeluSoundsConfig.java` if desired
4. Build with `mvn clean package`

## Troubleshooting

**Sound not playing?**
- Ensure audio files are in `.wav` format
- Check volume is not set to minimum
- Verify filenames in config match actual files
- Check RuneLite console for errors

**Plugin not showing up?**
- Make sure RuneLite is in developer mode (`--developer-mode` flag)
- Verify JAR is in the sideloaded-plugins folder
- Restart RuneLite

## License

This project is licensed under the BSD 2-Clause License - see the [LICENSE](LICENSE) file for details.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.
