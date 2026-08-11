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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GovBlueSecondary
import com.example.ui.theme.GovCardBorder
import com.example.ui.theme.GovGoldBadge
import com.example.ui.theme.GovNavyPrimary
import com.example.ui.theme.GovTextPrimary
import com.example.ui.theme.GovTextSecondary

@Composable
fun DepartmentSelectorAndControls(
    selectedDepartment: String,
    onDepartmentSelect: (String) -> Unit,
    onlyFavorites: Boolean,
    onToggleFavorites: () -> Unit,
    isTableView: Boolean,
    onToggleViewMode: () -> Unit,
    resultCount: Int,
    onAddContactClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val departments = listOf(
        "전체", "기획예산과", "행정지원과", "종합민원과", "회계과", "주민복지과", "도시/교통", "재난/당직"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0x80EAF1FC))
            .padding(vertical = 8.dp)
    ) {
        // Department Filter Scrollable Row
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 4.dp)
        ) {
            departments.forEach { dept ->
                val isSelected = selectedDepartment == dept
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) GovNavyPrimary else Color(0xDCFFFFFF))
                        .border(
                            width = 1.dp,
                            color = if (isSelected) GovNavyPrimary else Color(0x8093C5FD),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .clickable { onDepartmentSelect(dept) }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = dept,
                        fontSize = 18.sp, // Minimum 18.sp
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color.White else GovTextPrimary
                    )
                }
            }
        }

        // Sub-control bar (Count, Favorites, View Mode, Add Contact)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Count indicator
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFDCE8F7))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "검색결과: 총 ${resultCount}건",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = GovNavyPrimary
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Favorites toggle chip
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (onlyFavorites) Color(0xFFFEF3C7) else Color.White)
                        .border(
                            width = 1.dp,
                            color = if (onlyFavorites) GovGoldBadge else GovCardBorder,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .clickable { onToggleFavorites() }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (onlyFavorites) Icons.Default.Star else Icons.Default.StarBorder,
                            contentDescription = "즐겨찾기",
                            tint = if (onlyFavorites) GovGoldBadge else GovTextSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "즐겨찾기만",
                            fontSize = 18.sp,
                            fontWeight = if (onlyFavorites) FontWeight.Bold else FontWeight.Medium,
                            color = if (onlyFavorites) Color(0xFFB45309) else GovTextPrimary
                        )
                    }
                }
            }

            // View mode switch & Add contact
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Table / Card toggle
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.White)
                        .border(1.dp, GovCardBorder, RoundedCornerShape(8.dp))
                        .clickable { onToggleViewMode() }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isTableView) Icons.Default.TableChart else Icons.Default.GridOn,
                            contentDescription = "보기 모드",
                            tint = GovNavyPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isTableView) "표 보기" else "카드 보기",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = GovNavyPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Add button
                Button(
                    onClick = onAddContactClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GovBlueSecondary
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        horizontal = 12.dp,
                        vertical = 8.dp
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "등록",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = "등록",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}
