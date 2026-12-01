package c.d.b.a.e.a;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class j10 implements us1<e10> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us1 f5301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l10 f5302b;

    public j10(l10 l10Var, us1 us1Var) {
        this.f5302b = l10Var;
        this.f5301a = us1Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        this.f5301a.a(th);
        zm.f8795e.execute(new Runnable(this.f5302b) { // from class: c.d.b.a.e.a.i10

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final l10 f5109b;

            {
                this.f5109b = l10Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f5109b.f5761d = false;
            }
        });
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(e10 e10Var) {
        final l10 l10Var = this.f5302b;
        List<? extends ct1<? extends x00>> list = e10Var.f4234a;
        final us1 us1Var = this.f5301a;
        if (list == null || list.isEmpty()) {
            l10Var.f5758a.execute(new Runnable(us1Var) { // from class: c.d.b.a.e.a.f10

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final us1 f4454b;

                {
                    this.f4454b = us1Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f4454b.a(new wp0(3));
                }
            });
            return;
        }
        ct1 ct1VarA = hu0.a(null);
        for (final ct1<? extends x00> ct1Var : list) {
            ct1VarA = hu0.s(hu0.q(ct1VarA, Throwable.class, new is1(us1Var) { // from class: c.d.b.a.e.a.g10

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final us1 f4681a;

                {
                    this.f4681a = us1Var;
                }

                @Override // c.d.b.a.e.a.is1
                public final ct1 a(Object obj) {
                    this.f4681a.a((Throwable) obj);
                    return hu0.a(null);
                }
            }, l10Var.f5758a), new is1(l10Var, us1Var, ct1Var) { // from class: c.d.b.a.e.a.h10

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final l10 f4904a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final us1 f4905b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final ct1 f4906c;

                {
                    this.f4904a = l10Var;
                    this.f4905b = us1Var;
                    this.f4906c = ct1Var;
                }

                @Override // c.d.b.a.e.a.is1
                public final ct1 a(Object obj) {
                    l10 l10Var2 = this.f4904a;
                    us1 us1Var2 = this.f4905b;
                    ct1 ct1Var2 = this.f4906c;
                    x00 x00Var = (x00) obj;
                    Objects.requireNonNull(l10Var2);
                    if (x00Var != null) {
                        us1Var2.b(x00Var);
                    }
                    return hu0.r(ct1Var2, r4.f7008a.d().longValue(), TimeUnit.MILLISECONDS, l10Var2.f5759b);
                }
            }, l10Var.f5758a);
        }
        k10 k10Var = new k10(l10Var, us1Var);
        ct1VarA.d(new vs1(ct1VarA, k10Var), l10Var.f5758a);
    }
}
