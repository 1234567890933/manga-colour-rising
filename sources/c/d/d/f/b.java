package c.d.d.f;

import android.os.Bundle;
import c.d.b.a.e.d.ec;
import c.d.b.a.e.d.g;
import c.d.b.a.e.d.i;
import c.d.b.a.e.d.l;
import c.d.b.a.e.d.p;
import c.d.b.a.e.d.q;
import c.d.b.a.e.d.r;
import c.d.b.a.e.d.s;
import c.d.b.a.e.d.t;
import c.d.b.a.e.d.x;
import c.d.b.a.f.b.d7;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f10359a;

    public b(g gVar) {
        this.f10359a = gVar;
    }

    @Override // c.d.b.a.f.b.d7
    public final void I(Bundle bundle) {
        g gVar = this.f10359a;
        Objects.requireNonNull(gVar);
        gVar.f8962c.execute(new i(gVar, bundle));
    }

    @Override // c.d.b.a.f.b.d7
    public final String a() {
        g gVar = this.f10359a;
        Objects.requireNonNull(gVar);
        ec ecVar = new ec();
        gVar.f8962c.execute(new x(gVar, ecVar));
        return ecVar.J1(500L);
    }

    @Override // c.d.b.a.f.b.d7
    public final String b() {
        g gVar = this.f10359a;
        Objects.requireNonNull(gVar);
        ec ecVar = new ec();
        gVar.f8962c.execute(new r(gVar, ecVar));
        return ecVar.J1(50L);
    }

    @Override // c.d.b.a.f.b.d7
    public final long c() {
        return this.f10359a.j();
    }

    @Override // c.d.b.a.f.b.d7
    public final List<Bundle> d(String str, String str2) {
        return this.f10359a.f(str, str2);
    }

    @Override // c.d.b.a.f.b.d7
    public final String e() {
        g gVar = this.f10359a;
        Objects.requireNonNull(gVar);
        ec ecVar = new ec();
        gVar.f8962c.execute(new s(gVar, ecVar));
        return ecVar.J1(500L);
    }

    @Override // c.d.b.a.f.b.d7
    public final Map<String, Object> f(String str, String str2, boolean z) {
        return this.f10359a.c(str, str2, z);
    }

    @Override // c.d.b.a.f.b.d7
    public final void g(String str) {
        g gVar = this.f10359a;
        Objects.requireNonNull(gVar);
        gVar.f8962c.execute(new q(gVar, str));
    }

    @Override // c.d.b.a.f.b.d7
    public final void h(String str, String str2, Bundle bundle) {
        g gVar = this.f10359a;
        Objects.requireNonNull(gVar);
        gVar.f8962c.execute(new l(gVar, str, str2, bundle));
    }

    @Override // c.d.b.a.f.b.d7
    public final void i(String str, String str2, Bundle bundle) {
        this.f10359a.e(str, str2, bundle);
    }

    @Override // c.d.b.a.f.b.d7
    public final void t(String str) {
        g gVar = this.f10359a;
        Objects.requireNonNull(gVar);
        gVar.f8962c.execute(new p(gVar, str));
    }

    @Override // c.d.b.a.f.b.d7
    public final int w(String str) {
        return this.f10359a.i(str);
    }

    @Override // c.d.b.a.f.b.d7
    public final String zza() {
        g gVar = this.f10359a;
        Objects.requireNonNull(gVar);
        ec ecVar = new ec();
        gVar.f8962c.execute(new t(gVar, ecVar));
        return ecVar.J1(500L);
    }
}
