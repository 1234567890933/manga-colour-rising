package c.d.b.a.f.b;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class f9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f9414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f9415d;

    public f9(y8 y8Var) {
        this.f9415d = y8Var;
        this.f9414c = new e9(this, y8Var.f9757a);
        long jC = y8Var.f9757a.n.c();
        this.f9412a = jC;
        this.f9413b = jC;
    }

    public final boolean a(boolean z, boolean z2, long j) {
        this.f9415d.b();
        this.f9415d.t();
        if (!c.d.b.a.e.d.t9.a() || !this.f9415d.f9757a.g.j(r.q0) || this.f9415d.f9757a.d()) {
            this.f9415d.g().u.b(this.f9415d.f9757a.n.a());
        }
        long jB = j - this.f9412a;
        if (!z && jB < 1000) {
            this.f9415d.l().n.b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(jB));
            return false;
        }
        if (this.f9415d.f9757a.g.j(r.T) && !z2) {
            if (((c.d.b.a.e.d.x9) c.d.b.a.e.d.u9.f9203c.zza()).zza() && this.f9415d.f9757a.g.j(r.V)) {
                jB = j - this.f9413b;
                this.f9413b = j;
            } else {
                jB = b();
            }
        }
        this.f9415d.l().n.b("Recording user engagement, ms", Long.valueOf(jB));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", jB);
        j7.A(this.f9415d.q().w(!this.f9415d.f9757a.g.y().booleanValue()), bundle, true);
        if (this.f9415d.f9757a.g.j(r.T) && !this.f9415d.f9757a.g.j(r.U) && z2) {
            bundle.putLong("_fr", 1L);
        }
        if (!this.f9415d.f9757a.g.j(r.U) || !z2) {
            this.f9415d.i().H("auto", "_e", bundle);
        }
        this.f9412a = j;
        this.f9414c.c();
        this.f9414c.b(3600000L);
        return true;
    }

    public final long b() {
        long jC = this.f9415d.f9757a.n.c();
        long j = jC - this.f9413b;
        this.f9413b = jC;
        return j;
    }
}
