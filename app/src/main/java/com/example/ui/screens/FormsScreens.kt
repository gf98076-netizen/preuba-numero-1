package com.example.ui.screens

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.MaritimeStrings
import com.example.ui.components.MaritimeCard
import com.example.ui.components.MaritimeFooterCard
import com.example.ui.theme.BannerCrimsonEnd
import com.example.ui.theme.CreamWhite
import com.example.ui.theme.MaritimeTheme
import com.example.viewmodel.AdmissionFormState
import com.example.viewmodel.LoginFormState

@Composable
fun MembersScreen(
    strings: MaritimeStrings,
    loginState: LoginFormState,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onTogglePasswordVisibility: () -> Unit,
    onSubmitLogin: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = palette.brass,
        unfocusedBorderColor = palette.borderSubtle,
        focusedLabelColor = palette.sea,
        unfocusedLabelColor = palette.muted,
        focusedTextColor = palette.ink,
        unfocusedTextColor = palette.ink,
        cursorColor = palette.brass,
    )

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = strings.memberZoneTitle,
                style = MaterialTheme.typography.headlineMedium,
                color = palette.sea,
            )
            Text(
                text = strings.memberZoneDesc,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.muted,
            )

            MaritimeCard {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    OutlinedTextField(
                        value = loginState.username,
                        onValueChange = onUsernameChange,
                        label = { Text(strings.usernameLabel) },
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("members_username_input"),
                    )

                    OutlinedTextField(
                        value = loginState.password,
                        onValueChange = onPasswordChange,
                        label = { Text(strings.passwordLabel) },
                        singleLine = true,
                        visualTransformation = if (loginState.passwordVisible) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = onTogglePasswordVisibility,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("members_toggle_password"),
                            ) {
                                Icon(
                                    imageVector = if (loginState.passwordVisible) {
                                        Icons.Filled.VisibilityOff
                                    } else {
                                        Icons.Filled.Visibility
                                    },
                                    contentDescription = strings.passwordLabel,
                                    tint = palette.muted,
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("members_password_input"),
                    )

                    Button(
                        onClick = onSubmitLogin,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BannerCrimsonEnd,
                            contentColor = CreamWhite,
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("members_login_button"),
                    ) {
                        Text(text = strings.loginButton, style = MaterialTheme.typography.labelLarge)
                    }

                    if (!loginState.statusMessage.isNullOrBlank()) {
                        FormStatusBanner(
                            message = loginState.statusMessage,
                            isError = loginState.isError,
                        )
                    }

                    Text(
                        text = strings.loginDemoNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.muted,
                    )
                }
            }

            MaritimeFooterCard(strings = strings)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdmissionScreen(
    strings: MaritimeStrings,
    formState: AdmissionFormState,
    onFullNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onNationalIdChange: (String) -> Unit,
    onAgeChange: (String) -> Unit,
    onOriginChange: (String) -> Unit,
    onSemesterChange: (String) -> Unit,
    onMajorChange: (String) -> Unit,
    onMotivationChange: (String) -> Unit,
    onAttachmentChange: (String?) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val context = LocalContext.current
    val semesters = remember { (1..10).map { "${it}.º" } }
    val majors = remember(strings) {
        listOf(
            "ops" to strings.majorOperations,
            "inst" to strings.majorMarineInstallations,
        )
    }

    var semesterExpanded by remember { mutableStateOf(false) }
    var majorExpanded by remember { mutableStateOf(false) }

    val documentPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri: Uri? ->
        if (uri != null) {
            onAttachmentChange(resolveFileDisplayName(context, uri))
        }
    }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = palette.brass,
        unfocusedBorderColor = palette.borderSubtle,
        focusedLabelColor = palette.sea,
        unfocusedLabelColor = palette.muted,
        focusedTextColor = palette.ink,
        unfocusedTextColor = palette.ink,
        cursorColor = palette.brass,
    )

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = strings.admissionTitle,
                style = MaterialTheme.typography.headlineMedium,
                color = palette.sea,
            )
            Text(
                text = strings.admissionSubtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.muted,
            )

            MaritimeCard {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    OutlinedTextField(
                        value = formState.fullName,
                        onValueChange = onFullNameChange,
                        label = { Text(strings.fullNameLabel) },
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admission_name_input"),
                    )

                    OutlinedTextField(
                        value = formState.email,
                        onValueChange = onEmailChange,
                        label = { Text(strings.emailLabel) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admission_email_input"),
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        OutlinedTextField(
                            value = formState.nationalId,
                            onValueChange = onNationalIdChange,
                            label = { Text(strings.identityLabel) },
                            placeholder = { Text(strings.identityPlaceholder) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = fieldColors,
                            modifier = Modifier
                                .weight(1.4f)
                                .testTag("admission_id_input"),
                        )
                        OutlinedTextField(
                            value = formState.age,
                            onValueChange = onAgeChange,
                            label = { Text(strings.ageLabel) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = fieldColors,
                            modifier = Modifier
                                .weight(0.8f)
                                .testTag("admission_age_input"),
                        )
                    }

                    OutlinedTextField(
                        value = formState.origin,
                        onValueChange = onOriginChange,
                        label = { Text(strings.originLabel) },
                        placeholder = { Text(strings.originPlaceholder) },
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admission_origin_input"),
                    )

                    // Semester selector
                    ExposedDropdownMenuBox(
                        expanded = semesterExpanded,
                        onExpandedChange = { semesterExpanded = !semesterExpanded },
                    ) {
                        OutlinedTextField(
                            value = formState.semester.ifBlank { strings.selectPrompt },
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(strings.semesterLabel) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = semesterExpanded) },
                            colors = fieldColors,
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                .testTag("admission_semester_dropdown"),
                        )
                        ExposedDropdownMenu(
                            expanded = semesterExpanded,
                            onDismissRequest = { semesterExpanded = false },
                        ) {
                            semesters.forEach { sem ->
                                DropdownMenuItem(
                                    text = { Text(sem) },
                                    onClick = {
                                        onSemesterChange(sem)
                                        semesterExpanded = false
                                    },
                                )
                            }
                        }
                    }

                    // Major selector
                    val selectedMajorLabel = majors.firstOrNull { it.first == formState.majorKey }?.second
                        ?: strings.selectPrompt
                    ExposedDropdownMenuBox(
                        expanded = majorExpanded,
                        onExpandedChange = { majorExpanded = !majorExpanded },
                    ) {
                        OutlinedTextField(
                            value = selectedMajorLabel,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(strings.majorLabel) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = majorExpanded) },
                            colors = fieldColors,
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                .testTag("admission_major_dropdown"),
                        )
                        ExposedDropdownMenu(
                            expanded = majorExpanded,
                            onDismissRequest = { majorExpanded = false },
                        ) {
                            majors.forEach { (key, label) ->
                                DropdownMenuItem(
                                    text = { Text(label) },
                                    onClick = {
                                        onMajorChange(key)
                                        majorExpanded = false
                                    },
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = formState.motivationLetter,
                        onValueChange = onMotivationChange,
                        label = { Text(strings.motivationLabel) },
                        placeholder = { Text(strings.motivationPlaceholder) },
                        minLines = 4,
                        maxLines = 8,
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admission_motivation_input"),
                    )

                    // Zero-permission PDF/Word picker
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = strings.attachmentLabel,
                            style = MaterialTheme.typography.labelLarge,
                            color = palette.ink,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            OutlinedButton(
                                onClick = {
                                    documentPickerLauncher.launch(
                                        arrayOf(
                                            "application/pdf",
                                            "application/msword",
                                            "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                                        ),
                                    )
                                },
                                border = BorderStroke(1.dp, palette.borderSubtle),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = palette.cardElevated,
                                    contentColor = palette.sea,
                                ),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("admission_attach_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AttachFile,
                                    contentDescription = strings.attachFileButton,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.attachFileButton, style = MaterialTheme.typography.labelLarge)
                            }

                            Text(
                                text = formState.attachedFileName ?: strings.noFileSelected,
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.muted,
                                modifier = Modifier.weight(1f),
                            )

                            if (!formState.attachedFileName.isNullOrBlank()) {
                                TextButton(
                                    onClick = { onAttachmentChange(null) },
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("admission_clear_attachment"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Close,
                                        contentDescription = strings.clearFileButton,
                                        tint = palette.red,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                        }
                    }

                    Button(
                        onClick = onSubmit,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BannerCrimsonEnd,
                            contentColor = CreamWhite,
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("admission_submit_button"),
                    ) {
                        Text(
                            text = strings.sendApplicationButton,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }

                    if (!formState.statusMessage.isNullOrBlank()) {
                        FormStatusBanner(
                            message = formState.statusMessage,
                            isError = formState.isError,
                        )
                    }

                    Text(
                        text = strings.admissionDemoNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.muted,
                    )
                }
            }

            MaritimeFooterCard(strings = strings)
        }
    }
}

@Composable
private fun FormStatusBanner(
    message: String,
    isError: Boolean,
) {
    val palette = MaritimeTheme.palette
    val border = if (isError) palette.red else palette.brass
    val bg = if (isError) palette.red.copy(alpha = 0.12f) else palette.goldWash

    Surface(
        color = bg,
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, border),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("form_status_banner"),
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = palette.ink,
            modifier = Modifier.padding(14.dp),
        )
    }
}

private fun resolveFileDisplayName(context: Context, uri: Uri): String {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) {
            val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (idx >= 0) {
                val name = cursor.getString(idx)
                if (!name.isNullOrBlank()) return name
            }
        }
    }
    return uri.lastPathSegment ?: "document"
}
