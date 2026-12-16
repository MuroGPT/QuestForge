
<div align="center">

![QuestForge](https://capsule-render.vercel.app/api?type=waving&color=0:0f0722,50:6d28d9,100:d97706&height=250&section=header&text=QuestForge&fontSize=70&fontColor=ffffff&desc=Mission%20%26%20Progression%20System&descAlignY=70)

# 📜 QuestForge

### Explore. Complete. Progress.

**Minecraft Daily Quest & Reward Engine**

**Developed with ☕ by MBY Tech**

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Minecraft](https://img.shields.io/badge/Minecraft-1.21.8-62B47A?style=for-the-badge)
![Folia](https://img.shields.io/badge/Folia-API-7C3AED?style=for-the-badge)
![Version](https://img.shields.io/badge/Version-1.0.0-9333EA?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-EAB308?style=for-the-badge)
![Tests](https://img.shields.io/badge/Unit_Tests-3%2F3_Passed-22C55E?style=for-the-badge)

[![Download](https://img.shields.io/badge/DOWNLOAD-9333EA?style=for-the-badge&logo=github&logoColor=white)](../../releases)
[![Source](https://img.shields.io/badge/SOURCE_CODE-181717?style=for-the-badge&logo=github&logoColor=white)](../../)
[![Issues](https://img.shields.io/badge/REPORT_BUG-DC2626?style=for-the-badge&logo=github&logoColor=white)](../../issues)

</div>

---

## 📖 Overview

**QuestForge** is a lightweight Minecraft daily
quest plugin built with Java 21 and the Folia API.

It introduces rotating daily mining contracts,
persistent player progression, interactive
inventory menus and configurable XP rewards.

Designed to encourage player engagement
through repeatable daily objectives.

## 🚀 Key Features

| Feature | Description |
|---|---|
| 📜 Daily Quests | Daily rotating mining contracts |
| ⛏️ Mining Objectives | Multiple ore-based objectives |
| 🎁 Rewards | Configurable experience rewards |
| 🖥️ Interactive GUI | 27-slot quest inventory menu |
| 📊 Progress Tracking | Individual player quest progress |
| 🔄 Daily Rotation | Automatic UTC-based daily rotation |
| 💾 Persistence | Saves player progression |
| 🛡️ Anti-Farming | Basic player-placed ore detection |
| 🔒 Claim Protection | One reward claim per daily quest |
| 🧵 Concurrency | Synchronized data operations |
| ⚙️ Configuration | Customizable goals and rewards |
| 📦 Standalone | No additional plugins required |

## 🏗️ Architecture

```mermaid
flowchart TD
    A[Daily Quest Rotation] --> B[Mining Contract]
    C[Block Break Event] --> D[Objective Validation]
    B --> D
    D --> E[Player Progress]
    E --> F[Persistent Store]
    E --> G[Quest GUI]
    G --> H{Quest Completed?}
    H -->|Yes| I[Reward Claim]
    H -->|No| J[Continue Quest]
    I --> K[XP Reward]
```

## 🎯 Available Quest Objectives

| Objective | Description |
|---|---|
| 🪨 Coal Mining | Mine natural coal ore |
| ⚒️ Iron Mining | Mine natural iron ore |
| 🟠 Copper Mining | Mine natural copper ore |

Daily objectives rotate automatically.

## 🖥️ Quest Interface

QuestForge includes an interactive
27-slot inventory interface.

- Current daily quest
- Quest objective
- Player progression
- Reward claim button
- Inventory click and drag protection

Open the interface using `/questforge menu`.

## 🎮 Commands

| Command | Description |
|---|---|
| `/questforge` | View current quest status |
| `/questforge status` | Display quest progression |
| `/questforge menu` | Open the quest interface |
| `/questforge claim` | Claim completed quest reward |

## 🔐 Permissions

| Permission | Default |
|---|---|
| `questforge.use` | Everyone |
| `questforge.admin` | Operators |

## ⚙️ Configuration

```yaml
goal: 24
reward-xp: 40
```

| Setting | Description |
|---|---|
| goal | Required number of ore blocks |
| reward-xp | Experience reward amount |

## 📥 Installation

1. Install Java 21.
2. Download QuestForge from Releases.
3. Place the JAR inside the plugins folder.
4. Start your Folia 1.21.8 server.
5. Configure the generated config.yml.
6. Run `/questforge menu`.

## 🛠️ Technology Stack

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-2088FF?style=for-the-badge&logo=githubactions&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)

## 🔨 Build From Source

Requirements: Java 21 and Maven.

```bash
mvn clean verify
```

The compiled JAR will be generated
inside the target directory.

## 🧪 Verification

| Test | Status |
|---|---|
| Java 21 Compilation | ✅ Passed |
| JAR Integrity | ✅ Passed |
| Storage Unit Tests | ✅ 3/3 Passed |
| Folia Plugin Discovery | ✅ Passed |
| In-Game Integration | ⏳ Pending |
| Production Load Testing | ⏳ Pending |

## ⚠️ Current Limitations

- Mining contracts are the only current quest type.
- Rewards are currently experience points.
- Player-placed ore detection is basic.
- World editing tools and explosions are not fully tracked.
- Recent progress may be lost after an unexpected shutdown.
- Full production compatibility is not yet verified.

## 🗺️ Development Roadmap

- [ ] Weekly quests
- [ ] Monthly quests
- [ ] Story-based quest campaigns
- [ ] Custom quest creation system
- [ ] Advanced administrator GUI
- [ ] NPC quest givers
- [ ] Boss killing objectives
- [ ] Fishing objectives
- [ ] Crafting objectives
- [ ] Quest difficulty levels
- [ ] Quest rarity system
- [ ] Party and guild quests
- [ ] Vault economy rewards
- [ ] Custom item rewards
- [ ] Quest API for developers
- [ ] PlaceholderAPI integration
- [ ] SQLite and MySQL support
- [ ] Multi-server synchronization
- [ ] Seasonal Battle Pass integration
- [ ] Animated quest menus
- [ ] Advanced sounds and particle effects

## 🤝 Contributing

Contributions, bug reports and new
quest suggestions are always welcome.

Feel free to open an issue or submit
a pull request.

## 📄 License

Distributed under the MIT License.

See [LICENSE](LICENSE) for details.

---

<div align="center">

### 👨‍💻 MBY Tech

**Java Development • RPG Systems • Minecraft Plugins**

⭐ Star this repository if you find it useful!

![Footer](https://capsule-render.vercel.app/api?type=waving&color=0:0f0722,50:6d28d9,100:d97706&height=120&section=footer)

</div>
