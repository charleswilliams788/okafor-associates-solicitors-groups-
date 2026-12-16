package com.example.chambers

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.outlined.Chat
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.Emerald300
import com.example.ui.theme.Emerald500
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold500
import com.example.ui.theme.Gold600
import com.example.ui.theme.Navy800
import com.example.ui.theme.Navy900
import com.example.ui.theme.Navy950
import com.example.ui.theme.Slate400

@Composable
fun PrincipalSection(
  onRequestBrief: () -> Unit,
  onCallChambers: () -> Unit,
  onWhatsAppChambers: () -> Unit,
  onEmailChambers: () -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(bottom = 24.dp),
  ) {
    item {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(
            Brush.radialGradient(
              colors = listOf(Navy800, Navy900, Navy950),
            )
          )
          .padding(horizontal = 20.dp, vertical = 28.dp),
        contentAlignment = Alignment.Center,
      ) {
        Column(
          modifier = Modifier.widthIn(max = 760.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          Surface(
            color = Color.White.copy(alpha = 0.06f),
            shape = CircleShape,
            border = BorderStroke(1.dp, Gold500.copy(alpha = 0.35f)),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Box(
                modifier = Modifier
                  .size(8.dp)
                  .clip(CircleShape)
                  .background(Emerald500)
              )
              Text(
                text = stringResource(R.string.noble_profession_tag),
                style = MaterialTheme.typography.labelSmall,
                color = Gold400,
              )
            }
          }

          Text(
            text = stringResource(R.string.principal_name),
            style = MaterialTheme.typography.displaySmall,
            color = Color.White,
          )

          Text(
            text = stringResource(R.string.principal_role),
            style = MaterialTheme.typography.titleMedium,
            color = Gold400,
          )

          Text(
            text = stringResource(R.string.hero_summary),
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White.copy(alpha = 0.85f),
          )

          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(top = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Button(
              onClick = onRequestBrief,
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
                .testTag("request_brief_button"),
              shape = RoundedCornerShape(10.dp),
              colors = ButtonDefaults.buttonColors(
                containerColor = Gold500,
                contentColor = Navy950,
              ),
            ) {
              Text(
                text = stringResource(R.string.cta_request_brief),
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.Center,
              )
            }

            OutlinedButton(
              onClick = onCallChambers,
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
                .testTag("hero_call_button"),
              shape = RoundedCornerShape(10.dp),
              border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
              colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White.copy(alpha = 0.08f),
                contentColor = Color.White,
              ),
            ) {
              Icon(
                imageVector = Icons.Filled.Call,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = stringResource(R.string.chambers_phone),
                style = MaterialTheme.typography.labelLarge,
              )
            }
          }

          OutlinedButton(
            onClick = onWhatsAppChambers,
            modifier = Modifier
              .fillMaxWidth()
              .heightIn(min = 48.dp)
              .testTag("hero_whatsapp_button"),
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, Emerald500.copy(alpha = 0.45f)),
            colors = ButtonDefaults.outlinedButtonColors(
              containerColor = Emerald500.copy(alpha = 0.16f),
              contentColor = Emerald300,
            ),
          ) {
            Icon(
              imageVector = Icons.Outlined.Chat,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = stringResource(R.string.cta_whatsapp_chambers),
              style = MaterialTheme.typography.labelLarge,
            )
          }

          ChambersProfileCard(
            onCallChambers = onCallChambers,
            onEmailChambers = onEmailChambers,
          )
        }
      }
    }

    item {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 24.dp),
        contentAlignment = Alignment.Center,
      ) {
        Column(
          modifier = Modifier.widthIn(max = 760.dp),
          verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = stringResource(R.string.about_eyebrow).uppercase(),
              style = MaterialTheme.typography.labelSmall,
              color = Gold600,
            )
            Text(
              text = stringResource(R.string.about_title),
              style = MaterialTheme.typography.headlineMedium,
              color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
              text = stringResource(R.string.about_p1),
              style = MaterialTheme.typography.bodyLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text = stringResource(R.string.about_p2),
              style = MaterialTheme.typography.bodyLarge,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          ) {
            Column(modifier = Modifier.padding(20.dp)) {
              Text(
                text = stringResource(R.string.titles_heading),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Spacer(modifier = Modifier.height(12.dp))
              ChambersUiState.STATUTORY_TITLES.forEachIndexed { index, item ->
                if (index > 0) {
                  HorizontalDivider(
                    modifier = Modifier.padding(vertical = 10.dp),
                    color = MaterialTheme.colorScheme.outlineVariant,
                  )
                }
                Text(
                  text = item.title,
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = item.designation,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun ChambersProfileCard(
  onCallChambers: () -> Unit,
  onEmailChambers: () -> Unit,
) {
  Card(
    modifier = Modifier
      .fillMaxWidth()
      .padding(top = 8.dp),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Navy950.copy(alpha = 0.95f)),
    border = BorderStroke(1.dp, Gold500.copy(alpha = 0.45f)),
  ) {
    Column(modifier = Modifier.padding(20.dp)) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Image(
          painter = painterResource(id = R.drawable.ic_chambers_emblem_1797433521382),
          contentDescription = stringResource(R.string.cd_chambers_emblem),
          contentScale = ContentScale.Crop,
          modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(10.dp))
            .border(1.dp, Gold500.copy(alpha = 0.5f), RoundedCornerShape(10.dp)),
        )
        Column {
          Text(
            text = stringResource(R.string.profile_header).uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = Gold400,
          )
          Text(
            text = stringResource(R.string.firm_name_title),
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
          )
          Text(
            text = stringResource(R.string.firm_services_sub),
            style = MaterialTheme.typography.bodyMedium,
            color = Slate400,
          )
        }
      }

      HorizontalDivider(
        modifier = Modifier.padding(vertical = 14.dp),
        color = Gold500.copy(alpha = 0.25f),
      )

      ProfileRow(stringResource(R.string.label_principal_partner), stringResource(R.string.principal_name), Color.White)
      ProfileRow(stringResource(R.string.label_qualification), stringResource(R.string.value_qualification), Gold400)
      ProfileRow(stringResource(R.string.label_jurisdiction), stringResource(R.string.value_jurisdiction), Color.White)

      Row(
        modifier = Modifier
          .fillMaxWidth()
          .heightIn(min = 48.dp)
          .clickable(onClick = onCallChambers)
          .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(text = stringResource(R.string.label_direct_line), style = MaterialTheme.typography.bodyMedium, color = Slate400)
        Text(
          text = stringResource(R.string.chambers_phone),
          style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
          color = Gold400,
        )
      }

      HorizontalDivider(color = Color.White.copy(alpha = 0.08f))

      Row(
        modifier = Modifier
          .fillMaxWidth()
          .heightIn(min = 48.dp)
          .clickable(onClick = onEmailChambers)
          .padding(top = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(text = stringResource(R.string.label_chambers_email), style = MaterialTheme.typography.bodyMedium, color = Slate400)
        Text(
          text = stringResource(R.string.chambers_email),
          style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
          color = Color.White,
        )
      }
    }
  }
}

@Composable
private fun ProfileRow(label: String, value: String, valueColor: Color) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 8.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(text = label, style = MaterialTheme.typography.bodyMedium, color = Slate400)
    Spacer(modifier = Modifier.width(12.dp))
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
      color = valueColor,
      textAlign = TextAlign.End,
    )
  }
  HorizontalDivider(color = Color.White.copy(alpha = 0.08f))
}

@Composable
fun PracticeSection(
  onBookConsultation: () -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(Navy900),
    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    item {
      Column(
        modifier = Modifier
          .widthIn(max = 760.dp)
          .fillMaxWidth()
          .padding(bottom = 8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text(
          text = stringResource(R.string.practice_eyebrow).uppercase(),
          style = MaterialTheme.typography.labelSmall,
          color = Gold400,
        )
        Text(
          text = stringResource(R.string.practice_heading),
          style = MaterialTheme.typography.headlineMedium,
          color = Color.White,
        )
      }
    }

    items(ChambersUiState.PRACTICE_AREAS.size) { index ->
      val area = ChambersUiState.PRACTICE_AREAS[index]
      Card(
        modifier = Modifier
          .widthIn(max = 760.dp)
          .fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Navy800),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
      ) {
        Row(
          modifier = Modifier.padding(18.dp),
          horizontalArrangement = Arrangement.spacedBy(14.dp),
          verticalAlignment = Alignment.Top,
        ) {
          Surface(
            modifier = Modifier.size(42.dp),
            shape = RoundedCornerShape(10.dp),
            color = Gold500.copy(alpha = 0.15f),
            border = BorderStroke(1.dp, Gold500.copy(alpha = 0.4f)),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = area.icon,
                contentDescription = null,
                tint = Gold400,
                modifier = Modifier.size(22.dp),
              )
            }
          }
          Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
              text = area.title,
              style = MaterialTheme.typography.titleLarge,
              color = Gold400,
            )
            Text(
              text = area.description,
              style = MaterialTheme.typography.bodyMedium,
              color = Color.White.copy(alpha = 0.85f),
            )
          }
        }
      }
    }

    item {
      Button(
        onClick = onBookConsultation,
        modifier = Modifier
          .widthIn(max = 760.dp)
          .fillMaxWidth()
          .padding(top = 8.dp)
          .heightIn(min = 48.dp)
          .testTag("practice_book_button"),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = Gold500,
          contentColor = Navy950,
        ),
      ) {
        Text(
          text = stringResource(R.string.cta_request_brief),
          style = MaterialTheme.typography.labelLarge,
        )
      }
    }
  }
}

@Composable
fun ConsultationSection(
  uiState: ChambersUiState,
  onNameChanged: (String) -> Unit,
  onPhoneChanged: (String) -> Unit,
  onMatterSelected: (String) -> Unit,
  onSummaryChanged: (String) -> Unit,
  onSendBrief: () -> Unit,
  onCallChambers: () -> Unit,
  onEmailChambers: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var categoryExpanded by remember { mutableStateOf(false) }

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    item {
      Column(
        modifier = Modifier
          .widthIn(max = 760.dp)
          .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Text(
          text = stringResource(R.string.contact_eyebrow).uppercase(),
          style = MaterialTheme.typography.labelSmall,
          color = Gold600,
        )
        Text(
          text = stringResource(R.string.contact_heading),
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = stringResource(R.string.contact_subtitle),
          style = MaterialTheme.typography.bodyLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    item {
      Column(
        modifier = Modifier
          .widthIn(max = 760.dp)
          .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        DirectContactCard(
          badge = "TEL",
          label = stringResource(R.string.cta_whatsapp_chambers),
          value = stringResource(R.string.chambers_phone),
          icon = Icons.Filled.Call,
          onClick = onCallChambers,
          testTag = "contact_call_card",
        )
        DirectContactCard(
          badge = "@",
          label = stringResource(R.string.label_chambers_email),
          value = stringResource(R.string.chambers_email),
          icon = Icons.Filled.Email,
          onClick = onEmailChambers,
          testTag = "contact_email_card",
        )
      }
    }

    item {
      Card(
        modifier = Modifier
          .widthIn(max = 760.dp)
          .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.Verified,
              contentDescription = null,
              tint = Gold600,
              modifier = Modifier.size(20.dp),
            )
            Text(
              text = stringResource(R.string.brief_heading),
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }

          Text(
            text = stringResource(R.string.brief_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          OutlinedTextField(
            value = uiState.clientName,
            onValueChange = onNameChanged,
            label = { Text(stringResource(R.string.field_full_name)) },
            placeholder = { Text(stringResource(R.string.hint_full_name)) },
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("client_name_input"),
          )

          OutlinedTextField(
            value = uiState.clientPhone,
            onValueChange = onPhoneChanged,
            label = { Text(stringResource(R.string.field_phone)) },
            placeholder = { Text(stringResource(R.string.hint_phone)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("client_phone_input"),
          )

          Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
              value = uiState.matterCategory,
              onValueChange = {},
              readOnly = true,
              label = { Text(stringResource(R.string.field_matter)) },
              trailingIcon = {
                Icon(
                  imageVector = Icons.Outlined.KeyboardArrowDown,
                  contentDescription = null,
                )
              },
              modifier = Modifier
                .fillMaxWidth()
                .testTag("matter_category_field"),
            )
            Box(
              modifier = Modifier
                .matchParentSize()
                .clickable { categoryExpanded = true }
            )
            DropdownMenu(
              expanded = categoryExpanded,
              onDismissRequest = { categoryExpanded = false },
            ) {
              ChambersUiState.MATTER_CATEGORIES.forEach { category ->
                DropdownMenuItem(
                  text = { Text(category) },
                  onClick = {
                    onMatterSelected(category)
                    categoryExpanded = false
                  },
                )
              }
            }
          }

          OutlinedTextField(
            value = uiState.matterSummary,
            onValueChange = onSummaryChanged,
            label = { Text(stringResource(R.string.field_summary)) },
            placeholder = { Text(stringResource(R.string.hint_summary)) },
            minLines = 4,
            maxLines = 6,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("matter_summary_input"),
          )

          if (uiState.validationError != null) {
            Text(
              text = uiState.validationError,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.error,
            )
          }

          Button(
            onClick = onSendBrief,
            modifier = Modifier
              .fillMaxWidth()
              .heightIn(min = 50.dp)
              .testTag("send_brief_button"),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
              containerColor = Navy900,
              contentColor = Gold400,
            ),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.Send,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = stringResource(R.string.btn_send_brief),
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun DirectContactCard(
  badge: String,
  label: String,
  value: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  onClick: () -> Unit,
  testTag: String,
) {
  Card(
    modifier = Modifier
      .fillMaxWidth()
      .heightIn(min = 64.dp)
      .clickable(onClick = onClick)
      .testTag(testTag),
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Surface(
        modifier = Modifier.size(44.dp),
        shape = RoundedCornerShape(10.dp),
        color = Navy900,
      ) {
        Box(contentAlignment = Alignment.Center) {
          Text(
            text = badge,
            style = MaterialTheme.typography.labelLarge,
            color = Gold400,
          )
        }
      }
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = label.uppercase(),
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
          text = value,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
      }
      Icon(
        imageVector = icon,
        contentDescription = label,
        tint = Gold600,
      )
    }
  }
}
