package c.d.b.a.a.v;

import android.content.Context;
import c.d.b.a.e.a.g52;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f3160c;

    public j(k kVar, boolean z) {
        this.f3160c = kVar;
        this.f3159b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            k kVar = this.f3160c;
            String str = kVar.l.f7519b;
            Context context = kVar.j;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            g52.h(str, context, this.f3159b).j();
        } catch (NullPointerException e2) {
            this.f3160c.h.c(2027, System.currentTimeMillis() - jCurrentTimeMillis, e2);
        }
    }
}
