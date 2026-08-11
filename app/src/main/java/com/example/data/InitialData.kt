package com.example.data

object InitialData {
    fun getSeedContacts(): List<ContactEntity> {
        return listOf(
            // 기획예산과
            ContactEntity(
                name = "김예산",
                position = "주무관",
                department = "기획예산과 예산1팀",
                phoneNumber = "02-2110-1201",
                extension = "1201",
                mainTasks = "본예산 편성, 추경 예산 총괄 관리, 재정 투자 심사 및 지출 분석",
                keywords = "예산, 추경, 본예산, 재정, 지출, 심사",
                officeLocation = "본관 3층 301호"
            ),
            ContactEntity(
                name = "이재정",
                position = "팀장",
                department = "기획예산과 예산2팀",
                phoneNumber = "02-2110-1202",
                extension = "1202",
                mainTasks = "지방재정 모니터링, 공공사업 예산 배정, 이월 예산 승인",
                keywords = "예산, 재정, 사업비, 이월, 배정",
                officeLocation = "본관 3층 301호"
            ),
            ContactEntity(
                name = "박기획",
                position = "사무관",
                department = "기획예산과 기획팀",
                phoneNumber = "02-2110-1205",
                extension = "1205",
                mainTasks = "시정 및 부서 주요 업무 계획 수립, 공약 사업 이행 점검",
                keywords = "기획, 사업, 공약, 평가",
                officeLocation = "본관 3층 302호"
            ),

            // 행정지원과
            ContactEntity(
                name = "박행사",
                position = "주무관",
                department = "행정지원과 총무팀",
                phoneNumber = "02-2110-2105",
                extension = "2105",
                mainTasks = "공식 의전 및 정부/지자체 주요 행사 기획, 대강당 사용 및 장비 지원",
                keywords = "행사, 의전, 총무, 대강당, 세미나, 기념식",
                officeLocation = "본관 2층 201호",
                isFavorite = true
            ),
            ContactEntity(
                name = "최문화",
                position = "팀장",
                department = "문화체육과 축제팀",
                phoneNumber = "02-2110-3310",
                extension = "3310",
                mainTasks = "지역 시민 문화 예술 축제 총괄, 체육 행사 지원, 공연 민원 안내",
                keywords = "행사, 축제, 문화, 체육, 공연",
                officeLocation = "별관 1층 105호"
            ),
            ContactEntity(
                name = "인사 주무관",
                position = "주무관",
                department = "행정지원과 인사팀",
                phoneNumber = "02-2110-2102",
                extension = "2102",
                mainTasks = "공무원 복무 관리, 근무 평정, 포상 및 인사 발령",
                keywords = "인사, 복무, 발령, 포상",
                officeLocation = "본관 2층 202호"
            ),

            // 종합민원과
            ContactEntity(
                name = "정민원",
                position = "주무관",
                department = "종합민원과 민원접수팀",
                phoneNumber = "02-2110-4114",
                extension = "4114",
                mainTasks = "주민 여권 발급, 통합 민원 서류 접수, 인감 및 제증명 발급",
                keywords = "민원, 여권, 제증명, 인감, 서류, 주민",
                officeLocation = "종합민원실 1층 3번 창구",
                isFavorite = true,
                isEmergency = true
            ),
            ContactEntity(
                name = "강소통",
                position = "주무관",
                department = "시민소통과 국민신문고팀",
                phoneNumber = "02-2110-4220",
                extension = "4220",
                mainTasks = "국민신문고 민원 이송 및 배정, 전자 민원 처리 현황 상담",
                keywords = "민원, 국민신문고, 소통, 진정, 고충",
                officeLocation = "종합민원실 2층"
            ),
            ContactEntity(
                name = "장콜센터",
                position = "팀장",
                department = "종합민원과 콜센터팀",
                phoneNumber = "02-2110-0114",
                extension = "0114",
                mainTasks = "24시간 120 종합 민원 콜센터 운영, 부서 내선 전화 원스톱 연결",
                keywords = "민원, 콜센터, 안내, 전화, 상담",
                officeLocation = "종합민원실 3층",
                isEmergency = true
            ),

            // 회계 및 계약
            ContactEntity(
                name = "조계약",
                position = "주무관",
                department = "회계과 계약팀",
                phoneNumber = "02-2110-2300",
                extension = "2300",
                mainTasks = "용역 및 물품 수의계약, 공공 입찰, 계약 체결 및 검수",
                keywords = "계약, 입찰, 수의계약, 회계, 지출, 물품",
                officeLocation = "본관 2층 205호"
            ),
            ContactEntity(
                name = "윤지출",
                position = "주무관",
                department = "회계과 경리팀",
                phoneNumber = "02-2110-2305",
                extension = "2305",
                mainTasks = "부서 일상 경비 집행, 법인카드 정산, 국공유 재산 물품 관리",
                keywords = "회계, 경리, 지출, 법인카드, 정산",
                officeLocation = "본관 2층 205호"
            ),

            // 감사담당관
            ContactEntity(
                name = "윤감사",
                position = "팀장",
                department = "감사담당관 공직기강팀",
                phoneNumber = "02-2110-1005",
                extension = "1005",
                mainTasks = "부서 자체 종합 감사, 공직자 청렴도 평가, 법무 및 일상 감사",
                keywords = "감사, 청렴, 기강, 법무, 소송",
                officeLocation = "본관 4층 401호"
            ),

            // 주민복지과
            ContactEntity(
                name = "한복지",
                position = "주무관",
                department = "주민복지과 생활지원팀",
                phoneNumber = "02-2110-5001",
                extension = "5001",
                mainTasks = "기초생활수급 자격 심사, 긴급 복지 지원 민원, 장애인 복지 혜택",
                keywords = "복지, 민원, 수급, 긴급, 바우처",
                officeLocation = "별관 2층 201호"
            ),

            // 도시건설 & 교통과
            ContactEntity(
                name = "송건설",
                position = "주무관",
                department = "도시건설과 도로관리팀",
                phoneNumber = "02-2110-6110",
                extension = "6110",
                mainTasks = "도로 파손 및 보수 민원, 건축 인허가 상담, 시설물 안전점검",
                keywords = "건설, 도로, 민원, 건축, 안전, 시설",
                officeLocation = "별관 3층 301호"
            ),
            ContactEntity(
                name = "황교통",
                position = "주무관",
                department = "교통행정과 주차관리팀",
                phoneNumber = "02-2110-6220",
                extension = "6220",
                mainTasks = "불법 주정차 단속 민원, 공영주차장 관리, 버스 및 택시 노선 안내",
                keywords = "교통, 주차, 단속, 민원, 버스",
                officeLocation = "별관 3층 305호"
            ),

            // 정보통신과
            ContactEntity(
                name = "임정보",
                position = "주무관",
                department = "정보통신과 행정망팀",
                phoneNumber = "02-2110-7001",
                extension = "7001",
                mainTasks = "공무원 내부 행정망 유지보수, PC 및 프린터 전산 장애 처리, 인터넷 보안",
                keywords = "정보화, 전산, 내부망, 보안, PC, 시스템",
                officeLocation = "본관 5층 501호",
                isFavorite = true
            ),

            // 재난안전과 / 당직실 (비상)
            ContactEntity(
                name = "당직 사령",
                position = "당직관",
                department = "행정지원과 야간당직실",
                phoneNumber = "02-2110-0001",
                extension = "0001",
                mainTasks = "야간 및 공휴일 당직 근무, 비상 연락망 유지, 긴급 사건 사고 접수",
                keywords = "비상, 당직, 야간, 재난, 행사, 안전",
                officeLocation = "본관 1층 당직실",
                isEmergency = true
            ),
            ContactEntity(
                name = "최재난",
                position = "팀장",
                department = "재난안전과 안전상황팀",
                phoneNumber = "02-2110-0911",
                extension = "0911",
                mainTasks = "재난안전 종합 상황실 운영, 기상 특보 비상 대비, 안전 점검",
                keywords = "재난, 비상, 상황실, 안전, 기상",
                officeLocation = "본관 1층 상황실",
                isEmergency = true
            )
        )
    }
}
