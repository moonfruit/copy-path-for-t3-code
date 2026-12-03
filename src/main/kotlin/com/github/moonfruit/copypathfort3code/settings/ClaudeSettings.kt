package com.github.moonfruit.copypathfort3code.settings

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage

@State(
    name = "CopyPathForT3CodeSettings",
    storages = [Storage("CopyPathForT3Code.xml")]
)
class ClaudeSettings : PersistentStateComponent<ClaudeSettings.State> {

    enum class MultiFileSeparator { SPACE, NEWLINE }

    data class State(
        var showNotification: Boolean = true,
        var notificationDurationSeconds: Int = 3,
        var appendTrailingSpace: Boolean = true,
        var multiFileSeparator: MultiFileSeparator = MultiFileSeparator.SPACE
    )

    private var state = State()

    override fun getState(): State = state

    override fun loadState(state: State) {
        this.state = state
    }

    val showNotification: Boolean get() = state.showNotification
    val notificationDurationMs: Int get() = state.notificationDurationSeconds.coerceIn(1, 30) * 1000
    val appendTrailingSpace: Boolean get() = state.appendTrailingSpace
    val multiFileSeparator: MultiFileSeparator get() = state.multiFileSeparator

    companion object {
        fun getInstance(): ClaudeSettings =
            ApplicationManager.getApplication().getService(ClaudeSettings::class.java)
    }
}
