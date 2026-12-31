package com.qrcommunication.smsforwarder.service

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Tells whether the device can reach the internet right now.
 * Kept as an interface so ForwardingProcessor can be unit-tested without Android.
 */
interface NetworkStatus {
    fun isOnline(): Boolean
}

@Singleton
class AndroidNetworkStatus @Inject constructor(
    @ApplicationContext private val context: Context,
) : NetworkStatus {

    override fun isOnline(): Boolean {
        val cm = context.getSystemService(ConnectivityManager::class.java) ?: return true
        val caps = cm.getNetworkCapabilities(cm.activeNetwork) ?: return false
        // VALIDATED = Android checked that this network really reaches the internet
        // (not a captive portal or a Wi-Fi without uplink).
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
}
