package com.example.geomocker.ui

import android.location.Location
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.geomocker.R
import com.example.geomocker.location.MockLocationEngine
import com.example.geomocker.util.PermissionHelper
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng

class MainActivity : AppCompatActivity(), OnMapReadyCallback {
    private lateinit var map: GoogleMap
    private lateinit var statusText: TextView
    private lateinit var mockEngine: MockLocationEngine
    private var selected: LatLng? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)
        mockEngine = MockLocationEngine(this)

        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        findViewById<Button>(R.id.startButton).setOnClickListener {
            if (!PermissionHelper.hasLocationPermission(this)) {
                PermissionHelper.requestLocationPermission(this)
                return@setOnClickListener
            }
            val target = selected
            if (target == null) {
                Toast.makeText(this, "Please pick a location first.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val loc = Location("gps").apply {
                latitude = target.latitude
                longitude = target.longitude
                accuracy = 5f
                time = System.currentTimeMillis()
            }
            mockEngine.start(loc)
            statusText.text = "Mocking: ${target.latitude}, ${target.longitude}"
        }

        findViewById<Button>(R.id.stopButton).setOnClickListener {
            mockEngine.stop()
            statusText.text = "Stopped"
        }
    }

    override fun onMapReady(googleMap: GoogleMap) {
        map = googleMap
        val defaultPoint = LatLng(16.8661, 96.1951)
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultPoint, 12f))
        map.setOnMapClickListener { point ->
            selected = point
            map.clear()
            map.addMarker(com.google.android.gms.maps.model.MarkerOptions().position(point))
            statusText.text = "Selected: ${point.latitude}, ${point.longitude}"
        }
    }
}
