package c.d.b.a.a.v.b;

import c.d.b.a.e.a.a6;
import c.d.b.a.e.a.dn;
import c.d.b.a.e.a.jm;
import c.d.b.a.e.a.kr2;
import c.d.b.a.e.a.lm;
import c.d.b.a.e.a.mm;
import c.d.b.a.e.a.nm;
import c.d.b.a.e.a.pm;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends c.d.b.a.e.a.s0<kr2> {
    public final dn<kr2> n;
    public final pm o;

    public c0(String str, Map<String, String> map, dn<kr2> dnVar) {
        super(0, str, new b0(dnVar));
        this.n = dnVar;
        pm pmVar = new pm(null);
        this.o = pmVar;
        if (pm.d()) {
            pmVar.f("onNetworkRequest", new jm(str, "GET", null, null));
        }
    }

    @Override // c.d.b.a.e.a.s0
    public final a6<kr2> p(kr2 kr2Var) {
        return new a6<>(kr2Var, b.v.c.l0(kr2Var));
    }

    @Override // c.d.b.a.e.a.s0
    public final void q(kr2 kr2Var) {
        kr2 kr2Var2 = kr2Var;
        pm pmVar = this.o;
        Map<String, String> map = kr2Var2.f5710c;
        int i = kr2Var2.f5708a;
        Objects.requireNonNull(pmVar);
        if (pm.d()) {
            pmVar.f("onNetworkResponse", new lm(i, map));
            if (i < 200 || i >= 300) {
                pmVar.f("onNetworkRequestError", new nm(null));
            }
        }
        pm pmVar2 = this.o;
        byte[] bArr = kr2Var2.f5709b;
        if (pm.d() && bArr != null) {
            pmVar2.f("onNetworkResponseBody", new mm(bArr));
        }
        this.n.a(kr2Var2);
    }
}
