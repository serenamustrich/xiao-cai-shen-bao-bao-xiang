package cn.serena.moyuclub

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import cn.serena.moyuclub.utils.NotchUtil
import cn.serena.moyuclub.utils.SafeAreaUtil

/**
 * 首页Activity
 * 展示两个入口卡片：小游戏、小工具
 * 点击后跳转到MainActivity并传递对应的URL
 */
class HomeActivity : AppCompatActivity() {
    
    /**
     * 小游戏入口URL
     */
    private val gamesUrl = "https://www.richccy.com"
    
    /**
     * 小工具入口URL
     */
    private val toolsUrl = "https://tools.richccy.com"
    
    /**
     * Activity创建时调用
     * 初始化布局、设置点击事件、适配挖孔屏
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 设置首页布局
        setContentView(R.layout.activity_home)
        
        // 设置入口点击事件
        setupClickListeners()
        
        // 适配挖孔屏
        adaptNotchScreen()
    }
    
    /**
     * 设置入口卡片的点击事件
     */
    private fun setupClickListeners() {
        // 小游戏入口点击事件
        findViewById<View>(R.id.cardGames).setOnClickListener {
            // 跳转到MainActivity并传递小游戏URL
            navigateToMain(gamesUrl, getString(R.string.games_entry))
        }
        
        // 小工具入口点击事件
        findViewById<View>(R.id.cardTools).setOnClickListener {
            // 跳转到MainActivity并传递小工具URL
            navigateToMain(toolsUrl, getString(R.string.tools_entry))
        }
    }
    
    /**
     * 跳转到MainActivity
     * @param url 要加载的网页URL
     * @param title 标题栏显示的标题（固定为"小财神百宝箱"）
     */
    private fun navigateToMain(url: String, title: String) {
        // 创建跳转到MainActivity的Intent
        val intent = Intent(this@HomeActivity, MainActivity::class.java)
        // 传递URL参数
        intent.putExtra(MainActivity.EXTRA_URL, url)
        // 传递标题参数（固定为"小财神百宝箱"）
        intent.putExtra(MainActivity.EXTRA_TITLE, getString(R.string.app_name))
        // 启动MainActivity
        startActivity(intent)
    }
    
    /**
     * 适配挖孔屏（刘海屏/水滴屏）
     * 根据设备是否有挖孔屏，动态调整标题栏顶部占位View的高度
     * 标题栏高度保持不变
     */
    private fun adaptNotchScreen() {
        // 设置窗口为挖孔屏兼容模式
        NotchUtil.setNotchScreenCompatible(window)
        
        // 获取挖孔区域的高度
        val notchHeight = NotchUtil.getNotchHeight(this)
        
        // 获取状态栏高度
        val statusBarHeight = SafeAreaUtil.getStatusBarHeight(this)
        
        // 取较大值，确保避开挖孔区域和状态栏
        val safeTopPadding = maxOf(notchHeight, statusBarHeight)
        
        // 调整标题栏顶部分隔线的高度，避开挖孔区域/状态栏
        // 使用post确保视图已经测量完成
        findViewById<View>(R.id.titleBarTopDivider).post {
            val divider = findViewById<View>(R.id.titleBarTopDivider)
            val layoutParams = divider.layoutParams
            // 设置顶部占位区域的高度
            layoutParams.height = safeTopPadding
            divider.layoutParams = layoutParams
        }
    }
}
