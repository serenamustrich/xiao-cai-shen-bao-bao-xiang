package cn.serena.moyuclub.utils

import android.app.Activity
import android.content.Context
import android.os.Build
import android.view.View
import android.view.Window
import android.view.WindowManager
import androidx.core.content.ContextCompat

/**
 * 挖孔屏（刘海屏/水滴屏）识别工具类
 * 用于检测设备是否支持挖孔屏，并获取挖孔区域的相关信息
 */
object NotchUtil {
    
    /**
     * 判断设备是否有挖孔屏（刘海屏/水滴屏）
     * @param activity Activity实例
     * @return true表示有挖孔屏，false表示没有
     */
    fun hasNotch(activity: Activity): Boolean {
        return when {
            // Android P及以上使用官方API
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.P -> {
                val window = activity.window
                val displayCutout = window.decorView.rootWindowInsets?.displayCutout
                displayCutout != null
            }
            // Android O至Android P使用厂商反射方法
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.O -> {
                // 华为手机判断
                if (hasNotchHuawei(activity)) {
                    return true
                }
                // OPPO手机判断
                if (hasNotchOPPO(activity)) {
                    return true
                }
                // Vivo手机判断
                if (hasNotchVivo(activity)) {
                    return true
                }
                // 小米手机判断
                if (hasNotchXiaoMi(activity)) {
                    return true
                }
                // 联想手机判断
                if (hasNotchLenovo(activity)) {
                    return true
                }
                // 三星手机判断
                if (hasNotchSamsung(activity)) {
                    return true
                }
                false
            }
            else -> false
        }
    }
    
    /**
     * 获取挖孔区域的高度
     * @param activity Activity实例
     * @return 挖孔区域高度（像素），如果没有挖孔则返回0
     */
    fun getNotchHeight(activity: Activity): Int {
        return when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.P -> {
                val window = activity.window
                val displayCutout = window.decorView.rootWindowInsets?.displayCutout
                displayCutout?.safeInsetTop ?: 0
            }
            // Android O至Android P使用厂商方法
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.O -> {
                var notchHeight = 0
                // 华为
                notchHeight = maxOf(notchHeight, getNotchHeightHuawei(activity))
                // OPPO
                notchHeight = maxOf(notchHeight, getNotchHeightOPPO(activity))
                // Vivo
                notchHeight = maxOf(notchHeight, getNotchHeightVivo(activity))
                // 小米
                notchHeight = maxOf(notchHeight, getNotchHeightXiaoMi(activity))
                notchHeight
            }
            else -> 0
        }
    }
    
    // ==================== 华为手机挖孔屏判断 ====================
    
    /**
     * 判断华为手机是否有挖孔屏
     */
    private fun hasNotchHuawei(context: Context): Boolean {
        return try {
            val clazz = Class.forName("com.huawei.android.util.HwNotchSizeUtil")
            val method = clazz.getMethod("hasNotchInScreen")
            method.invoke(null) as Boolean
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * 获取华为手机挖孔区域高度
     */
    private fun getNotchHeightHuawei(context: Context): Int {
        return try {
            val clazz = Class.forName("com.huawei.android.util.HwNotchSizeUtil")
            val method = clazz.getMethod("getNotchSize")
            val result = method.invoke(null) as IntArray
            if (result.isNotEmpty()) result[1] else 0
        } catch (e: Exception) {
            0
        }
    }
    
    // ==================== OPPO手机挖孔屏判断 ====================
    
    /**
     * 判断OPPO手机是否有挖孔屏
     */
    private fun hasNotchOPPO(context: Context): Boolean {
        return try {
            val clazz = Class.forName("android.util.FtFeature")
            val method = clazz.getMethod("isFeatureSupported", String::class.java)
            method.invoke(null, "android.feature.FT_LANDSCAPE_MODE") as Boolean
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * 获取OPPO手机挖孔区域高度
     */
    private fun getNotchHeightOPPO(context: Context): Int {
        return try {
            val clazz = Class.forName("android.util.FtFeature")
            val method = clazz.getMethod("getGlobalSettings")
            val field = clazz.getDeclaredField("android.view.Insets")
            field.getInt(null)
        } catch (e: Exception) {
            0
        }
    }
    
    // ==================== Vivo手机挖孔屏判断 ====================
    
    /**
     * 判断Vivo手机是否有挖孔屏
     */
    private fun hasNotchVivo(context: Context): Boolean {
        return try {
            val clazz = Class.forName("android.util.FtFeature")
            val method = clazz.getMethod("isFeatureSupported", String::class.java)
            method.invoke(null, "android.feature.VIVO_2ND_SCREEN") as Boolean
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * 获取Vivo手机挖孔区域高度
     */
    private fun getNotchHeightVivo(context: Context): Int {
        return 0
    }
    
    // ==================== 小米手机挖孔屏判断 ====================
    
    /**
     * 判断小米手机是否有挖孔屏
     */
    private fun hasNotchXiaoMi(context: Context): Boolean {
        return try {
            val clazz = Class.forName("android.os.SystemProperties")
            val method = clazz.getMethod("get", String::class.java, String::class.java)
            val notchMode = method.invoke(null, "ro.miui.notch", "0") as String
            notchMode.toInt() == 1
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * 获取小米手机挖孔区域高度
     */
    private fun getNotchHeightXiaoMi(context: Context): Int {
        val resourceId = context.resources.getIdentifier("notch_height", "dimen", "android")
        return if (resourceId > 0) {
            context.resources.getDimensionPixelSize(resourceId)
        } else 0
    }
    
    // ==================== 联想手机挖孔屏判断 ====================
    
    /**
     * 判断联想手机是否有挖孔屏
     */
    private fun hasNotchLenovo(context: Context): Boolean {
        return try {
            val clazz = Class.forName("android.util.SysPropUtil")
            val method = clazz.getMethod("getBoolean", String::class.java, Boolean::class.java)
            method.invoke(null, "persist.vendor.framestate.notch", false) as Boolean
        } catch (e: Exception) {
            false
        }
    }
    
    // ==================== 三星手机挖孔屏判断 ====================
    
    /**
     * 判断三星手机是否有挖孔屏
     */
    private fun hasNotchSamsung(context: Context): Boolean {
        return try {
            val clazz = Class.forName("android.view.DisplayCutout")
            clazz != null
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * 设置应用窗口为挖孔屏兼容模式
     * @param window Window对象
     */
    fun setNotchScreenCompatible(window: Window) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val layoutParams = window.attributes
            layoutParams.layoutInDisplayCutoutMode = 
                WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
            window.attributes = layoutParams
        }
    }
}
