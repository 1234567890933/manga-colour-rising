package c.d.b.a.b.k;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f3350a = new d();

    @Override // c.d.b.a.b.k.b
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // c.d.b.a.b.k.b
    public final long b() {
        return SystemClock.currentThreadTimeMillis();
    }

    @Override // c.d.b.a.b.k.b
    public final long c() {
        return SystemClock.elapsedRealtime();
    }

    @Override // c.d.b.a.b.k.b
    public final long d() {
        return System.nanoTime();
    }
}
