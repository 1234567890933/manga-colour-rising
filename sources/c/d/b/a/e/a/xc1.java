package c.d.b.a.e.a;

import c.d.b.a.e.a.b40;
import c.d.b.a.e.a.x00;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class xc1<R extends b40<AdT>, AdT extends x00> implements pd1<R, AdT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pd1<R, AdT> f8339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pd1<R, cd1<AdT>> f8340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ni1<AdT> f8341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("this")
    public R f8342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f8343e;

    public xc1(pd1<R, AdT> pd1Var, pd1<R, cd1<AdT>> pd1Var2, ni1<AdT> ni1Var, Executor executor) {
        this.f8339a = pd1Var;
        this.f8340b = pd1Var2;
        this.f8341c = ni1Var;
        this.f8343e = executor;
    }

    @Override // c.d.b.a.e.a.pd1
    public final synchronized ct1<AdT> a(final qd1 qd1Var, final od1<R> od1Var) {
        final vc1 vc1Var;
        mg1 mg1VarZza = od1Var.a(qd1Var.f6853b).d().zza();
        vc1Var = new vc1(od1Var, qd1Var, mg1VarZza.f6045d, mg1VarZza.f, this.f8343e, mg1VarZza.j, null);
        return hu0.s(qs1.x(this.f8340b.a(qd1Var, od1Var)), new is1(this, qd1Var, vc1Var, od1Var) { // from class: c.d.b.a.e.a.rc1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final xc1 f7064a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final qd1 f7065b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final vc1 f7066c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final od1 f7067d;

            {
                this.f7064a = this;
                this.f7065b = qd1Var;
                this.f7066c = vc1Var;
                this.f7067d = od1Var;
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [R extends c.d.b.a.e.a.b40<AdT>, c.d.b.a.e.a.b40] */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                final xc1 xc1Var = this.f7064a;
                qd1 qd1Var2 = this.f7065b;
                vc1 vc1Var2 = this.f7066c;
                final od1 od1Var2 = this.f7067d;
                cd1 cd1Var = (cd1) obj;
                Objects.requireNonNull(xc1Var);
                if (cd1Var != null) {
                    vc1 vc1Var3 = new vc1(vc1Var2.f7890a, vc1Var2.f7891b, vc1Var2.f7892c, vc1Var2.f7893d, vc1Var2.f7894e, vc1Var2.f, cd1Var.f3867a);
                    ct1 ct1VarS = null;
                    if (cd1Var.f3869c != 0) {
                        xc1Var.f8342d = null;
                        xc1Var.f8341c.g.add(vc1Var3);
                        return xc1Var.c(cd1Var.f3869c, qd1Var2, od1Var2);
                    }
                    ni1<AdT> ni1Var = xc1Var.f8341c;
                    synchronized (ni1Var) {
                        ct1<zh1<AdT>> ct1Var = ni1Var.f6274d;
                        if (!(ct1Var == 0 || ct1Var.isDone()) && ni1Var.i != 2) {
                            if (ni1Var.f6272b.a() == null || vc1Var3.a() == null || !ni1Var.f6272b.a().equals(vc1Var3.a())) {
                                ni1Var.i = 3;
                            } else {
                                ni1Var.i = 2;
                                ct1VarS = hu0.s(ni1Var.f6273c, new is1(ni1Var) { // from class: c.d.b.a.e.a.hi1

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final ni1 f5011a;

                                    {
                                        this.f5011a = ni1Var;
                                    }

                                    @Override // c.d.b.a.e.a.is1
                                    public final ct1 a(Object obj2) {
                                        ct1 ct1VarA;
                                        ni1 ni1Var2 = this.f5011a;
                                        zh1 zh1Var = (zh1) obj2;
                                        synchronized (ni1Var2) {
                                            ct1VarA = hu0.a(new ki1(zh1Var, ni1Var2.f6272b));
                                        }
                                        return ct1VarA;
                                    }
                                }, vc1Var3.zza());
                            }
                        }
                    }
                    if (ct1VarS != null) {
                        xc1Var.f8342d = (R) od1Var2.a(qd1Var2.f6853b).d();
                        return hu0.s(ct1VarS, new is1(xc1Var, od1Var2) { // from class: c.d.b.a.e.a.tc1

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final xc1 f7456a;

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final od1 f7457b;

                            {
                                this.f7456a = xc1Var;
                                this.f7457b = od1Var2;
                            }

                            /*  JADX ERROR: Type inference failed with stack overflow
                                jadx.core.utils.exceptions.JadxOverflowException
                                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                                */
                            @Override // c.d.b.a.e.a.is1
                            public final c.d.b.a.e.a.ct1 a(java.lang.Object r7) {
                                /*
                                    r6 = this;
                                    c.d.b.a.e.a.xc1 r0 = r6.f7456a
                                    c.d.b.a.e.a.od1 r1 = r6.f7457b
                                    c.d.b.a.e.a.ki1 r7 = (c.d.b.a.e.a.ki1) r7
                                    java.util.Objects.requireNonNull(r0)
                                    if (r7 == 0) goto L49
                                    c.d.b.a.e.a.zh1<AdT extends c.d.b.a.e.a.x00> r2 = r7.f5649a
                                    if (r2 == 0) goto L49
                                    c.d.b.a.e.a.mi1 r2 = r7.f5650b
                                    if (r2 == 0) goto L49
                                    c.d.b.a.e.a.ko2 r3 = c.d.b.a.e.a.so2.v()
                                    c.d.b.a.e.a.io2 r4 = c.d.b.a.e.a.jo2.v()
                                    c.d.b.a.e.a.mo2 r5 = c.d.b.a.e.a.mo2.IN_MEMORY
                                    r4.l(r5)
                                    c.d.b.a.e.a.no2 r5 = c.d.b.a.e.a.po2.v()
                                    r4.m(r5)
                                    r3.l(r4)
                                    c.d.b.a.e.a.x42 r3 = r3.i()
                                    c.d.b.a.e.a.so2 r3 = (c.d.b.a.e.a.so2) r3
                                    c.d.b.a.e.a.zh1<AdT extends c.d.b.a.e.a.x00> r4 = r7.f5649a
                                    c.d.b.a.e.a.b20<AdT extends c.d.b.a.e.a.x00> r4 = r4.f8759a
                                    c.d.b.a.e.a.l80 r4 = r4.f
                                    c.d.b.a.e.a.h80 r5 = new c.d.b.a.e.a.h80
                                    r5.<init>(r3)
                                    r4.K0(r5)
                                    c.d.b.a.e.a.zh1<AdT extends c.d.b.a.e.a.x00> r7 = r7.f5649a
                                    c.d.b.a.e.a.vc1 r2 = (c.d.b.a.e.a.vc1) r2
                                    c.d.b.a.e.a.qd1 r2 = r2.f7891b
                                    c.d.b.a.e.a.ct1 r7 = r0.c(r7, r2, r1)
                                    return r7
                                L49:
                                    c.d.b.a.e.a.wp0 r7 = new c.d.b.a.e.a.wp0
                                    r0 = 1
                                    java.lang.String r1 = "Empty prefetch"
                                    r7.<init>(r0, r1)
                                    throw r7
                                */
                                throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.tc1.a(java.lang.Object):c.d.b.a.e.a.ct1");
                            }
                        }, xc1Var.f8343e);
                    }
                    xc1Var.f8341c.g.add(vc1Var3);
                    qd1Var2 = new qd1(qd1Var2.f6853b, cd1Var.f3868b);
                }
                ct1 ct1VarA = xc1Var.f8339a.a(qd1Var2, (od1<R>) od1Var2);
                xc1Var.f8342d = ((gd1) xc1Var.f8339a).b();
                return ct1VarA;
            }
        }, this.f8343e);
    }

    @Override // c.d.b.a.e.a.pd1
    public final Object b() {
        R r;
        synchronized (this) {
            r = this.f8342d;
        }
        return r;
    }

    public final ct1<AdT> c(zh1<AdT> zh1Var, qd1 qd1Var, od1<R> od1Var) {
        final a40<R> a40VarA = od1Var.a(qd1Var.f6853b);
        if (zh1Var.f8761c != null) {
            R rD = a40VarA.d();
            if (rD.e() != null) {
                zh1Var.f8761c.f8276e.a(rD.e());
            }
            return hu0.a(zh1Var.f8761c);
        }
        a40VarA.a(zh1Var.f8760b);
        ct1<AdT> ct1VarA = this.f8339a.a(qd1Var, new od1(a40VarA) { // from class: c.d.b.a.e.a.sc1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a40 f7254a;

            {
                this.f7254a = a40VarA;
            }

            @Override // c.d.b.a.e.a.od1
            public final a40 a(nd1 nd1Var) {
                return this.f7254a;
            }
        });
        this.f8342d = (R) ((gd1) this.f8339a).b();
        return ct1VarA;
    }
}
