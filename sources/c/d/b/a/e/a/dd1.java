package c.d.b.a.e.a;

import android.os.Binder;
import c.d.b.a.e.a.b40;
import c.d.b.a.e.a.x00;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class dd1<R extends b40<AdT>, AdT extends x00> implements pd1<R, cd1<AdT>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rh1 f4081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f4082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final us1<Void> f4083c = new bd1();

    public dd1(rh1 rh1Var, Executor executor) {
        this.f4081a = rh1Var;
        this.f4082b = executor;
    }

    @Override // c.d.b.a.e.a.pd1
    public final ct1<cd1<AdT>> a(final qd1 qd1Var, final od1<R> od1Var) {
        ct1 ct1VarA;
        ct1 ct1VarP;
        ld1 ld1Var = new ld1(this.f4081a, qd1Var.f6853b, od1Var, this.f4082b);
        kd1 kd1Var = ld1Var.f5825e;
        if (kd1Var == null) {
            if (l4.f5766a.d().booleanValue()) {
                a40 a40VarA = ld1Var.f5823c.a(ld1Var.f5822b);
                a40VarA.b(new yc1(((sh1) ld1Var.f5821a).f7290b.i));
                final b20 b20VarB = ((b40) a40VarA.d()).b();
                final xh1 xh1Var = ((sh1) ld1Var.f5821a).f7290b;
                sj1<I> sj1VarA = b20VarB.f3620c.a(vj1.GET_CACHE_KEY, b20VarB.i.b());
                ij1 ij1VarF = sj1VarA.b(new is1(b20VarB, xh1Var) { // from class: c.d.b.a.e.a.y10

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final b20 f8466a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final xh1 f8467b;

                    {
                        this.f8466a = b20VarB;
                        this.f8467b = xh1Var;
                    }

                    @Override // c.d.b.a.e.a.is1
                    public final ct1 a(Object obj) {
                        b20 b20Var = this.f8466a;
                        xh1 xh1Var2 = this.f8467b;
                        xh xhVar = (xh) obj;
                        Objects.requireNonNull(b20Var);
                        xhVar.j = xh1Var2;
                        hs0 hs0Var = b20Var.h;
                        return hs0Var.a(xhVar, new gs0(hs0Var.f5071b) { // from class: c.d.b.a.e.a.bs0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final pr0 f3788a;

                            {
                                this.f3788a = pr0Var;
                            }

                            @Override // c.d.b.a.e.a.gs0
                            public final ct1 a(xh xhVar2) {
                                ct1 xs1Var;
                                final pr0 pr0Var = this.f3788a;
                                synchronized (pr0Var.f5472b) {
                                    int i = pr0Var.h;
                                    if (i != 1 && i != 2) {
                                        xs1Var = new xs1(new xr0(2));
                                    } else if (pr0Var.f5473c) {
                                        xs1Var = pr0Var.f5471a;
                                    } else {
                                        pr0Var.h = 2;
                                        pr0Var.f5473c = true;
                                        pr0Var.f5475e = xhVar2;
                                        pr0Var.f.a();
                                        dn<InputStream> dnVar = pr0Var.f5471a;
                                        dnVar.f4147b.d(new Runnable(pr0Var) { // from class: c.d.b.a.e.a.nr0

                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                            public final pr0 f6338b;

                                            {
                                                this.f6338b = pr0Var;
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f6338b.d();
                                            }
                                        }, zm.f);
                                        xs1Var = pr0Var.f5471a;
                                    }
                                }
                                return xs1Var;
                            }
                        }, new gs0(hs0Var) { // from class: c.d.b.a.e.a.cs0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final hs0 f3970a;

                            {
                                this.f3970a = hs0Var;
                            }

                            @Override // c.d.b.a.e.a.gs0
                            public final ct1 a(xh xhVar2) {
                                return this.f3970a.f5072c.a().E3(xhVar2, Binder.getCallingUid());
                            }
                        }, new is1(xhVar) { // from class: c.d.b.a.e.a.as0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final xh f3569a;

                            {
                                this.f3569a = xhVar;
                            }

                            @Override // c.d.b.a.e.a.is1
                            public final ct1 a(Object obj2) throws IOException {
                                byte[] bArrA;
                                xh xhVar2 = this.f3569a;
                                InputStream inputStream = (InputStream) obj2;
                                int i = er1.f4399a;
                                Objects.requireNonNull(inputStream);
                                ArrayDeque arrayDeque = new ArrayDeque(20);
                                int i2 = 8192;
                                int i3 = 0;
                                while (i3 < 2147483639) {
                                    int iMin = Math.min(i2, 2147483639 - i3);
                                    byte[] bArr = new byte[iMin];
                                    arrayDeque.add(bArr);
                                    int i4 = 0;
                                    while (i4 < iMin) {
                                        int i5 = inputStream.read(bArr, i4, iMin - i4);
                                        if (i5 == -1) {
                                            bArrA = er1.a(arrayDeque, i3);
                                            xhVar2.k = new String(bArrA, sp1.f7343a);
                                            return hu0.a(xhVar2);
                                        }
                                        i4 += i5;
                                        i3 += i5;
                                    }
                                    long j = i2;
                                    long j2 = j + j;
                                    if (j2 > 2147483647L) {
                                        i2 = Integer.MAX_VALUE;
                                    } else {
                                        i2 = j2 < -2147483648L ? Integer.MIN_VALUE : (int) j2;
                                    }
                                }
                                if (inputStream.read() != -1) {
                                    throw new OutOfMemoryError("input is too large to fit in a byte array");
                                }
                                bArrA = er1.a(arrayDeque, 2147483639);
                                xhVar2.k = new String(bArrA, sp1.f7343a);
                                return hu0.a(xhVar2);
                            }
                        });
                    }
                }, sj1VarA.f.f7504a).f();
                z10 z10Var = new z10(b20VarB);
                ij1VarF.d(new vs1(ij1VarF, z10Var), b20VarB.j);
                ct1VarP = hu0.p(hu0.t(qs1.x(ij1VarF), new jd1(ld1Var), ld1Var.f5824d), xr0.class, new id1(ld1Var), ld1Var.f5824d);
            } else {
                kd1 kd1Var2 = new kd1(null, ld1Var.a());
                ld1Var.f5825e = kd1Var2;
                ct1VarP = hu0.a(kd1Var2);
            }
            ct1VarA = hu0.t(ct1VarP, hd1.f4965a, ld1Var.f5824d);
        } else {
            ct1VarA = hu0.a(kd1Var);
        }
        return hu0.p(hu0.s(qs1.x(ct1VarA), new is1(this, qd1Var, od1Var) { // from class: c.d.b.a.e.a.zc1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final dd1 f8729a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final qd1 f8730b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final od1 f8731c;

            {
                this.f8729a = this;
                this.f8730b = qd1Var;
                this.f8731c = od1Var;
            }

            /*  JADX ERROR: Type inference failed with stack overflow
                jadx.core.utils.exceptions.JadxOverflowException
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                */
            @Override // c.d.b.a.e.a.is1
            public final c.d.b.a.e.a.ct1 a(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 277
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.zc1.a(java.lang.Object):c.d.b.a.e.a.ct1");
            }
        }, this.f4082b), Exception.class, new ad1(), this.f4082b);
    }

    @Override // c.d.b.a.e.a.pd1
    public final /* bridge */ /* synthetic */ Object b() {
        return null;
    }
}
