package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hm0 implements ck1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<vj1, gm0> f5036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yn2 f5037c;

    public hm0(yn2 yn2Var, Map<vj1, gm0> map) {
        this.f5036b = map;
        this.f5037c = yn2Var;
    }

    @Override // c.d.b.a.e.a.ck1
    public final void a(vj1 vj1Var, String str) {
        if (this.f5036b.containsKey(vj1Var)) {
            this.f5037c.a(this.f5036b.get(vj1Var).f4807b);
        }
    }

    @Override // c.d.b.a.e.a.ck1
    public final void p(vj1 vj1Var, String str) {
    }

    @Override // c.d.b.a.e.a.ck1
    public final void t(vj1 vj1Var, String str) {
        if (this.f5036b.containsKey(vj1Var)) {
            this.f5037c.a(this.f5036b.get(vj1Var).f4806a);
        }
    }

    @Override // c.d.b.a.e.a.ck1
    public final void v(vj1 vj1Var, String str, Throwable th) {
        if (this.f5036b.containsKey(vj1Var)) {
            this.f5037c.a(this.f5036b.get(vj1Var).f4808c);
        }
    }
}
