package org.insbaixcamp.fitnessapp

import android.content.Context
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import java.util.UUID
import org.insbaixcamp.fitnessapp.data.SharedPreferencesManager
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PreferencesIntegrationTest {
    @Test
    fun guardarIRecuperarText() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val manager = SharedPreferencesManager.getInstance(context)
        val clau = "test_text_${UUID.randomUUID()}"

        try {
            manager.putString(clau, "Dada de prova")

            assertEquals("Dada de prova", manager.getString(clau, ""))
        } finally {
            context.getSharedPreferences("fitness_app_prefs", Context.MODE_PRIVATE)
                .edit().remove(clau).commit()
        }
    }
}
