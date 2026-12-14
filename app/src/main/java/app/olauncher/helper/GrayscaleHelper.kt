package app.olauncher.helper

import android.content.Context
import android.provider.Settings
import java.util.Calendar

object GrayscaleHelper {

    /** enabled=true 变灰；false 恢复。返回是否成功（无 WRITE_SECURE_SETTINGS 会返回 false）。 */
    private const val KEY_DALTONIZER_ENABLED = "accessibility_display_daltonizer_enabled"
    private const val KEY_DALTONIZER = "accessibility_display_daltonizer"

    fun setGrayscale(context: Context, enabled: Boolean): Boolean {
        return try {
            val cr = context.contentResolver
            if (enabled) {
                Settings.Secure.putInt(cr, KEY_DALTONIZER_ENABLED, 1)
                Settings.Secure.putInt(cr, KEY_DALTONIZER, 0)
            } else {
                Settings.Secure.putInt(cr, KEY_DALTONIZER_ENABLED, 0)
            }
            true
        } catch (e: SecurityException) {
            e.printStackTrace()
            false
        }
    }

    fun toggleGrayscale(context: Context): Boolean {
        val cr = context.contentResolver
        val enabled = Settings.Secure.getInt(cr, KEY_DALTONIZER_ENABLED, 0) == 1
        return setGrayscale(context, !enabled)
    }

    /** 是否处于灰度时段：22:00 ~ 05:59 */
    fun isInGrayscaleWindow(): Boolean {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return hour >= 22 || hour < 6
    }

    /** 按时间应用灰度；放在触发点调用即可，幂等。 */
    fun applyGrayscaleByTime(context: Context) {
        setGrayscale(context, isInGrayscaleWindow())
    }


}
