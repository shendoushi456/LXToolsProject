package com.lx.lxtoolsproject

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.LinearInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.lx.lxtoolsproject.databinding.LaunchPageActivityBinding
import com.lx.lxtoolsproject.http.CommonHttpUtils
import com.lx.lxtoolsproject.http.OnHttpListener
import com.xian.bc.accounts.ui.ScanMenuActivity

class LaunchPageActivity : AppCompatActivity() {

    var launchBind: LaunchPageActivityBinding? = null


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
        progressView(true)
    }


    private fun initConfig(from: String) {
        progressView(false)
        CommonHttpUtils.getInstance().initConfigOaidDoPost(from,object : OnHttpListener {
            override fun onSuccess() {
                toMainActivity()
            }

            override fun onFail(e: Exception?) {
                toMainActivity()
            }
        })

    }



    private fun progressView(boolean: Boolean){
        // 图片转 so 加载已移至 Application（ToolsApplication.initApp）执行

        JuliangSDKUtils.initJuliangSKD()
        Handler(Looper.getMainLooper()).postDelayed({
            if (boolean){
                toMainActivity()
            }
        }, 2000)

        val animation = ObjectAnimator.ofInt(launchBind?.launcherProgress, "progress", 0, 100)
        animation.duration = 2000
        animation.interpolator = LinearInterpolator() // 使用线性插值器，保证匀速
        animation.start()
    }




    private fun toMainActivity() {
        val intent = Intent(this, ScanMenuActivity::class.java)
        startActivity(intent)
    }

}
