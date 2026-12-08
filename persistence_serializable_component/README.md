# Persisting State with SerializablePersistentStateComponent Sample [![JetBrains IntelliJ Platform SDK Docs](https://jb.gg/badges/docs.svg)][docs]
*Reference: [Persisting State of Components in IntelliJ SDK Docs][docs:persisting-state], [Settings Tutorial in IntelliJ SDK Docs][docs:settings]*

## Concepts

- [Structured data persistence with `SerializablePersistentStateComponent`][docs:persisting-state]
- [Settings roaming][docs:roaming-types]
- [Kotlin UI DSL 2][docs:kotlin-ui-dsl]
- Kotlin (this sample is Kotlin-only)

## Quickstart

This Kotlin-only sample demonstrates how to persist structured data represented by Kotlin data classes across IDE restarts, using coffee preferences as an example.
The preferences are application-level settings: they are shared across projects in the same IDE.

To try out the sample:
1. Run the plugin using the `runIde` Gradle task.
2. Open a project in the sandbox IDE.
3. Open **Settings | Tools | Coffee**, choose a drink, and select any preferences such as **Decaf** or **Sugar**.
   Click **Apply**.
4. Select **Tools | Show Coffee Preference** to display the current preference.
5. Restart the sandbox IDE, open a project, and select **Tools | Show Coffee Preference** again.
   The saved preference is still displayed.

## How It Works

[`CoffeePreferenceSettings`][file:CoffeePreferenceSettings] is an application-level service that extends `SerializablePersistentStateComponent`.
Its immutable `State` data class stores the selected drink, whether it is decaf, and a list of extras.

The service uses `updateState` to apply changes atomically and the data class's `copy` function to create a new immutable state.

Lists are handled as well. 
When an extra is added or removed, the service uses `+` or `-` to create a new list and passes it to `copy`, leaving the previous state's list unchanged.

The `@State` annotation declares `coffee.xml` as the storage file.
The IDE saves the serialized state under the [IDE configuration directory][docs:config-directory].

The coffee preference supports [roaming][docs:roaming-types], so it can be synchronized across IDE installations.
A [light service][docs:light-services] cannot roam its persistent state, so `CoffeePreferenceSettings` is registered as an `applicationService` in the plugin descriptor ([`plugin.xml`][file:plugin.xml]).

[`CoffeePreferenceConfigurable`][file:CoffeePreferenceConfigurable] extends `BoundConfigurable` and builds the **Coffee** settings page with [Kotlin UI DSL version 2][docs:kotlin-ui-dsl].
The form controls are bound to the service state, and `BoundConfigurable` delegates applying, resetting, and checking for changes to the panel.

[`ShowCoffeePreferenceAction`][file:ShowCoffeePreferenceAction] reads the current state and displays it in a message dialog; the action is available when a project is open.

## Plugin Registrations

The registrations are declared in [`plugin.xml`][file:plugin.xml].

| Registration | Implementation | Purpose |
|---|---|---|
| `applicationService` | [`CoffeePreferenceSettings`][file:CoffeePreferenceSettings] | Stores the coffee preference in `coffee.xml` |
| `applicationConfigurable` | [`CoffeePreferenceConfigurable`][file:CoffeePreferenceConfigurable] | Adds the **Coffee** page under **Settings | Tools** |
| `action` | [`ShowCoffeePreferenceAction`][file:ShowCoffeePreferenceAction] | Adds **Show Coffee Preference** to the **Tools** menu |

*Reference: [Plugin Extension Points in IntelliJ SDK Docs][docs:ep]*


[docs]: https://plugins.jetbrains.com/docs/intellij/
[docs:ep]: https://plugins.jetbrains.com/docs/intellij/plugin-extensions.html
[docs:settings]: https://plugins.jetbrains.com/docs/intellij/settings-tutorial.html
[docs:persisting-state]: https://plugins.jetbrains.com/docs/intellij/persisting-state-of-components.html
[docs:roaming-types]: https://plugins.jetbrains.com/docs/intellij/roaming-settings.html#roaming-types
[docs:light-services]: https://plugins.jetbrains.com/docs/intellij/plugin-services.html#light-services
[docs:kotlin-ui-dsl]: https://plugins.jetbrains.com/docs/intellij/kotlin-ui-dsl-version-2.html
[docs:config-directory]: https://www.jetbrains.com/help/idea/directories-used-by-the-ide-to-store-settings-caches-plugins-and-logs.html#config-directory

[file:CoffeePreferenceSettings]: ./src/main/kotlin/org/intellij/sdk/persistence/CoffeePreferenceSettings.kt
[file:CoffeePreferenceConfigurable]: ./src/main/kotlin/org/intellij/sdk/persistence/CoffeePreferenceConfigurable.kt
[file:ShowCoffeePreferenceAction]: ./src/main/kotlin/org/intellij/sdk/persistence/ShowCoffeePreferenceAction.kt
[file:plugin.xml]: ./src/main/resources/META-INF/plugin.xml
