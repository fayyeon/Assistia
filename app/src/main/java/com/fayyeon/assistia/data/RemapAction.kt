package com.fayyeon.assistia.data

data class RemapAction(
    val id: String,
    val type: ActionType,
    val title: String,
    val subtitle: String,
    val packageName: String? = null,
    val activityName: String? = null,
    val toggleKey: String? = null,
    val url: String? = null,
    val requiresAdb: Boolean = false,
    val requiresPermission: String? = null,
    val isNonRootDirect: Boolean = true
) {
    companion object {
        val DEFAULT = RemapAction(
            id = "toggle_flashlight",
            type = ActionType.QUICK_TOGGLE,
            title = "Flashlight",
            subtitle = "",
            toggleKey = "flashlight",
            isNonRootDirect = true
        )
    }
}
