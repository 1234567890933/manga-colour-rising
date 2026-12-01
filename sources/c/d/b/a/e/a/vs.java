package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class vs extends MutableContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f8015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f8016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f8017c;

    public vs(Context context) {
        super(context);
        setBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return this.f8017c.getSystemService(str);
    }

    @Override // android.content.MutableContextWrapper
    public final void setBaseContext(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f8016b = applicationContext;
        this.f8015a = context instanceof Activity ? (Activity) context : null;
        this.f8017c = context;
        super.setBaseContext(applicationContext);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        Activity activity = this.f8015a;
        if (activity != null) {
            activity.startActivity(intent);
        } else {
            intent.setFlags(268435456);
            this.f8016b.startActivity(intent);
        }
    }
}
