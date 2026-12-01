package c.d.b.a.e.a;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class vn1 implements c.d.b.a.b.i.b.a, c.d.b.a.b.i.b.InterfaceC0081b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ro1 f7980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final no1 f7981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7982c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7983d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7984e = false;

    public vn1(Context context, Looper looper, no1 no1Var) {
        this.f7981b = no1Var;
        this.f7980a = new ro1(context, looper, this, this, 12800000);
    }

    @Override // c.d.b.a.b.i.b.a
    public final void a(int i) {
    }

    @Override // c.d.b.a.b.i.b.InterfaceC0081b
    public final void b(c.d.b.a.b.b bVar) {
    }

    @Override // c.d.b.a.b.i.b.a
    public final void c(Bundle bundle) {
        synchronized (this.f7982c) {
            if (this.f7984e) {
                return;
            }
            this.f7984e = true;
            try {
                wo1 wo1VarP = this.f7980a.p();
                po1 po1Var = new po1(this.f7981b.E());
                Parcel parcelX = wo1VarP.X();
                vc2.b(parcelX, po1Var);
                wo1VarP.J1(2, parcelX);
            } catch (Exception unused) {
            } finally {
                d();
            }
        }
    }

    public final void d() {
        synchronized (this.f7982c) {
            if (this.f7980a.i() || this.f7980a.j()) {
                this.f7980a.c();
            }
            Binder.flushPendingCommands();
        }
    }
}
