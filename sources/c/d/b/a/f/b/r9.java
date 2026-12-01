package c.d.b.a.f.b;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class r9 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f9709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f9710d;

    public r9(p9 p9Var, String str, Bundle bundle) {
        this.f9710d = p9Var;
        this.f9708b = str;
        this.f9709c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f9710d.f9666a.h(this.f9710d.f9666a.j.t().B(this.f9708b, "_err", this.f9709c, "auto", this.f9710d.f9666a.j.n.a(), false, false), this.f9708b);
    }
}
