Custom Sound Files Directory
=============================

This directory contains the audio files used by the Beelu Sounds plugin.

IMPORTANT: Only WAV format is supported!
- Convert OGG/MP3 files to WAV before adding them here
- Use online converters: https://cloudconvert.com/ogg-to-wav
- Or use FFmpeg: ffmpeg -i input.ogg output.wav

Default Files:
- death.wav - Played when your character dies
- blood_sacrifice.wav - Replaces the blood sacrifice spell sound (ID 2911)

To add custom sounds:
1. Place .wav files in this directory
2. Rebuild the plugin: mvn clean package
3. Configure the filename in RuneLite plugin settings

The files in this directory will be packaged into the plugin JAR automatically.
