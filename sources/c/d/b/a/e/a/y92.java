package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class y92 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8515b;

    public y92(Context context) {
        this.f8515b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ea2.z.c(this.f8515b);
        } catch (Exception e2) {
            ea2.B.c(2019, -1L, e2);
        }
    }
}
