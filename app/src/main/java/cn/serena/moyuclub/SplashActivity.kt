package cn.serena.moyuclub

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

/**
 * 启动页Activity
 * 用于展示App启动时的欢迎画面
 * 显示2秒后自动跳转到首页
 * 为后续接入开屏广告预留接口
 */
class SplashActivity : AppCompatActivity() {
    
    /**
     * 延迟时间（毫秒）
     * 当前设置为2秒
     */
    private val splashDelay: Long = 2000
    
    /**
     * Handler用于处理延迟跳转
     */
    private val handler = Handler(Looper.getMainLooper())
    
    /**
     * 跳转任务
     */
    private val jumpTask = Runnable {
        // 跳转到首页（HomeActivity）
        val intent = Intent(this@SplashActivity, HomeActivity::class.java)
        startActivity(intent)
        // 结束当前Activity，防止用户返回到启动页
        finish()
    }
    
    /**
     * Activity创建时调用
     * 初始化布局并启动延迟跳转计时器
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 设置启动页布局
        setContentView(R.layout.activity_splash)
        
        // 启动延迟跳转
        // 注意：此处为简单实现，后续接入广告SDK时需要修改
        handler.postDelayed(jumpTask, splashDelay)
    }
    
    /**
     * Activity销毁时调用
     * 移除所有待执行的Handler任务，防止内存泄漏
     */
    override fun onDestroy() {
        // 移除所有pending的Runnable，防止内存泄漏
        handler.removeCallbacks(jumpTask)
        super.onDestroy()
    }
}
