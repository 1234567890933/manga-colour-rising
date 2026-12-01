package c.d.b.a.e.a;

import java.util.LinkedList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qh1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6877c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList<zh1<?>> f6875a = new LinkedList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final pi1 f6878d = new pi1();

    public qh1(int i, int i2) {
        this.f6876b = i;
        this.f6877c = i2;
    }

    public final zh1<?> a() {
        pi1 pi1Var = this.f6878d;
        Objects.requireNonNull(pi1Var);
        pi1Var.f6678c = c.d.b.a.a.v.u.B.j.a();
        pi1Var.f6679d++;
        c();
        if (this.f6875a.isEmpty()) {
            return null;
        }
        zh1<?> zh1VarRemove = this.f6875a.remove();
        if (zh1VarRemove != null) {
            pi1 pi1Var2 = this.f6878d;
            pi1Var2.f6680e++;
            pi1Var2.f6677b.f6489b = true;
        }
        return zh1VarRemove;
    }

    public final int b() {
        c();
        return this.f6875a.size();
    }

    public final void c() {
        while (!this.f6875a.isEmpty()) {
            if (c.d.b.a.a.v.u.B.j.a() - this.f6875a.getFirst().f8762d < this.f6877c) {
                return;
            }
            pi1 pi1Var = this.f6878d;
            pi1Var.f++;
            pi1Var.f6677b.f6490c++;
            this.f6875a.remove();
        }
    }
}
