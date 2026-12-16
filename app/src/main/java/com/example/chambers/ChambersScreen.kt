package com.example.chambers

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold500
import com.example.ui.theme.Navy800
import com.example.ui.theme.Navy900
import com.example.ui.theme.Navy950
import com.example.ui.theme.Slate400
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChambersScreen(
  viewModel: ChambersViewModel = viewModel(),
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val context = LocalContext.current
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  if (uiState.activeTab != ChambersTab.PRINCIPAL) {
    BackHandler {
      viewModel.selectTab(ChambersTab.PRINCIPAL)
    }
  }

  val errNoDialer = stringResource(R.string.err_no_dialer)
  val errNoEmail = stringResource(R.string.err_no_email_app)
  val errNoBrowser = stringResource(R.string.err_no_browser)
  val errMissingFields = stringResource(R.string.err_missing_fields)

  val launchDialer: () -> Unit = {
    launchIntentSafely(
      context = context,
      intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${ChambersViewModel.CHAMBERS_PHONE_E164}")),
      onError = { scope.launch { snackbarHostState.showSnackbar(errNoDialer) } },
    )
  }

  val launchEmailDirect: () -> Unit = {
    launchIntentSafely(
      context = context,
      intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${ChambersViewModel.CHAMBERS_EMAIL}")),
      onError = { scope.launch { snackbarHostState.showSnackbar(errNoEmail) } },
    )
  }

  val launchWhatsApp: () -> Unit = {
    launchIntentSafely(
      context = context,
      intent = Intent(Intent.ACTION_VIEW, Uri.parse(ChambersViewModel.CHAMBERS_WHATSAPP_URL)),
      onError = { scope.launch { snackbarHostState.showSnackbar(errNoBrowser) } },
    )
  }

  val dispatchBrief: () -> Unit = {
    val mailUri = viewModel.buildConsultationEmailUri(errMissingFields)
    if (mailUri != null) {
      launchIntentSafely(
        context = context,
        intent = Intent(Intent.ACTION_SENDTO, mailUri),
        onError = { scope.launch { snackbarHostState.showSnackbar(errNoEmail) } },
      )
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useRail = maxWidth >= 600.dp

    Scaffold(
      contentWindowInsets = WindowInsets.safeDrawing,
      snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
      topBar = {
        TopAppBar(
          colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Navy900,
            titleContentColor = Color.White,
            actionIconContentColor = Gold400,
          ),
          title = {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Surface(
                modifier = Modifier.size(36.dp),
                shape = RoundedCornerShape(6.dp),
                color = Navy800,
                border = BorderStroke(1.dp, Gold500.copy(alpha = 0.6f)),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Text(
                    text = "O&A",
                    style = MaterialTheme.typography.labelLarge,
                    color = Gold400,
                  )
                }
              }
              Column {
                Text(
                  text = stringResource(R.string.firm_name_caps),
                  style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                  color = Color.White,
                )
                Text(
                  text = stringResource(R.string.firm_subtitle),
                  style = MaterialTheme.typography.labelSmall,
                  color = Gold400,
                )
              }
            }
          },
          actions = {
            IconButton(
              onClick = launchDialer,
              modifier = Modifier.testTag("topbar_call_button"),
            ) {
              Icon(
                imageVector = Icons.Filled.Call,
                contentDescription = stringResource(R.string.cd_call_chambers),
              )
            }
          },
        )
      },
      bottomBar = {
        if (!useRail) {
          NavigationBar(
            containerColor = Navy950,
            contentColor = Color.White,
          ) {
            ChambersTab.entries.forEach { tab ->
              val selected = uiState.activeTab == tab
              NavigationBarItem(
                selected = selected,
                onClick = { viewModel.selectTab(tab) },
                modifier = Modifier.testTag("nav_${tab.name.lowercase()}"),
                icon = {
                  Icon(
                    imageVector = tabIcon(tab, selected),
                    contentDescription = tabLabel(tab),
                  )
                },
                label = { Text(tabLabel(tab)) },
                colors = NavigationBarItemDefaults.colors(
                  selectedIconColor = Navy950,
                  selectedTextColor = Gold400,
                  indicatorColor = Gold500,
                  unselectedIconColor = Slate400,
                  unselectedTextColor = Slate400,
                ),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding),
      ) {
        if (useRail) {
          NavigationRail(
            modifier = Modifier.fillMaxHeight(),
            containerColor = Navy950,
            contentColor = Color.White,
          ) {
            ChambersTab.entries.forEach { tab ->
              val selected = uiState.activeTab == tab
              NavigationRailItem(
                selected = selected,
                onClick = { viewModel.selectTab(tab) },
                modifier = Modifier.testTag("rail_${tab.name.lowercase()}"),
                icon = {
                  Icon(
                    imageVector = tabIcon(tab, selected),
                    contentDescription = tabLabel(tab),
                  )
                },
                label = { Text(tabLabel(tab)) },
                colors = NavigationRailItemDefaults.colors(
                  selectedIconColor = Navy950,
                  selectedTextColor = Gold400,
                  indicatorColor = Gold500,
                  unselectedIconColor = Slate400,
                  unselectedTextColor = Slate400,
                ),
              )
            }
          }
        }

        Box(modifier = Modifier.weight(1f)) {
          when (uiState.activeTab) {
            ChambersTab.PRINCIPAL -> PrincipalSection(
              onRequestBrief = { viewModel.selectTab(ChambersTab.CONSULTATION) },
              onCallChambers = launchDialer,
              onWhatsAppChambers = launchWhatsApp,
              onEmailChambers = launchEmailDirect,
            )

            ChambersTab.PRACTICE -> PracticeSection(
              onBookConsultation = { viewModel.selectTab(ChambersTab.CONSULTATION) },
            )

            ChambersTab.CONSULTATION -> ConsultationSection(
              uiState = uiState,
              onNameChanged = viewModel::onClientNameChanged,
              onPhoneChanged = viewModel::onClientPhoneChanged,
              onMatterSelected = viewModel::onMatterCategorySelected,
              onSummaryChanged = viewModel::onMatterSummaryChanged,
              onSendBrief = dispatchBrief,
              onCallChambers = launchDialer,
              onEmailChambers = launchEmailDirect,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun tabLabel(tab: ChambersTab): String = when (tab) {
  ChambersTab.PRINCIPAL -> stringResource(R.string.nav_principal)
  ChambersTab.PRACTICE -> stringResource(R.string.nav_practice)
  ChambersTab.CONSULTATION -> stringResource(R.string.nav_contact)
}

private fun tabIcon(tab: ChambersTab, selected: Boolean) = when (tab) {
  ChambersTab.PRINCIPAL -> if (selected) Icons.Filled.AccountBalance else Icons.Outlined.AccountBalance
  ChambersTab.PRACTICE -> if (selected) Icons.Filled.Gavel else Icons.Outlined.Gavel
  ChambersTab.CONSULTATION -> if (selected) Icons.Filled.Description else Icons.Outlined.Description
}

private fun launchIntentSafely(
  context: Context,
  intent: Intent,
  onError: () -> Unit,
) {
  try {
    context.startActivity(intent)
  } catch (_: ActivityNotFoundException) {
    onError()
  }
}
