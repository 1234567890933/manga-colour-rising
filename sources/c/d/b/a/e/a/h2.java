package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4908a;

    public h2(Context context) {
        b.v.c.h(context, "Context can not be null");
        this.f4908a = context;
    }

    public final boolean a() {
        return ((Boolean) b.v.c.o0(this.f4908a, new f2())).booleanValue() && c.d.b.a.b.l.b.a(this.f4908a).f3355a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    @TargetApi(14)
    public final boolean b() {
        return c(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
    }

    public final boolean c(Intent intent) {
        b.v.c.h(intent, "Intent can not be null");
        return !this.f4908a.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }
}
