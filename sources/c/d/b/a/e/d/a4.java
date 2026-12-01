package c.d.b.a.e.d;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.os.Build;
import android.os.UserHandle;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(24)
public final class a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f8887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f8888b;

    static {
        Method declaredMethod;
        int i = Build.VERSION.SDK_INT;
        Method declaredMethod2 = null;
        if (i >= 24) {
            try {
                declaredMethod = JobScheduler.class.getDeclaredMethod("scheduleAsPackage", JobInfo.class, String.class, Integer.TYPE, String.class);
            } catch (NoSuchMethodException unused) {
                if (Log.isLoggable("JobSchedulerCompat", 6)) {
                    Log.e("JobSchedulerCompat", "No scheduleAsPackage method available, falling back to schedule");
                }
                declaredMethod = null;
            }
        } else {
            declaredMethod = null;
        }
        f8887a = declaredMethod;
        if (i >= 24) {
            try {
                declaredMethod2 = UserHandle.class.getDeclaredMethod("myUserId", null);
            } catch (NoSuchMethodException unused2) {
                if (Log.isLoggable("JobSchedulerCompat", 6)) {
                    Log.e("JobSchedulerCompat", "No myUserId method available");
                }
            }
        }
        f8888b = declaredMethod2;
    }
}
