package dev.janssenbatista.webmonitor.ui

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.janssenbatista.webmonitor.data.local.UserRepository
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class MainViewModel(private val userRepository: UserRepository) : ViewModel() {

    private var _userState = mutableStateOf<List<String>>(emptyList());
    val usersState: State<List<String>> = _userState


    init {
        viewModelScope.launch {
            userRepository.getAllUsers()
                .map { userEntities ->
                    userEntities
                        .map { "${it.name} - ${it.name.length}" }
                        .filter { it.trim().startsWith("J", ignoreCase = true) }
                }
                .collect { users ->
                    _userState.value = users
                }
        }
    }
}