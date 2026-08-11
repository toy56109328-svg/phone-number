package com.example

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.MainViewModel
import com.example.ui.components.AddEditContactDialog
import com.example.ui.components.ContactCardView
import com.example.ui.components.ContactDetailDialog
import com.example.ui.components.ContactTableView
import com.example.ui.components.DepartmentSelectorAndControls
import com.example.ui.components.EmergencyHotline
import com.example.ui.components.GovHeader
import com.example.ui.components.SearchBarAndChips
import com.example.ui.theme.FrostedGlassGradientEnd
import com.example.ui.theme.FrostedGlassGradientStart
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                GovPhoneBookApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun GovPhoneBookApp(viewModel: MainViewModel) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedDept by viewModel.selectedDepartment.collectAsStateWithLifecycle()
    val onlyFavorites by viewModel.onlyFavorites.collectAsStateWithLifecycle()
    val isTableView by viewModel.isTableView.collectAsStateWithLifecycle()
    val filteredContacts by viewModel.filteredContacts.collectAsStateWithLifecycle()

    val selectedDetailContact by viewModel.selectedContactForDetail.collectAsStateWithLifecycle()
    val isAddEditOpen by viewModel.isAddEditOpen.collectAsStateWithLifecycle()
    val editingContact by viewModel.editingContact.collectAsStateWithLifecycle()

    fun dialPhone(phoneNumber: String) {
        val cleanNumber = phoneNumber.replace("-", "").trim()
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$cleanNumber")
        }
        context.startActivity(intent)
    }

    fun copyPhone(phoneNumber: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("전화번호", phoneNumber)
        clipboard.setPrimaryClip(clip)
        scope.launch {
            snackbarHostState.showSnackbar("전화번호($phoneNumber)가 클립보드에 복사되었습니다.")
        }
    }

    val glassBackgroundBrush = Brush.verticalGradient(
        colors = listOf(
            FrostedGlassGradientStart,
            FrostedGlassGradientEnd,
            Color(0xFFE2ECF8)
        )
    )

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color.Transparent,
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(glassBackgroundBrush)
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // 1. Official Government Header Banner
                GovHeader()

                // 2. Real-time SearchBar & Keyword Chips (‘예산’, ‘행사’, ‘민원’)
                SearchBarAndChips(
                    searchQuery = searchQuery,
                    onQueryChange = { viewModel.onSearchQueryChange(it) },
                    onSelectPresetKeyword = { viewModel.onSelectPresetKeyword(it) }
                )

                // 3. Department Hotline Emergency Cards
                EmergencyHotline(
                    onDialPhone = { dialPhone(it) },
                    onCopyPhone = { copyPhone(it) }
                )

                // 4. Department Filter Chips & View Mode Controls
                DepartmentSelectorAndControls(
                    selectedDepartment = selectedDept,
                    onDepartmentSelect = { viewModel.onDepartmentSelect(it) },
                    onlyFavorites = onlyFavorites,
                    onToggleFavorites = { viewModel.toggleFavoritesFilter() },
                    isTableView = isTableView,
                    onToggleViewMode = { viewModel.toggleViewMode() },
                    resultCount = filteredContacts.size,
                    onAddContactClick = { viewModel.openAddContactDialog() }
                )

                // 5. Filtered Table View or Card View
                if (isTableView) {
                    ContactTableView(
                        contacts = filteredContacts,
                        searchQuery = searchQuery,
                        onContactClick = { viewModel.showDetailDialog(it) },
                        onDialPhone = { dialPhone(it) },
                        onCopyPhone = { copyPhone(it) },
                        onToggleFavorite = { viewModel.toggleFavoriteContact(it) },
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    ContactCardView(
                        contacts = filteredContacts,
                        onContactClick = { viewModel.showDetailDialog(it) },
                        onDialPhone = { dialPhone(it) },
                        onCopyPhone = { copyPhone(it) },
                        onToggleFavorite = { viewModel.toggleFavoriteContact(it) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Detail Dialog Modal
            selectedDetailContact?.let { contact ->
                ContactDetailDialog(
                    contact = contact,
                    onDismiss = { viewModel.dismissDetailDialog() },
                    onDialPhone = { dialPhone(it) },
                    onCopyPhone = { copyPhone(it) },
                    onToggleFavorite = { viewModel.toggleFavoriteContact(it) },
                    onEditContact = { viewModel.openEditContactDialog(it) },
                    onDeleteContact = { viewModel.deleteContact(it) }
                )
            }

            // Add / Edit Dialog Modal
            if (isAddEditOpen) {
                AddEditContactDialog(
                    contactToEdit = editingContact,
                    onDismiss = { viewModel.dismissAddEditDialog() },
                    onSave = { viewModel.saveContact(it) }
                )
            }
        }
    }
}
