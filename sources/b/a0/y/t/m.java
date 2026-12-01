package b.a0.y.t;

import android.content.Context;
import android.os.PowerManager;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f632a = b.a0.m.e("WakeLocks");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<PowerManager.WakeLock, String> f633b = new WeakHashMap<>();

    public static PowerManager.WakeLock a(Context context, String str) {
        PowerManager powerManager = (PowerManager) context.getApplicationContext().getSystemService("power");
        String strD = c.a.a.a.a.d("WorkManager: ", str);
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, strD);
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = f633b;
        synchronized (weakHashMap) {
            weakHashMap.put(wakeLockNewWakeLock, strD);
        }
        return wakeLockNewWakeLock;
    }
}
