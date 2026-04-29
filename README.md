# SoundManager Minecraft Plugin

SoundManager is a custom Minecraft server plugin that adds in-game sound alerts for server communication events. It plays a sound when staff members use broadcast commands and when a player receives a private message.

## Features

- Plays a sound when a staff member uses `/broadcast`, `/shout`, `/bc`, or `/bcast`
- Plays a notification sound for the recipient of a private message
- Helps players notice important announcements and direct messages
- Built for Paper/Spigot Minecraft servers

## Requirements

- Minecraft server version **1.21.8+**
- **Paper** or **Spigot**
- **EssentialsX**
- Java 21 or newer

## How It Works

SoundManager listens for server communication actions and plays Minecraft sounds to the correct players.

For broadcasts, the sound is played to online players when a staff member runs a broadcast command.

For private messages, the sound is only played to the player receiving the message.

## Installation

1. Download or build the plugin `.jar` file.
2. Place the `.jar` file into your server's `plugins` folder.
3. Make sure **EssentialsX** is also installed in the `plugins` folder.
4. Restart the Minecraft server.
5. Check the console to make sure SoundManager loads successfully.

## Building From Source

This project uses Maven.

```bash
mvn clean package
```

After building, the compiled `.jar` file will be in the `target` folder.

## Compatibility

This plugin is designed for:

- Paper 1.21.8+
- Spigot 1.21.8+
- EssentialsX-based broadcast and private messaging commands

## Development

This plugin was developed in **Java** using the **Paper/Spigot API**, **EssentialsX API**, and **IntelliJ IDEA**.

Version control and collaboration were managed using **Git** and **GitHub**.

## Project Purpose

I created this plugin to improve communication on my Minecraft server by making broadcasts and private messages more noticeable through sound alerts. This project helped me learn how to use Minecraft server APIs, work with plugin events and commands, debug server-side issues, and collaborate with another developer using Git and GitHub.

## Author

Developed by **ChenXiang Jiang**
