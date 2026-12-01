package c.d.b.a.f.b;

import android.os.Handler;
import android.os.Looper;
import c.d.b.a.e.d.dc;

/* JADX INFO: loaded from: classes.dex */
public final class y8 extends c5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f9850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h9 f9851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f9 f9852e;
    public final z8 f;

    public y8(w4 w4Var) {
        super(w4Var);
        this.f9851d = new h9(this);
        this.f9852e = new f9(this);
        this.f = new z8(this);
    }

    @Override // c.d.b.a.f.b.c5
    public final boolean v() {
        return false;
    }

    public final boolean w(boolean z, boolean z2, long j) {
        return this.f9852e.a(z, z2, j);
    }

    public final void x() {
        b();
        if (this.f9850c == null) {
            this.f9850c = new dc(Looper.getMainLooper());
        }
    }
}
