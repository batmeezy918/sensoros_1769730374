package com.sensoros.sensors
import android.content.Context
import android.net.wifi.WifiManager
import android.util.Log

object WifiSensor {
 fun start(ctx: Context) {
  val wifi = ctx.getSystemService(Context.WIFI_SERVICE) as WifiManager
  for (n in wifi.scanResults) Log.d("SENSOR", "WiFi: " + n.SSID)
 }
}
