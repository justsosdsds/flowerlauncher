package com.flower.launcher.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.flower.launcher.apps.InstalledApp
import com.flower.launcher.ui.theme.OnHomePrimary

/**
 * Shared long-press action menu for an app tile. Used by both the search results
 * grid and the app drawer so both offer the same actions.
 */
@Composable
internal fun AppContextMenu(
    app: InstalledApp,
    isHidden: Boolean,
    expanded: Boolean,
    menuWidthDp: Int,
    onDismiss: () -> Unit,
    onShare: () -> Unit,
    onInfo: () -> Unit,
    onRename: (String?) -> Unit,
    onSetHidden: (Boolean) -> Unit,
    onOpenStore: () -> Unit,
    onUninstall: () -> Unit,
) {
    var showRenameDialog by remember { mutableStateOf(false) }
    var showHideDialog by remember { mutableStateOf(false) }
    var renameText by remember(app.label) { mutableStateOf(app.label) }

    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismiss,
        modifier = Modifier.width(menuWidthDp.dp),
        containerColor = Color(0xF20B0B0D),
        shape = RoundedCornerShape(24.dp),
    ) {
        Column(modifier = Modifier.width(menuWidthDp.dp)) {
        AppMenuHeader(
            appName = app.label,
            onShare = {
                onDismiss()
                onShare()
            },
            onInfo = {
                onDismiss()
                onInfo()
            },
        )
        DropdownMenuItem(
            text = { Text("编辑图标", color = OnHomePrimary) },
            leadingIcon = { Icon(Icons.Default.Edit, null, tint = OnHomePrimary) },
            onClick = { onDismiss() },
            enabled = false,
        )
        DropdownMenuItem(
            text = { Text("重命名", color = OnHomePrimary) },
            leadingIcon = { Icon(Icons.Default.Edit, null, tint = OnHomePrimary) },
            onClick = {
                onDismiss()
                renameText = app.label
                showRenameDialog = true
            },
        )
        DropdownMenuItem(
            text = { Text(if (isHidden) "取消隐藏" else "隐藏", color = OnHomePrimary) },
            leadingIcon = {
                Icon(
                    if (isHidden) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                    null,
                    tint = OnHomePrimary,
                )
            },
            onClick = {
                onDismiss()
                if (isHidden) onSetHidden(false) else showHideDialog = true
            },
        )
        DropdownMenuItem(
            text = { Text("Play Store", color = OnHomePrimary) },
            leadingIcon = { Icon(Icons.Default.Storefront, null, tint = OnHomePrimary) },
            onClick = {
                onDismiss()
                onOpenStore()
            },
        )
        DropdownMenuItem(
            text = { Text("卸载", color = Color(0xFFFF7A7A)) },
            leadingIcon = { Icon(Icons.Default.DeleteOutline, null, tint = Color(0xFFFF7A7A)) },
            onClick = {
                onUninstall()
                onDismiss()
            },
        )
        }
    }

    if (showRenameDialog) {
        AlertDialog(
            onDismissRequest = { showRenameDialog = false },
            title = { Text("重命名应用") },
            text = {
                OutlinedTextField(
                    value = renameText,
                    onValueChange = { renameText = it },
                    singleLine = true,
                    label = { Text("名称") },
                )
            },
            dismissButton = {
                TextButton(onClick = { showRenameDialog = false }) { Text("取消") }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val name = renameText.trim()
                        onRename(name.ifBlank { null })
                        showRenameDialog = false
                    },
                ) { Text("保存") }
            },
        )
    }

    if (showHideDialog) {
        AlertDialog(
            onDismissRequest = { showHideDialog = false },
            title = { Text("您隐藏了一个应用") },
            text = {
                Column {
                    Text("它将不会出现在你的应用页面或搜索结果中。")
                    Spacer(Modifier.height(10.dp))
                    Text("你可以在搜索页面设置中打开“在搜索结果中显示隐藏的应用”来访问隐藏应用。")
                }
            },
            dismissButton = {
                TextButton(onClick = { showHideDialog = false }) { Text("取消") }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onSetHidden(true)
                        showHideDialog = false
                    },
                ) { Text("确定") }
            },
        )
    }
}

@Composable
private fun AppMenuHeader(
    appName: String,
    onShare: () -> Unit,
    onInfo: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 18.dp, end = 10.dp, top = 8.dp, bottom = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = appName,
            color = OnHomePrimary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Icon(
            imageVector = Icons.Default.Share,
            contentDescription = "分享",
            tint = OnHomePrimary,
            modifier = Modifier
                .size(38.dp)
                .clickable(onClick = onShare)
                .padding(7.dp),
        )
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = "应用信息",
            tint = OnHomePrimary,
            modifier = Modifier
                .size(38.dp)
                .clickable(onClick = onInfo)
                .padding(7.dp),
        )
    }
}
