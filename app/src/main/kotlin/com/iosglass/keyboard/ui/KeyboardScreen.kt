package com.iosglass.keyboard.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.iosglass.keyboard.model.KeyboardUIState
import com.iosglass.keyboard.KeyAction
import com.iosglass.keyboard.model.KeyboardLayoutType
import kotlinx.coroutines.flow.StateFlow

@Composable
fun KeyboardScreen(
    stateFlow: StateFlow<KeyboardUIState>,
    onKeyAction: (KeyAction) -> Unit,
    onSuggestionClick: (String) -> Unit
) {
    val state by stateFlow.collectAsState()

    // Glass Background with Blur
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(state.keyboardHeight.dp)
            .background(Color.Transparent)
    ) {
        // Real Blur Effect using RenderEffect is applied in the wrapper or parent
        // In Compose, we can use a custom Modifier for RenderEffect on Android S+
        
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Bottom
        ) {
            // Suggestion Bar
            SuggestionBar(state.suggestions, onSuggestionClick)
            
            // Keyboard Layout
            when (state.layoutType) {
                KeyboardLayoutType.QWERTY -> qwertyLayout(state, onKeyAction)
                KeyboardLayoutType.NUMBERS -> numberLayout(state, onKeyAction)
                else -> qwertyLayout(state, onKeyAction)
            }
            
            // Bottom Spacing (iOS style)
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun SuggestionBar(suggestions: List<String>, onClick: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        suggestions.forEach { suggestion ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(2.dp),
                contentAlignment = Alignment.Center
            ) {
                // Glass button for suggestion
                GlassButton(text = suggestion, onClick = { onClick(suggestion) })
            }
        }
    }
}

@Composable
fun qwertyLayout(state: KeyboardUIState, onKeyAction: (KeyAction) -> Unit) {
    val rows = listOf(
        "qwertyuiop".toList(),
        "asdfghjkl".toList(),
        "zxcvbnm".toList()
    )

    Column(modifier = Modifier.padding(horizontal = 2.dp)) {
        rows.forEachIndexed { index, rowCharacters ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                if (index == 2) {
                    // Shift Key
                    KeyView(
                        label = "⇧", 
                        modifier = Modifier.weight(1.5f),
                        onClick = { onKeyAction(KeyAction.Shift) },
                        isSpecial = true,
                        isActive = state.isShifted
                    )
                }

                rowCharacters.forEach { char ->
                    val finalChar = if (state.isShifted) char.uppercaseChar() else char
                    KeyView(
                        label = finalChar.toString(),
                        modifier = Modifier.weight(1f),
                        onClick = { onKeyAction(KeyAction.Character(finalChar)) }
                    )
                }

                if (index == 2) {
                    // Backspace Key
                    KeyView(
                        label = "⌫",
                        modifier = Modifier.weight(1.5f),
                        onClick = { onKeyAction(KeyAction.Backspace) },
                        isSpecial = true
                    )
                }
            }
        }
        
        // Bottom Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp, horizontal = 2.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            KeyView(label = "123", modifier = Modifier.weight(1.5f), onClick = { onKeyAction(KeyAction.SwitchLayout) }, isSpecial = true)
            KeyView(label = "space", modifier = Modifier.weight(4f), onClick = { onKeyAction(KeyAction.Space) })
            KeyView(label = "return", modifier = Modifier.weight(1.5f), onClick = { onKeyAction(KeyAction.Return) }, isSpecial = true)
        }
    }
}

@Composable
fun numberLayout(state: KeyboardUIState, onKeyAction: (KeyAction) -> Unit) {
    // Similar to QWERTY but with numbers and symbols
    // Simplified for brevity in this response
    Column(modifier = Modifier.padding(horizontal = 2.dp)) {
         Row(modifier = Modifier.fillMaxWidth()) {
             "1234567890".toList().forEach { char ->
                 KeyView(label = char.toString(), modifier = Modifier.weight(1f), onClick = { onKeyAction(KeyAction.Character(char)) })
             }
         }
         Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
             KeyView(label = "ABC", modifier = Modifier.weight(1f), onClick = { onKeyAction(KeyAction.SwitchLayout) }, isSpecial = true)
             KeyView(label = "space", modifier = Modifier.weight(3f), onClick = { onKeyAction(KeyAction.Space) })
             KeyView(label = "return", modifier = Modifier.weight(1f), onClick = { onKeyAction(KeyAction.Return) }, isSpecial = true)
         }
    }
}
