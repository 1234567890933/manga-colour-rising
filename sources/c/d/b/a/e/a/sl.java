package c.d.b.a.e.a;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class sl implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dn f7313c;

    public sl(Context context, dn dnVar) {
        this.f7312b = context;
        this.f7313c = dnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f7313c.a(c.d.b.a.a.u.a.b(this.f7312b));
        } catch (c.d.b.a.b.e | IOException | IllegalStateException e2) {
            this.f7313c.b(e2);
            b.v.c.p1("Exception while getting advertising Id info", e2);
        }
    }
}
