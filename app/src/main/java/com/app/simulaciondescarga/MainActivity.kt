package com.app.simulaciondescarga

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.app.simulaciondescarga.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnStart.setOnClickListener {
            startDownload()
        }
    }

    private fun startDownload() {

        binding.btnStart.isEnabled = false
        binding.txtComplete.text = ""

        Thread {
            for (i in 1..100) {
                Thread.sleep(300)
                handler.post {
                    binding.progressBar.progress = i
                    binding.txtProgress.text = "Descargando: $i%"
                }
            }
            handler.post {
                binding.txtComplete.text = "¡Descarga completada!"
                binding.btnStart.isEnabled = true
            }
        }.start()
    }
}
