package c.d.b.a.e.a;

import android.app.Activity;
import android.app.Application;

/* JADX INFO: loaded from: classes.dex */
public final class ma2 implements sa2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f6012a;

    public ma2(Activity activity) {
        this.f6012a = activity;
    }

    @Override // c.d.b.a.e.a.sa2
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStarted(this.f6012a);
    }
}
