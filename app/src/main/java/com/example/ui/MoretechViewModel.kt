package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.ContactFormState
import com.example.data.MoretechDestination
import com.example.data.PortfolioProject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

data class MoretechUiState(
    val currentDestination: MoretechDestination = MoretechDestination.HOME,
    val navigationHistory: List<MoretechDestination> = listOf(MoretechDestination.HOME),
    val isDarkMode: Boolean = false,
    val selectedPortfolioCategory: String = "All",
    val selectedProject: PortfolioProject? = null,
    val contactForm: ContactFormState = ContactFormState()
)

class MoretechViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MoretechUiState())
    val uiState: StateFlow<MoretechUiState> = _uiState.asStateFlow()

    fun navigateTo(destination: MoretechDestination) {
        _uiState.update { state ->
            if (state.currentDestination == destination) {
                state
            } else {
                val updatedHistory = if (destination == MoretechDestination.HOME) {
                    listOf(MoretechDestination.HOME)
                } else {
                    (state.navigationHistory + destination).takeLast(10)
                }
                state.copy(
                    currentDestination = destination,
                    navigationHistory = updatedHistory
                )
            }
        }
    }

    fun navigateBack(): Boolean {
        val state = _uiState.value
        if (state.selectedProject != null) {
            closeProjectDetails()
            return true
        }
        if (state.navigationHistory.size > 1) {
            val popped = state.navigationHistory.dropLast(1)
            _uiState.update {
                it.copy(
                    currentDestination = popped.last(),
                    navigationHistory = popped
                )
            }
            return true
        }
        if (state.currentDestination != MoretechDestination.HOME) {
            _uiState.update {
                it.copy(
                    currentDestination = MoretechDestination.HOME,
                    navigationHistory = listOf(MoretechDestination.HOME)
                )
            }
            return true
        }
        return false
    }

    fun toggleDarkMode() {
        _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }
    }

    fun selectPortfolioCategory(category: String) {
        _uiState.update { it.copy(selectedPortfolioCategory = category) }
    }

    fun openProjectDetails(project: PortfolioProject) {
        _uiState.update { it.copy(selectedProject = project) }
    }

    fun closeProjectDetails() {
        _uiState.update { it.copy(selectedProject = null) }
    }

    fun requestQuoteForService(serviceTitle: String) {
        _uiState.update { state ->
            val updatedForm = state.contactForm.copy(
                selectedService = serviceTitle,
                submittedReferenceId = null
            )
            val updatedHistory = (state.navigationHistory + MoretechDestination.CONTACT).takeLast(10)
            state.copy(
                currentDestination = MoretechDestination.CONTACT,
                navigationHistory = updatedHistory,
                selectedProject = null,
                contactForm = updatedForm
            )
        }
    }

    fun updateContactName(name: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(name = name, nameError = null))
        }
    }

    fun updateContactEmail(email: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(email = email, emailError = null))
        }
    }

    fun updateContactPhone(phone: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(phone = phone, phoneError = null))
        }
    }

    fun updateOrganizationType(type: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(organizationType = type))
        }
    }

    fun updateSelectedService(service: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(selectedService = service))
        }
    }

    fun updateContactMessage(message: String) {
        _uiState.update {
            it.copy(contactForm = it.contactForm.copy(message = message, messageError = null))
        }
    }

    fun submitContactForm() {
        val form = _uiState.value.contactForm
        val trimmedName = form.name.trim()
        val trimmedEmail = form.email.trim()
        val trimmedPhone = form.phone.trim()
        val trimmedMessage = form.message.trim()

        val nameError = if (trimmedName.length < 2) "Please enter your full name." else null
        val emailError = if (!EMAIL_REGEX.matches(trimmedEmail)) {
            "Please enter a valid email address."
        } else null
        val phoneDigits = trimmedPhone.count { it.isDigit() }
        val phoneError = if (phoneDigits < 7) {
            "Please enter a valid phone or WhatsApp number."
        } else null
        val messageError = if (trimmedMessage.length < 10) {
            "Tell us briefly about your project (at least 10 characters)."
        } else null

        if (nameError != null || emailError != null || phoneError != null || messageError != null) {
            _uiState.update {
                it.copy(
                    contactForm = form.copy(
                        nameError = nameError,
                        emailError = emailError,
                        phoneError = phoneError,
                        messageError = messageError
                    )
                )
            }
            return
        }

        val referenceCode = "MT-${Random.nextInt(1040, 9980)}"
        _uiState.update {
            it.copy(
                contactForm = form.copy(
                    nameError = null,
                    emailError = null,
                    phoneError = null,
                    messageError = null,
                    submittedReferenceId = referenceCode
                )
            )
        }
    }

    fun resetContactSubmission() {
        _uiState.update {
            it.copy(
                contactForm = ContactFormState(
                    organizationType = it.contactForm.organizationType,
                    selectedService = it.contactForm.selectedService
                )
            )
        }
    }
}
