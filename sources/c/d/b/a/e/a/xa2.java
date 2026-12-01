package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xa2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qn1 f8332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final co1 f8333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kb2 f8334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wa2 f8335d;

    public xa2(qn1 qn1Var, co1 co1Var, kb2 kb2Var, wa2 wa2Var) {
        this.f8332a = qn1Var;
        this.f8333b = co1Var;
        this.f8334c = kb2Var;
        this.f8335d = wa2Var;
    }

    public final Map<String, Object> a() {
        Map<String, Object> mapB = b();
        co1 co1Var = this.f8333b;
        c.d.b.a.g.f<w01> fVar = co1Var.g;
        w01 w01VarZza = co1Var.f3952e.zza();
        if (fVar.c()) {
            w01VarZza = fVar.b();
        }
        HashMap map = (HashMap) mapB;
        map.put("gai", Boolean.valueOf(this.f8332a.b()));
        map.put("did", w01VarZza.l0());
        map.put("dst", Integer.valueOf(w01VarZza.m0().f8012b));
        map.put("doo", Boolean.valueOf(w01VarZza.n0()));
        return mapB;
    }

    public final Map<String, Object> b() {
        HashMap map = new HashMap();
        co1 co1Var = this.f8333b;
        c.d.b.a.g.f<w01> fVar = co1Var.h;
        w01 w01VarZza = co1Var.f.zza();
        if (fVar.c()) {
            w01VarZza = fVar.b();
        }
        map.put("v", this.f8332a.a());
        map.put("gms", Boolean.valueOf(this.f8332a.c()));
        map.put("int", w01VarZza.k0());
        map.put("up", Boolean.valueOf(this.f8335d.f8118a));
        map.put("t", new Throwable());
        return map;
    }
}
