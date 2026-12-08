package com.example.viewmodel

import android.app.Application
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.MaritimeStrings
import com.example.data.PreferencesRepository
import com.example.model.AppLanguage
import com.example.model.AppThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginFormState(
    val username: String = "",
    val password: String = "",
    val passwordVisible: Boolean = false,
    val statusMessage: String? = null,
    val isError: Boolean = false,
)

data class AdmissionFormState(
    val fullName: String = "",
    val email: String = "",
    val nationalId: String = "",
    val age: String = "",
    val origin: String = "",
    val semester: String = "",
    val majorKey: String = "", // "ops" or "inst"
    val motivationLetter: String = "",
    val attachedFileName: String? = null,
    val statusMessage: String? = null,
    val isError: Boolean = false,
)

class MaritimeViewModel(application: Application) : AndroidViewModel(application) {
    private val preferencesRepository = PreferencesRepository(application.applicationContext)

    val themeMode: StateFlow<AppThemeMode> = preferencesRepository.themeMode.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppThemeMode.DARK,
    )

    val language: StateFlow<AppLanguage> = preferencesRepository.language.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppLanguage.ES,
    )

    private val _loginState = MutableStateFlow(LoginFormState())
    val loginState: StateFlow<LoginFormState> = _loginState.asStateFlow()

    private val _admissionState = MutableStateFlow(AdmissionFormState())
    val admissionState: StateFlow<AdmissionFormState> = _admissionState.asStateFlow()

    fun toggleTheme() {
        val next = if (themeMode.value == AppThemeMode.DARK) AppThemeMode.LIGHT else AppThemeMode.DARK
        viewModelScope.launch { preferencesRepository.setThemeMode(next) }
    }

    fun setLanguage(lang: AppLanguage) {
        viewModelScope.launch { preferencesRepository.setLanguage(lang) }
    }

    fun updateLoginUsername(value: String) {
        _loginState.update { it.copy(username = value, statusMessage = null) }
    }

    fun updateLoginPassword(value: String) {
        _loginState.update { it.copy(password = value, statusMessage = null) }
    }

    fun toggleLoginPasswordVisibility() {
        _loginState.update { it.copy(passwordVisible = !it.passwordVisible) }
    }

    fun submitLogin(strings: MaritimeStrings) {
        val state = _loginState.value
        if (state.username.isBlank() || state.password.isBlank()) {
            _loginState.update {
                it.copy(statusMessage = strings.loginMissingFields, isError = true)
            }
            return
        }
        _loginState.update {
            it.copy(statusMessage = strings.loginDemoSuccess, isError = false)
        }
    }

    fun updateFullName(value: String) {
        _admissionState.update { it.copy(fullName = value, statusMessage = null) }
    }

    fun updateEmail(value: String) {
        _admissionState.update { it.copy(email = value, statusMessage = null) }
    }

    fun updateNationalId(value: String) {
        val digitsOnly = value.filter { it.isDigit() }.take(9)
        _admissionState.update { it.copy(nationalId = digitsOnly, statusMessage = null) }
    }

    fun updateAge(value: String) {
        val digitsOnly = value.filter { it.isDigit() }.take(2)
        _admissionState.update { it.copy(age = digitsOnly, statusMessage = null) }
    }

    fun updateOrigin(value: String) {
        _admissionState.update { it.copy(origin = value, statusMessage = null) }
    }

    fun updateSemester(value: String) {
        _admissionState.update { it.copy(semester = value, statusMessage = null) }
    }

    fun updateMajorKey(value: String) {
        _admissionState.update { it.copy(majorKey = value, statusMessage = null) }
    }

    fun updateMotivationLetter(value: String) {
        _admissionState.update { it.copy(motivationLetter = value, statusMessage = null) }
    }

    fun setAttachment(fileName: String?) {
        _admissionState.update { it.copy(attachedFileName = fileName, statusMessage = null) }
    }

    fun submitAdmission(strings: MaritimeStrings) {
        val s = _admissionState.value
        if (s.fullName.isBlank() || s.email.isBlank() || s.nationalId.isBlank() ||
            s.age.isBlank() || s.origin.isBlank() || s.semester.isBlank() || s.majorKey.isBlank()
        ) {
            _admissionState.update { it.copy(statusMessage = strings.admissionMissingFields, isError = true) }
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(s.email.trim()).matches()) {
            _admissionState.update { it.copy(statusMessage = strings.admissionInvalidEmail, isError = true) }
            return
        }
        if (s.nationalId.length !in 6..9) {
            _admissionState.update { it.copy(statusMessage = strings.admissionInvalidId, isError = true) }
            return
        }
        val ageNum = s.age.toIntOrNull()
        if (ageNum == null || ageNum !in 15..99) {
            _admissionState.update { it.copy(statusMessage = strings.admissionInvalidAge, isError = true) }
            return
        }
        if (s.motivationLetter.isBlank() && s.attachedFileName.isNullOrBlank()) {
            _admissionState.update { it.copy(statusMessage = strings.admissionMissingLetterOrFile, isError = true) }
            return
        }

        val message = buildString {
            append(strings.admissionDemoSuccessPrefix)
            if (!s.attachedFileName.isNullOrBlank()) {
                append(strings.admissionDemoSuccessWithFile)
                append(s.attachedFileName)
            }
            append(strings.admissionDemoSuccessSuffix)
        }
        _admissionState.update { it.copy(statusMessage = message, isError = false) }
    }
}
