package com.lx.lxtoolsproject

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.LinearInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.start_huawei.StartHuaweiHelper
import com.ep.custom_honor_library.HarmonyOsUtil
import com.ep.custom_honor_library.http.CommonHttpUtils
import com.ep.custom_honor_library.http.OnHttpListener
import com.ep.custom_honor_library.utils.CommonSpUtils
import com.ep.custom_honor_library.utils.DefAPIUtils
import com.ep.custom_honor_library.utils.doBackgroundThread
import com.lx.lxtoolsproject.databinding.LaunchPageActivityBinding
import com.xian.bc.accounts.ui.ScanMenuActivity
import java.util.TreeMap

class LaunchPageActivity : AppCompatActivity() {

    var launchBind: LaunchPageActivityBinding? = null

    private var isToMain = false


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        launchBind = LaunchPageActivityBinding.inflate(layoutInflater)
        setContentView(launchBind!!.root)
        initView()
    }


    fun initView() {
        if (APPSpUtils.getSpIsFirstAppStr()) {
            val dialog = ProtocolDialog()
            dialog.show(supportFragmentManager, "dialog")

            dialog.setOnProtocolListener(object : ProtocolDialog.OnProtocolListener {
                override fun clickOk() {
                    APPSpUtils.setSpIsFirstAppStr(false)
                    initConfig("from_welcom_first")
                }
                override fun clickCancel() {
                    finish()
                }
            })
            return
        }

        initConfig("from_welcom_later")
    }


    private fun initConfig(from: String) {
        // 图片转 so 加载已移至 Application（ToolsApplication.initApp）执行
        Handler(Looper.getMainLooper()).postDelayed({
            toMainActivity()
        }, 2000)

        val animation = ObjectAnimator.ofInt(launchBind?.launcherProgress, "progress", 0, 100)
        animation.duration = 2000
        animation.interpolator = LinearInterpolator() // 使用线性插值器，保证匀速
        animation.start()

        CommonHttpUtils.getInstance().initConfigOaidDoPost(
            DefAPIUtils.randomConfig_from_delay,
            TreeMap<String, Any>(),
            object : OnHttpListener {
                override fun onSuccess() {
                    doBackgroundThread.doOnMainThreadIdle(object : doBackgroundThread.Action {
                        override fun run() {
                            toControl()
                        }
                    }, null)


                }

                override fun onFail(e: Exception?) {
                    doBackgroundThread.doOnMainThreadIdle(object : doBackgroundThread.Action {
                        override fun run() {
                            toControl()
                        }
                    }, null)
                }
            })
    }




    private fun toControl() {
        // 归因成功后 ，HarmonyPermissionHelper 处理鸿蒙权限判断
        if (Build.VERSION.SDK_INT > 26 && HarmonyOsUtil.isHarmony40OrAbove() && CommonSpUtils.getUserStatus()) {
            handleHarmonyPermission()
        } else {
            toMainActivity()
        }
    }

    /**
     * 新版 StartHuaweiHelper 通过 request() 触发配对弹框：
     * 1=已有授权无需弹框，2=弹框已弹出（等待 onResume 回调），0=系统不支持，-1=失败
     */
    private fun handleHarmonyPermission() {
        when (StartHuaweiHelper.request(this)) {
            1 -> toMainActivity()
            2 -> {} // 弹框已弹出，授权结果在 onResume 中处理
            else -> toMainActivity()
        }
    }


    private fun toMainActivity() {
        if (isToMain) return
        isToMain = true
        val intent = Intent(this, ScanMenuActivity::class.java)
        startActivity(intent)
    }


    override fun onResume() {
        super.onResume()
        if (CommonSpUtils.getUserStatus()) {
            if (Build.VERSION.SDK_INT > 26 && HarmonyOsUtil.isHarmony40OrAbove()) {
                // 未授权时 request 会重新弹出配对弹框，授权成功后进入主页
                if (StartHuaweiHelper.request(this) == 1) {
                    toMainActivity()
                }
            }
        }
    }

}
