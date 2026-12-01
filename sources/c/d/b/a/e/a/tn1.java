package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class tn1 implements c.d.b.a.b.i.b.a, c.d.b.a.b.i.b.InterfaceC0081b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ro1 f7532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nc2 f7535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedBlockingQueue<ep1> f7536e;
    public final HandlerThread f;
    public final pn1 g;
    public final long h;

    public tn1(Context context, int i, nc2 nc2Var, String str, String str2, pn1 pn1Var) {
        this.f7533b = str;
        this.f7535d = nc2Var;
        this.f7534c = str2;
        this.g = pn1Var;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.f = handlerThread;
        handlerThread.start();
        this.h = System.currentTimeMillis();
        ro1 ro1Var = new ro1(context, handlerThread.getLooper(), this, this, 19621000);
        this.f7532a = ro1Var;
        this.f7536e = new LinkedBlockingQueue<>();
        ro1Var.a();
    }

    public static ep1 e() {
        return new ep1(1, null, 1);
    }

    @Override // c.d.b.a.b.i.b.a
    public final void a(int i) {
        try {
            f(4011, this.h, null);
            this.f7536e.put(e());
        } catch (InterruptedException unused) {
        }
    }

    @Override // c.d.b.a.b.i.b.InterfaceC0081b
    public final void b(c.d.b.a.b.b bVar) {
        try {
            f(4012, this.h, null);
            this.f7536e.put(e());
        } catch (InterruptedException unused) {
        }
    }

    @Override // c.d.b.a.b.i.b.a
    public final void c(Bundle bundle) {
        wo1 wo1VarP;
        try {
            wo1VarP = this.f7532a.p();
        } catch (DeadObjectException | IllegalStateException unused) {
            wo1VarP = null;
        }
        if (wo1VarP != null) {
            try {
                cp1 cp1Var = new cp1(this.f7535d, this.f7533b, this.f7534c);
                Parcel parcelX = wo1VarP.X();
                vc2.b(parcelX, cp1Var);
                Parcel parcelH0 = wo1VarP.h0(3, parcelX);
                ep1 ep1Var = (ep1) vc2.a(parcelH0, ep1.CREATOR);
                parcelH0.recycle();
                f(5011, this.h, null);
                this.f7536e.put(ep1Var);
            } catch (Throwable th) {
                try {
                    f(2010, this.h, new Exception(th));
                } finally {
                    d();
                    this.f.quit();
                }
            }
        }
    }

    public final void d() {
        ro1 ro1Var = this.f7532a;
        if (ro1Var != null) {
            if (ro1Var.i() || this.f7532a.j()) {
                this.f7532a.c();
            }
        }
    }

    public final void f(int i, long j, Exception exc) {
        pn1 pn1Var = this.g;
        if (pn1Var != null) {
            pn1Var.c(i, System.currentTimeMillis() - j, exc);
        }
    }
}
