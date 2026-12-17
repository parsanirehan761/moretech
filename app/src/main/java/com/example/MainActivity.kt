package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.MoretechDestination
import com.example.ui.MoretechViewModel
import com.example.ui.components.MoretechNavigationRail
import com.example.ui.components.MoretechStickyNavbar
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PortfolioScreen
import com.example.ui.screens.ProcessPricingScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.MoretechTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MoretechViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            MoretechTheme(darkTheme = uiState.isDarkMode) {
                MoretechAppShell(
                    viewModel = viewModel
                )
            }
        }
    }
}

@Composable
fun MoretechAppShell(
    viewModel: MoretechViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    BackHandler(
        enabled = uiState.currentDestination != MoretechDestination.HOME || uiState.selectedProject != null
    ) {
        viewModel.navigateBack()
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isExpandedScreen = maxWidth >= 700.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.navigationBars,
            topBar = {
                MoretechStickyNavbar(
                    currentDestination = uiState.currentDestination,
                    isDarkMode = uiState.isDarkMode,
                    showCompactTabs = !isExpandedScreen,
                    onSelectDestination = viewModel::navigateTo,
                    onToggleTheme = viewModel::toggleDarkMode
                )
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isExpandedScreen) {
                    MoretechNavigationRail(
                        currentDestination = uiState.currentDestination,
                        onSelectDestination = viewModel::navigateTo,
                        modifier = Modifier.fillMaxHeight()
                    )
                }

                Column(modifier = Modifier.fillMaxSize()) {
                    AnimatedContent(
                        targetState = uiState.currentDestination,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "moretechScreenTransition"
                    ) { destination ->
                        when (destination) {
                            MoretechDestination.HOME -> HomeScreen(
                                onNavigate = viewModel::navigateTo,
                                onRequestServiceQuote = viewModel::requestQuoteForService
                            )

                            MoretechDestination.ABOUT -> AboutScreen(
                                onNavigate = viewModel::navigateTo
                            )

                            MoretechDestination.SERVICES -> ServicesScreen(
                                onRequestServiceQuote = viewModel::requestQuoteForService,
                                onNavigate = viewModel::navigateTo
                            )

                            MoretechDestination.PORTFOLIO -> PortfolioScreen(
                                selectedCategory = uiState.selectedPortfolioCategory,
                                selectedProject = uiState.selectedProject,
                                onSelectCategory = viewModel::selectPortfolioCategory,
                                onOpenProject = viewModel::openProjectDetails,
                                onCloseProject = viewModel::closeProjectDetails,
                                onRequestSimilar = viewModel::requestQuoteForService,
                                onNavigate = viewModel::navigateTo
                            )

                            MoretechDestination.PROCESS -> ProcessPricingScreen(
                                onSelectPackage = viewModel::requestQuoteForService,
                                onNavigate = viewModel::navigateTo
                            )

                            MoretechDestination.CONTACT -> ContactScreen(
                                formState = uiState.contactForm,
                                onNameChange = viewModel::updateContactName,
                                onEmailChange = viewModel::updateContactEmail,
                                onPhoneChange = viewModel::updateContactPhone,
                                onOrganizationTypeChange = viewModel::updateOrganizationType,
                                onServiceChange = viewModel::updateSelectedService,
                                onMessageChange = viewModel::updateContactMessage,
                                onSubmit = viewModel::submitContactForm,
                                onResetSubmission = viewModel::resetContactSubmission,
                                onNavigate = viewModel::navigateTo
                            )
                        }
                    }
                }
            }
        }
    }
}
