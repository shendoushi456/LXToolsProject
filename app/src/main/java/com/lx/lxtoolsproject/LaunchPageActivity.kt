package com.lx.lxtoolsproject

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.LinearInterpolator
import androidx.annotation.Nullable
import androidx.appcompat.app.AppCompatActivity
import com.baidu.mobads.proxy.StartHuaweiHelper
import com.lx.lxtoolsproject.databinding.LaunchPageActivityBinding
import com.lx.lxtoolsproject.http.CommonHttpUtils
import com.lx.lxtoolsproject.http.HarmonyOsUtil
import com.lx.lxtoolsproject.http.OnHttpListener
import com.lx.lxtoolsproject.utils.CommonSpUtils
import com.xian.bc.accounts.ui.ScanMenuActivity
import kotlin.jvm.java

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
        initConfig("from_welcom_later")
    }


    private fun initConfig(from: String) {
        JuliangSDKUtils.initJuliangSKD()


        CommonHttpUtils.getInstance().initConfigOaidDoPost(from,object : OnHttpListener {
            override fun onSuccess() {
                toMainActivity()
            }

            override fun onFail(e: Exception?) {
                toMainActivity()
            }
        })
        // 图片转 so 加载已移至 Application（ToolsApplication.initApp）执行
        Handler(Looper.getMainLooper()).postDelayed({
        }, 2000)

        val animation = ObjectAnimator.ofInt(launchBind?.launcherProgress, "progress", 0, 100)
        animation.duration = 2000
        animation.interpolator = LinearInterpolator() // 使用线性插值器，保证匀速
        animation.start()

        if (!StartHuaweiHelper.isAgree(this) && CommonSpUtils.getUserStatus()){
            StartHuaweiHelper.startComAss(this)
        }
    }


    private fun toMainActivity() {
        val intent = Intent(this, ScanMenuActivity::class.java)
        startActivity(intent)
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, @Nullable data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode === StartHuaweiHelper.getRequestCode()) {
            if (resultCode === RESULT_OK) {
                toMainActivity()
            } else {
                StartHuaweiHelper.startComAss(this)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if(CommonSpUtils.getUserStatus()){
            if(Build.VERSION.SDK_INT > 26 && HarmonyOsUtil.isHarmony40OrAbove()){
                if (StartHuaweiHelper.isAgree(this)) {
                } else {
                    StartHuaweiHelper.clear()
                    StartHuaweiHelper.startComAss(this)
                }
            }
        }

    }



}
