package org.intellij.sdk.persistence

import com.intellij.openapi.components.SerializablePersistentStateComponent
import com.intellij.openapi.components.SettingsCategory
import com.intellij.openapi.components.State
import com.intellij.openapi.components.State.NameGetter
import com.intellij.openapi.components.Storage
import com.intellij.util.xmlb.annotations.Property

@State(
    name = "CoffeePreferenceSettings",
    storages = [Storage("coffee.xml")],
    presentableName = CoffeePreferenceSettings.PresentableNameGetter::class,
    category = SettingsCategory.TOOLS
)
class CoffeePreferenceSettings : SerializablePersistentStateComponent<CoffeePreferenceSettings.State>(State()) {

    enum class Extra(val label: String) {
        SUGAR("Sugar"),
        VANILLA("Vanilla"),
        CINNAMON("Cinnamon"),
    }

    companion object {
        val DRINKS = listOf(
            "espresso",
            "cappuccino",
            "latte",
            "americano",
            "filter",
            "flat white",
        )
    }

    var drink: String
        get() = state.drink
        set(value) {
            updateState {
                it.copy(drink = value)
            }
        }

    var decaf: Boolean
        get() = state.decaf
        set(value) {
            updateState {
                it.copy(decaf = value)
            }
        }

    val extras: List<Extra>
        get() = state.extras

    fun hasExtra(extra: Extra): Boolean = extra in state.extras

    fun setExtra(extra: Extra, enabled: Boolean) {
        updateState {
            if ((extra in it.extras) == enabled) {
                it
            } else {
                it.copy(extras = if (enabled) it.extras + extra else it.extras - extra)
            }
        }
    }

    data class State(
        @Property val drink: String = DRINKS.first(),
        @Property val decaf: Boolean = false,
        @Property val extras: List<Extra> = emptyList(),
    )

    class PresentableNameGetter : NameGetter() {
        override fun get() = "Coffee Preference"
    }
}