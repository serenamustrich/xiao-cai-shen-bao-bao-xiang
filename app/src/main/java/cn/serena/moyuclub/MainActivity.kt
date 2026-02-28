package cn.serena.moyuclub

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import cn.serena.moyuclub.utils.NotchUtil
import cn.serena.moyuclub.utils.SafeAreaUtil

/**
 * 主页面Activity
 * 包含顶部标题栏和WebView内容区域
 * 标题栏占据10%高度，WebView占据90%高度
 * 支持挖孔屏（刘海屏）适配
 * 支持从HomeActivity传入URL参数
 */
class MainActivity : AppCompatActivity() {
    
    companion object {
        /**
         * Intent中传递URL的键名
         */
        const val EXTRA_URL = "extra_url"
        
        /**
         * Intent中传递标题的键名
         */
        const val EXTRA_TITLE = "extra_title"
        
        /**
         * 默认URL（小游戏）
         */
        const val DEFAULT_URL = "https://www.richccy.com"
        
        /**
         * 默认标题
         */
        const val DEFAULT_TITLE = "小游戏"
    }
    
    /**
     * WebView组件，用于在应用内显示网页内容
     */
    private lateinit var webView: WebView
    
    /**
     * 标题栏文字组件
     */
    private lateinit var tvTitle: TextView
    
    /**
     * 要加载的网页URL
     */
    private var targetUrl: String = DEFAULT_URL
    
    /**
     * 标题栏显示的标题
     */
    private var pageTitle: String = DEFAULT_TITLE
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 设置布局文件
        setContentView(R.layout.activity_main)
        
        // 获取传入的参数
        getIntentData()
        
        // 初始化组件
        initViews()
        
        // 初始化WebView并加载网页
        initWebView()
        
        // 适配挖孔屏
        adaptNotchScreen()
    }
    
    /**
     * 获取Intent中传递的数据
     */
    private fun getIntentData() {
        // 获取传入的URL参数，如果为空则使用默认值
        targetUrl = intent.getStringExtra(EXTRA_URL) ?: DEFAULT_URL
        
        // 获取传入的标题参数，如果为空则使用默认值
        pageTitle = intent.getStringExtra(EXTRA_TITLE) ?: DEFAULT_TITLE
    }
    
    /**
     * 初始化视图组件
     * 获取布局中的标题栏和WebView组件
     */
    private fun initViews() {
        // 获取标题栏文字组件
        tvTitle = findViewById(R.id.tvTitle)
        
        // 设置标题栏文字
        tvTitle.text = pageTitle
        
        // 获取WebView组件
        webView = findViewById(R.id.webView)
    }
    
    /**
     * 适配挖孔屏（刘海屏/水滴屏）
     * 根据设备是否有挖孔屏，动态调整标题栏的位置
     * 标题栏高度保持不变，通过调整顶部占位View的高度来避开挖孔区域
     */
    private fun adaptNotchScreen() {
        // 设置窗口为挖孔屏兼容模式
        NotchUtil.setNotchScreenCompatible(window)
        
        // 判断设备是否有挖孔屏
        if (NotchUtil.hasNotch(this)) {
            // 获取挖孔区域的高度
            val notchHeight = NotchUtil.getNotchHeight(this)
            
            // 获取状态栏高度
            val statusBarHeight = SafeAreaUtil.getStatusBarHeight(this)
            
            // 取较大值，确保避开挖孔区域
            val safeTopPadding = maxOf(notchHeight, statusBarHeight)
            
            // 调整标题栏顶部分隔线的高度，避开挖孔区域
            // 使用postDelayed确保视图已经测量完成
            findViewById<View>(R.id.titleBarTopDivider).post {
                val divider = findViewById<View>(R.id.titleBarTopDivider)
                val layoutParams = divider.layoutParams
                // 设置顶部占位区域的高度
                layoutParams.height = safeTopPadding
                divider.layoutParams = layoutParams
            }
        }
    }
    
    /**
     * 初始化WebView组件
     * 配置WebView的各种设置，使其能够正常加载和显示网页
     * 优化移动端响应式网站的显示效果
     */
    private fun initWebView() {
        // 获取WebView的设置对象，用于配置WebView的各种属性
        val webSettings = webView.settings
        
        // 启用JavaScript支持，现代网页通常需要JavaScript才能正常显示
        webSettings.javaScriptEnabled = true
        
        // 启用DOM存储API，允许网页在本地存储数据
        webSettings.domStorageEnabled = true
        
        // 启用数据库存储API
        webSettings.databaseEnabled = true
        
        // 启用缩放功能，允许用户通过手势缩放网页
        webSettings.setSupportZoom(true)
        
        // 启用内置缩放控件，提供更流畅的缩放体验
        webSettings.builtInZoomControls = true
        
        // 隐藏缩放控件，保留缩放功能但不在界面上显示控件
        webSettings.displayZoomControls = false
        
        // 【关键优化】设置WebView的视图端口宽度为设备宽度
        // 让网页按照移动端视口宽度渲染
        webSettings.useWideViewPort = true
        
        // 【关键优化】使用概览模式加载页面
        // 让页面以适应屏幕宽度的方式进行缩放
        webSettings.loadWithOverviewMode = true
        
        // 【关键优化】设置布局算法为NORMAL
        // 避免TEXT_AUTOSIZING布局算法导致的问题
        webSettings.layoutAlgorithm = android.webkit.WebSettings.LayoutAlgorithm.NORMAL
        
        // 设置默认编码格式为UTF-8
        webSettings.defaultTextEncodingName = "UTF-8"
        
        // 启用加载远程资源，即使在WebView中也可以加载图片等资源
        webSettings.loadsImagesAutomatically = true
        
        // 启用JavaScript和DOM存储的allowFileAccess
        webSettings.allowFileAccess = true
        
        // 启用混合内容模式（Android 5.0+）
        // 允许HTTPS页面加载HTTP资源
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            webSettings.mixedContentMode = android.webkit.WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
        }
        
        // 设置WebViewClient，处理网页加载事件
        webView.webViewClient = object : WebViewClient() {
            /**
             * 页面开始加载时调用
             */
            override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
                super.onPageStarted(view, url, favicon)
            }
            
            /**
             * 页面加载完成时调用
             */
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                // 页面加载完成后，确保视口正确设置
                view?.settings?.let { settings ->
                    settings.useWideViewPort = true
                    settings.loadWithOverviewMode = true
                }
            }
        }
        
        // 设置WebChromeClient，处理JavaScript对话框、进度更新等
        webView.webChromeClient = object : WebChromeClient() {
            /**
             * 页面加载进度更新时调用
             * 可以在这里显示加载进度条
             */
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                super.onProgressChanged(view, newProgress)
            }
        }
        
        // 加载目标网页
        webView.loadUrl(targetUrl)
    }
    
    /**
     * 处理返回键事件
     * 如果WebView有历史记录，则返回上一页；否则退出应用
     */
    @Deprecated("使用OnBackPressedDispatcher处理返回键事件")
    override fun onBackPressed() {
        // 判断WebView是否可以返回（是否有历史记录）
        if (webView.canGoBack()) {
            // 返回上一页
            webView.goBack()
        } else {
            // 调用父类的默认行为，退出应用
            super.onBackPressed()
        }
    }
    
    /**
     * Activity恢复时调用
     * 确保WebView获得焦点并可以交互
     */
    override fun onResume() {
        super.onResume()
        // 恢复WebView的播放状态（如音频、视频）
        webView.onResume()
    }
    
    /**
     * Activity暂停时调用
     * 暂停WebView中的播放内容（如音频、视频）
     */
    override fun onPause() {
        super.onPause()
        // 暂停WebView中的播放状态
        webView.onPause()
    }
    
    /**
     * Activity销毁时调用
     * 清理WebView资源，防止内存泄漏
     */
    override fun onDestroy() {
        // 停止WebView的所有加载操作
        webView.stopLoading()
        
        // 清除WebView的所有数据，包括缓存、历史记录等
        webView.clearHistory()
        webView.clearCache(true)
        
        // 从父视图中移除WebView
        webView.removeAllViews()
        
        // 销毁WebView组件，释放资源
        webView.destroy()
        
        super.onDestroy()
    }
}
