# Third-party licensing inventory

OmniTemplate does not claim copyright over third-party libraries. All rights and notices remain with their respective owners. The GPL grant for original OmniTemplate code does not replace these licenses.

## Direct Maven dependencies

| Artifact | Version | Published license | Metadata |
| --- | --- | --- | --- |
| `org.slf4j:slf4j-simple` | 2.0.12 | MIT | [Maven Central](https://central.sonatype.com/artifact/org.slf4j/slf4j-simple/2.0.12) |
| `com.formdev:flatlaf` | 3.7 | Apache-2.0 | [Maven Central](https://central.sonatype.com/artifact/com.formdev/flatlaf/3.7) |
| `com.formdev:flatlaf-intellij-themes` | 3.7 | Apache-2.0; individual theme notices also apply | [Maven Central](https://central.sonatype.com/artifact/com.formdev/flatlaf-intellij-themes/3.7) |
| `com.formdev:flatlaf-extras` | 3.7 | Apache-2.0 | [Maven Central](https://central.sonatype.com/artifact/com.formdev/flatlaf-extras/3.7) |
| `com.formdev:flatlaf-fonts-inter` | 4.1 | Apache-2.0; OFL-1.1 (font files) | [Maven Central](https://central.sonatype.com/artifact/com.formdev/flatlaf-fonts-inter/4.1) |
| `org.openani.jsystemthemedetector:jSystemThemeDetector` | 3.9 | Apache-2.0 | [Maven Central](https://central.sonatype.com/artifact/org.openani.jsystemthemedetector/jSystemThemeDetector/3.9) |
| `com.google.code.gson:gson` | 2.13.2 | Apache-2.0 | [Maven Central](https://central.sonatype.com/artifact/com.google.code.gson/gson/2.13.2) |
| `org.xerial:sqlite-jdbc` | 3.49.0.0 | Apache-2.0 | [Maven Central](https://central.sonatype.com/artifact/org.xerial/sqlite-jdbc/3.49.0.0) |
| `org.swinglabs.swingx:swingx-all` | 1.6.5-1 | LGPL (consult artifact notices for exact version) | [Maven Central](https://central.sonatype.com/artifact/org.swinglabs.swingx/swingx-all/1.6.5-1) |
| `com.formdev:flatlaf-swingx` | 3.7 | Apache-2.0 | [Maven Central](https://central.sonatype.com/artifact/com.formdev/flatlaf-swingx/3.7) |
| `com.formdev:jide-oss` | 3.7.15 | GPL with Classpath Exception; alternative free commercial terms | [Maven Central](https://central.sonatype.com/artifact/com.formdev/jide-oss/3.7.15) |
| `com.formdev:flatlaf-jide-oss` | 3.7 | Apache-2.0 | [Maven Central](https://central.sonatype.com/artifact/com.formdev/flatlaf-jide-oss/3.7) |

## Additional dependencies identified from upstream metadata

- jSystemThemeDetector 3.9: JNA and JNA Platform 5.15.0, JFA 1.2.0, OSHI Core 5.8.6, G00fY2 VersionCompare 1.4.1 (Apache-2.0), JetBrains annotations 22.0.0. Its SLF4J API dependency is excluded in this project's POM.
- Gson 2.13.2: Error Prone annotations 2.41.0 (Apache-2.0).
- SLF4J Simple: SLF4J API.
- Other dependencies may be resolved by Maven, including SVG support and build plugins.

Sources: [theme detector POM](https://central.sonatype.com/artifact/org.openani.jsystemthemedetector/jSystemThemeDetector/3.9), [Gson POM](https://central.sonatype.com/artifact/com.google.code.gson/gson/2.13.2), [VersionCompare](https://central.sonatype.com/artifact/io.github.g00fy2/versioncompare/1.4.1), [FlatLaf](https://github.com/JFormDesigner/FlatLaf), [JIDE](https://github.com/JFormDesigner/jide-oss).

## Distribution scope and remaining checks

This inventory records published direct-dependency license metadata and selected indirect dependencies; it is not an exhaustive audit of resolved artifacts or embedded assets. No third-party JARs or font binaries are bundled in this source archive. The Classpath Exception is relevant to independent modules linked with JIDE; consult the exact artifact terms. Keep upstream licenses and notices intact. Before distributing binaries, run `mvn dependency:tree`, inspect each resolved artifact's license and notice files (including theme assets and native libraries), and satisfy applicable source availability, relinking and attribution obligations. Do not treat this inventory as a substitute for those notices. No legal guarantee is made.
