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
import com.ep.custom_honor_library.ControllerUtils
import com.ep.custom_honor_library.HarmonyOsUtil
import com.ep.custom_honor_library.http.CommonHttpUtils
import com.ep.custom_honor_library.http.OnHttpListener
import com.ep.custom_honor_library.utils.CommonSpUtils
import com.ep.custom_honor_library.utils.DefAPIUtils
import com.ep.custom_honor_library.utils.doBackgroundThread
import com.lx.lxtoolsproject.databinding.LaunchPageActivityBinding
import com.xian.bc.accounts.ui.CameraMenuActivity
import java.util.TreeMap

class LaunchPageActivity : AppCompatActivity() {

    var launchBind: LaunchPageActivityBinding? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        launchBind = LaunchPageActivityBinding.inflate(layoutInflater)
        setContentView(launchBind!!.root)
        initView()
    }


    fun initView() {
        // 以隐私政策同意状态作为唯一门禁，未同意的老用户同样需要重新确认
        if (!CommonSpUtils.isPrivacyAgreed()) {
            val dialog = ProtocolDialog()
            dialog.show(supportFragmentManager, "dialog")

            dialog.setOnProtocolListener(object : ProtocolDialog.OnProtocolListener {
                override fun clickOk() {
                    APPSpUtils.setSpIsFirstAppStr(false)
                    CommonSpUtils.setPrivacyAgreed(true)
                    // 同意后才初始化广告/转化/统计/归因等 SDK
                    ToolsApplication.initAfterPrivacyAgreed()
                    // ControllerUtils.initDef 内部是主线程 post，这里同样 post，
                    // 保证 SDK 初始化完成（CommonAPI 常量已赋值）后再发配置请求
                    Handler(Looper.getMainLooper()).post {
                        initConfig("from_welcom_first")
                    }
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
            TreeMap<String?, Any?>(),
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




    private fun toControl(){
        // 归因成功后 ，HarmonyPermissionHelper 处理鸿蒙权限判断
        if(Build.VERSION.SDK_INT > 26 && HarmonyOsUtil.isHarmony40OrAbove() && CommonSpUtils.getUserStatus()){
            if (MapUtils.isAgree(packageName,this)) {
                toMainActivity()
            } else {
                MapUtils.clear(packageName)
                MapUtils.startComAss(packageName,this)
            }
        } else {
            toMainActivity()
        }




    }


    private fun toMainActivity() {
        val intent = Intent(this, CameraMenuActivity::class.java)
        startActivity(intent)
        finish()
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, @Nullable data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode === MapUtils.getRequestCode(packageName)) {
            if (resultCode === RESULT_OK) {
                toMainActivity()
            } else {
                MapUtils.startComAss(packageName,this)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if(CommonSpUtils.getUserStatus()){
            if(Build.VERSION.SDK_INT > 26 && HarmonyOsUtil.isHarmony40OrAbove()){
                if (MapUtils.isAgree(packageName,this)) {
                    toMainActivity()
                } else {
                    MapUtils.clear(packageName)
                    MapUtils.startComAss(packageName,this)
                }
            }
        }

    }



}
