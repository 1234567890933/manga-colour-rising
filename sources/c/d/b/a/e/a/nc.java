package c.d.b.a.e.a;

import android.app.Activity;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class nc extends xs {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.f.a.a f6229b;

    public nc(c.d.b.a.f.a.a aVar) {
        this.f6229b = aVar;
    }

    @Override // c.d.b.a.e.a.ys
    public final void N2(String str) {
        c.d.b.a.e.d.g gVar = this.f6229b.f9270a;
        Objects.requireNonNull(gVar);
        gVar.f8962c.execute(new c.d.b.a.e.d.q(gVar, str));
    }

    @Override // c.d.b.a.e.a.ys
    public final void P2(c.d.b.a.c.a aVar, String str, String str2) {
        c.d.b.a.f.a.a aVar2 = this.f6229b;
        Activity activity = aVar != null ? (Activity) c.d.b.a.c.b.J1(aVar) : null;
        c.d.b.a.e.d.g gVar = aVar2.f9270a;
        Objects.requireNonNull(gVar);
        gVar.f8962c.execute(new c.d.b.a.e.d.m(gVar, activity, str, str2));
    }

    @Override // c.d.b.a.e.a.ys
    public final void S(String str, String str2, Bundle bundle) {
        this.f6229b.f9270a.e(str, str2, bundle);
    }

    @Override // c.d.b.a.e.a.ys
    public final void U(String str) {
        c.d.b.a.e.d.g gVar = this.f6229b.f9270a;
        Objects.requireNonNull(gVar);
        gVar.f8962c.execute(new c.d.b.a.e.d.p(gVar, str));
    }

    @Override // c.d.b.a.e.a.ys
    public final void U0(Bundle bundle) {
        c.d.b.a.e.d.g gVar = this.f6229b.f9270a;
        Objects.requireNonNull(gVar);
        gVar.f8962c.execute(new c.d.b.a.e.d.n(gVar, bundle));
    }

    @Override // c.d.b.a.e.a.ys
    public final String j() {
        c.d.b.a.e.d.g gVar = this.f6229b.f9270a;
        Objects.requireNonNull(gVar);
        c.d.b.a.e.d.ec ecVar = new c.d.b.a.e.d.ec();
        gVar.f8962c.execute(new c.d.b.a.e.d.r(gVar, ecVar));
        return ecVar.J1(50L);
    }

    @Override // c.d.b.a.e.a.ys
    public final String k() {
        c.d.b.a.e.d.g gVar = this.f6229b.f9270a;
        Objects.requireNonNull(gVar);
        c.d.b.a.e.d.ec ecVar = new c.d.b.a.e.d.ec();
        gVar.f8962c.execute(new c.d.b.a.e.d.s(gVar, ecVar));
        return ecVar.J1(500L);
    }

    @Override // c.d.b.a.e.a.ys
    public final long m() {
        return this.f6229b.f9270a.j();
    }

    @Override // c.d.b.a.e.a.ys
    public final String o() {
        return this.f6229b.f9270a.g;
    }

    @Override // c.d.b.a.e.a.ys
    public final String r() {
        c.d.b.a.e.d.g gVar = this.f6229b.f9270a;
        Objects.requireNonNull(gVar);
        c.d.b.a.e.d.ec ecVar = new c.d.b.a.e.d.ec();
        gVar.f8962c.execute(new c.d.b.a.e.d.x(gVar, ecVar));
        return ecVar.J1(500L);
    }

    @Override // c.d.b.a.e.a.ys
    public final String z() {
        c.d.b.a.e.d.g gVar = this.f6229b.f9270a;
        Objects.requireNonNull(gVar);
        c.d.b.a.e.d.ec ecVar = new c.d.b.a.e.d.ec();
        gVar.f8962c.execute(new c.d.b.a.e.d.t(gVar, ecVar));
        return ecVar.J1(500L);
    }
}
