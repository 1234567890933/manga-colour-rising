package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.RemoteException;
import java.io.IOException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public final class rn2 implements c.d.b.a.b.i.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jn2 f7137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dn f7138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ un2 f7139c;

    public rn2(un2 un2Var, jn2 jn2Var, dn dnVar) {
        this.f7139c = un2Var;
        this.f7137a = jn2Var;
        this.f7138b = dnVar;
    }

    @Override // c.d.b.a.b.i.b.a
    public final void a(int i) {
    }

    @Override // c.d.b.a.b.i.b.a
    public final void c(Bundle bundle) {
        synchronized (this.f7139c.f7752d) {
            un2 un2Var = this.f7139c;
            if (un2Var.f7750b) {
                return;
            }
            un2Var.f7750b = true;
            final in2 in2Var = un2Var.f7749a;
            if (in2Var != null) {
                dt1 dt1Var = zm.f8791a;
                final jn2 jn2Var = this.f7137a;
                final dn dnVar = this.f7138b;
                final ct1<?> ct1VarF = dt1Var.f(new Runnable(this, in2Var, jn2Var, dnVar) { // from class: c.d.b.a.e.a.on2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final rn2 f6516b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final in2 f6517c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final jn2 f6518d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final dn f6519e;

                    {
                        this.f6516b = this;
                        this.f6517c = in2Var;
                        this.f6518d = jn2Var;
                        this.f6519e = dnVar;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        rn2 rn2Var = this.f6516b;
                        in2 in2Var2 = this.f6517c;
                        jn2 jn2Var2 = this.f6518d;
                        dn dnVar2 = this.f6519e;
                        try {
                            ln2 ln2Var = (ln2) in2Var2.f();
                            gn2 gn2VarT1 = in2Var2.p() ? ln2Var.T1(jn2Var2) : ln2Var.P1(jn2Var2);
                            if (!gn2VarT1.zza()) {
                                dnVar2.b(new RuntimeException("No entry contents."));
                                un2.a(rn2Var.f7139c);
                                return;
                            }
                            qn2 qn2Var = new qn2(rn2Var, gn2VarT1.t());
                            int i = qn2Var.read();
                            if (i == -1) {
                                throw new IOException("Unable to read from cache.");
                            }
                            qn2Var.unread(i);
                            dnVar2.a(new wn2(qn2Var, gn2VarT1.u(), gn2VarT1.x(), gn2VarT1.w(), gn2VarT1.v()));
                        } catch (RemoteException | IOException e2) {
                            b.v.c.p1("Unable to obtain a cache service instance.", e2);
                            dnVar2.b(e2);
                            un2.a(rn2Var.f7139c);
                        }
                    }
                });
                final dn dnVar2 = this.f7138b;
                dnVar2.f4147b.d(new Runnable(dnVar2, ct1VarF) { // from class: c.d.b.a.e.a.pn2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final dn f6721b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final Future f6722c;

                    {
                        this.f6721b = dnVar2;
                        this.f6722c = ct1VarF;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        dn dnVar3 = this.f6721b;
                        Future future = this.f6722c;
                        if (dnVar3.isCancelled()) {
                            future.cancel(true);
                        }
                    }
                }, zm.f);
            }
        }
    }
}
