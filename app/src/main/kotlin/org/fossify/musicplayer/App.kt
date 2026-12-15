package org.fossify.musicplayer

import android.app.Application
import android.graphics.Color
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import org.fossify.commons.extensions.checkUseEnglish
import org.fossify.commons.helpers.SORT_DESCENDING
import org.fossify.musicplayer.helpers.Config
import org.fossify.musicplayer.helpers.PLAYER_SORT_BY_DATE_ADDED
import org.fossify.musicplayer.helpers.SimpleMediaController
import org.fossify.musicplayer.helpers.TAB_FOLDERS
import org.fossify.musicplayer.helpers.TAB_TRACKS

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        applyMspLook()
        checkUseEnglish()
        initController()
    }

    private fun applyMspLook() {
        val cfg = Config.newInstance(this)
        cfg.isSystemThemeEnabled = false
        cfg.backgroundColor = Color.BLACK
        cfg.textColor = Color.WHITE
        cfg.primaryColor = MSP_ACCENT
        cfg.accentColor = MSP_ACCENT
        cfg.showTabs = TAB_TRACKS or TAB_FOLDERS
        if (!cfg.mspLookApplied) {
            cfg.trackSorting = PLAYER_SORT_BY_DATE_ADDED or SORT_DESCENDING
            cfg.mspLookApplied = true
        }
    }

    private fun initController() {
        SimpleMediaController.getInstance(applicationContext).createControllerAsync()
        ProcessLifecycleOwner.get().lifecycle.addObserver(
            object : DefaultLifecycleObserver {
                override fun onStop(owner: LifecycleOwner) {
                    SimpleMediaController.destroyInstance()
                }
            }
        )
    }

    companion object {
        const val MSP_ACCENT = 0xFF7C4DFF.toInt()
    }
}