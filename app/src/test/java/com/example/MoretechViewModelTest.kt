package com.example

import com.example.data.MoretechDestination
import com.example.data.MoretechRepository
import com.example.ui.MoretechViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MoretechViewModelTest {

  @Test
  fun repositoryContainsRequiredCompanyContent() {
    assertEquals(6, MoretechRepository.services.size)
    assertEquals(5, MoretechRepository.teamMembers.size)
    assertEquals(4, MoretechRepository.portfolioProjects.size)
    assertEquals(4, MoretechRepository.processSteps.size)
    assertEquals(6, MoretechDestination.entries.size)
  }

  @Test
  fun viewModelTogglesDarkModeAndNavigatesWithBackStack() {
    val vm = MoretechViewModel()
    assertFalse(vm.uiState.value.isDarkMode)
    vm.toggleDarkMode()
    assertTrue(vm.uiState.value.isDarkMode)

    vm.requestQuoteForService("Mobile Apps")
    assertEquals(MoretechDestination.CONTACT, vm.uiState.value.currentDestination)
    assertEquals("Mobile Apps", vm.uiState.value.contactForm.selectedService)

    assertTrue(vm.navigateBack())
    assertEquals(MoretechDestination.HOME, vm.uiState.value.currentDestination)
  }

  @Test
  fun contactFormValidatesFieldsAndProducesReferenceCode() {
    val vm = MoretechViewModel()
    vm.submitContactForm()
    assertNotNull(vm.uiState.value.contactForm.nameError)
    assertNotNull(vm.uiState.value.contactForm.emailError)
    assertNotNull(vm.uiState.value.contactForm.phoneError)
    assertNotNull(vm.uiState.value.contactForm.messageError)

    vm.updateContactName("Jordan Rivera")
    vm.updateContactEmail("jordan@oakridge.edu")
    vm.updateContactPhone("+1 512 555 0140")
    vm.updateContactMessage("We need a new school portal for 800 students.")
    vm.submitContactForm()

    val submittedRef = vm.uiState.value.contactForm.submittedReferenceId
    assertNotNull(submittedRef)
    assertTrue(submittedRef!!.startsWith("MT-"))
  }
}
