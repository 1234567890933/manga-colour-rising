package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class f62<T> implements r62<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b62 f4493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f72<?, ?> f4494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l42<?> f4496d;

    public f62(f72<?, ?> f72Var, l42<?> l42Var, b62 b62Var) {
        this.f4494b = f72Var;
        this.f4495c = l42Var.a(b62Var);
        this.f4496d = l42Var;
        this.f4493a = b62Var;
    }

    @Override // c.d.b.a.e.a.r62
    public final int d(T t) {
        int iHashCode = this.f4494b.j(t).hashCode();
        if (!this.f4495c) {
            return iHashCode;
        }
        this.f4496d.b(t);
        throw null;
    }

    @Override // c.d.b.a.e.a.r62
    public final int e(T t) {
        f72<?, ?> f72Var = this.f4494b;
        int iP = f72Var.p(f72Var.j(t));
        if (!this.f4495c) {
            return iP;
        }
        this.f4496d.b(t);
        throw null;
    }

    @Override // c.d.b.a.e.a.r62
    public final boolean g(T t, T t2) {
        if (!this.f4494b.j(t).equals(this.f4494b.j(t2))) {
            return false;
        }
        if (!this.f4495c) {
            return true;
        }
        this.f4496d.b(t);
        this.f4496d.b(t2);
        throw null;
    }

    @Override // c.d.b.a.e.a.r62
    public final void h(T t) {
        this.f4494b.m(t);
        this.f4496d.d(t);
    }

    @Override // c.d.b.a.e.a.r62
    public final void i(T t, b42 b42Var, k42 k42Var) {
        boolean zW;
        f72<?, ?> f72Var = this.f4494b;
        l42<?> l42Var = this.f4496d;
        Object objK = f72Var.k(t);
        p42<T> p42VarC = l42Var.c(t);
        while (b42Var.v() != Integer.MAX_VALUE) {
            try {
                int i = b42Var.f3632b;
                if (i != 11) {
                    if ((i & 7) == 2) {
                        Object objF = l42Var.f(k42Var, this.f4493a, i >>> 3);
                        if (objF != null) {
                            l42Var.g(b42Var, objF, k42Var, p42VarC);
                        } else {
                            zW = f72Var.n(objK, b42Var);
                        }
                    } else {
                        zW = b42Var.w();
                    }
                    if (!zW) {
                        f72Var.l(t, objK);
                        return;
                    }
                } else {
                    int iB = 0;
                    Object objF2 = null;
                    x32 x32VarA = null;
                    while (b42Var.v() != Integer.MAX_VALUE) {
                        int i2 = b42Var.f3632b;
                        if (i2 == 16) {
                            iB = b42Var.B();
                            objF2 = l42Var.f(k42Var, this.f4493a, iB);
                        } else if (i2 == 26) {
                            if (objF2 != null) {
                                l42Var.g(b42Var, objF2, k42Var, p42VarC);
                            } else {
                                x32VarA = b42Var.A();
                            }
                        } else if (!b42Var.w()) {
                            break;
                        }
                    }
                    if (b42Var.f3632b != 12) {
                        throw j52.e();
                    }
                    if (x32VarA != null) {
                        if (objF2 != null) {
                            l42Var.h(x32VarA, objF2, k42Var, p42VarC);
                        } else {
                            f72Var.e(objK, iB, x32VarA);
                        }
                    }
                }
            } catch (Throwable th) {
                f72Var.l(t, objK);
                throw th;
            }
        }
        f72Var.l(t, objK);
    }

    @Override // c.d.b.a.e.a.r62
    public final void j(T t, T t2) {
        f72<?, ?> f72Var = this.f4494b;
        Class<?> cls = t62.f7418a;
        f72Var.i(t, f72Var.o(f72Var.j(t), f72Var.j(t2)));
        if (this.f4495c) {
            this.f4496d.b(t2);
            throw null;
        }
    }

    @Override // c.d.b.a.e.a.r62
    public final void k(T t, g42 g42Var) {
        this.f4496d.b(t);
        throw null;
    }

    @Override // c.d.b.a.e.a.r62
    public final boolean l(T t) {
        this.f4496d.b(t);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.r62
    public final void m(T t, byte[] bArr, int i, int i2, k32 k32Var) {
        x42 x42Var = (x42) t;
        if (x42Var.zzc == g72.f) {
            x42Var.zzc = g72.a();
        }
        throw null;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.r62
    public final T zza() {
        /*
            r1 = this;
            c.d.b.a.e.a.b62 r0 = r1.f4493a
            c.d.b.a.e.a.g32 r0 = r0.d()
            c.d.b.a.e.a.u42 r0 = (c.d.b.a.e.a.u42) r0
            c.d.b.a.e.a.x42 r0 = r0.h()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.f62.zza():java.lang.Object");
    }
}
