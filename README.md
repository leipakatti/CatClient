# Cat Client 🐾

A starter **Minecraft Java + Fabric client mod** project. Open the source in GitHub or build locally.

## Included in this starter
- Right Shift opens a custom Cat Client menu.
- Local Cat Points wallet: one point per 1,200 active client ticks (approximately one minute at 20 TPS); saved in `.minecraft/config/catclient.json`.
- A small starter cosmetic shop with Cat Ears, Star Wings and Logo Cape entries.
- Three menu areas: Mods, Cosmetics and Social.
- Client-only Fabric mod structure, ready to extend.

## Build
Requirements: JDK 21 and internet access for Gradle dependencies.

```bash
./gradlew build
```
On Windows:
```bat
gradlew.bat build
```
The mod jar will be in `build/libs/`.

## Important scope notes
This ZIP is a **starter source project**, not a finished 50-mod client or a standalone launcher. The mod tab, Modrinth in-client browser, real rendered player cosmetics/cape, friends, and world hosting are UI placeholders and need implementation. Hosting worlds for friends needs networking/relay infrastructure; a client mod alone cannot provide reliable public hosting.

A Fabric client mod does not authenticate players or bypass server authentication. Whether offline-mode/cracked accounts can join is controlled by the Minecraft server's `online-mode` setting and server policy, not by this client. Use only servers you are permitted to join.

## GitHub
Create a new repository named `CatClient`, extract this ZIP, then commit and push the files. Do not commit `.gradle/`, `build/`, or IDE private files.
