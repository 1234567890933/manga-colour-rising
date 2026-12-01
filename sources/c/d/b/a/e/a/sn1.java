package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class sn1 implements c.d.b.a.b.i.b.a, c.d.b.a.b.i.b.InterfaceC0081b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ro1 f7326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedBlockingQueue<w01> f7329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerThread f7330e;

    public sn1(Context context, String str, String str2) {
        this.f7327b = str;
        this.f7328c = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.f7330e = handlerThread;
        handlerThread.start();
        ro1 ro1Var = new ro1(context, handlerThread.getLooper(), this, this, 9200000);
        this.f7326a = ro1Var;
        this.f7329d = new LinkedBlockingQueue<>();
        ro1Var.a();
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static c.d.b.a.e.a.w01 e() {
        /*
            c.d.b.a.e.a.xl0 r0 = c.d.b.a.e.a.w01.r0()
            r1 = 32768(0x8000, double:1.61895E-319)
            r0.o(r1)
            c.d.b.a.e.a.x42 r0 = r0.i()
            c.d.b.a.e.a.w01 r0 = (c.d.b.a.e.a.w01) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.sn1.e():c.d.b.a.e.a.w01");
    }

    @Override // c.d.b.a.b.i.b.a
    public final void a(int i) {
        try {
            this.f7329d.put(e());
        } catch (InterruptedException unused) {
        }
    }

    @Override // c.d.b.a.b.i.b.InterfaceC0081b
    public final void b(c.d.b.a.b.b bVar) {
        try {
            this.f7329d.put(e());
        } catch (InterruptedException unused) {
        }
    }

    @Override // c.d.b.a.b.i.b.a
    public final void c(Bundle bundle) {
        wo1 wo1VarP;
        try {
            wo1VarP = this.f7326a.p();
        } catch (DeadObjectException | IllegalStateException unused) {
            wo1VarP = null;
        }
        if (wo1VarP != null) {
            try {
                try {
                    so1 so1Var = new so1(this.f7327b, this.f7328c);
                    Parcel parcelX = wo1VarP.X();
                    vc2.b(parcelX, so1Var);
                    Parcel parcelH0 = wo1VarP.h0(1, parcelX);
                    uo1 uo1Var = (uo1) vc2.a(parcelH0, uo1.CREATOR);
                    parcelH0.recycle();
                    if (uo1Var.f7761c == null) {
                        try {
                            uo1Var.f7761c = w01.q0(uo1Var.f7762d, k42.a());
                            uo1Var.f7762d = null;
                        } catch (j52 | NullPointerException e2) {
                            throw new IllegalStateException(e2);
                        }
                    }
                    uo1Var.a();
                    this.f7329d.put(uo1Var.f7761c);
                } catch (Throwable unused2) {
                    this.f7329d.put(e());
                }
            } catch (InterruptedException unused3) {
            } finally {
                d();
                this.f7330e.quit();
            }
        }
    }

    public final void d() {
        ro1 ro1Var = this.f7326a;
        if (ro1Var != null) {
            if (ro1Var.i() || this.f7326a.j()) {
                this.f7326a.c();
            }
        }
    }
}
