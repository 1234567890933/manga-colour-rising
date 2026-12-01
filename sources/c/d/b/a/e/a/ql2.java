package c.d.b.a.e.a;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class ql2 implements sl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f6912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f6913b;

    public ql2(Activity activity, Bundle bundle) {
        this.f6912a = activity;
        this.f6913b = bundle;
    }

    @Override // c.d.b.a.e.a.sl2
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivitySaveInstanceState(this.f6912a, this.f6913b);
    }
}
