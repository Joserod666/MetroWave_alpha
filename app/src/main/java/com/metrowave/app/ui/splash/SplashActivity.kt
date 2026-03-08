package com.metrowave.app.ui.splash

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AlphaAnimation
import android.view.animation.AnimationSet
import android.view.animation.TranslateAnimation
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.metrowave.app.MainActivity
import com.metrowave.app.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    private val permLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { _ -> launchMain() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        animateSplash()
        Handler(Looper.getMainLooper()).postDelayed({ requestPerms() }, 1200)
    }

    private fun animateSplash() {
        val fade = AlphaAnimation(0f, 1f).apply { duration = 900 }
        val slide = TranslateAnimation(0f, 0f, 40f, 0f).apply { duration = 900 }
        val set = AnimationSet(true).apply { addAnimation(fade); addAnimation(slide) }
        binding.tvLabel.startAnimation(set)
        binding.tvTitle.startAnimation(AnimationSet(true).apply {
            addAnimation(AlphaAnimation(0f, 1f).apply { duration = 1100; startOffset = 200 })
        })
        binding.tvPhrase.startAnimation(AnimationSet(true).apply {
            addAnimation(AlphaAnimation(0f, 1f).apply { duration = 1200; startOffset = 500 })
        })
        binding.viewDivider.startAnimation(AnimationSet(true).apply {
            addAnimation(AlphaAnimation(0f, 1f).apply { duration = 800; startOffset = 400 })
        })
    }

    private fun requestPerms() {
        val perms = mutableListOf<String>()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_AUDIO)
                != PackageManager.PERMISSION_GRANTED)
                perms.add(Manifest.permission.READ_MEDIA_AUDIO)
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED)
                perms.add(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED)
                perms.add(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
        if (perms.isEmpty()) launchMain()
        else permLauncher.launch(perms.toTypedArray())
    }

    private fun launchMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
