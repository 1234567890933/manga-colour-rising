package c.d.b.a.e.a;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class yp implements vj2, zh2, bl2, ie2, dd2 {
    public static int u;
    public static int v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final np f8604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sd2 f8605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final sd2 f8606e;
    public final aj2 f;
    public final ro g;
    public gd2 h;
    public ByteBuffer i;
    public boolean j;
    public final WeakReference<so> k;
    public xp l;
    public int m;
    public int n;
    public long o;
    public final String p;
    public final int q;
    public final ArrayList<rj2> r;
    public volatile mp s;
    public final Set<WeakReference<kp>> t = new HashSet();

    public yp(Context context, ro roVar, so soVar) {
        this.f8603b = context;
        this.g = roVar;
        this.k = new WeakReference<>(soVar);
        np npVar = new np();
        this.f8604c = npVar;
        yg2 yg2Var = yg2.f8558a;
        op1 op1Var = c.d.b.a.a.v.b.g1.i;
        pk2 pk2Var = new pk2(context, yg2Var, op1Var, this);
        this.f8605d = pk2Var;
        ue2 ue2Var = new ue2(yg2Var, null, true, op1Var, this);
        this.f8606e = ue2Var;
        wi2 wi2Var = new wi2(null);
        this.f = wi2Var;
        if (b.v.c.a1()) {
            String strValueOf = String.valueOf(this);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 28);
            sb.append("ExoPlayerAdapter initialize ");
            sb.append(strValueOf);
            b.v.c.w0(sb.toString());
        }
        u++;
        gd2 gd2Var = new gd2(new sd2[]{ue2Var, pk2Var}, wi2Var, npVar, null);
        this.h = gd2Var;
        gd2Var.f.add(this);
        this.m = 0;
        this.o = 0L;
        this.n = 0;
        this.r = new ArrayList<>();
        this.s = null;
        this.p = (soVar == null || soVar.p() == null) ? "" : soVar.p();
        this.q = soVar != null ? soVar.n() : 0;
        if (((Boolean) ct2.j.f.a(w2.l)).booleanValue()) {
            this.h.f4750e.H = true;
        }
        if (soVar != null && soVar.d0() > 0) {
            this.h.f4750e.I = soVar.d0();
        }
        if (soVar == null || soVar.O() <= 0) {
            return;
        }
        this.h.f4750e.J = soVar.O();
    }

    @Override // c.d.b.a.e.a.dd2
    public final void a(rd2 rd2Var) {
    }

    @Override // c.d.b.a.e.a.dd2
    public final void b(xd2 xd2Var, Object obj) {
    }

    @Override // c.d.b.a.e.a.dd2
    public final void c(ri2 ri2Var, cj2 cj2Var) {
    }

    @Override // c.d.b.a.e.a.dd2
    public final void d() {
    }

    @Override // c.d.b.a.e.a.dd2
    public final void f(cd2 cd2Var) {
        xp xpVar = this.l;
        if (xpVar != null) {
            xpVar.b("onPlayerError", cd2Var);
        }
    }

    public final void finalize() {
        u--;
        if (b.v.c.a1()) {
            String strValueOf = String.valueOf(this);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 26);
            sb.append("ExoPlayerAdapter finalize ");
            sb.append(strValueOf);
            b.v.c.w0(sb.toString());
        }
    }

    @Override // c.d.b.a.e.a.dd2
    public final void g(boolean z, int i) {
        xp xpVar = this.l;
        if (xpVar != null) {
            xpVar.f(i);
        }
    }

    @Override // c.d.b.a.e.a.vj2
    public final /* bridge */ /* synthetic */ void h(Object obj, int i) {
        this.m += i;
    }

    @Override // c.d.b.a.e.a.vj2
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void e(jj2 jj2Var, lj2 lj2Var) {
        if (jj2Var instanceof rj2) {
            this.r.add((rj2) jj2Var);
            return;
        }
        if (jj2Var instanceof mp) {
            this.s = (mp) jj2Var;
            final so soVar = this.k.get();
            if (((Boolean) ct2.j.f.a(w2.d1)).booleanValue() && soVar != null && this.s.l) {
                final HashMap map = new HashMap();
                map.put("gcacheHit", String.valueOf(this.s.n));
                map.put("gcacheDownloaded", String.valueOf(this.s.o));
                c.d.b.a.a.v.b.g1.i.post(new Runnable(soVar, map) { // from class: c.d.b.a.e.a.op

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final so f6524b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final Map f6525c;

                    {
                        this.f6524b = soVar;
                        this.f6525c = map;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6524b.c("onGcacheInfoEvent", this.f6525c);
                    }
                });
            }
        }
    }

    public final void j(int i) {
        this.m += i;
    }

    public final void k(boolean z) {
        if (this.h != null) {
            for (int i = 0; i < 2; i++) {
                aj2 aj2Var = this.f;
                boolean z2 = !z;
                if (aj2Var.f3506c.get(i) != z2) {
                    aj2Var.f3506c.put(i, z2);
                    dj2 dj2Var = aj2Var.f3504a;
                    if (dj2Var != null) {
                        ((ld2) dj2Var).f.sendEmptyMessage(10);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    public final ei2 l(Uri uri, final String str) {
        ij2 ij2Var;
        ij2 ij2Var2;
        kf2 kf2Var;
        if (!this.j || this.i.limit() <= 0) {
            o2<Boolean> o2Var = w2.f1;
            ct2 ct2Var = ct2.j;
            final boolean z = true;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                if (!((Boolean) ct2Var.f.a(w2.d1)).booleanValue()) {
                    if (this.g.i) {
                        z = false;
                    }
                }
            } else if (this.g.i) {
                z = false;
            }
            ro roVar = this.g;
            final ij2 ij2Var3 = roVar.h > 0 ? new ij2(this, str, z) { // from class: c.d.b.a.e.a.qp

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final yp f6926a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f6927b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final boolean f6928c;

                {
                    this.f6926a = this;
                    this.f6927b = str;
                    this.f6928c = z;
                }

                @Override // c.d.b.a.e.a.ij2
                public final jj2 zza() {
                    yp ypVar = this.f6926a;
                    String str2 = this.f6927b;
                    boolean z2 = this.f6928c;
                    Objects.requireNonNull(ypVar);
                    yp ypVar2 = true != z2 ? null : ypVar;
                    ro roVar2 = ypVar.g;
                    kp kpVar = new kp(str2, ypVar2, roVar2.f7143d, roVar2.f7144e, roVar2.h);
                    ypVar.t.add(new WeakReference<>(kpVar));
                    return kpVar;
                }
            } : new ij2(this, str, z) { // from class: c.d.b.a.e.a.rp

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final yp f7146a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f7147b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final boolean f7148c;

                {
                    this.f7146a = this;
                    this.f7147b = str;
                    this.f7148c = z;
                }

                @Override // c.d.b.a.e.a.ij2
                public final jj2 zza() {
                    yp ypVar = this.f7146a;
                    String str2 = this.f7147b;
                    boolean z2 = this.f7148c;
                    Objects.requireNonNull(ypVar);
                    yp ypVar2 = true != z2 ? null : ypVar;
                    ro roVar2 = ypVar.g;
                    return new nj2(str2, ypVar2, roVar2.f7143d, roVar2.f7144e);
                }
            };
            if (roVar.i) {
                ij2Var3 = new ij2(this, ij2Var3) { // from class: c.d.b.a.e.a.sp

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final yp f7340a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ij2 f7341b;

                    {
                        this.f7340a = this;
                        this.f7341b = ij2Var3;
                    }

                    @Override // c.d.b.a.e.a.ij2
                    public final jj2 zza() {
                        yp ypVar = this.f7340a;
                        return new mp(ypVar.f8603b, this.f7341b.zza(), ypVar.p, ypVar.q, ypVar, new wp(ypVar));
                    }
                };
            }
            ByteBuffer byteBuffer = this.i;
            if (byteBuffer == null || byteBuffer.limit() <= 0) {
                ij2Var = ij2Var3;
            } else {
                final byte[] bArr = new byte[this.i.limit()];
                this.i.get(bArr);
                ij2Var2 = new ij2(ij2Var3, bArr) { // from class: c.d.b.a.e.a.tp

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final ij2 f7549a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final byte[] f7550b;

                    {
                        this.f7549a = ij2Var3;
                        this.f7550b = bArr;
                    }

                    @Override // c.d.b.a.e.a.ij2
                    public final jj2 zza() {
                        ij2 ij2Var4 = this.f7549a;
                        byte[] bArr2 = this.f7550b;
                        return new zp(new hj2(bArr2), bArr2.length, ij2Var4.zza());
                    }
                };
            }
            if (((Boolean) ct2.j.f.a(w2.k)).booleanValue()) {
                kf2Var = up.f7767a;
            } else {
                kf2Var = vp.f7990a;
            }
            kf2 kf2Var2 = kf2Var;
            ro roVar2 = this.g;
            return new ai2(uri, ij2Var, kf2Var2, roVar2.j, c.d.b.a.a.v.b.g1.i, this, roVar2.f);
        }
        final byte[] bArr2 = new byte[this.i.limit()];
        this.i.get(bArr2);
        ij2Var2 = new ij2(bArr2) { // from class: c.d.b.a.e.a.pp

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final byte[] f6731a;

            {
                this.f6731a = bArr2;
            }

            @Override // c.d.b.a.e.a.ij2
            public final jj2 zza() {
                return new hj2(this.f6731a);
            }
        };
        ij2Var = ij2Var2;
        if (((Boolean) ct2.j.f.a(w2.k)).booleanValue()) {
            kf2Var = up.f7767a;
        } else {
            kf2Var = vp.f7990a;
        }
        kf2 kf2Var3 = kf2Var;
        ro roVar3 = this.g;
        return new ai2(uri, ij2Var, kf2Var3, roVar3.j, c.d.b.a.a.v.b.g1.i, this, roVar3.f);
    }

    @Override // c.d.b.a.e.a.dd2
    public final void l0(boolean z) {
    }

    public final boolean m() {
        return this.s != null && this.s.m;
    }

    public final void n(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z) {
        ei2 ii2Var;
        if (this.h == null) {
            return;
        }
        this.i = byteBuffer;
        this.j = z;
        int length = uriArr.length;
        if (length == 1) {
            ii2Var = l(uriArr[0], str);
        } else {
            ei2[] ei2VarArr = new ei2[length];
            for (int i = 0; i < uriArr.length; i++) {
                ei2VarArr[i] = l(uriArr[i], str);
            }
            ii2Var = new ii2(ei2VarArr);
        }
        gd2 gd2Var = this.h;
        if (!gd2Var.o.f() || gd2Var.p != null) {
            gd2Var.o = xd2.f8348a;
            gd2Var.p = null;
            Iterator<dd2> it = gd2Var.f.iterator();
            while (it.hasNext()) {
                it.next().b(gd2Var.o, gd2Var.p);
            }
        }
        if (gd2Var.i) {
            gd2Var.i = false;
            gd2Var.q = ri2.f7102d;
            gd2Var.r = gd2Var.f4748c;
            Objects.requireNonNull(gd2Var.f4747b);
            Iterator<dd2> it2 = gd2Var.f.iterator();
            while (it2.hasNext()) {
                it2.next().c(gd2Var.q, gd2Var.r);
            }
        }
        gd2Var.m++;
        gd2Var.f4750e.f.obtainMessage(0, 1, 0, ii2Var).sendToTarget();
        v++;
    }

    public final void o() {
        gd2 gd2Var = this.h;
        if (gd2Var != null) {
            gd2Var.f.remove(this);
            gd2 gd2Var2 = this.h;
            ld2 ld2Var = gd2Var2.f4750e;
            synchronized (ld2Var) {
                if (!ld2Var.r) {
                    ld2Var.f.sendEmptyMessage(6);
                    while (!ld2Var.r) {
                        try {
                            ld2Var.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    ld2Var.g.quit();
                }
            }
            gd2Var2.f4749d.removeCallbacksAndMessages(null);
            this.h = null;
            v--;
        }
    }

    public final long p() {
        if (m() && this.s.n) {
            return Math.min(this.m, this.s.p);
        }
        return 0L;
    }

    public final long q() {
        if (m()) {
            final mp mpVar = this.s;
            if (mpVar.k == null) {
                return -1L;
            }
            if (mpVar.r.get() == -1) {
                synchronized (mpVar) {
                    if (mpVar.q == null) {
                        mpVar.q = zm.f8791a.d(new Callable(mpVar) { // from class: c.d.b.a.e.a.lp

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final mp f5901a;

                            {
                                this.f5901a = mpVar;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                long j;
                                mp mpVar2 = this.f5901a;
                                Objects.requireNonNull(mpVar2);
                                fn2 fn2Var = c.d.b.a.a.v.u.B.i;
                                jn2 jn2Var = mpVar2.k;
                                synchronized (fn2Var.f4604b) {
                                    j = -2;
                                    if (fn2Var.f4607e != null && fn2Var.f4605c.p()) {
                                        try {
                                            ln2 ln2Var = fn2Var.f4607e;
                                            Parcel parcelX = ln2Var.X();
                                            vc2.b(parcelX, jn2Var);
                                            Parcel parcelH0 = ln2Var.h0(3, parcelX);
                                            long j2 = parcelH0.readLong();
                                            parcelH0.recycle();
                                            j = j2;
                                        } catch (RemoteException e2) {
                                            b.v.c.p1("Unable to call into cache service.", e2);
                                        }
                                    }
                                }
                                return Long.valueOf(j);
                            }
                        });
                    }
                }
                if (!mpVar.q.isDone()) {
                    return -1L;
                }
                try {
                    mpVar.r.compareAndSet(-1L, mpVar.q.get().longValue());
                } catch (InterruptedException | ExecutionException unused) {
                    return -1L;
                }
            }
            return mpVar.r.get();
        }
        while (!this.r.isEmpty()) {
            long j = this.o;
            Map<String, List<String>> mapC = this.r.remove(0).c();
            long j2 = 0;
            if (mapC != null) {
                for (Map.Entry<String, List<String>> entry : mapC.entrySet()) {
                    if (entry != null) {
                        try {
                            if (entry.getKey() != null) {
                                String key = entry.getKey();
                                boolean z = true;
                                if (key != "content-length") {
                                    if (14 != key.length()) {
                                        z = false;
                                        break;
                                    }
                                    for (int i = 0; i < 14; i++) {
                                        char cCharAt = "content-length".charAt(i);
                                        char cCharAt2 = key.charAt(i);
                                        if (cCharAt != cCharAt2) {
                                            char c2 = (char) ((cCharAt | ' ') - 97);
                                            if (c2 < 26 && c2 == ((char) ((cCharAt2 | ' ') - 97))) {
                                            }
                                            z = false;
                                            break;
                                        }
                                    }
                                }
                                if (z && entry.getValue() != null && entry.getValue().get(0) != null) {
                                    j2 = Long.parseLong(entry.getValue().get(0));
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } catch (NumberFormatException unused2) {
                            continue;
                        }
                    }
                }
            }
            this.o = j + j2;
        }
        return this.o;
    }
}
