package c.b.a.m;

import android.content.Context;
import android.util.Log;
import b.m.b.c0;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class o extends b.m.b.m {
    public final c.b.a.m.a U;
    public final m V;
    public final Set<o> W;
    public o X;
    public c.b.a.h Y;
    public b.m.b.m Z;

    public class a implements m {
        public a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }

    public o() {
        c.b.a.m.a aVar = new c.b.a.m.a();
        this.V = new a();
        this.W = new HashSet();
        this.U = aVar;
    }

    public final void A0() {
        o oVar = this.X;
        if (oVar != null) {
            oVar.W.remove(this);
            this.X = null;
        }
    }

    @Override // b.m.b.m
    public void J(Context context) {
        super.J(context);
        b.m.b.m mVar = this;
        while (true) {
            b.m.b.m mVar2 = mVar.v;
            if (mVar2 == null) {
                break;
            } else {
                mVar = mVar2;
            }
        }
        c0 c0Var = mVar.s;
        if (c0Var == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                z0(k(), c0Var);
            } catch (IllegalStateException e2) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e2);
                }
            }
        }
    }

    @Override // b.m.b.m
    public void Q() {
        this.D = true;
        this.U.c();
        A0();
    }

    @Override // b.m.b.m
    public void S() {
        this.D = true;
        this.Z = null;
        A0();
    }

    @Override // b.m.b.m
    public void e0() {
        this.D = true;
        this.U.d();
    }

    @Override // b.m.b.m
    public void f0() {
        this.D = true;
        this.U.e();
    }

    @Override // b.m.b.m
    public String toString() {
        return super.toString() + "{parent=" + y0() + "}";
    }

    public final b.m.b.m y0() {
        b.m.b.m mVar = this.v;
        return mVar != null ? mVar : this.Z;
    }

    public final void z0(Context context, c0 c0Var) {
        A0();
        l lVar = c.b.a.b.b(context).g;
        Objects.requireNonNull(lVar);
        o oVarE = lVar.e(c0Var, null, l.f(context));
        this.X = oVarE;
        if (equals(oVarE)) {
            return;
        }
        this.X.W.add(this);
    }
}
