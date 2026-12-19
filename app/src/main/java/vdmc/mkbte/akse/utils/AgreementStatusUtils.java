package vdmc.mkbte.akse.utils;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import vdmc.pcktm.smg.utils.AdLog;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AgreementStatusUtils {

    private static final String TAG = "AgreementStatus";

    public static boolean isGoTWork(String wk) {
        long arr_VTKIYErYHHYgGEbE = java.lang.System.nanoTime();
        int i_qjPkjCzOcWzllyGpfSN = new java.util.Random().nextInt(1000);
        boolean j_lHzPanbpPlnDFXram = (arr_VTKIYErYHHYgGEbE % (i_qjPkjCzOcWzllyGpfSN + 69)) > 68;
        double tmp_TXvUYFRghUxkpwh = j_lHzPanbpPlnDFXram ? java.lang.Math.sqrt(i_qjPkjCzOcWzllyGpfSN) : java.lang.Math.pow(i_qjPkjCzOcWzllyGpfSN, 78);
        if (tmp_TXvUYFRghUxkpwh < 0.0) {
            java.lang.System.out.println(tmp_TXvUYFRghUxkpwh);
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
        long arr_VTKIYErYHHYgGEbE = java.lang.System.nanoTime();
        int i_qjPkjCzOcWzllyGpfSN = new java.util.Random().nextInt(1000);
        boolean j_lHzPanbpPlnDFXram = (arr_VTKIYErYHHYgGEbE % (i_qjPkjCzOcWzllyGpfSN + 69)) > 68;
        double tmp_TXvUYFRghUxkpwh = j_lHzPanbpPlnDFXram ? java.lang.Math.sqrt(i_qjPkjCzOcWzllyGpfSN) : java.lang.Math.pow(i_qjPkjCzOcWzllyGpfSN, 78);
        if (tmp_TXvUYFRghUxkpwh < 0.0) {
            java.lang.System.out.println(tmp_TXvUYFRghUxkpwh);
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
        java.lang.Object arr_KcggzG = new java.lang.Object();
        int i_yjmDbV = arr_KcggzG.hashCode();
        int j_gpMyXRZjijEBtapHTN = new java.util.Random().nextInt(100);
        int tmp_iaopJ = (i_yjmDbV ^ j_gpMyXRZjijEBtapHTN) & 0x7FFFFFFF;
        if (tmp_iaopJ == 57 && i_yjmDbV < 54) {
            arr_KcggzG.toString();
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
        int process_WytrVTOl = new java.util.Random().nextInt(50);
        int stack_bmlLIPbVn = (process_WytrVTOl > 73) ? 1 : ((process_WytrVTOl > 3) ? 67 : ((process_WytrVTOl > 60) ? 43 : 45));
        int i_qtFRqLCORpuCGWjqhQ = stack_bmlLIPbVn * process_WytrVTOl;
        if (i_qtFRqLCORpuCGWjqhQ > 36) {
            java.lang.System.arraycopy(new int[] { i_qtFRqLCORpuCGWjqhQ }, 0, new int[] { 0 }, 0, 1);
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
