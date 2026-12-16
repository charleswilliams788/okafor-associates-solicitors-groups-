package com.example.chambers

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.Handshake
import androidx.compose.material.icons.outlined.HomeWork
import androidx.compose.ui.graphics.vector.ImageVector

enum class ChambersTab {
  PRINCIPAL,
  PRACTICE,
  CONSULTATION,
}

data class StatutoryTitle(
  val title: String,
  val designation: String,
)

data class PracticeArea(
  val title: String,
  val description: String,
  val icon: ImageVector,
)

data class ChambersUiState(
  val activeTab: ChambersTab = ChambersTab.PRINCIPAL,
  val clientName: String = "",
  val clientPhone: String = "",
  val matterCategory: String = MATTER_CATEGORIES.first(),
  val matterSummary: String = "",
  val validationError: String? = null,
) {
  companion object {
    val MATTER_CATEGORIES = listOf(
      "Corporate & Commercial Advisory",
      "Property Conveyancing & Land Verification",
      "Contract Drafting / Legal Review",
      "Civil / Commercial Litigation",
      "Probate, Wills & Estate Administration",
      "General Legal Consultation",
    )

    val STATUTORY_TITLES = listOf(
      StatutoryTitle(
        title = "Chiemelie Williams Okafor, Esq.",
        designation = "Formal Written & Court Filing Suffix",
      ),
      StatutoryTitle(
        title = "Barrister & Solicitor (B.L)",
        designation = "Statutory Qualification & Enrolment",
      ),
      StatutoryTitle(
        title = "Legal Practitioner & Counsel",
        designation = "Advisory & Representative Capacity",
      ),
      StatutoryTitle(
        title = "Notary Services & Authentication",
        designation = "Deeds, Affidavits & Legal Instruments",
      ),
    )

    val PRACTICE_AREAS = listOf(
      PracticeArea(
        title = "Corporate & Commercial Law",
        description = "CAC business incorporation, shareholder agreements, joint ventures, regulatory filings, and commercial contract drafting.",
        icon = Icons.Outlined.Apartment,
      ),
      PracticeArea(
        title = "Property & Conveyancing",
        description = "Land title verification, Deeds of Assignment, Powers of Attorney, Governor's Consent processing, and lease agreements.",
        icon = Icons.Outlined.HomeWork,
      ),
      PracticeArea(
        title = "Civil & Commercial Litigation",
        description = "Representation across Magistrate Courts, State & Federal High Courts, National Industrial Court, and Appellate Courts.",
        icon = Icons.Outlined.Gavel,
      ),
      PracticeArea(
        title = "Probate, Wills & Estate Planning",
        description = "Drafting valid Wills, Letters of Administration, family trust administration, and succession advisory.",
        icon = Icons.Outlined.AccountBalance,
      ),
      PracticeArea(
        title = "Legal Drafting & Due Diligence",
        description = "Memoranda of Understanding (MoUs), employment contracts, service-level agreements, and corporate due diligence reports.",
        icon = Icons.Outlined.Description,
      ),
      PracticeArea(
        title = "Alternative Dispute Resolution",
        description = "Mediation, negotiation, and arbitration to resolve commercial and private disputes efficiently outside protracted trials.",
        icon = Icons.Outlined.Handshake,
      ),
    )
  }
}
