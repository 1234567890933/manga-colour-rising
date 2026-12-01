package b.a0.y.q.f;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static g f548e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f552d;

    public g(Context context, b.a0.y.t.t.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f549a = new a(applicationContext, aVar);
        this.f550b = new b(applicationContext, aVar);
        this.f551c = new e(applicationContext, aVar);
        this.f552d = new f(applicationContext, aVar);
    }

    public static synchronized g a(Context context, b.a0.y.t.t.a aVar) {
        if (f548e == null) {
            f548e = new g(context, aVar);
        }
        return f548e;
    }
}
