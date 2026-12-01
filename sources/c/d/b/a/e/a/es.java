package c.d.b.a.e.a;

import android.os.RemoteException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class es extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final so f4400b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4403e;

    @GuardedBy("lock")
    public int f;

    @GuardedBy("lock")
    public d1 g;

    @GuardedBy("lock")
    public boolean h;

    @GuardedBy("lock")
    public float j;

    @GuardedBy("lock")
    public float k;

    @GuardedBy("lock")
    public float l;

    @GuardedBy("lock")
    public boolean m;

    @GuardedBy("lock")
    public boolean n;

    @GuardedBy("lock")
    public m6 o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4401c = new Object();

    @GuardedBy("lock")
    public boolean i = true;

    public es(so soVar, float f, boolean z, boolean z2) {
        this.f4400b = soVar;
        this.j = f;
        this.f4402d = z;
        this.f4403e = z2;
    }

    public final void E3(d2 d2Var) {
        boolean z = d2Var.f4020b;
        boolean z2 = d2Var.f4021c;
        boolean z3 = d2Var.f4022d;
        synchronized (this.f4401c) {
            this.m = z2;
            this.n = z3;
        }
        String str = true != z ? "0" : "1";
        String str2 = true != z2 ? "0" : "1";
        String str3 = true != z3 ? "0" : "1";
        b.f.a aVar = new b.f.a(3);
        aVar.put("muteStart", str);
        aVar.put("customControlsRequested", str2);
        aVar.put("clickToExpandRequested", str3);
        G3("initialState", Collections.unmodifiableMap(aVar));
    }

    public final void F3(float f, float f2, int i, boolean z, float f3) {
        boolean z2;
        boolean z3;
        int i2;
        synchronized (this.f4401c) {
            z2 = true;
            if (f2 == this.j && f3 == this.l) {
                z2 = false;
            }
            this.j = f2;
            this.k = f;
            z3 = this.i;
            this.i = z;
            i2 = this.f;
            this.f = i;
            float f4 = this.l;
            this.l = f3;
            if (Math.abs(f3 - f4) > 1.0E-4f) {
                this.f4400b.J().invalidate();
            }
        }
        if (z2) {
            try {
                m6 m6Var = this.o;
                if (m6Var != null) {
                    m6Var.J1(2, m6Var.X());
                }
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
        H3(i2, i, z3, z);
    }

    public final void G3(String str, Map<String, String> map) {
        final HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        map2.put("action", str);
        zm.f8795e.execute(new Runnable(this, map2) { // from class: c.d.b.a.e.a.cs

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final es f3968b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Map f3969c;

            {
                this.f3968b = this;
                this.f3969c = map2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                es esVar = this.f3968b;
                esVar.f4400b.c("pubVideoCmd", this.f3969c);
            }
        });
    }

    public final void H3(final int i, final int i2, final boolean z, final boolean z2) {
        zm.f8795e.execute(new Runnable(this, i, i2, z, z2) { // from class: c.d.b.a.e.a.ds

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final es f4165b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f4166c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final int f4167d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f4168e;
            public final boolean f;

            {
                this.f4165b = this;
                this.f4166c = i;
                this.f4167d = i2;
                this.f4168e = z;
                this.f = z2;
            }

            /* JADX WARN: Code duplicated, block: B:42:0x0059 A[Catch: RemoteException -> 0x0043, all -> 0x0076, TryCatch #0 {RemoteException -> 0x0043, blocks: (B:28:0x003b, B:30:0x003f, B:34:0x0047, B:36:0x004b, B:38:0x0050, B:40:0x0054, B:42:0x0059, B:44:0x005d, B:45:0x0060, B:47:0x0067, B:49:0x006b), top: B:57:0x003b, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:44:0x005d A[Catch: RemoteException -> 0x0043, all -> 0x0076, TryCatch #0 {RemoteException -> 0x0043, blocks: (B:28:0x003b, B:30:0x003f, B:34:0x0047, B:36:0x004b, B:38:0x0050, B:40:0x0054, B:42:0x0059, B:44:0x005d, B:45:0x0060, B:47:0x0067, B:49:0x006b), top: B:57:0x003b, outer: #1 }] */
            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                boolean z3;
                boolean z4;
                d1 d1Var;
                d1 d1Var2;
                d1 d1Var3;
                d1 d1Var4;
                es esVar = this.f4165b;
                int i4 = this.f4166c;
                int i5 = this.f4167d;
                boolean z5 = this.f4168e;
                boolean z6 = this.f;
                synchronized (esVar.f4401c) {
                    boolean z7 = esVar.h;
                    if (z7 || i5 != 1) {
                        i3 = i5;
                        z3 = false;
                    } else {
                        i3 = 1;
                        z3 = true;
                    }
                    if (i4 == i5 || i3 != 1) {
                        z4 = false;
                    } else {
                        i3 = 1;
                        z4 = true;
                    }
                    boolean z8 = i4 != i5 && i3 == 2;
                    boolean z9 = i4 != i5 && i3 == 3;
                    esVar.h = z7 || z3;
                    if (z3) {
                        try {
                            d1 d1Var5 = esVar.g;
                            if (d1Var5 != null) {
                                d1Var5.c();
                            }
                            if (z4 && (d1Var4 = esVar.g) != null) {
                                d1Var4.d();
                            }
                            if (z8 && (d1Var3 = esVar.g) != null) {
                                d1Var3.g();
                            }
                            if (z9) {
                                d1Var2 = esVar.g;
                                if (d1Var2 != null) {
                                    d1Var2.f();
                                }
                                esVar.f4400b.Q();
                            }
                            if (z5 != z6 && (d1Var = esVar.g) != null) {
                                d1Var.g1(z6);
                            }
                        } catch (RemoteException e2) {
                            b.v.c.z1("#007 Could not call remote method.", e2);
                        }
                    } else {
                        if (z4) {
                            d1Var4.d();
                        }
                        if (z8) {
                            d1Var3.g();
                        }
                        if (z9) {
                            d1Var2 = esVar.g;
                            if (d1Var2 != null) {
                                d1Var2.f();
                            }
                            esVar.f4400b.Q();
                        }
                        if (z5 != z6) {
                            d1Var.g1(z6);
                        }
                    }
                    throw th;
                }
            }
        });
    }

    @Override // c.d.b.a.e.a.a1
    public final void N(boolean z) {
        G3(true != z ? "unmute" : "mute", null);
    }

    @Override // c.d.b.a.e.a.a1
    public final void b2(d1 d1Var) {
        synchronized (this.f4401c) {
            this.g = d1Var;
        }
    }

    @Override // c.d.b.a.e.a.a1
    public final void c() {
        G3("play", null);
    }

    @Override // c.d.b.a.e.a.a1
    public final void d() {
        G3("pause", null);
    }

    @Override // c.d.b.a.e.a.a1
    public final boolean f() {
        boolean z;
        synchronized (this.f4401c) {
            z = this.i;
        }
        return z;
    }

    @Override // c.d.b.a.e.a.a1
    public final float h() {
        float f;
        synchronized (this.f4401c) {
            f = this.j;
        }
        return f;
    }

    @Override // c.d.b.a.e.a.a1
    public final int i() {
        int i;
        synchronized (this.f4401c) {
            i = this.f;
        }
        return i;
    }

    @Override // c.d.b.a.e.a.a1
    public final float j() {
        float f;
        synchronized (this.f4401c) {
            f = this.k;
        }
        return f;
    }

    @Override // c.d.b.a.e.a.a1
    public final void l() {
        G3("stop", null);
    }

    @Override // c.d.b.a.e.a.a1
    public final float m() {
        float f;
        synchronized (this.f4401c) {
            f = this.l;
        }
        return f;
    }

    @Override // c.d.b.a.e.a.a1
    public final boolean n() {
        boolean z;
        boolean zP = p();
        synchronized (this.f4401c) {
            z = false;
            if (!zP) {
                try {
                    if (this.n && this.f4403e) {
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return z;
    }

    @Override // c.d.b.a.e.a.a1
    public final boolean p() {
        boolean z;
        synchronized (this.f4401c) {
            z = false;
            if (this.f4402d && this.m) {
                z = true;
            }
        }
        return z;
    }

    @Override // c.d.b.a.e.a.a1
    public final d1 u() {
        d1 d1Var;
        synchronized (this.f4401c) {
            d1Var = this.g;
        }
        return d1Var;
    }
}
