# ShaterAI Agent Guidelines & Commands

Welcome to the **ShaterAI** Android project. This repository uses the Antigravity Agent Customization System to maintain high architectural fidelity, visual alignment with the Claude Design UX/UI design, and strict Clean Architecture + DDD + MVI standards.

---

## Commands & Skills

The workspace supports specialized commands that route directly to procedural skills:

| Command | Skill | Description |
| :--- | :--- | :--- |
| `git-commit-msg`<br>`/git-commit-msg` | [`git-commit-msg`](.claude/skills/git-commit-msg/SKILL.md) | Generates a structured, professional Git commit message based on workspace git status and diff. |
| `impl-design <feature/screen name>`<br>`/impl-design <feature/screen name>` | [`impl-design`](.claude/skills/impl-design/SKILL.md) | Implements an Android UI screen or feature from the SHATER AI Claude Design project using Jetpack Compose, Clean Architecture, DDD, and MVI. |

For detailed command specifications and guidelines for adding future commands, see [`.claude/rules/commands.md`](.claude/rules/commands.md).

---

## Core Architecture Principles

1. **Feature-First + DDD**:
   - Every feature lives under `me.dwidar.shaterai.feature.<feature_name>/` containing `domain/`, `data/`, and `presentation/` layers.
2. **Strict Component Isolation**:
   - **One UI Component Per File**: Every `@Composable` component must reside in its own dedicated Kotlin file with a corresponding `@Preview` function wrapped in `ShaterAITheme`.
   - Never place multiple components in the same file or inline within `<Feature>Screen.kt`.
3. **Strict Component Reuse (`ui_kit_feature`)**:
   - Shared, reusable components (top app bars, search bars, buttons, nav bars, avatar chips) belong in `me.dwidar.shaterai.feature.ui_kit_feature/components/`.
   - Never duplicate shared UI elements across features.
4. **MVI Pattern**:
   - Unidirectional data flow using immutable State, sealed interface Intent, sealed interface Effect, and a ViewModel exposing `StateFlow<State>` and `Flow<Effect>`.
5. **Entity / DataModel Naming**:
   - Domain classes (data classes and enums) end in `Entity` and live in `domain/entity/` (`MeetingEntity`). Data classes end in `DataModel` and live in `data/model/` (`MeetingDataModel`).
   - Mappers (`toEntity()` / `toDataModel()`) are extension functions in the same file as the DataModel; never a separate mapper file or folder.
6. **UI Helpers**:
   - Formatting and derivation logic for the UI lives in singleton `object`s under `presentation/ui/helper/` (shared ones in `ui_kit_feature/helper/`), with small public single-purpose methods (`formatDate()`, `formatDuration()`) that take `Resources` / `Context` as a parameter. See `MeetingMetaFormatter`.
7. **Local Persistence**:
   - Never use `SharedPreferences` directly. Use `LocalDataSourceManager` (`me.dwidar.shaterai.feature.local_data_source_manager`) with `setValue(key, value)` / `getValue<T>(key)`.
8. **Visual Fidelity**:
   - Adhere strictly to the SHATER AI UX/UI design in Claude Design and design tokens defined in [`.claude/skills/impl-design/references/design-tokens.md`](.claude/skills/impl-design/references/design-tokens.md).
   - The app theme (`ShaterAITheme`: colors, Manrope/Montserrat typography, shapes, elevation) lives in `me.dwidar.shaterai.feature.ui_kit_feature.theme`. Use `MaterialTheme.colorScheme` / `typography` / `shapes` and `ShaterAITheme.extendedColors`; never hard-code hex colors or font sizes in UI code.
