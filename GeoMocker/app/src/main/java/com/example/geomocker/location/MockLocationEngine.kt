package com.example.geomocker.location

import android.content.Context
import android.location.Location
import android.location.LocationManager
import android.os.Handler
import android.os.Looper

class MockLocationEngine(context: Context) {
    private val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    private val handler = Handler(Looper.getMainLooper())
    private var lastLocation: Location? = null

    private val loop = object : Runnable {
        override fun run() {
            val location = lastLocation ?: return
            location.time = System.currentTimeMillis()
            locationManager.setTestProviderLocation(PROVIDER, location)
            handler.postDelayed(this, 1000)
        }
    }

    fun start(location: Location) {
        ensureProvider()
        lastLocation = location
        handler.removeCallbacks(loop)
        handler.post(loop)
    }

    fun stop() {
        handler.removeCallbacks(loop)
        try {
            locationManager.setTestProviderEnabled(PROVIDER, false)
            locationManager.removeTestProvider(PROVIDER)
        } catch (_: Exception) {
        }
    }

    private fun ensureProvider() {
        try {
            locationManager.removeTestProvider(PROVIDER)
        } catch (_: Exception) {
        }
        locationManager.addTestProvider(
            PROVIDER,
            false,
            false,
            false,
            false,
            true,
            true,
            true,
            0,
            5
        )
        locationManager.setTestProviderEnabled(PROVIDER, true)
    }

    private companion object {
        const val PROVIDER = "gps"
    }
}
