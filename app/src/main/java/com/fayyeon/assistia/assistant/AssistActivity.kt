package com.fayyeon.assistia.assistant

import android.app.Activity
import android.os.Bundle

class AssistActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        ActionExecutor.execute(applicationContext) {
            finish()
        }
    }
}
