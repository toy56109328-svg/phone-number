package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.FrostedGlassBg
import com.example.ui.theme.GovBlueSecondary
import com.example.ui.theme.GovCardBorder
import com.example.ui.theme.GovChipBackground
import com.example.ui.theme.GovChipSelected
import com.example.ui.theme.GovNavyPrimary
import com.example.ui.theme.GovTextPrimary
import com.example.ui.theme.GovTextSecondary

@Composable
fun SearchBarAndChips(
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    onSelectPresetKeyword: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val presetKeywords = listOf(
        "예산", "행사", "민원", "재정", "계약", "감사", "복지", "교통", "건설", "정보화", "비상"
    )

    Surface(
        color = FrostedGlassBg,
        tonalElevation = 2.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            // Search Bar Label
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = GovNavyPrimary,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "통합 업무 및 전화번호 검색",
                    fontSize = 19.sp, // >= 18.sp mandate
                    fontWeight = FontWeight.Bold,
                    color = GovNavyPrimary
                )
            }

            // Real-time Search TextField
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onQueryChange,
                placeholder = {
                    Text(
                        text = "‘예산’, ‘행사’, ‘민원’, 이름 검색...",
                        fontSize = 18.sp,
                        color = GovTextSecondary
                    )
                },
                textStyle = TextStyle(
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Medium,
                    color = GovTextPrimary
                ),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "검색",
                        tint = GovBlueSecondary,
                        modifier = Modifier.size(26.dp)
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "지우기",
                                tint = GovTextSecondary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GovNavyPrimary,
                    unfocusedBorderColor = Color(0x8093C5FD),
                    focusedContainerColor = Color(0xF2F8FAFC),
                    unfocusedContainerColor = Color(0xDCEDF4FC)
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Preset Keyword Chips Label & Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.FilterList,
                    contentDescription = null,
                    tint = GovTextSecondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "자주 찾는 추천 키워드 (1-터치 필터)",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = GovTextSecondary
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(vertical = 4.dp)
            ) {
                presetKeywords.forEach { keyword ->
                    val isSelected = searchQuery.equals(keyword, ignoreCase = true)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (isSelected) GovChipSelected else GovChipBackground)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) GovNavyPrimary else GovCardBorder,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable { onSelectPresetKeyword(keyword) }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "# $keyword",
                            fontSize = 18.sp, // Minimum 18.sp mandate
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else GovTextPrimary
                        )
                    }
                }
            }
        }
    }
}
