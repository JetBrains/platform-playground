package org.intellij.sdk.persistence

import com.intellij.openapi.components.service
import com.intellij.openapi.options.BoundConfigurable
import com.intellij.ui.dsl.builder.bindItem
import com.intellij.ui.dsl.builder.bindSelected
import com.intellij.ui.dsl.builder.panel
import com.intellij.ui.dsl.builder.toNullableProperty

class CoffeePreferenceConfigurable : BoundConfigurable("Coffee") {
    override fun createPanel() = panel {
        val settings = service<CoffeePreferenceSettings>()

        row("Drink:") {
            comboBox(CoffeePreferenceSettings.DRINKS)
                .bindItem(settings::drink.toNullableProperty())
        }
        row {
            checkBox("Decaf").bindSelected(settings::decaf)
        }
        CoffeePreferenceSettings.Extra.entries.forEach { extra ->
            row {
                checkBox(extra.label).bindSelected(
                    { settings.hasExtra(extra) },
                    { settings.setExtra(extra, it) },
                )
            }
        }
    }
}