package c.d.b.a.e.a;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n31 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hs2 f6185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Parcelable> f6186c;

    public n31(Context context, hs2 hs2Var, List<Parcelable> list) {
        this.f6184a = context;
        this.f6185b = hs2Var;
        this.f6186c = list;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        Bundle bundle2 = bundle;
        if (j4.f5319a.d().booleanValue()) {
            Bundle bundle3 = new Bundle();
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            String className = null;
            try {
                ActivityManager activityManager = (ActivityManager) this.f6184a.getSystemService("activity");
                if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (runningTaskInfo = runningTasks.get(0)) != null && (componentName = runningTaskInfo.topActivity) != null) {
                    className = componentName.getClassName();
                }
            } catch (Exception unused) {
            }
            bundle3.putString("activity", className);
            Bundle bundle4 = new Bundle();
            bundle4.putInt("width", this.f6185b.f);
            bundle4.putInt("height", this.f6185b.f5074c);
            bundle3.putBundle("size", bundle4);
            if (this.f6186c.size() > 0) {
                List<Parcelable> list = this.f6186c;
                bundle3.putParcelableArray("parents", (Parcelable[]) list.toArray(new Parcelable[list.size()]));
            }
            bundle2.putBundle("view_hierarchy", bundle3);
        }
    }
}
