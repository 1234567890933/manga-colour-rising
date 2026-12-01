package c.d.b.a.e.a;

import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class x21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d31<x00> f8287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public x0 f8289c;

    public x21(d31<x00> d31Var, String str) {
        this.f8287a = d31Var;
        this.f8288b = str;
    }

    public final synchronized void a(ds2 ds2Var, int i) {
        this.f8289c = null;
        this.f8287a.b(ds2Var, this.f8288b, new e31(i), new w21(this));
    }
}
