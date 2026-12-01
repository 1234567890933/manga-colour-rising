package c.d.e.a0.z;

import c.d.e.t;
import c.d.e.u;
import c.d.e.v;
import c.d.e.x;
import c.d.e.y;
import java.io.EOFException;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m<T> extends x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u<T> f10565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.e.m<T> f10566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.e.i f10567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.d.e.b0.a<T> f10568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m<T>.b f10569e = new b(this, null);
    public x<T> f;

    public final class b implements t, c.d.e.l {
        public b(m mVar, a aVar) {
        }
    }

    public m(u<T> uVar, c.d.e.m<T> mVar, c.d.e.i iVar, c.d.e.b0.a<T> aVar, y yVar) {
        this.f10565a = uVar;
        this.f10566b = mVar;
        this.f10567c = iVar;
        this.f10568d = aVar;
    }

    @Override // c.d.e.x
    public T a(c.d.e.c0.a aVar) {
        boolean z;
        c.d.e.n nVarA;
        if (this.f10566b == null) {
            x<T> xVarD = this.f;
            if (xVarD == null) {
                xVarD = this.f10567c.d(null, this.f10568d);
                this.f = xVarD;
            }
            return xVarD.a(aVar);
        }
        try {
            try {
                aVar.x();
                z = false;
                try {
                    nVarA = o.X.a(aVar);
                } catch (EOFException e2) {
                    e = e2;
                    if (!z) {
                        throw new v(e);
                    }
                    nVarA = c.d.e.p.f10622a;
                }
            } catch (EOFException e3) {
                e = e3;
                z = true;
            }
            Objects.requireNonNull(nVarA);
            if (nVarA instanceof c.d.e.p) {
                return null;
            }
            return this.f10566b.a(nVarA, this.f10568d.f10595b, this.f10569e);
        } catch (c.d.e.c0.d e4) {
            throw new v(e4);
        } catch (IOException e5) {
            throw new c.d.e.o(e5);
        } catch (NumberFormatException e6) {
            throw new v(e6);
        }
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, T t) throws IOException {
        u<T> uVar = this.f10565a;
        if (uVar == null) {
            x<T> xVarD = this.f;
            if (xVarD == null) {
                xVarD = this.f10567c.d(null, this.f10568d);
                this.f = xVarD;
            }
            xVarD.b(cVar, t);
            return;
        }
        if (t == null) {
            cVar.k();
        } else {
            o.X.b(cVar, uVar.a(t, this.f10568d.f10595b, this.f10569e));
        }
    }
}
