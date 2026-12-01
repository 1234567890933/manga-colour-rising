package c.d.b.a.e.a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class y30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bk1 f8476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tm f8477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ApplicationInfo f8478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<String> f8480e;
    public final PackageInfo f;
    public final m92<ct1<String>> g;
    public final String h;
    public final r81<Bundle> i;

    public y30(bk1 bk1Var, tm tmVar, ApplicationInfo applicationInfo, String str, List list, PackageInfo packageInfo, m92 m92Var, String str2, r81 r81Var) {
        this.f8476a = bk1Var;
        this.f8477b = tmVar;
        this.f8478c = applicationInfo;
        this.f8479d = str;
        this.f8480e = list;
        this.f = packageInfo;
        this.g = m92Var;
        this.h = str2;
        this.i = r81Var;
    }

    public final ct1<Bundle> a() {
        bk1 bk1Var = this.f8476a;
        return wh1.q(this.i.a(new Bundle()), vj1.SIGNALS, bk1Var).f();
    }

    public final ct1<xh> b() {
        final ct1<Bundle> ct1VarA = a();
        return this.f8476a.b(vj1.REQUEST_PARCEL, ct1VarA, this.g.a()).a(new Callable(this, ct1VarA) { // from class: c.d.b.a.e.a.x30

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final y30 f8294a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ct1 f8295b;

            {
                this.f8294a = this;
                this.f8295b = ct1VarA;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y30 y30Var = this.f8294a;
                ct1 ct1Var = this.f8295b;
                Objects.requireNonNull(y30Var);
                return new xh((Bundle) ct1Var.get(), y30Var.f8477b, y30Var.f8478c, y30Var.f8479d, y30Var.f8480e, y30Var.f, y30Var.g.a().get(), y30Var.h, null, null);
            }
        }).f();
    }
}
