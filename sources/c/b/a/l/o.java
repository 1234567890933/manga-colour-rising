package c.b.a.l;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class o implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.f.a<n<?>, Object> f2346b = new c.b.a.r.b();

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            b.f.a<n<?>, Object> aVar = this.f2346b;
            if (i >= aVar.f1180d) {
                return;
            }
            n<?> nVarH = aVar.h(i);
            Object objL = this.f2346b.l(i);
            n.b<?> bVar = nVarH.f2343b;
            if (nVarH.f2345d == null) {
                nVarH.f2345d = nVarH.f2344c.getBytes(m.f2340a);
            }
            bVar.a(nVarH.f2345d, objL, messageDigest);
            i++;
        }
    }

    public <T> T c(n<T> nVar) {
        return this.f2346b.e(nVar) >= 0 ? (T) this.f2346b.getOrDefault(nVar, null) : nVar.f2342a;
    }

    public void d(o oVar) {
        this.f2346b.i(oVar.f2346b);
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f2346b.equals(((o) obj).f2346b);
        }
        return false;
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        return this.f2346b.hashCode();
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("Options{values=");
        sbJ.append(this.f2346b);
        sbJ.append('}');
        return sbJ.toString();
    }
}
