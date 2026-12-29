# Modifications

GuideME-Fabric is a modified version of GuideME (https://github.com/AppliedEnergistics/GuideME) by Team
AppliedEnergistics. It is an unofficial Fabric port of GuideME, not affiliated with AppliedEnergistics.

Modified by 0verEngineer since 2026-12-19:

- `fabric/`: a Fabric build of GuideME. It compiles GuideME's sources (`src/`) for Fabric; the files that need changes
  for Fabric are built from copies with the patches in `fabric/patches` or replaced by the files in `fabric/src`
  (listed in `fabric/neoforge-only.txt`).
- A settings screen on Fabric (`fabric/src/main/java/guideme/fabric/FabricConfigScreen.java`), opened from Mod Menu's
  mod list or with `/guideme-config`; NeoForge generates its own.
- The build tooling (Gradle, its plugins) and the CI workflows of this repository.
- The name, the description, the contact links and the icon in the Fabric jar's `fabric.mod.json`. The icon
  `guideme-fabric-logo.png` is GuideME's logo (the `logo.png` under `src/main/resources`) with "FABRIC" added.

Every change is in the history of https://github.com/0verEngineer/GuideME-Fabric; the sources of a release are at its
tag `fabric-v<version>`.

GuideME is licensed under the GNU Lesser General Public License v3 (`LICENSE.md`), which supplements the GNU General
Public License v3 (`COPYING`). The Markdown library (`markdown/`) is licensed under the MIT License
(`markdown/LICENSE`); the third-party libraries embedded in the jar keep their licenses (`NOTICE`, `META-INF/`).
