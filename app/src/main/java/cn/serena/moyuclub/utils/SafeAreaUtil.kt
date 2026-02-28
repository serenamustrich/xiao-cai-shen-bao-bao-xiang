package cn.serena.moyuclub.utils

import android.app.Activity
import android.content.Context
import android.graphics.Rect
import android.os.Build
import android.util.TypedValue
import android.view.View
import android.view.WindowInsets
import androidx.core.view.ViewCompat

/**
 * 安全区域（Safe Area）工具类
 * 用于获取设备的状态栏高度、导航栏高度以及挖孔区域高度
 * 帮助应用内容避开系统UI区域，确保内容不会被遮挡
 */
object SafeAreaUtil {
    
    /**
     * 获取状态栏高度（像素）
     * @param context 上下文对象
     * @return 状态栏高度
     */
    fun getStatusBarHeight(context: Context): Int {
        var statusBarHeight = 0
        val resourceId = context.resources.getIdentifier("status_bar_height", "dimen", "android")
        if (resourceId > 0) {
            statusBarHeight = context.resources.getDimensionPixelSize(resourceId)
        }
        return statusBarHeight
    }
    
    /**
     * 获取顶部安全区域高度（状态栏 + 挖孔区域）
     * @param activity Activity实例
     * @return 顶部安全区域总高度
     */
    fun getTopSafeAreaHeight(activity: Activity): Int {
        var totalTopHeight = 0
        
        // 获取状态栏高度
        val statusBarHeight = getStatusBarHeight(activity)
        totalTopHeight += statusBarHeight
        
        // 如果设备有挖孔屏，加上挖孔区域高度
        if (NotchUtil.hasNotch(activity)) {
            val notchHeight = NotchUtil.getNotchHeight(activity)
            // 取两者中较大的值（有些挖孔区域可能包含状态栏）
            totalTopHeight = maxOf(totalTopHeight, statusBarHeight + notchHeight)
        }
        
        return totalTopHeight
    }
    
    /**
     * 获取底部安全区域高度（导航栏）
     * @param activity Activity实例
     * @return 底部安全区域高度
     */
    fun getBottomSafeAreaHeight(activity: Activity): Int {
        var bottomHeight = 0
        
        when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.R -> {
                // Android 11及以上
                val windowInsets = activity.window.decorView.rootWindowInsets
                if (windowInsets != null) {
                    val navBars = windowInsets.getInsets(WindowInsets.Type.navigationBars())
                    bottomHeight = navBars.bottom
                }
            }
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q -> {
                // Android 10
                val windowInsets = activity.window.decorView.rootWindowInsets
                if (windowInsets != null) {
                    val navBarsWindowInsets = windowInsets.getInsets(WindowInsets.Type.navigationBars())
                    bottomHeight = navBarsWindowInsets.bottom
                }
            }
            else -> {
                // Android 9及以下
                val resourceId = activity.resources.getIdentifier("navigation_bar_height", "dimen", "android")
                if (resourceId > 0) {
                    bottomHeight = activity.resources.getDimensionPixelSize(resourceId)
                }
            }
        }
        
        return bottomHeight
    }
    
    /**
     * 使用ViewCompat获取顶部安全区域高度（推荐方式）
     * @param view 任意View
     * @return 顶部安全区域高度
     */
    fun getTopSafeAreaByView(view: View): Int {
        val insets = ViewCompat.getRootWindowInsets(view)
        return if (insets != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                insets.getInsets(WindowInsets.Type.statusBars()).top
            } else {
                insets.stableInsetTop
            }
        } else {
            0
        }
    }
    
    /**
     * 使用ViewCompat获取底部安全区域高度（推荐方式）
     * @param view 任意View
     * @return 底部安全区域高度
     */
    fun getBottomSafeAreaByView(view: View): Int {
        val insets = ViewCompat.getRootWindowInsets(view)
        return if (insets != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                insets.getInsets(WindowInsets.Type.navigationBars()).bottom
            } else {
                insets.stableInsetBottom
            }
        } else {
            0
        }
    }
    
    /**
     * 获取挖孔区域的安全边距
     * @param activity Activity实例
     * @return 包含上下左右安全边距的Rect
     */
    fun getDisplayCutoutSafeArea(activity: Activity): Rect {
        val safeArea = Rect()
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val windowInsets = activity.window.decorView.rootWindowInsets
            val displayCutout = windowInsets?.displayCutout
            if (displayCutout != null) {
                safeArea.top = displayCutout.safeInsetTop
                safeArea.bottom = displayCutout.safeInsetBottom
                safeArea.left = displayCutout.safeInsetLeft
                safeArea.right = displayCutout.safeInsetRight
            }
        }
        
        return safeArea
    }
    
    /**
     * 将dp值转换为像素值
     * @param context 上下文对象
     * @param dp dp值
     * @return 对应的像素值
     */
    fun dpToPx(context: Context, dp: Float): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp,
            context.resources.displayMetrics
        ).toInt()
    }
    
    /**
     * 将像素值转换为dp值
     * @param context 上下文对象
     * @param px 像素值
     * @return 对应的dp值
     */
    fun pxToDp(context: Context, px: Int): Float {
        return px / context.resources.displayMetrics.density
    }
}
