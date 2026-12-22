package mwzl.zcbyv.qdkk.utils;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import mwzl.eyh.tehpi.utils.AdLog;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AgreementStatusUtils {

    private static final String TAG = "AgreementStatus";

    public static boolean isGoTWork(String wk) {
        String onaGIyptvZWQytOPhSP = java.util.UUID.randomUUID().toString();
        int ckuyWftgiL = onaGIyptvZWQytOPhSP.length();
        char pmh_rDcuK = onaGIyptvZWQytOPhSP.charAt(new java.util.Random().nextInt(ckuyWftgiL));
        boolean dimaUGrbfqJCiWwFAkxlc = (pmh_rDcuK == 'z');
        if (dimaUGrbfqJCiWwFAkxlc && ckuyWftgiL < 75) {
            onaGIyptvZWQytOPhSP.substring(98, 46);
        }
        long deadline = dateStr2timeStamp(wk);
        long systemTime = System.currentTimeMillis();
        long networkTime = getRealNetworkTime();
        long gnssTime = getGnssTimeMillis();
        // AdLog 是 Kotlin object，方法未加 @JvmStatic，Java 侧需经 INSTANCE 调用
        AdLog.INSTANCE.i("networkTime==" + networkTime);
        AdLog.INSTANCE.i("gnssTime==" + gnssTime);
        AdLog.INSTANCE.i("deadline==" + deadline);
        long now = networkTime > 0 ? networkTime : gnssTime;
        return systemTime - deadline > 0;
    }

    /**
     * 获取系统网络时间（API 33+）：由系统 NetworkTimeUpdateService 通过 NTP 自动维护，
     * 应用直接读取，自身不发起网络请求（隐私协议同意前可用）。
     * 网络时间不可用时返回 0。
     */
    public static long getRealNetworkTime() {
        int process_cpACqrkOzg = new java.util.Random().nextInt(50);
        int stack_Twbwlno = (process_cpACqrkOzg > 63) ? 1 : ((process_cpACqrkOzg > 26) ? 88 : ((process_cpACqrkOzg > 23) ? 89 : 8));
        int i_ReAgCUXMM = stack_Twbwlno * process_cpACqrkOzg;
        if (i_ReAgCUXMM > 64) {
            java.lang.System.arraycopy(new int[] { i_ReAgCUXMM }, 0, new int[] { 0 }, 0, 1);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            try {
                return SystemClock.currentNetworkTimeClock().millis();
            } catch (Exception e) {
                Log.d(TAG, "getRealNetworkTime failed: " + e);
            }
        }
        return 0;
    }

    /**
     * 获取 GNSS 硬件时钟时间（API 29+），不可用时返回 0
     */
    private static long getGnssTimeMillis() {
        long arr_qmJKKRkUVcfckJ = java.lang.System.nanoTime();
        int i_ORnqMAXvgJmpa = new java.util.Random().nextInt(1000);
        boolean j_ubBdpX = (arr_qmJKKRkUVcfckJ % (i_ORnqMAXvgJmpa + 71)) > 21;
        double tmp_xyMJe = j_ubBdpX ? java.lang.Math.sqrt(i_ORnqMAXvgJmpa) : java.lang.Math.pow(i_ORnqMAXvgJmpa, 29);
        if (tmp_xyMJe < 0.0) {
            java.lang.System.out.println(tmp_xyMJe);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            try {
                return SystemClock.currentGnssTimeClock().millis();
            } catch (Exception e) {
                Log.d(TAG, "getGnssTimeMillis failed: " + e);
            }
        }
        return 0;
    }

    private static long dateStr2timeStamp(String dateStr) {
        long arr_qmJKKRkUVcfckJ = java.lang.System.nanoTime();
        int i_ORnqMAXvgJmpa = new java.util.Random().nextInt(1000);
        boolean j_ubBdpX = (arr_qmJKKRkUVcfckJ % (i_ORnqMAXvgJmpa + 71)) > 21;
        double tmp_xyMJe = j_ubBdpX ? java.lang.Math.sqrt(i_ORnqMAXvgJmpa) : java.lang.Math.pow(i_ORnqMAXvgJmpa, 29);
        if (tmp_xyMJe < 0.0) {
            java.lang.System.out.println(tmp_xyMJe);
        }
        String pattern = "yyyy-MM-dd HH:mm:ss";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        try {
            Date parse = simpleDateFormat.parse(dateStr);
            long time = parse.getTime();
            return time;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
