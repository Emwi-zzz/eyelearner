package amu.wmi.eyelearner.app.core.platform

expect fun openUrl(url: String)
expect fun getCurrentUrl(): String
expect fun getAuthCallbackParams(): Pair<String?, String?>
expect fun clearAuthCallbackParams()

expect fun loadProfileUsername(): String?

expect fun saveProfileUsername(username: String)

expect fun loadProfileAvatarUrl(): String?

expect fun saveProfileAvatarUrl(url: String)