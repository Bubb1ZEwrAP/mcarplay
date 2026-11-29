package com.mcarplay.app.compat

import android.content.Context

/**
 * CPC200-U2H Pro 调试开关（测试版用）。
 *
 * 默认只开 [SKIP_RETRY_DEFAULT]（即 0002 的行为：配对期间已收到邀请就不再重播），
 * 其余三项默认关，用于一次上车逐项验证 ctrl 邀请/重注册相关的假设。
 * 这些不是通用兼容设置；验证完应移除，或至少保持默认关。
 */
object Cpc200DebugPrefs {
    private const val PREFS = "settings"
    private const val KEY_SKIP_RETRY = "cpc200_skip_retry_reannounce"
    private const val KEY_SKIP_ALL = "cpc200_skip_all_reannounce_when_invited"
    private const val KEY_FRESH = "cpc200_require_fresh_invite"
    private const val KEY_720 = "cpc200_force_720p"
    private const val KEY_RETRY_AUTH = "cpc200_retry_auth_setup"

    const val SKIP_RETRY_DEFAULT = true
    const val SKIP_ALL_DEFAULT = false
    const val FRESH_DEFAULT = false
    const val FORCE_720_DEFAULT = false
    const val RETRY_AUTH_DEFAULT = false

    @Volatile
    var skipRetryReannounceRuntime: Boolean = SKIP_RETRY_DEFAULT
        private set

    @Volatile
    var skipAllReannounceWhenInvitedRuntime: Boolean = SKIP_ALL_DEFAULT
        private set

    @Volatile
    var requireFreshInviteRuntime: Boolean = FRESH_DEFAULT
        private set

    @Volatile
    var force720pRuntime: Boolean = FORCE_720_DEFAULT
        private set

    @Volatile
    var retryAuthSetupRuntime: Boolean = RETRY_AUTH_DEFAULT
        private set

    fun loadRuntime(context: Context) {
        skipRetryReannounceRuntime = skipRetryReannounce(context)
        skipAllReannounceWhenInvitedRuntime = skipAllReannounceWhenInvited(context)
        requireFreshInviteRuntime = requireFreshInvite(context)
        force720pRuntime = force720p(context)
        retryAuthSetupRuntime = retryAuthSetup(context)
    }

    fun skipRetryReannounce(context: Context): Boolean =
        prefs(context).getBoolean(KEY_SKIP_RETRY, SKIP_RETRY_DEFAULT)

    fun setSkipRetryReannounce(
        context: Context,
        enabled: Boolean,
    ) {
        prefs(context).edit().putBoolean(KEY_SKIP_RETRY, enabled).apply()
        skipRetryReannounceRuntime = enabled
    }

    fun skipAllReannounceWhenInvited(context: Context): Boolean =
        prefs(context).getBoolean(KEY_SKIP_ALL, SKIP_ALL_DEFAULT)

    fun setSkipAllReannounceWhenInvited(
        context: Context,
        enabled: Boolean,
    ) {
        prefs(context).edit().putBoolean(KEY_SKIP_ALL, enabled).apply()
        skipAllReannounceWhenInvitedRuntime = enabled
    }

    fun requireFreshInvite(context: Context): Boolean =
        prefs(context).getBoolean(KEY_FRESH, FRESH_DEFAULT)

    fun setRequireFreshInvite(
        context: Context,
        enabled: Boolean,
    ) {
        prefs(context).edit().putBoolean(KEY_FRESH, enabled).apply()
        requireFreshInviteRuntime = enabled
    }

    fun force720p(context: Context): Boolean =
        prefs(context).getBoolean(KEY_720, FORCE_720_DEFAULT)

    fun setForce720p(
        context: Context,
        enabled: Boolean,
    ) {
        prefs(context).edit().putBoolean(KEY_720, enabled).apply()
        force720pRuntime = enabled
    }

    fun retryAuthSetup(context: Context): Boolean =
        prefs(context).getBoolean(KEY_RETRY_AUTH, RETRY_AUTH_DEFAULT)

    fun setRetryAuthSetup(
        context: Context,
        enabled: Boolean,
    ) {
        prefs(context).edit().putBoolean(KEY_RETRY_AUTH, enabled).apply()
        retryAuthSetupRuntime = enabled
    }

    private fun prefs(context: Context) = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
}
