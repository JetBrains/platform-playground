package org.intellij.sdk.persistence

import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.components.service
import com.intellij.openapi.project.DumbAwareAction
import com.intellij.openapi.ui.Messages

class ShowCoffeePreferenceAction : DumbAwareAction() {

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val settings = service<CoffeePreferenceSettings>()
        val decaf = if (settings.decaf) "Decaf " else ""
        val selectedExtras = settings.extras
        val extras = if (selectedExtras.isNotEmpty()) {
            selectedExtras.joinToString(prefix = " with ", separator = ", ") { it.label }
        } else {
            ""
        }
        Messages.showInfoMessage(
            project,
            "$decaf${settings.drink.replaceFirstChar { it.uppercase() }}$extras",
            "Coffee Preference"
        )
    }

    override fun update(e: AnActionEvent) {
        e.presentation.isEnabledAndVisible = e.project != null
    }

    override fun getActionUpdateThread() = ActionUpdateThread.BGT
}
