package c.d.b.a.e.a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class gd2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sd2[] f4746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aj2 f4747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cj2 f4748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f4749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ld2 f4750e;
    public final CopyOnWriteArraySet<dd2> f;
    public final wd2 g;
    public final vd2 h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public xd2 o;
    public Object p;
    public ri2 q;
    public cj2 r;
    public rd2 s;
    public id2 t;
    public long u;

    @SuppressLint({"HandlerLeak"})
    public gd2(sd2[] sd2VarArr, aj2 aj2Var, np npVar, byte[] bArr) {
        String str = hk2.f5029e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26);
        sb.append("Init ExoPlayerLib/2.4.2 [");
        sb.append(str);
        sb.append("]");
        Log.i("ExoPlayerImpl", sb.toString());
        this.f4746a = sd2VarArr;
        Objects.requireNonNull(aj2Var);
        this.f4747b = aj2Var;
        this.j = false;
        this.k = 1;
        this.f = new CopyOnWriteArraySet<>();
        cj2 cj2Var = new cj2(new ui2[2]);
        this.f4748c = cj2Var;
        this.o = xd2.f8348a;
        this.g = new wd2();
        this.h = new vd2();
        this.q = ri2.f7102d;
        this.r = cj2Var;
        this.s = rd2.f7075c;
        fd2 fd2Var = new fd2(this, Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.f4749d = fd2Var;
        id2 id2Var = new id2(0, 0L);
        this.t = id2Var;
        this.f4750e = new ld2(sd2VarArr, aj2Var, npVar, this.j, fd2Var, id2Var, this);
    }

    public final void a(boolean z) {
        if (this.j != z) {
            this.j = z;
            this.f4750e.f.obtainMessage(1, z ? 1 : 0, 0).sendToTarget();
            Iterator<dd2> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().g(z, this.k);
            }
        }
    }

    public final void b(ed2... ed2VarArr) {
        ld2 ld2Var = this.f4750e;
        if (ld2Var.r) {
            Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        } else {
            ld2Var.x++;
            ld2Var.f.obtainMessage(11, ed2VarArr).sendToTarget();
        }
    }

    public final void c(ed2... ed2VarArr) {
        ld2 ld2Var = this.f4750e;
        synchronized (ld2Var) {
            try {
                if (ld2Var.r) {
                    Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
                } else {
                    int i = ld2Var.x;
                    ld2Var.x = i + 1;
                    ld2Var.f.obtainMessage(11, ed2VarArr).sendToTarget();
                    while (ld2Var.y <= i) {
                        try {
                            ld2Var.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final long d() {
        if (this.o.f()) {
            return -9223372036854775807L;
        }
        xd2 xd2Var = this.o;
        f();
        return bd2.a(xd2Var.g(0, this.g).f8132a);
    }

    public final long e() {
        if (this.o.f() || this.l > 0) {
            return this.u;
        }
        this.o.d(this.t.f5161a, this.h, false);
        return bd2.a(this.t.f5163c) + bd2.a(0L);
    }

    public final int f() {
        if (!this.o.f() && this.l <= 0) {
            this.o.d(this.t.f5161a, this.h, false);
        }
        return 0;
    }
}
