package com.tetracab.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val adminWhatsApp = "2347032073842"
    private lateinit var name: EditText
    private lateinit var phone: EditText
    private lateinit var pickup: EditText
    private lateinit var destination: EditText
    private lateinit var date: EditText
    private lateinit var time: EditText
    private lateinit var passengers: EditText
    private lateinit var notes: EditText
    private lateinit var service: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.BLACK
        val scroll = ScrollView(this)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 28)
            setBackgroundColor(Color.rgb(248,248,248))
        }
        scroll.addView(layout)
        layout.addView(TextView(this).apply {
            text = "TETRA CAB SERVICE"; textSize = 25f
            setTextColor(Color.BLACK); setTypeface(null, Typeface.BOLD); gravity = Gravity.CENTER
        })
        layout.addView(TextView(this).apply {
            text = "Book a ride in Ekpoma and beyond\nYour Journey, Our Priority"
            textSize = 15f; gravity = Gravity.CENTER; setTextColor(Color.DKGRAY); setPadding(0,8,0,18)
        })
        label(layout, "Service required")
        service = Spinner(this)
        service.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            listOf("Regular pickup / drop-off","Airport pickup / drop-off","Wedding or event","Burial","Interstate travel","Vehicle rental","School runs","Personal driver"))
        layout.addView(service)
        name = input(layout, "Passenger full name", "Enter your name")
        phone = input(layout, "Phone / WhatsApp number", "e.g. 08012345678")
        pickup = input(layout, "Pickup location", "Where should we pick you up?")
        destination = input(layout, "Destination", "Where are you going?")
        date = input(layout, "Pickup date", "e.g. 24 December 2026")
        time = input(layout, "Pickup time", "e.g. 8:30 AM")
        passengers = input(layout, "Number of passengers", "e.g. 2")
        notes = input(layout, "Additional details (optional)", "Luggage, return trip, special instructions")
        layout.addView(Button(this).apply {
            text = "SEND RIDE REQUEST"; setTextColor(Color.WHITE); setBackgroundColor(Color.BLACK)
            setOnClickListener { sendRequest() }
        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 20 })
        layout.addView(TextView(this).apply {
            text = "Your request goes to TETRA CAB SERVICE. We will contact you to confirm the ride and assign a driver."
            textSize = 13f; gravity = Gravity.CENTER; setTextColor(Color.DKGRAY); setPadding(8,18,8,0)
        })
        setContentView(scroll)
    }

    private fun label(parent: LinearLayout, title: String) {
        parent.addView(TextView(this).apply {
            text = title; textSize = 14f; setTypeface(null, Typeface.BOLD)
            setTextColor(Color.DKGRAY); setPadding(0,12,0,4)
        })
    }
    private fun input(parent: LinearLayout, title: String, hintText: String): EditText {
        label(parent, title)
        return EditText(this).also {
            it.hint = hintText; it.textSize = 15f; it.setPadding(14,10,14,10)
            it.setBackgroundColor(Color.WHITE); parent.addView(it, LinearLayout.LayoutParams(-1, -2))
        }
    }
    private fun sendRequest() {
        val n = name.text.toString().trim()
        val p = phone.text.toString().trim()
        val from = pickup.text.toString().trim()
        val to = destination.text.toString().trim()
        if (n.isEmpty() || p.isEmpty() || from.isEmpty() || to.isEmpty()) {
            Toast.makeText(this, "Complete your name, phone, pickup and destination.", Toast.LENGTH_LONG).show()
            return
        }
        val msg = "*NEW TETRA CAB RIDE REQUEST*\n" +
            "Service: ${service.selectedItem}\nPassenger: $n\nPhone: $p\nPickup: $from\n" +
            "Destination: $to\nDate: ${date.text}\nTime: ${time.text}\n" +
            "Passengers: ${passengers.text}\nExtra details: ${notes.text}\n\nPlease contact me to confirm."
        val url = "https://wa.me/$adminWhatsApp?text=${Uri.encode(msg)}"
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }
}
