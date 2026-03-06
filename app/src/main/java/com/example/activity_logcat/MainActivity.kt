package com.example.activity_logcat

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivityLifecycle"
    private lateinit var statusTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate: Activity đang được khởi tạo")
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        statusTextView = findViewById(R.id.statusTextView)
        statusTextView.text = "Trạng thái: onCreate"

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart: Activity sắp hiển thị")
        statusTextView.text = "Trạng thái: onStart"
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: Activity đã hiển thị và sẵn sàng tương tác")
        statusTextView.text = "Trạng thái: onResume"
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: Activity đang tạm dừng")
        statusTextView.text = "Trạng thái: onPause"
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop: Activity không còn hiển thị")
        // Lưu ý: TextView có thể không còn cập nhật được khi stop
        Log.d(TAG, "Trạng thái UI: onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart: Activity đang khởi động lại")
        statusTextView.text = "Trạng thái: onRestart"
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy: Activity đang bị hủy")
    }
}
