package com.iosglass.keyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.EditorInfo
import androidx.compose.ui.platform.ComposeView
import androidx.lifecycle.*
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import com.iosglass.keyboard.ui.KeyboardScreen
import com.iosglass.keyboard.model.*
import com.iosglass.keyboard.engine.SuggestionEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class IosGlassIME : InputMethodService(), LifecycleOwner, ViewModelStoreOwner {

    private lateinit var lifecycleRegistry: LifecycleRegistry
    private lateinit var viewModelStore: ViewModelStore
    private val _uiState = MutableStateFlow(KeyboardUIState())
    val uiState = _uiState.asStateFlow()

    private lateinit var suggestionEngine: SuggestionEngine

    override fun onCreate() {
        super.onCreate()
        lifecycleRegistry = LifecycleRegistry(this)
        lifecycleRegistry.currentState = Lifecycle.State.CREATED
        viewModelStore = ViewModelStore()
        suggestionEngine = SuggestionEngine(this)
    }

    override fun onCreateInputView(): View {
        val composeView = ComposeView(this)
        composeView.setViewTreeLifecycleOwner(this)
        composeView.setViewTreeViewModelStoreOwner(this)
        composeView.setViewTreeSavedStateRegistryOwner(
            (this as? androidx.savedstate.SavedStateRegistryOwner) ?: object : androidx.savedstate.SavedStateRegistryOwner {
                override val savedStateRegistry: androidx.savedstate.SavedStateRegistry get() = androidx.savedstate.SavedStateRegistryController.create(this).apply { performRestore(null) }.savedStateRegistry
                override val lifecycle: Lifecycle get() = lifecycleRegistry
            }
        )

        composeView.setContent {
            KeyboardScreen(
                stateFlow = uiState,
                onKeyAction = ::handleKeyAction,
                onSuggestionClick = ::handleSuggestionClick
            )
        }
        return composeView
    }

    override fun onStartInput(attribute: EditorInfo?, restarting: Boolean) {
        super.onStartInput(attribute, restarting)
        lifecycleRegistry.currentState = Lifecycle.State.STARTED
    }

    override fun onFinishInput() {
        super.onFinishInput()
        lifecycleRegistry.currentState = Lifecycle.State.CREATED
    }

    override fun onDestroy() {
        super.onDestroy()
        lifecycleRegistry.currentState = Lifecycle.State.DESTROYED
        viewModelStore.clear()
    }

    override val lifecycle: Lifecycle get() = lifecycleRegistry
    override val viewModelStore: ViewModelStore get() = viewModelStore

    private fun handleKeyAction(action: KeyAction) {
        when (action) {
            is KeyAction.Character -> {
                currentInputConnection?.commitText(action.char.toString(), 1)
                updateSuggestions()
            }
            KeyAction.Backspace -> {
                currentInputConnection?.deleteSurroundingText(1, 0)
                updateSuggestions()
            }
            KeyAction.Space -> {
                currentInputConnection?.commitText(" ", 1)
                updateSuggestions()
            }
            KeyAction.Return -> {
                currentInputConnection?.sendKeyEvent(android.view.KeyEvent(android.view.KeyEvent.ACTION_DOWN, android.view.KeyEvent.KEYCODE_ENTER))
                updateSuggestions()
            }
            KeyAction.Shift -> {
                _uiState.update { it.copy(isShifted = !it.isShifted) }
            }
            KeyAction.SwitchLayout -> {
                _uiState.update { 
                    it.copy(layoutType = if (it.layoutType == KeyboardLayoutType.QWERTY) KeyboardLayoutType.NUMBERS else KeyboardLayoutType.QWERTY)
                }
            }
        }
    }

    private fun handleSuggestionClick(suggestion: String) {
        // Logic to replace current word with suggestion
        currentInputConnection?.commitText("$suggestion ", 1)
        _uiState.update { it.copy(suggestions = emptyList()) }
    }

    private fun updateSuggestions() {
        val text = currentInputConnection?.getTextBeforeCursor(20, 0)?.toString() ?: ""
        val lastWord = text.split(" ").lastOrNull() ?: ""
        if (lastWord.isNotEmpty()) {
            val suggestions = suggestionEngine.getSuggestions(lastWord)
            _uiState.update { it.copy(suggestions = suggestions) }
        } else {
            _uiState.update { it.copy(suggestions = emptyList()) }
        }
    }
}

sealed class KeyAction {
    data class Character(val char: Char) : KeyAction()
    object Backspace : KeyAction()
    object Space : KeyAction()
    object Return : KeyAction()
    object Shift : KeyAction()
    object SwitchLayout : KeyAction()
}
