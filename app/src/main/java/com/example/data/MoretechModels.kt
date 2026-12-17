package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.vector.ImageVector

enum class MoretechDestination(
    val shortTitle: String,
    val fullTitle: String,
    val tagline: String
) {
    HOME("Home", "Home", "More Tech. More Growth."),
    ABOUT("About", "About Moretech", "5-person engineering studio in Austin"),
    SERVICES("Services", "Our Services", "End-to-end digital & IT delivery"),
    PORTFOLIO("Portfolio", "Selected Work", "Real outcomes for SMBs, startups & schools"),
    PROCESS("Process", "Process & Pricing", "4 transparent steps from discovery to launch"),
    CONTACT("Contact", "Get a Free Quote", "Talk with our engineering team today")
}

data class ServiceItem(
    val id: String,
    val title: String,
    val shortSummary: String,
    val description: String,
    val deliverables: List<String>,
    val idealFor: String,
    val icon: ImageVector
)

data class TeamMember(
    val id: String,
    val name: String,
    val role: String,
    val specialty: String,
    val bio: String,
    val initials: String
)

data class PortfolioProject(
    val id: String,
    val title: String,
    val clientName: String,
    val category: String,
    val summary: String,
    val impactMetric: String,
    val techStack: List<String>,
    @DrawableRes val imageRes: Int? = null
)

data class ProcessStep(
    val stepNumber: Int,
    val title: String,
    val duration: String,
    val description: String,
    val keyOutput: String
)

data class PricingPackage(
    val id: String,
    val name: String,
    val audience: String,
    val priceRange: String,
    val timeline: String,
    val isHighlighted: Boolean = false,
    val features: List<String>
)

data class Testimonial(
    val id: String,
    val quote: String,
    val author: String,
    val roleAndCompany: String,
    val segment: String
)

data class CompanyStat(
    val value: String,
    val label: String
)

data class WhyChooseItem(
    val title: String,
    val description: String,
    val icon: ImageVector
)

data class ContactFormState(
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val organizationType: String = "Small Business",
    val selectedService: String = "Website Development",
    val message: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val phoneError: String? = null,
    val messageError: String? = null,
    val isSubmitting: Boolean = false,
    val submittedReferenceId: String? = null
)
