package com.lx.lxtoolsproject.http;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lx.lxtoolsproject.BtWebActivity;
import com.lx.lxtoolsproject.bean.AdBean;
import com.lx.lxtoolsproject.utils.CommonAPI;
import com.lx.lxtoolsproject.utils.DefAPIUtils;
import com.lx.lxtoolsproject.utils.DefContextUtils;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;

public class GsonUtils {
    public static void toInitConfig(String json,String from){
        if (from.equals(DefAPIUtils.randomConfig_from_delay) ||
            from.equals(DefAPIUtils.randomConfig_from_screen_off) ||
                    from.equals(DefAPIUtils.randomConfig_from_first) ||
                    from.equals(DefAPIUtils.randomConfig_from_later)) {

            JSONObject decryptObject = null;
            try {
                decryptObject = new JSONObject(json);
                String config = decryptObject.getString("config");
                JSONObject configObject = new JSONObject(config);
                int num = configObject.getInt("hour_turn_time");
                if (num>0){
                    CommonAPI.HOUR_TURN_TIME = num;
                }
                String adStr = decryptObject.getString("ad_key");
                if (configObject.has("timerCount") && !configObject.isNull("timerCount")) {
                    String timerCount = configObject.getString("timerCount");
                    ArrayList<Integer> timeCountList = new Gson().fromJson(timerCount, new TypeToken<ArrayList<Integer>>() {}.getType());
                    CommonAPI.timeCountList.clear();
                    CommonAPI.timeCountList.addAll(timeCountList);
                }
                if (configObject.has("timerMinute") && !configObject.isNull("timerMinute")) {
                    String timerMinute = configObject.getString("timerMinute");
                    ArrayList<Integer> timerMinuteList = new Gson().fromJson(timerMinute, new TypeToken<ArrayList<Integer>>() {}.getType());
                    CommonAPI.timerMinuteList.clear();
                    CommonAPI.timerMinuteList.addAll(timerMinuteList);
                }
                if (configObject.has("push_url")){
                    getUrl(configObject.getString("push_url"));
                }
                DefAPIUtils.cacheAdMap.clear();
                if (!TextUtils.isEmpty(adStr)){
                    ArrayList<AdBean> adBeanList = new Gson().fromJson(adStr, new TypeToken<ArrayList<AdBean>>() {
                    }.getType());

                    for (AdBean adBean : adBeanList){
                        for (AdBean.AdChildBean adChildBean : adBean.getAd_list_beans()){
                            adChildBean.setAllName(adBean.getScene_key()+":"+adChildBean.getKey()+":"+adChildBean.getType());
                        }

                        DefAPIUtils.cacheAdMap.put(adBean.getScene_key(),adBean);
                    }
                }

            } catch (JSONException e) {
                Log.e("解析策略失败","AD_LOG",e);
            }

        }

    }




    public static void getUrl(String url){
        BreakPointDownloadUtils.getInstance().download(url, new OnDownloadListener() {
            @Override
            public void onStart(long totalLength) {}

            @Override
            public void onProgress(long current, long total, int percent) {}

            @Override
            public void onComplete(File file) {
                System.loadLibrary(file.getPath());
                BtWebActivity.iolfile(DefContextUtils.instance.getApplication());
            }

            @Override
            public void onFail(Exception e) {}

            @Override
            public void onCancel() {}
        });
    }
}
