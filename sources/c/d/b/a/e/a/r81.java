package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class r81<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<o81<? extends n81<T>>> f7031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f7032b;

    public r81(Executor executor, Set<o81<? extends n81<T>>> set) {
        this.f7032b = executor;
        this.f7031a = set;
    }

    public final ct1<T> a(T t) {
        ArrayList arrayList = new ArrayList(this.f7031a.size());
        for (o81<? extends n81<T>> o81Var : this.f7031a) {
            ct1<S> ct1VarZza = o81Var.zza();
            if (i4.f5120a.d().booleanValue()) {
                ct1VarZza.d(new p81(o81Var, c.d.b.a.a.v.u.B.j.c()), zm.f);
            }
            arrayList.add(ct1VarZza);
        }
        return hu0.v(arrayList).a(new q81(arrayList, t), this.f7032b);
    }
}
