package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ContactEntity
import com.example.ui.theme.FrostedGlassBg
import com.example.ui.theme.FrostedGlassCardBorder
import com.example.ui.theme.GovBlueSecondary
import com.example.ui.theme.GovCardBorder
import com.example.ui.theme.GovGoldBadge
import com.example.ui.theme.GovNavyDark
import com.example.ui.theme.GovNavyPrimary
import com.example.ui.theme.GovTableHeadBg
import com.example.ui.theme.GovTextPrimary
import com.example.ui.theme.GovTextSecondary

@Composable
fun ContactTableView(
    contacts: List<ContactEntity>,
    searchQuery: String,
    onContactClick: (ContactEntity) -> Unit,
    onDialPhone: (String) -> Unit,
    onCopyPhone: (String) -> Unit,
    onToggleFavorite: (ContactEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    if (contacts.isEmpty()) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier
                .fillMaxSize()
                .padding(32.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.SearchOff,
                    contentDescription = null,
                    tint = GovTextSecondary,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = if (searchQuery.isNotEmpty()) "'$searchQuery' 검색 결과가 없습니다." else "등록된 담당자 정보가 없습니다.",
                    fontSize = 20.sp, // Minimum 18.sp
                    fontWeight = FontWeight.Bold,
                    color = GovNavyDark
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "상단 검색창에 '예산', '행사', '민원' 등 키워드를 변경하거나 전체 부서를 선택해 보세요.",
                    fontSize = 18.sp,
                    color = GovTextSecondary
                )
            }
        }
        return
    }

    Surface(
        color = FrostedGlassBg,
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 2.dp,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(1.5.dp, FrostedGlassCardBorder, RoundedCornerShape(16.dp))
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Official Government Table Header Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(GovTableHeadBg)
                    .padding(horizontal = 12.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "성명 / 직급 / 부서",
                    fontSize = 19.sp, // Minimum 18.sp mandate
                    fontWeight = FontWeight.Bold,
                    color = GovNavyPrimary,
                    modifier = Modifier.weight(1.3f)
                )
                Text(
                    text = "전화번호",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = GovNavyPrimary,
                    modifier = Modifier.weight(1.1f)
                )
                Text(
                    text = "담당 업무",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = GovNavyPrimary,
                    modifier = Modifier.weight(1.8f)
                )
                Text(
                    text = "연락",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = GovNavyPrimary,
                    modifier = Modifier.width(70.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }

            HorizontalDivider(color = GovNavyPrimary, thickness = 2.dp)

            // Table Body List
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                itemsIndexed(
                    items = contacts,
                    key = { _, contact -> contact.id }
                ) { index, contact ->
                    val rowBgColor = if (index % 2 == 0) Color(0xECFFFFFF) else Color(0xCCF4F8FD)

                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(rowBgColor)
                                .clickable { onContactClick(contact) }
                                .padding(horizontal = 12.dp, vertical = 12.dp)
                                .testTag("contact_row_${contact.id}")
                        ) {
                            // Column 1: Name, Position, Department
                            Column(modifier = Modifier.weight(1.3f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = contact.name,
                                        fontSize = 19.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GovTextPrimary
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(Color(0xFFE2ECF8))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = contact.position,
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = GovNavyPrimary
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = contact.department,
                                    fontSize = 18.sp,
                                    color = GovTextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            // Column 2: Phone & Extension
                            Column(modifier = Modifier.weight(1.1f)) {
                                Text(
                                    text = contact.phoneNumber,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = GovBlueSecondary
                                )
                                if (contact.extension.isNotEmpty()) {
                                    Text(
                                        text = "(내선 ${contact.extension})",
                                        fontSize = 18.sp,
                                        color = GovTextSecondary
                                    )
                                }
                            }

                            // Column 3: Main Tasks (Duty)
                            Column(modifier = Modifier.weight(1.8f)) {
                                Text(
                                    text = contact.mainTasks,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Normal,
                                    color = GovTextPrimary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    lineHeight = 24.sp
                                )
                            }

                            // Column 4: Quick Action Buttons
                            Row(
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.width(70.dp)
                            ) {
                                IconButton(
                                    onClick = { onDialPhone(contact.phoneNumber) },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Call,
                                        contentDescription = "전화걸기",
                                        tint = Color(0xFF2563EB),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                IconButton(
                                    onClick = { onCopyPhone(contact.phoneNumber) },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "번호복사",
                                        tint = GovTextSecondary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                        }

                        if (index < contacts.size - 1) {
                            HorizontalDivider(color = GovCardBorder, thickness = 1.dp)
                        }
                    }
                }
            }
        }
    }
}
