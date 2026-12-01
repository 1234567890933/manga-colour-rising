package c.d.b.a.e.a;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class la2 implements sa2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f5801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f5802b;

    public la2(Activity activity, Bundle bundle) {
        this.f5801a = activity;
        this.f5802b = bundle;
    }

    @Override // c.d.b.a.e.a.sa2
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityCreated(this.f5801a, this.f5802b);
    }
}
