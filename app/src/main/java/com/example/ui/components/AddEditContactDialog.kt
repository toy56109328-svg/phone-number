package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.foundation.border
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.ContactEntity
import com.example.ui.theme.FrostedGlassBg
import com.example.ui.theme.FrostedGlassCardBorder
import com.example.ui.theme.GovBlueSecondary
import com.example.ui.theme.GovNavyDark
import com.example.ui.theme.GovNavyPrimary
import com.example.ui.theme.GovTextPrimary

@Composable
fun AddEditContactDialog(
    contactToEdit: ContactEntity?,
    onDismiss: () -> Unit,
    onSave: (ContactEntity) -> Unit
) {
    var name by remember { mutableStateOf(contactToEdit?.name ?: "") }
    var position by remember { mutableStateOf(contactToEdit?.position ?: "주무관") }
    var department by remember { mutableStateOf(contactToEdit?.department ?: "기획예산과 예산팀") }
    var phoneNumber by remember { mutableStateOf(contactToEdit?.phoneNumber ?: "02-2110-") }
    var extension by remember { mutableStateOf(contactToEdit?.extension ?: "") }
    var mainTasks by remember { mutableStateOf(contactToEdit?.mainTasks ?: "") }
    var keywords by remember { mutableStateOf(contactToEdit?.keywords ?: "") }
    var officeLocation by remember { mutableStateOf(contactToEdit?.officeLocation ?: "본관 3층") }

    val isEditing = contactToEdit != null

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = FrostedGlassBg,
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, FrostedGlassCardBorder, RoundedCornerShape(20.dp))
                .padding(vertical = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Dialog Header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isEditing) "담당자 정보 수정" else "신규 담당자 등록",
                        fontSize = 22.sp, // >= 18.sp
                        fontWeight = FontWeight.Bold,
                        color = GovNavyDark
                    )

                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "닫기",
                            tint = Color.Gray,
                            modifier = Modifier.padding(4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Input Fields (All 18sp text style)
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("담당자 성명", fontSize = 18.sp) },
                    textStyle = TextStyle(fontSize = 19.sp, fontWeight = FontWeight.Medium),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = position,
                        onValueChange = { position = it },
                        label = { Text("직급 (예: 주무관, 팀장)", fontSize = 18.sp) },
                        textStyle = TextStyle(fontSize = 18.sp),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )

                    OutlinedTextField(
                        value = extension,
                        onValueChange = { extension = it },
                        label = { Text("내선번호", fontSize = 18.sp) },
                        textStyle = TextStyle(fontSize = 18.sp),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = department,
                    onValueChange = { department = it },
                    label = { Text("소속 부서/팀", fontSize = 18.sp) },
                    textStyle = TextStyle(fontSize = 18.sp),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text("직통 전화번호", fontSize = 18.sp) },
                    textStyle = TextStyle(fontSize = 18.sp),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = mainTasks,
                    onValueChange = { mainTasks = it },
                    label = { Text("담당 업무 (상세 내용)", fontSize = 18.sp) },
                    textStyle = TextStyle(fontSize = 18.sp),
                    minLines = 2,
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = keywords,
                    onValueChange = { keywords = it },
                    label = { Text("검색 키워드 (예: 예산, 행사, 민원)", fontSize = 18.sp) },
                    textStyle = TextStyle(fontSize = 18.sp),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = officeLocation,
                    onValueChange = { officeLocation = it },
                    label = { Text("사무실 위치", fontSize = 18.sp) },
                    textStyle = TextStyle(fontSize = 18.sp),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Dialog Buttons
                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("취소", fontSize = 18.sp)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = {
                            if (name.isNotBlank() && phoneNumber.isNotBlank()) {
                                onSave(
                                    ContactEntity(
                                        id = contactToEdit?.id ?: 0L,
                                        name = name.trim(),
                                        position = position.trim(),
                                        department = department.trim(),
                                        phoneNumber = phoneNumber.trim(),
                                        extension = extension.trim(),
                                        mainTasks = mainTasks.trim(),
                                        keywords = keywords.trim(),
                                        officeLocation = officeLocation.trim(),
                                        isFavorite = contactToEdit?.isFavorite ?: false,
                                        isEmergency = contactToEdit?.isEmergency ?: false
                                    )
                                )
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GovNavyPrimary),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("저장", fontSize = 18.sp, color = Color.White)
                    }
                }
            }
        }
    }
}
