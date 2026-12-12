package com.lx.lxtoolsproject

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.LinearInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.ep.custom_honor_library.http.CommonHttpUtils
import com.ep.custom_honor_library.http.OnHttpListener
import com.ep.custom_honor_library.utils.DefAPIUtils
import com.ep.custom_honor_library.utils.doBackgroundThread
import com.lx.lxtoolsproject.databinding.LaunchPageActivityBinding
import com.p.a_b.MainWeatherActivity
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
                    // 同意隐私协议后才初始化广告 SDK 并采集设备信息
                    (application as? ToolsApplication)?.initAdAfterAgree()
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
        toMainActivity()
    }


    private fun toMainActivity() {
        if (isToMain) return
        isToMain = true
        val intent = Intent(this, MainWeatherActivity::class.java)
        startActivity(intent)
    }

}
