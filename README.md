<img src="guideme-fabric-logo.png" alt="GuideME-Fabric logo" width="128" align="right">

# GuideME-Fabric

> [!IMPORTANT]
> Unofficial Fabric port of GuideME, not affiliated with AppliedEnergistics.
> Please report problems of the Fabric version [here](https://github.com/0verEngineer/GuideME-Fabric/issues), not at
> [GuideME](https://github.com/AppliedEnergistics/GuideME).

GuideME-Fabric is [GuideME](https://github.com/AppliedEnergistics/GuideME), the guidebook library of
[Applied Energistics 2](https://appliedenergistics.org), built for [Fabric](https://fabricmc.net). It compiles GuideME's
own sources for Fabric (the Gradle subproject [`fabric/`](fabric/README.md)) and keeps GuideME's mod id `guideme`, its
packages and its API: guides written for GuideME work on Fabric as they are, and a mod can use the same guide code on
NeoForge and Fabric. GuideME's documentation at [guideme.appliedenergistics.org](https://guideme.appliedenergistics.org)
applies; the differences to NeoForge are listed in [`fabric/README.md`](fabric/README.md).

## Downloads

The [releases](https://github.com/0verEngineer/GuideME-Fabric/releases) of this repository and CurseForge. Every release
needs [Fabric API](https://modrinth.com/mod/fabric-api).

| Minecraft | Branch                   |
|-----------|--------------------------|
| 1.21.1    | `release/fabric-1.21.1`  |
| 1.21.11   | `release/fabric-1.21.11` |
| 26.1.2    | `release/fabric-26.1`    |
| 26.2      | `release/fabric-26.2`    |
| 26.3      | `release/fabric-26.3`    |
| 26.4.1    | `release/fabric-main`    |

A release is tagged `fabric-v<GuideME version>+fabric.<n>`: the GuideME version it is built from, and the number of the
Fabric build of that version. A mod can ship the jar nested in its own (jar-in-jar, Loom's `include`); with an official
GuideME or another copy of GuideME-Fabric installed, Fabric Loader loads the newest `guideme`.

## License

Like GuideME: [LGPL v3](LICENSE.md) (which supplements the [GPL v3](COPYING)), the Markdown library under the
[MIT license](markdown/LICENSE), the embedded libraries under their licenses ([NOTICE](src/main/resources/NOTICE)). What
this fork changes is described in [MODIFICATIONS.md](MODIFICATIONS.md).

---

*The README of GuideME follows.*

# Overview

> [!TIP]  
> Find detailed documentation on our website [https://guideme.appliedenergistics.org](https://guideme.appliedenergistics.org)!

GuideME offers the foundation for your Minecraft guidebook needs, be it for mods or modpacks.
Based on the technology powering [Applied Energistics 2](https://appliedenergistics.org)s guidebook, it allows you to write your guide in simple Markdown, while embedding 3d scenes straight from structure
files.

For your players, guides based on GuideME offer:

- Smooth scrolling goodness
- Content being front and center, with an advanced text layout engine supporting reflow and inline elements
- Interactive 3D scenes with annotations, intuitively illustrating concepts from your mod
- Cross-linking between topics and quick information in link tooltips
- Showing inline-recipes in your guidebook "JEI-Style"
- Offers the ability to "hold G" to quickly jump to the relevant guidebook page in any item tooltip
- Full-text search

For modders, it offers a rich extensibility API, allowing you to:

- Add custom inline or block tags to Markdown, backed by a custom Widget system
- Extend the recipe rendering to display your custom recipes in the guide
- Use custom Markdown front-matter to easily add arbitrary information to guidebook pages
- Use custom indices to quickly find pages based on custom attributes
- Allow resource packs or addons to add their own content to your guide

## Snapshots

We publish every commit on the main branch to the Maven Central Snapshot repository.

You can see the [list of versions](https://central.sonatype.com/service/rest/repository/browse/maven-snapshots/org/appliedenergistics/guideme/).

To use these versions, you can use this repository in Gradle:

```gradle
maven {
    name = 'GuideME Snapshots'
    url = 'https://central.sonatype.com/repository/maven-snapshots/'
    content {
        includeModule('org.appliedenergistics', 'guideme')
    }
}
```

## License

GuideME itself is published under the [LGPL license](LICENSE), while some of the
embedded libraries use the [MIT license](markdown/LICENSE) and 
[Apache License Version 2.0](https://github.com/apache/lucene/blob/main/LICENSE.txt).

## Example

The following is an example page from the AE2 guidebook (source).

```
---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: Channels
  icon: controller
---

# Channels

Applied Energistics 2's [ME Networks](me-network-connections.md) require
Channels to support [devices](../ae2-mechanics/devices.md) which use networked storage, or other network
services. Think of channels like USB cables to all your devices. A computer only has so many USB ports and can only support
so many devices connected to it. Most machines, full-block devices, and standard cables can only pass through
up to 8 channels. You can think of full-block devices and standard cables as a bundle of 8 "channel wires". However, [dense cables](../items-blocks-machines/cables.md#dense-cable) can support up
to 32 channels. The only other devices capable of transmitting 32 are <ItemLink id="me_p2p_tunnel" />
and the [Quantum Network Bridge](../items-blocks-machines/quantum_bridge.md). Each time a device uses up a channel, imagine pulling off a usb "wire" from
the bundle, which obviously means that "wire" isn't available further down the line.

<GameScene zoom="7" interactive={true}>
  <ImportStructure src="../assets/assemblies/channel_demonstration_1.snbt" />
</GameScene>
```

![Example](./docs/static/img/example.png)
