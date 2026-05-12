package com.example.grameenlight.model

data class Pole(val poleId: String, val lat: Double, val lng: Double)

object PoleData {
    val poles = listOf(
        Pole("POLE-01", 12.9716, 77.5946),
        Pole("POLE-02", 12.9720, 77.5952),
        Pole("POLE-03", 12.9725, 77.5960),
        Pole("POLE-04", 12.9730, 77.5968),
        Pole("POLE-05", 12.9735, 77.5975),
        Pole("POLE-06", 12.9740, 77.5982),
        Pole("POLE-07", 12.9745, 77.5989),
        Pole("POLE-08", 12.9750, 77.5996)
    )
}