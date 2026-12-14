# Filter Draw

Client mod for Fabric 1.21.11. Install the main jar with Fabric API 0.141.6 and WalksyLib 2.0.7 for 1.21.11. Mod Menu 17.0.1 provides a convenient settings shortcut.

Open Filter Draw in WalksyLib, then choose **List Saves → Saves**. Edit Save 1 or add a named save. Choose **Filtered Items & Tags** to select items. The initial list is empty.

**Active** selects the fallback for singleplayer and unmatched servers. To switch automatically, enter the multiplayer address including any explicit port in **Server Address**. The first matching save wins. Keep an empty fallback to limit transfers to configured servers.

On the first contents update, Filter Draw shift-clicks matching stacks in chest slot order. Anything that doesn't fit stays behind. It leaves the screen open. Other containers and custom server menus using the same chest screen can also respond to shift-clicks. Disable Filter Draw in General when using these menus.

Build with JDK 25 or 26 and `./gradlew build`. The jar targets Java 21. The list picker and matcher are adapted from Filter Drop's 1.21.11 branch.
