package com.example.chambers

import android.net.Uri
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ChambersViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(ChambersUiState())
  val uiState: StateFlow<ChambersUiState> = _uiState.asStateFlow()

  fun selectTab(tab: ChambersTab) {
    _uiState.update { it.copy(activeTab = tab, validationError = null) }
  }

  fun onClientNameChanged(value: String) {
    _uiState.update { it.copy(clientName = value, validationError = null) }
  }

  fun onClientPhoneChanged(value: String) {
    _uiState.update { it.copy(clientPhone = value, validationError = null) }
  }

  fun onMatterCategorySelected(value: String) {
    _uiState.update { it.copy(matterCategory = value) }
  }

  fun onMatterSummaryChanged(value: String) {
    _uiState.update { it.copy(matterSummary = value, validationError = null) }
  }

  fun buildConsultationEmailUri(missingFieldsError: String): Uri? {
    val state = _uiState.value
    val name = state.clientName.trim()
    val phone = state.clientPhone.trim()
    val summary = state.matterSummary.trim()

    if (name.isEmpty() || phone.isEmpty() || summary.isEmpty()) {
      _uiState.update { it.copy(validationError = missingFieldsError) }
      return null
    }

    val subject = "Legal Consultation Brief: ${state.matterCategory} - $name"
    val body = buildString {
      append("Dear Chiemelie Williams Okafor, Esq.,\n\n")
      append("I would like to request a legal consultation regarding the following matter:\n\n")
      append("Client Name: $name\n")
      append("Contact Phone: $phone\n")
      append("Practice Area: ${state.matterCategory}\n\n")
      append("Summary of Instructions:\n$summary\n\n")
      append("Yours faithfully,\n$name")
    }

    return Uri.parse(
      "mailto:$CHAMBERS_EMAIL?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}"
    )
  }

  companion object {
    const val CHAMBERS_PHONE_LOCAL = "09160555855"
    const val CHAMBERS_PHONE_E164 = "+2349160555855"
    const val CHAMBERS_WHATSAPP_URL = "https://wa.me/2349160555855"
    const val CHAMBERS_EMAIL = "Jawukecaw139@gmail.com"
  }
}
