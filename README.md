# OmniTemplate

**A reusable Java desktop application starter template.**

Originally developed by **Richard “Uncle Brick” Tester**, OmniTemplate evolved from the OmniPlan21 and OmniPlanner25 projects. It provides a minimal, extensible Swing application foundation without imposing planner-specific functionality on downstream projects.

## Contents

- [Features](#features)
- [Getting started](#getting-started)
- [Project structure](#project-structure)
- [Application architecture — MDI and SDI](#application-architecture--mdi-and-sdi)
- [Dependencies](#dependencies)
  - [Customizing Maven dependencies](#customizing-maven-dependencies)
- [Theme management](#theme-management)
- [Development philosophy and coding standards](#development-philosophy-and-coding-standards)
- [Data architecture](#data-architecture)
- [Customization](#customization)
- [Testing](#testing)
- [Contributing](#contributing)
- [Author and licensing](#author-and-licensing)
- [Revision history](#revision-history)

## Features

- Java 25, Maven and Swing.
- Multiple Document Interface (MDI) foundation using an empty `JDesktopPane`, ready for application-specific internal frames.
- FlatLaf look and feel, Inter typography and operating-system theme detection.
- Five selectable theme modes with live UI updates and status feedback.
- Centralized constants, reusable helpers and organized resource directories.
- Gson and SQLite JDBC dependencies ready for application-specific persistence.
- SwingX, JIDE OSS and FlatLaf extensions retained for future development.

The starter intentionally contains no planner workflows, database schema or JSON persistence engine. Dependencies are provided as a foundation, not a claim that all their features have been implemented.

## Getting started

### Requirements

- JDK 25
- Apache Maven (or IntelliJ IDEA's bundled Maven)
- An IDE such as IntelliJ IDEA
- Internet access for initial Maven dependency resolution

### Using the GitHub template

Once this repository is configured as a template, select **Use this template → Create a new repository** on GitHub. Choose your repository name and visibility, then download or clone your new repository. Alternatively, download the source ZIP and extract it.

### Running in IntelliJ IDEA

1. Open the extracted project folder or its `pom.xml`.
2. Set the project SDK and Maven runner JDK to Java 25.
3. Reload the Maven project and allow dependencies to resolve.
4. Open `src/main/java/unclebrick/omnitemplate/Main.java`.
5. Run `Main.main()`.

The initial window title is `Edit This`, with an empty desktop workspace and a `Ready` status bar.

### Maven command line (optional)

From the directory containing `pom.xml`:

```sh
mvn clean verify
mvn exec:java
```

Use JDK 25 for both commands. If a dependency requires native access, configure `--enable-native-access=ALL-UNNAMED` as a JVM option, not an application argument. The existing exec plugin passes it as an application argument; review this when configuring command-line launches. IntelliJ is the launch route verified by the original developer.

## Project structure

```text
OmniTemplate/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/unclebrick/omnitemplate/
    │   │   ├── Main.java
    │   │   ├── configs/
    │   │   │   └── AppConfig.java
    │   │   ├── constants/
    │   │   ├── helpers/
    │   │   │   ├── ResourceHelper.java
    │   │   │   └── ThemeHelper.java
    │   │   └── gui/
    │   │       ├── OmniTemplateMainFrame.java
    │   │       ├── dialogs/
    │   │       ├── frames/
    │   │       └── panels/
    │   └── resources/
    │       ├── default.properties
    │       ├── images/
    │       │   ├── gui/
    │       │   └── icon/
    │       └── sounds/
    └── test/java/
```

`Main` initializes the theme and launches the GUI on Swing's Event Dispatch Thread (EDT). `OmniTemplateMainFrame` owns the main workspace, menus and status bar. `ThemeHelper` handles theme selection and OS synchronization; `ResourceHelper` handles reusable resource access. Empty directories and placeholder classes are intentional extension points, not completed features.

### Constants organization

| Class | Intended responsibility |
| --- | --- |
| `AppConstants` | Application identity and shared application strings |
| `MenuConstants` | Menu labels and commands |
| `ThemeConstants` | Theme colors, UI defaults keys and setup diagnostics |
| `StatusConstants` | Status bar messages and formatting |
| `ResourceConstants` | Resource loading diagnostics |
| `FontConstants` | Typography |
| `LayoutConstants` | Layout sizes and spacing |
| `FrameConstants` | Window dimensions and frame settings |
| `PathConstants` | File and resource paths |
| `DataBaseConstants` | Database configuration and identifiers |
| `SystemConstants` | System-related constants |
| `DialogConstants` | Dialog-related constants |
| `FieldConstants` | Field-related constants |
| `WizardConstants` | Wizard-related constants |

Add new constants classes as responsibilities emerge; do not turn one class into an unrelated collection of every setting.

## Application architecture — MDI and SDI

OmniTemplate is designed primarily as a **Multiple Document Interface (MDI)** application. Its main Swing `JFrame` contains a `JDesktopPane` in the center of the layout, with a menu bar and status bar surrounding the workspace.

### Multiple Document Interface (MDI)

- Use `JInternalFrame` instances inside the existing `JDesktopPane` to display multiple documents, tools or independent views within one main application window.
- Add application-specific internal frames under the `gui/frames/` package and reusable panels under `gui/panels/`.
- Internal frames can be configured for resizing, moving, minimizing, maximizing and closing independently.
- The desktop workspace is intentionally empty so developers can define their own document types and window-management behavior.

### Single Document Interface (SDI)

Developers who prefer an SDI-style application can restrict the existing workspace to a single active document or view. For a conventional SDI implementation, replace the central `JDesktopPane` with a `JPanel` or another suitable Swing container and adapt any desktop-specific theme-refresh logic accordingly.

The main frame, menu bar, status bar, theme management, constants and resource helpers can be retained. SDI is an optional adaptation, not a separate mode implemented by the supplied template.

## Dependencies

The following direct dependencies are intentionally retained from the original project. Versions reflect the v0.2 POM, not a claim that they are the latest available.

| Maven artifact | Version | Purpose |
| --- | --- | --- |
| `slf4j-simple` | 2.0.12 | Logging implementation |
| `flatlaf` | 3.7 | Swing look and feel |
| `flatlaf-intellij-themes` | 3.7 | Additional themes |
| `flatlaf-extras` | 3.7 | Additional FlatLaf utilities |
| `flatlaf-fonts-inter` | 4.1 | Inter font integration |
| `jSystemThemeDetector` | 3.9 | OS theme detection |
| `gson` | 2.13.2 | JSON serialization and deserialization |
| `sqlite-jdbc` | 3.49.0.0 | SQLite database access |
| `swingx-all` | 1.6.5-1 | Extended Swing components |
| `flatlaf-swingx` | 3.7 | SwingX look-and-feel integration |
| `jide-oss` | 3.7.15 | Additional Swing components |
| `flatlaf-jide-oss` | 3.7 | JIDE look-and-feel integration |

Maven manages dependency resolution. Keep versions and build settings in `pom.xml`. Review dependency compatibility, security updates and licensing before redistribution. Unused dependencies are intentional in this starter; downstream developers may choose which to retain.

### Customizing Maven dependencies

OmniTemplate is distributed as source code, not as a bundle of third-party JAR files. All 12 direct dependency declarations are included in `pom.xml`. Maven downloads the required libraries and their transitive dependencies into its local repository when the project is imported or built. An internet connection is normally needed for the first resolution. Do not upload the local Maven cache or downloaded JARs to GitHub.

The dependencies are a starting point, not a requirement for every application. The following classifications describe the current starter implementation, not every possible downstream use.

| Maven artifact | Current role | Guidance before removing |
| --- | --- | --- |
| `flatlaf` | Active: core look and feel | Retain for the existing theme system, or replace that system first. |
| `flatlaf-intellij-themes` | Active: Dracula and Nord | Remove or replace their imports, theme selections and menu integration in `ThemeHelper` and the main frame as applicable. |
| `flatlaf-fonts-inter` | Active: Inter typography | Replace `FlatInterFont.install()` and `FlatInterFont.FAMILY` references and review `FontConstants`. |
| `jSystemThemeDetector` | Active: Follow System | Replace OS detection, listener and fallback logic in `ThemeHelper`; update the theme menu and documentation. |
| `slf4j-simple` | Logging support for libraries | Review the resolved logging dependencies and retain or replace the logging provider as needed. |
| `flatlaf-extras` | Optional: additional UI utilities | Remove if not needed by your code or other libraries. |
| `gson` | Optional: JSON persistence | Remove if your application does not need Gson-based JSON handling. |
| `sqlite-jdbc` | Optional: database persistence | Remove if your application does not need SQLite JDBC. |
| `swingx-all` | Optional: extended Swing components | Review together with `flatlaf-swingx`. |
| `flatlaf-swingx` | Optional: SwingX theme integration | Remove if SwingX integration is not needed. |
| `jide-oss` | Optional: additional Swing components | Review together with `flatlaf-jide-oss`. |
| `flatlaf-jide-oss` | Optional: JIDE theme integration | Remove if JIDE integration is not needed. |

Optional libraries have no direct Java imports in the current starter, but may still be used indirectly. Check the resolved dependency tree before removing them.

#### Removing an unwanted dependency

1. Create a backup or commit the working project before editing.
2. Open `pom.xml` and locate the dependency by its `groupId` and `artifactId`.
3. Search the project for related imports, class references, configuration and runtime integration. Remove or replace affected code first, preserving the centralized constants and explicit-import standards.
4. Delete the entire corresponding `<dependency>...</dependency>` block. Remove a version property only if nothing else references it. Do not delete the enclosing `<dependencies>` element or unrelated build settings.
5. In IntelliJ IDEA, open the Maven tool window and use **Reload All Maven Projects** (or the equivalent Maven reload action).
6. Rebuild and run the application. Test the affected features, including theme switching and status messages where relevant.
7. Update the README and third-party licensing inventory to reflect the resulting project. Preserve any notices still required by retained or redistributed components.

For example, if JSON support is not needed, remove this block from `pom.xml` after checking that no code or required integration depends on it:

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.13.2</version>
</dependency>
```

#### Transitive dependencies and verification

Maven resolves indirect dependencies automatically. Removing a direct declaration does not necessarily remove that library from the resolved classpath if another dependency still requires it. Do not manually delete downloaded libraries from the Maven cache or add exclusions merely because an unfamiliar library appears in IntelliJ.

With Maven and JDK 25 configured, run these commands from the project root (or use the equivalent Maven goals in IntelliJ):

```shell
mvn dependency:tree
mvn clean verify
```

The first command shows the resolved dependency relationships; the second checks the build. A successful build does not replace manual runtime testing. If adding dependencies, use their published Maven coordinates, choose compatible versions, review security and licensing requirements, reload Maven and repeat the build and runtime checks. Update the dependency inventory and retain applicable third-party notices before redistribution.

## Theme management

| Menu | Options |
| --- | --- |
| File | Exit |
| View → Theme | Follow System, Original Dark, FlatLaf Light, Dracula, Nord |
| Help | About |

Follow System is the startup default. Manual selections override OS theme changes for the current session. Selecting Follow System restores automatic synchronization. Original Dark allows a return to the original dark appearance.

`ThemeHelper.Theme` defines the selectable modes. `ThemeHelper.select(...)` applies a selection, updates existing windows and reports success or failure through a status listener. Failed changes attempt to restore the previous look and feel. The menu reflects the last successfully selected mode.

In v0.4, theme switching clears the previous desktop background override before installing the new look and feel. Original Dark and the dark Follow System mode retain the original Chrome Dark workspace; other themes use their own desktop background (or panel background as a fallback). Existing desktop panes are explicitly refreshed.

To add another theme:

1. Make the required look-and-feel implementation available through Maven.
2. Define its display label in `MenuConstants` and any custom color values in `ThemeConstants`.
3. Add a mode to `ThemeHelper.Theme` and its setup logic to the theme application switch.
4. Keep UI changes on the EDT. The existing menu iterates over the enum to create its radio-button items.
5. Verify the theme, status feedback, switching back to Original Dark and Follow System behavior.

Example status messages:

```text
Theme successfully changed to Dracula.
Theme change failed: Dracula.
```

Use theme-aware Swing defaults where possible instead of fixed foreground and background colors. Custom themes may define intentional colors centrally. Test readability, contrast and component states when introducing accessibility or high-contrast themes.

## Development philosophy and coding standards

These guidelines preserve the original project's development philosophy. They are recommended practices, not additional license conditions. Downstream developers are free to adopt their own coding standards.

### SOLID

- **Single Responsibility:** Give each class a focused responsibility. Theme management belongs in a theme helper rather than being scattered throughout the GUI.
- **Open/Closed:** Prefer extension points that allow new behavior without repeatedly rewriting unrelated code.
- **Liskov Substitution:** Implementations of a shared contract should behave consistently with that contract.
- **Interface Segregation:** Keep interfaces focused on the operations their clients need.
- **Dependency Inversion:** Where interchangeable implementations are useful, depend on abstractions rather than concrete infrastructure.

### KISS — Keep It Simple

Prefer straightforward Swing components and readable implementations. Avoid introducing frameworks, interfaces or abstraction layers without a clear purpose.

### DRY — Don't Repeat Yourself

Maintain one authoritative definition of reusable logic and configuration. Put shared calculations in focused helpers or services instead of copying them between event handlers.

### The No Magic foundation

Do not scatter hardcoded application strings, numeric configuration values, file paths, database identifiers, dimensions or colors throughout functional code. Give them meaningful names and place them in the appropriate constants class. Structural Java literals and language syntax are not application configuration.

For example:

```java
setTitle(AppConstants.APP_TITLE);
setSize(FrameConstants.MAIN_FRAME_SIZE);
```

Use explicit imports rather than wildcard imports:

```java
import javax.swing.JFrame;
import javax.swing.JPanel;
```

Use descriptive names, conventional Java class and method naming, and uppercase underscore-separated names for constants. Keep comments focused on intent, assumptions and non-obvious decisions.

### Separation of concerns

Keep application startup, configuration, GUI construction, event handling, business rules and persistence responsibilities distinct. Reusable helpers should not require knowledge of planner-specific features. Use the EDT for Swing component updates and move potentially blocking file, database or network work off it.

### Design before implementation

Discuss the intended behavior and architecture before significant changes. Establish requirements, review the impact on existing functionality and preserve intentional dependencies and extension points. Avoid removing working infrastructure merely because the minimal starter does not currently exercise it.

### Current implementation note

The v0.3 coding standards cleanup replaces wildcard imports with explicit imports and centralizes theme keys, status messages, dialog formatting and resource diagnostics. Existing application constants that overlap with menu or status constants remain as compatibility aliases. The v0.2 runtime behavior is intended to remain unchanged; repeat the regression checklist after upgrading.

## Data architecture

The original OmniPlanner design uses a Master and Transaction model. This is an optional pattern for applications built from OmniTemplate.

| Storage | Suggested responsibility |
| --- | --- |
| JSON / Gson | Editable master definitions, application files, presets and configuration where appropriate |
| SQLite / JDBC | Structured transactional records, history and relational queries |

When historical accuracy matters, save a snapshot of the relevant master data with the transaction so later edits to a master definition do not silently rewrite history. Distinguish missing values from actual zero values. Consider validation, transactions and audit trails when the application requires them.

This pattern is not mandatory. Applications may use JSON as their primary document format, SQLite as their primary store, both, or neither. No database schema or persistence service is implemented by the starter.

## Customization

- Change `AppConstants.APP_TITLE` to your application title and review application version metadata.
- Update Maven coordinates and the Java package namespace to suit your project; use IDE refactoring for package and class renames.
- Add an optional application icon at `src/main/resources/images/icon/app-icon.png`.
- Add internal frames, panels and dialogs under the corresponding GUI packages.
- Extend the menu and use the status bar for meaningful operation feedback. Report success only after an operation succeeds.
- Define application-specific constants, models and persistence services as needed.
- Retain original copyright and license notices as required by the applicable license.

## Testing

The original developer verified v0.6 in IntelliJ, including application launch, all five theme selections, restoration of the original dark appearance, Help → About, File → Exit and the window close button. The following is a suggested regression checklist for subsequent changes:

- [ ] Build with JDK 25 and Maven.
- [ ] Launch and verify the window title, empty workspace and Ready status.
- [ ] Select each of the five theme modes and verify visible changes in the workspace, menu and status bar, as well as status messages.
- [ ] Switch Original Dark → FlatLaf Light → Dracula → Nord → Original Dark and verify that the workspace returns to its original color.
- [ ] Return to Original Dark and verify the original appearance.
- [ ] Change the OS theme in Follow System mode; verify automatic updates on supported platforms.
- [ ] Confirm manual selection is not overridden by an OS change.
- [ ] In a separate test copy, simulate theme setup failure; verify failure feedback and restoration of the previous theme.
- [ ] Verify Help → About and File → Exit.
- [ ] Test any newly implemented persistence or application-specific features.

The theme failure path has not been manually verified. No automated test suite is supplied. Cross-platform behavior and a fresh command-line build remain to be verified.

## Contributing

For contributions to the original template, describe the problem or proposed enhancement, discuss significant architectural changes first, follow the recommended coding standards and explain how the change was tested. Keep changes focused and avoid unrelated dependency or configuration changes.

Downstream projects are independent and need not follow these contribution guidelines. Keep personal data, local configuration, build outputs and backup archives out of public repositories. GitHub releases and dated local backups can coexist.

## Author and licensing

**Original author and project creator:** Richard “Uncle Brick” Tester

Copyright (C) 2026 Richard “Uncle Brick” Tester.

OmniTemplate's original code is licensed under the GNU General Public License, version 3 or later (`GPL-3.0-or-later`). See [LICENSE](LICENSE) and [COPYRIGHT](COPYRIGHT). Private and commercial use, modification and redistribution are permitted subject to the GPL. Distributed covered derivative works must preserve applicable source-code and licensing obligations. Private modifications need not be published merely because they were made. Preserve required notices and identify modifications as required by the GPL.

Third-party dependencies retain their own licenses; see [THIRD-PARTY-LICENSES.md](THIRD-PARTY-LICENSES.md). This is a source-only template; Maven retrieves dependencies separately. Review the resolved dependency tree and bundled notices before distributing binaries.

The recommended coding standards above are not additional licensing restrictions.

## Revision history

| Version | Date | Description |
| --- | --- | --- |
| v0.1 | 2026-12-14 | Initial template conversion. |
| v0.2 | 2026-12-14 | Restored original dependencies; added theme selection and status feedback. |
| v0.3 | 2026-12-14 | Explicit imports, centralized constants and expanded README. |
| v0.4 | 2026-12-14 | Fixed workspace background switching; author verified all five theme selections. |
| v0.5 | 2026-12-14 | Added GPL license, attribution, dependency licensing inventory and cumulative revision history. No functional code changes. |
| v0.6 | 2026-12-14 | Added Maven dependency customization, removal, reload and verification guidance. Documentation only. |
| v0.6 (README update) | 2026-12-14 | Expanded MDI architecture documentation, added SDI adaptation guidance and updated the table of contents and manual verification record. Documentation only. |
