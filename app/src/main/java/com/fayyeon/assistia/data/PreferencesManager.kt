package com.fayyeon.assistia.data

import android.content.Context
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class PreferencesManager(context: Context) {

    private val prefs = context.getSharedPreferences("assistia_prefs", Context.MODE_PRIVATE)

    private val _selectedAction = MutableStateFlow(readSelectedAction())
    val selectedActionFlow: Flow<RemapAction> = _selectedAction

    private val _amoledMode = MutableStateFlow(prefs.getBoolean(KEY_AMOLED_MODE, false))
    val amoledModeFlow: Flow<Boolean> = _amoledMode

    private val _themeMode = MutableStateFlow(prefs.getString(KEY_THEME_MODE, "SYSTEM") ?: "SYSTEM")
    val themeModeFlow: Flow<String> = _themeMode

    private val _savedWebsiteUrl = MutableStateFlow(prefs.getString(KEY_SAVED_WEBSITE_URL, "") ?: "")
    val savedWebsiteUrlFlow: Flow<String> = _savedWebsiteUrl

    private fun readSelectedAction(): RemapAction {
        val typeStr = prefs.getString(KEY_ACTION_TYPE, RemapAction.DEFAULT.type.name) ?: RemapAction.DEFAULT.type.name
        val type = try { ActionType.valueOf(typeStr) } catch (_: Exception) { RemapAction.DEFAULT.type }
        return RemapAction(
            id = prefs.getString(KEY_ACTION_ID, RemapAction.DEFAULT.id) ?: RemapAction.DEFAULT.id,
            type = type,
            title = prefs.getString(KEY_ACTION_TITLE, RemapAction.DEFAULT.title) ?: RemapAction.DEFAULT.title,
            subtitle = prefs.getString(KEY_ACTION_SUBTITLE, RemapAction.DEFAULT.subtitle) ?: RemapAction.DEFAULT.subtitle,
            packageName = prefs.getString(KEY_PACKAGE_NAME, null),
            activityName = prefs.getString(KEY_ACTIVITY_NAME, null),
            toggleKey = prefs.getString(KEY_TOGGLE_KEY, RemapAction.DEFAULT.toggleKey),
            url = prefs.getString(KEY_ACTION_URL, null),
            requiresAdb = prefs.getBoolean(KEY_REQUIRES_ADB, false),
            requiresPermission = prefs.getString(KEY_REQUIRES_PERMISSION, null),
            isNonRootDirect = prefs.getBoolean(KEY_IS_NON_ROOT_DIRECT, true)
        )
    }

    fun getSelectedAction(): RemapAction = readSelectedAction()

    fun setSelectedAction(action: RemapAction) {
        prefs.edit().apply {
            putString(KEY_ACTION_ID, action.id)
            putString(KEY_ACTION_TYPE, action.type.name)
            putString(KEY_ACTION_TITLE, action.title)
            putString(KEY_ACTION_SUBTITLE, action.subtitle)
            putString(KEY_PACKAGE_NAME, action.packageName)
            putString(KEY_ACTIVITY_NAME, action.activityName)
            putString(KEY_TOGGLE_KEY, action.toggleKey)
            putString(KEY_ACTION_URL, action.url)
            putBoolean(KEY_REQUIRES_ADB, action.requiresAdb)
            putString(KEY_REQUIRES_PERMISSION, action.requiresPermission)
            putBoolean(KEY_IS_NON_ROOT_DIRECT, action.isNonRootDirect)
            apply()
        }
        _selectedAction.value = action
    }

    fun getTorchState(): Boolean = prefs.getBoolean(KEY_TORCH_STATE, false)

    fun setTorchState(isOn: Boolean) {
        prefs.edit().putBoolean(KEY_TORCH_STATE, isOn).apply()
    }

    fun setAmoledMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_AMOLED_MODE, enabled).apply()
        _amoledMode.value = enabled
    }

    fun setThemeMode(mode: String) {
        prefs.edit().putString(KEY_THEME_MODE, mode).apply()
        _themeMode.value = mode
    }

    fun setSavedWebsiteUrl(url: String) {
        prefs.edit().putString(KEY_SAVED_WEBSITE_URL, url).apply()
        _savedWebsiteUrl.value = url
    }

    private companion object {
        const val KEY_ACTION_ID = "action_id"
        const val KEY_ACTION_TYPE = "action_type"
        const val KEY_ACTION_TITLE = "action_title"
        const val KEY_ACTION_SUBTITLE = "action_subtitle"
        const val KEY_PACKAGE_NAME = "package_name"
        const val KEY_ACTIVITY_NAME = "activity_name"
        const val KEY_TOGGLE_KEY = "toggle_key"
        const val KEY_ACTION_URL = "action_url"
        const val KEY_SAVED_WEBSITE_URL = "saved_website_url"
        const val KEY_REQUIRES_ADB = "requires_adb"
        const val KEY_REQUIRES_PERMISSION = "requires_permission"
        const val KEY_IS_NON_ROOT_DIRECT = "is_non_root_direct"
        const val KEY_TORCH_STATE = "torch_state"
        const val KEY_AMOLED_MODE = "amoled_mode"
        const val KEY_THEME_MODE = "theme_mode"
    }
}
