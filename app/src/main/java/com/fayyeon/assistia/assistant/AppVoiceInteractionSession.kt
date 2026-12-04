package com.fayyeon.assistia.assistant

import android.content.Context
import android.os.Bundle
import android.service.voice.VoiceInteractionSession

class AppVoiceInteractionSession(context: Context) : VoiceInteractionSession(context) {

    override fun onShow(args: Bundle?, showFlags: Int) {
        super.onShow(args, showFlags)

        ActionExecutor.execute(context) {
            hide()
        }
    }
}
