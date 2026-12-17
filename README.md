<p align="center"><img src=".github/description/banner-v2.png" alt="NullBrand: Controls how your server looks in the Minecraft server list: MOTD, icon, player count and hover text, on a proxy or a single server."></p>

<p align="center">
  <a href="https://modrinth.com/plugin/nullbrand"><img src="https://img.shields.io/modrinth/dt/nullbrand?logo=modrinth&label=Modrinth&color=00AF5C" alt=""></a>
  <a href="https://www.spigotmc.org/resources/132353/"><img src="https://img.shields.io/spiget/downloads/132353?logo=spigotmc&label=SpigotMC&color=ED8106" alt=""></a>
  <a href="https://github.com/darkzmaj/NullBrand/releases/latest"><img src="https://img.shields.io/github/v/release/darkzmaj/NullBrand?logo=github&label=Release&color=24292f" alt=""></a>
  <a href="https://darkzmaj.com/discord"><img src="https://img.shields.io/badge/Discord-darkzmaj.com%2Fdiscord-5865F2?logo=discord&logoColor=white" alt=""></a>
  <a href="https://github.com/darkzmaj/NullBrand/blob/main/LICENSE"><img src="https://img.shields.io/badge/License-MIT-blue" alt=""></a>
</p>

<h3 align="center">Controls how your server looks in the Minecraft server list: MOTD, icon, player count and hover text, on a proxy or a single server.</h3>

NullBrand answers server list pings with your own MOTD profiles, icon and player count text. You can switch profiles with a command, rotate them on a timer or show a maintenance profile. It is one small jar that runs on Velocity, BungeeCord, Paper, Spigot and Folia, and it only does work when someone pings your server.

![Features](.github/description/h-features-v2.png)

- 📝 **MOTD profiles.** Several named profiles; pick the active one with a command.
- 🎨 **Colours.** `&` codes and hex colours everywhere, plus MiniMessage gradients on Velocity and Paper.
- 🖼️ **Server icon.** A 64 by 64 PNG, set globally or per profile.
- 👥 **Hover text and player count.** Hover lines, an optional fake online count and a custom maximum.
- 🎞️ **Animations and rotation.** Animated MOTD frames and profiles that switch on a timer.
- 🚧 **Maintenance profile.** One command shows a maintenance MOTD. It only changes the server list; it does not block logins.
- ⏱️ **Ping cooldown.** Repeated pings from one IP within 500 ms are left alone.
- 🔤 **Placeholders.** Such as `%online%`, `%time%` and `%profile%`.

![How it works](.github/description/how.png)

![Supported platforms](.github/description/h-platforms-v2.png)

| Platform | Versions |
| --- | --- |
| **Velocity and Paper** | Every feature (tested on Velocity 4.4.1 and Paper 26.4.1) |
| **BungeeCord** | Every feature. Gradients, rainbow and named colours are turned into colour codes (tested on the current build with Minecraft 26.4.1) |
| **Spigot and Folia** | 1.21 and newer. Folia from 2.0.2. Plain Spigot shows the MOTD, icon and maximum players only |
| **Java** | 17 or newer. Current Paper and Velocity need Java 25 |

**Not supported:** servers older than 1.21. NullBrand does not change the F3 debug screen.

![Installation](.github/description/h-install-v2.png)

1. Download `NullBrand-2.0.3.jar` from one of the links below.
2. Put it in the `plugins` folder of your proxy or server and restart.
3. Write your MOTD lines in a profile in `config.yml`, then run `/nullbrand reload`.

➡️ Full setup: **[Install guide](https://darkzmaj.com/docs/nullbrand/install/)**

![Commands](.github/description/h-commands-v2.png)

| Command | What it does |
| --- | --- |
| `/nb reload` | Reloads `config.yml` and the icons. |
| `/nb profile <name>` | Shows another profile until the next reload or rotation switch. |
| `/nb maintenance [on/off]` | Toggles the maintenance profile. |
| `/nb fakeplayers <amount>` | Sets the fake player bonus until the next reload. |
| `/nb status` | Shows platform, profile, maintenance and fake player mode. |

🔒 `nullbrand.admin` gives every subcommand; each one also has its own permission, such as `nullbrand.reload`. All commands and permissions: [Commands](https://darkzmaj.com/docs/nullbrand/commands/).

![Privacy](.github/description/h-privacy-v2.png)

NullBrand opens no network connections of its own. It does not check for updates and sends no statistics.

![Links](.github/description/h-links-v2.png)

| | |
| --- | --- |
| 📖 **Documentation** | [darkzmaj.com/docs/nullbrand/](https://darkzmaj.com/docs/nullbrand/) |
| ⬇️ **Download** | [GitHub](https://github.com/darkzmaj/NullBrand/releases/latest) · [Modrinth](https://modrinth.com/plugin/nullbrand) · [SpigotMC](https://www.spigotmc.org/resources/132353/) |
| 💬 **Discord** | [darkzmaj.com/discord](https://darkzmaj.com/discord) |
| 🐛 **Issues** | [github.com/darkzmaj/NullBrand/issues](https://github.com/darkzmaj/NullBrand/issues) |
| 💻 **Source code** | [github.com/darkzmaj/NullBrand](https://github.com/darkzmaj/NullBrand) |

[![Need help, found a bug or have an idea? Join our Discord: darkzmaj.com/discord](.github/description/discord-v2.png)](https://darkzmaj.com/discord)

<p align="center">Free and open source under the MIT licence. Made by DarkZmaj.</p>
