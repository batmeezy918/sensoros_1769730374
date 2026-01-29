package com.sensoros.ui
import android.app.Activity
import android.os.Bundle
import android.content.Intent
import com.sensoros.service.SensorService

class MainActivity: Activity() {
 override fun onCreate(b: Bundle?) {
  super.onCreate(b)
  startService(Intent(this, SensorService::class.java))
 }
}
