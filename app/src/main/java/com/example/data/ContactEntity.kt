package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class ContactEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,             // 담당자 이름 (예: 김예산)
    val position: String,         // 직급 (예: 주무관, 팀장, 사무관, 과장)
    val department: String,       // 부서/팀 (예: 기획예산과 예산1팀)
    val phoneNumber: String,      // 전화번호 (예: 02-2110-1201)
    val extension: String = "",   // 내선 (예: 1201)
    val mainTasks: String,        // 담당 업무 (예: 본예산 편성, 추경 관리, 재정 분석)
    val keywords: String,         // 키워드 (예: 예산, 추경, 지출)
    val officeLocation: String = "본관 3층 302호", // 사무실 위치
    val isFavorite: Boolean = false, // 즐겨찾기 여부
    val isEmergency: Boolean = false // 비상/주요 연락처 여부
)
