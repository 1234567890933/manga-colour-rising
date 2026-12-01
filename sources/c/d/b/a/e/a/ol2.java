package c.d.b.a.e.a;

import android.app.Activity;
import android.app.Application;

/* JADX INFO: loaded from: classes.dex */
public final class ol2 implements sl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f6505a;

    public ol2(Activity activity) {
        this.f6505a = activity;
    }

    @Override // c.d.b.a.e.a.sl2
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityPaused(this.f6505a);
    }
}
