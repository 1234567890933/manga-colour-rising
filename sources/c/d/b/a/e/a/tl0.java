package c.d.b.a.e.a;

import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class tl0 implements j70, e60, u40, k50, tr2, n80 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yn2 f7510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public boolean f7511c = false;

    public tl0(yn2 yn2Var, @Nullable ud1 ud1Var) {
        this.f7510b = yn2Var;
        yn2Var.a(zn2.AD_REQUEST);
        if (ud1Var != null) {
            yn2Var.a(zn2.REQUEST_IS_PREFETCH);
        }
    }

    @Override // c.d.b.a.e.a.n80
    public final void A(boolean z) {
        this.f7510b.a(z ? zn2.NOTIFIED_CACHE_HIT_TO_SERVICE_SUCCEEDED : zn2.NOTIFIED_CACHE_HIT_TO_SERVICE_FAILED);
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(xr2 xr2Var) {
        yn2 yn2Var;
        zn2 zn2Var;
        switch (xr2Var.f8422b) {
            case 1:
                yn2Var = this.f7510b;
                zn2Var = zn2.AD_FAILED_TO_LOAD_INVALID_REQUEST;
                break;
            case 2:
                yn2Var = this.f7510b;
                zn2Var = zn2.AD_FAILED_TO_LOAD_NETWORK_ERROR;
                break;
            case 3:
                yn2Var = this.f7510b;
                zn2Var = zn2.AD_FAILED_TO_LOAD_NO_FILL;
                break;
            case 4:
                yn2Var = this.f7510b;
                zn2Var = zn2.AD_FAILED_TO_LOAD_TIMEOUT;
                break;
            case 5:
                yn2Var = this.f7510b;
                zn2Var = zn2.AD_FAILED_TO_LOAD_CANCELLED;
                break;
            case 6:
                yn2Var = this.f7510b;
                zn2Var = zn2.AD_FAILED_TO_LOAD_NO_ERROR;
                break;
            case 7:
                yn2Var = this.f7510b;
                zn2Var = zn2.AD_FAILED_TO_LOAD_NOT_FOUND;
                break;
            default:
                yn2Var = this.f7510b;
                zn2Var = zn2.AD_FAILED_TO_LOAD;
                break;
        }
        yn2Var.a(zn2Var);
    }

    @Override // c.d.b.a.e.a.j70
    public final void R(final hg1 hg1Var) {
        this.f7510b.b(new xn2(hg1Var) { // from class: c.d.b.a.e.a.pl0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final hg1 f6695a;

            {
                this.f6695a = hg1Var;
            }

            /*  JADX ERROR: Type inference failed with stack overflow
                jadx.core.utils.exceptions.JadxOverflowException
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                */
            @Override // c.d.b.a.e.a.xn2
            public final void a(c.d.b.a.e.a.lp2 r6) {
                /*
                    r5 = this;
                    c.d.b.a.e.a.hg1 r0 = r5.f6695a
                    c.d.b.a.e.a.ho2 r1 = r6.m()
                    c.d.b.a.e.a.u42 r1 = r1.q()
                    c.d.b.a.e.a.go2 r1 = (c.d.b.a.e.a.go2) r1
                    c.d.b.a.e.a.ho2 r2 = r6.m()
                    c.d.b.a.e.a.ap2 r2 = r2.v()
                    c.d.b.a.e.a.u42 r2 = r2.q()
                    c.d.b.a.e.a.zo2 r2 = (c.d.b.a.e.a.zo2) r2
                    c.d.b.a.e.a.gg1 r0 = r0.f4989b
                    c.d.b.a.e.a.zf1 r0 = r0.f4770b
                    java.lang.String r0 = r0.f8746b
                    boolean r3 = r2.f7627d
                    r4 = 0
                    if (r3 == 0) goto L2a
                    r2.g()
                    r2.f7627d = r4
                L2a:
                    MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r3 = r2.f7626c
                    c.d.b.a.e.a.ap2 r3 = (c.d.b.a.e.a.ap2) r3
                    c.d.b.a.e.a.ap2.x(r3, r0)
                    boolean r0 = r1.f7627d
                    if (r0 == 0) goto L3a
                    r1.g()
                    r1.f7627d = r4
                L3a:
                    MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r1.f7626c
                    c.d.b.a.e.a.ho2 r0 = (c.d.b.a.e.a.ho2) r0
                    c.d.b.a.e.a.x42 r2 = r2.i()
                    c.d.b.a.e.a.ap2 r2 = (c.d.b.a.e.a.ap2) r2
                    c.d.b.a.e.a.ho2.z(r0, r2)
                    r6.n(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.pl0.a(c.d.b.a.e.a.lp2):void");
            }
        });
    }

    @Override // c.d.b.a.e.a.n80
    public final void d() {
        this.f7510b.a(zn2.REQUEST_FAILED_TO_LOAD_FROM_CACHE);
    }

    @Override // c.d.b.a.e.a.n80
    public final void d0(final so2 so2Var) {
        this.f7510b.b(new xn2(so2Var) { // from class: c.d.b.a.e.a.sl0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final so2 f7314a;

            {
                this.f7314a = so2Var;
            }

            /*  JADX ERROR: StackOverflowError in pass: MethodInvokeVisitor
                java.lang.StackOverflowError
                	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:99)
                	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:114)
                	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:120)
                */
            @Override // c.d.b.a.e.a.xn2
            public final void a(c.d.b.a.e.a.lp2 r2) {
                /*
                    r1 = this;
                    c.d.b.a.e.a.so2 r0 = r1.f7314a
                    r2.o(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.sl0.a(c.d.b.a.e.a.lp2):void");
            }
        });
        this.f7510b.a(zn2.REQUEST_PREFETCH_INTERCEPTED);
    }

    @Override // c.d.b.a.e.a.k50
    public final synchronized void i() {
        this.f7510b.a(zn2.AD_IMPRESSION);
    }

    @Override // c.d.b.a.e.a.n80
    public final void k(final so2 so2Var) {
        this.f7510b.b(new xn2(so2Var) { // from class: c.d.b.a.e.a.ql0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final so2 f6906a;

            {
                this.f6906a = so2Var;
            }

            /*  JADX ERROR: StackOverflowError in pass: MethodInvokeVisitor
                java.lang.StackOverflowError
                	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:99)
                	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:114)
                	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:120)
                */
            @Override // c.d.b.a.e.a.xn2
            public final void a(c.d.b.a.e.a.lp2 r2) {
                /*
                    r1 = this;
                    c.d.b.a.e.a.so2 r0 = r1.f6906a
                    r2.o(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.ql0.a(c.d.b.a.e.a.lp2):void");
            }
        });
        this.f7510b.a(zn2.REQUEST_LOADED_FROM_CACHE);
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        this.f7510b.a(zn2.AD_LOADED);
    }

    @Override // c.d.b.a.e.a.n80
    public final void n(boolean z) {
        this.f7510b.a(z ? zn2.REQUESTED_CACHE_KEY_FROM_SERVICE_SUCCEEDED : zn2.REQUESTED_CACHE_KEY_FROM_SERVICE_FAILED);
    }

    @Override // c.d.b.a.e.a.n80
    public final void v(final so2 so2Var) {
        this.f7510b.b(new xn2(so2Var) { // from class: c.d.b.a.e.a.rl0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final so2 f7120a;

            {
                this.f7120a = so2Var;
            }

            /*  JADX ERROR: StackOverflowError in pass: MethodInvokeVisitor
                java.lang.StackOverflowError
                	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:99)
                	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:114)
                	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:120)
                */
            @Override // c.d.b.a.e.a.xn2
            public final void a(c.d.b.a.e.a.lp2 r2) {
                /*
                    r1 = this;
                    c.d.b.a.e.a.so2 r0 = r1.f7120a
                    r2.o(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.rl0.a(c.d.b.a.e.a.lp2):void");
            }
        });
        this.f7510b.a(zn2.REQUEST_SAVED_TO_CACHE);
    }

    @Override // c.d.b.a.e.a.tr2
    public final synchronized void z() {
        if (this.f7511c) {
            this.f7510b.a(zn2.AD_SUBSEQUENT_CLICK);
        } else {
            this.f7510b.a(zn2.AD_FIRST_CLICK);
            this.f7511c = true;
        }
    }

    @Override // c.d.b.a.e.a.j70
    public final void z0(xh xhVar) {
    }
}
