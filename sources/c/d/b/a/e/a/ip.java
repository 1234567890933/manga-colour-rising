package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public final class ip extends ao implements TextureView.SurfaceTextureListener, xp {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final so f5241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final to f5242e;
    public final boolean f;
    public final ro g;
    public zn h;
    public Surface i;
    public yp j;
    public String k;
    public String[] l;
    public boolean m;
    public int n;
    public qo o;
    public final boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public float u;

    public ip(Context context, to toVar, so soVar, boolean z, boolean z2, ro roVar) {
        super(context);
        this.n = 1;
        this.f = z2;
        this.f5241d = soVar;
        this.f5242e = toVar;
        this.p = z;
        this.g = roVar;
        setSurfaceTextureListener(this);
        toVar.a(this);
    }

    public static String I(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        StringBuilder sb = new StringBuilder(c.a.a.a.a.b(str.length(), 2, String.valueOf(canonicalName).length(), String.valueOf(message).length()));
        c.a.a.a.a.k(sb, str, "/", canonicalName, ":");
        sb.append(message);
        return sb.toString();
    }

    @Override // c.d.b.a.e.a.ao
    public final void A(int i) {
        yp ypVar = this.j;
        if (ypVar != null) {
            np npVar = ypVar.f8604c;
            synchronized (npVar) {
                npVar.f6317e = ((long) i) * 1000;
            }
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final void B(int i) {
        yp ypVar = this.j;
        if (ypVar != null) {
            Iterator<WeakReference<kp>> it = ypVar.t.iterator();
            while (it.hasNext()) {
                kp kpVar = it.next().get();
                if (kpVar != null) {
                    kpVar.o = i;
                    for (Socket socket : kpVar.p) {
                        if (!socket.isClosed()) {
                            try {
                                socket.setReceiveBufferSize(kpVar.o);
                            } catch (SocketException e2) {
                                b.v.c.w1("Failed to update receive buffer size.", e2);
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean C() {
        yp ypVar = this.j;
        return (ypVar == null || ypVar.h == null || this.m) ? false : true;
    }

    public final boolean D() {
        return C() && this.n != 1;
    }

    public final void E() {
        String str;
        String str2;
        if (this.j != null || (str = this.k) == null || this.i == null) {
            return;
        }
        if (str.startsWith("cache:")) {
            qq qqVarA = this.f5241d.A(this.k);
            if (qqVarA instanceof yq) {
                yq yqVar = (yq) qqVarA;
                synchronized (yqVar) {
                    yqVar.i = true;
                    yqVar.notify();
                }
                yp ypVar = yqVar.f8613e;
                ypVar.l = null;
                yqVar.f8613e = null;
                this.j = ypVar;
                if (ypVar.h == null) {
                    str2 = "Precached video player has been released.";
                    b.v.c.t1(str2);
                    return;
                }
            } else {
                if (!(qqVarA instanceof wq)) {
                    String strValueOf = String.valueOf(this.k);
                    b.v.c.t1(strValueOf.length() != 0 ? "Stream cache miss: ".concat(strValueOf) : new String("Stream cache miss: "));
                    return;
                }
                wq wqVar = (wq) qqVarA;
                String strL = L();
                synchronized (wqVar.l) {
                    ByteBuffer byteBuffer = wqVar.j;
                    if (byteBuffer != null && !wqVar.k) {
                        byteBuffer.flip();
                        wqVar.k = true;
                    }
                    wqVar.g = true;
                }
                ByteBuffer byteBuffer2 = wqVar.j;
                boolean z = wqVar.o;
                String str3 = wqVar.f8218e;
                if (str3 == null) {
                    str2 = "Stream cache URL is null.";
                    b.v.c.t1(str2);
                    return;
                } else {
                    yp ypVar2 = new yp(this.f5241d.getContext(), this.g, this.f5241d);
                    this.j = ypVar2;
                    ypVar2.n(new Uri[]{Uri.parse(str3)}, strL, byteBuffer2, z);
                }
            }
        } else {
            this.j = new yp(this.f5241d.getContext(), this.g, this.f5241d);
            String strL2 = L();
            Uri[] uriArr = new Uri[this.l.length];
            int i = 0;
            while (true) {
                String[] strArr = this.l;
                if (i >= strArr.length) {
                    break;
                }
                uriArr[i] = Uri.parse(strArr[i]);
                i++;
            }
            yp ypVar3 = this.j;
            Objects.requireNonNull(ypVar3);
            ypVar3.n(uriArr, strL2, ByteBuffer.allocate(0), false);
        }
        this.j.l = this;
        F(this.i, false);
        gd2 gd2Var = this.j.h;
        if (gd2Var != null) {
            int i2 = gd2Var.k;
            this.n = i2;
            if (i2 == 3) {
                H();
            }
        }
    }

    public final void F(Surface surface, boolean z) {
        yp ypVar = this.j;
        if (ypVar == null) {
            b.v.c.t1("Trying to set surface before player is initialized.");
            return;
        }
        gd2 gd2Var = ypVar.h;
        if (gd2Var == null) {
            return;
        }
        ed2 ed2Var = new ed2(ypVar.f8605d, 1, surface);
        if (z) {
            gd2Var.c(ed2Var);
        } else {
            gd2Var.b(ed2Var);
        }
    }

    public final void G(float f, boolean z) {
        yp ypVar = this.j;
        if (ypVar == null) {
            b.v.c.t1("Trying to set volume before player is initialized.");
            return;
        }
        if (ypVar.h == null) {
            return;
        }
        ed2 ed2Var = new ed2(ypVar.f8606e, 2, Float.valueOf(f));
        if (z) {
            ypVar.h.c(ed2Var);
        } else {
            ypVar.h.b(ed2Var);
        }
    }

    public final void H() {
        if (this.q) {
            return;
        }
        this.q = true;
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this) { // from class: c.d.b.a.e.a.xo

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ip f8406b;

            {
                this.f8406b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zn znVar = this.f8406b.h;
                if (znVar != null) {
                    ((io) znVar).e();
                }
            }
        });
        l();
        this.f5242e.b();
        if (this.r) {
            j();
        }
    }

    public final void J(int i, int i2) {
        float f = i2 > 0 ? i / i2 : 1.0f;
        if (this.u != f) {
            this.u = f;
            requestLayout();
        }
    }

    public final void K() {
        yp ypVar = this.j;
        if (ypVar != null) {
            ypVar.k(false);
        }
    }

    public final String L() {
        return c.d.b.a.a.v.u.B.f3184c.B(this.f5241d.getContext(), this.f5241d.o().f7519b);
    }

    @Override // c.d.b.a.e.a.xp
    public final void a(String str, Exception exc) {
        final String strI = I("onLoadException", exc);
        String strValueOf = String.valueOf(strI);
        b.v.c.t1(strValueOf.length() != 0 ? "ExoPlayerAdapter exception: ".concat(strValueOf) : new String("ExoPlayerAdapter exception: "));
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this, strI) { // from class: c.d.b.a.e.a.yo

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ip f8591b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f8592c;

            {
                this.f8591b = this;
                this.f8592c = strI;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ip ipVar = this.f8591b;
                String str2 = this.f8592c;
                zn znVar = ipVar.h;
                if (znVar != null) {
                    ((io) znVar).c("exception", "what", "ExoPlayerAdapter exception", "extra", str2);
                }
            }
        });
    }

    @Override // c.d.b.a.e.a.xp
    public final void b(String str, Exception exc) {
        final String strI = I(str, exc);
        String strValueOf = String.valueOf(strI);
        b.v.c.t1(strValueOf.length() != 0 ? "ExoPlayerAdapter error: ".concat(strValueOf) : new String("ExoPlayerAdapter error: "));
        this.m = true;
        if (this.g.f7140a) {
            K();
        }
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this, strI) { // from class: c.d.b.a.e.a.ap

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ip f3541b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f3542c;

            {
                this.f3541b = this;
                this.f3542c = strI;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ip ipVar = this.f3541b;
                String str2 = this.f3542c;
                zn znVar = ipVar.h;
                if (znVar != null) {
                    ((io) znVar).h("ExoPlayerAdapter error", str2);
                }
            }
        });
    }

    @Override // c.d.b.a.e.a.xp
    public final void c(final boolean z, final long j) {
        if (this.f5241d != null) {
            zm.f8795e.execute(new Runnable(this, z, j) { // from class: c.d.b.a.e.a.hp

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ip f5048b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final boolean f5049c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final long f5050d;

                {
                    this.f5048b = this;
                    this.f5049c = z;
                    this.f5050d = j;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ip ipVar = this.f5048b;
                    ipVar.f5241d.K0(this.f5049c, this.f5050d);
                }
            });
        }
    }

    @Override // c.d.b.a.e.a.xp
    public final void d(int i, int i2) {
        this.s = i;
        this.t = i2;
        J(i, i2);
    }

    @Override // c.d.b.a.e.a.ao
    public final String e() {
        String str = true != this.p ? "" : " spherical";
        return str.length() != 0 ? "ExoPlayer/3".concat(str) : new String("ExoPlayer/3");
    }

    @Override // c.d.b.a.e.a.xp
    public final void f(int i) {
        if (this.n != i) {
            this.n = i;
            if (i == 3) {
                H();
                return;
            }
            if (i != 4) {
                return;
            }
            if (this.g.f7140a) {
                K();
            }
            this.f5242e.m = false;
            this.f3535c.a();
            c.d.b.a.a.v.b.g1.i.post(new Runnable(this) { // from class: c.d.b.a.e.a.zo

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ip f8804b;

                {
                    this.f8804b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zn znVar = this.f8804b.h;
                    if (znVar != null) {
                        io ioVar = (io) znVar;
                        ioVar.c("ended", new String[0]);
                        ioVar.d();
                    }
                }
            });
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final void g(zn znVar) {
        this.h = znVar;
    }

    @Override // c.d.b.a.e.a.ao
    public final void h(String str) {
        if (str != null) {
            this.k = str;
            this.l = new String[]{str};
            E();
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final void i() {
        if (C()) {
            this.j.h.f4750e.f.sendEmptyMessage(5);
            if (this.j != null) {
                F(null, true);
                yp ypVar = this.j;
                if (ypVar != null) {
                    ypVar.l = null;
                    ypVar.o();
                    this.j = null;
                }
                this.n = 1;
                this.m = false;
                this.q = false;
                this.r = false;
            }
        }
        this.f5242e.m = false;
        this.f3535c.a();
        this.f5242e.c();
    }

    @Override // c.d.b.a.e.a.ao
    public final void j() {
        yp ypVar;
        if (!D()) {
            this.r = true;
            return;
        }
        if (this.g.f7140a && (ypVar = this.j) != null) {
            ypVar.k(true);
        }
        this.j.h.a(true);
        this.f5242e.e();
        wo woVar = this.f3535c;
        woVar.f8204d = true;
        woVar.b();
        this.f3534b.f6098c = true;
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this) { // from class: c.d.b.a.e.a.bp

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ip f3764b;

            {
                this.f3764b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zn znVar = this.f3764b.h;
                if (znVar != null) {
                    ((io) znVar).f();
                }
            }
        });
    }

    @Override // c.d.b.a.e.a.ao
    public final void k() {
        if (D()) {
            if (this.g.f7140a) {
                K();
            }
            this.j.h.a(false);
            this.f5242e.m = false;
            this.f3535c.a();
            c.d.b.a.a.v.b.g1.i.post(new Runnable(this) { // from class: c.d.b.a.e.a.cp

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ip f3955b;

                {
                    this.f3955b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zn znVar = this.f3955b.h;
                    if (znVar != null) {
                        ((io) znVar).g();
                    }
                }
            });
        }
    }

    @Override // c.d.b.a.e.a.ao, c.d.b.a.e.a.vo
    public final void l() {
        wo woVar = this.f3535c;
        G(woVar.f8203c ? woVar.f8205e ? 0.0f : woVar.f : 0.0f, false);
    }

    @Override // c.d.b.a.e.a.ao
    public final int m() {
        if (D()) {
            return (int) this.j.h.d();
        }
        return 0;
    }

    @Override // c.d.b.a.e.a.ao
    public final int n() {
        if (D()) {
            return (int) this.j.h.e();
        }
        return 0;
    }

    @Override // c.d.b.a.e.a.ao
    public final void o(int i) {
        if (D()) {
            gd2 gd2Var = this.j.h;
            long j = i;
            gd2Var.f();
            if (!gd2Var.o.f() && gd2Var.o.a() <= 0) {
                throw new pd2(gd2Var.o);
            }
            gd2Var.l++;
            if (!gd2Var.o.f()) {
                gd2Var.o.g(0, gd2Var.g);
                bd2.b(j);
                int i2 = (gd2Var.o.d(0, gd2Var.h, false).f7906c > (-9223372036854775807L) ? 1 : (gd2Var.o.d(0, gd2Var.h, false).f7906c == (-9223372036854775807L) ? 0 : -1));
            }
            gd2Var.u = j;
            gd2Var.f4750e.f.obtainMessage(3, new jd2(gd2Var.o, bd2.b(j))).sendToTarget();
            Iterator<dd2> it = gd2Var.f.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = this.u;
        if (f != 0.0f && this.o == null) {
            float f2 = measuredWidth;
            float f3 = f2 / measuredHeight;
            if (f > f3) {
                measuredHeight = (int) (f2 / f);
            }
            if (f < f3) {
                measuredWidth = (int) (measuredHeight * f);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        qo qoVar = this.o;
        if (qoVar != null) {
            qoVar.a(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        yp ypVar;
        int i3;
        SurfaceTexture surfaceTexture2;
        if (this.p) {
            qo qoVar = new qo(getContext());
            this.o = qoVar;
            qoVar.n = i;
            qoVar.m = i2;
            qoVar.p = surfaceTexture;
            qoVar.start();
            qo qoVar2 = this.o;
            if (qoVar2.p == null) {
                surfaceTexture2 = null;
            } else {
                try {
                    qoVar2.u.await();
                } catch (InterruptedException unused) {
                }
                surfaceTexture2 = qoVar2.o;
            }
            if (surfaceTexture2 != null) {
                surfaceTexture = surfaceTexture2;
            } else {
                this.o.b();
                this.o = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.i = surface;
        if (this.j == null) {
            E();
        } else {
            F(surface, true);
            if (!this.g.f7140a && (ypVar = this.j) != null) {
                ypVar.k(true);
            }
        }
        int i4 = this.s;
        if (i4 == 0 || (i3 = this.t) == 0) {
            J(i, i2);
        } else {
            J(i4, i3);
        }
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this) { // from class: c.d.b.a.e.a.dp

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ip f4158b;

            {
                this.f4158b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zn znVar = this.f4158b.h;
                if (znVar != null) {
                    io ioVar = (io) znVar;
                    ioVar.f5238e.b();
                    c.d.b.a.a.v.b.g1.i.post(new eo(ioVar));
                }
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        k();
        qo qoVar = this.o;
        if (qoVar != null) {
            qoVar.b();
            this.o = null;
        }
        if (this.j != null) {
            K();
            Surface surface = this.i;
            if (surface != null) {
                surface.release();
            }
            this.i = null;
            F(null, true);
        }
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this) { // from class: c.d.b.a.e.a.fp

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ip f4615b;

            {
                this.f4615b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zn znVar = this.f4615b.h;
                if (znVar != null) {
                    ((io) znVar).i();
                }
            }
        });
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, final int i, final int i2) {
        qo qoVar = this.o;
        if (qoVar != null) {
            qoVar.a(i, i2);
        }
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this, i, i2) { // from class: c.d.b.a.e.a.ep

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ip f4386b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f4387c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final int f4388d;

            {
                this.f4386b = this;
                this.f4387c = i;
                this.f4388d = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ip ipVar = this.f4386b;
                int i3 = this.f4387c;
                int i4 = this.f4388d;
                zn znVar = ipVar.h;
                if (znVar != null) {
                    ((io) znVar).j(i3, i4);
                }
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f5242e.d(this);
        this.f3534b.a(surfaceTexture, this.h);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i) {
        StringBuilder sb = new StringBuilder(57);
        sb.append("AdExoPlayerView3 window visibility changed to ");
        sb.append(i);
        b.v.c.w0(sb.toString());
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this, i) { // from class: c.d.b.a.e.a.gp

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ip f4831b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f4832c;

            {
                this.f4831b = this;
                this.f4832c = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ip ipVar = this.f4831b;
                int i2 = this.f4832c;
                zn znVar = ipVar.h;
                if (znVar != null) {
                    ((io) znVar).onWindowVisibilityChanged(i2);
                }
            }
        });
        super.onWindowVisibilityChanged(i);
    }

    @Override // c.d.b.a.e.a.ao
    public final void p(float f, float f2) {
        qo qoVar = this.o;
        if (qoVar != null) {
            qoVar.c(f, f2);
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final int q() {
        return this.s;
    }

    @Override // c.d.b.a.e.a.ao
    public final int r() {
        return this.t;
    }

    @Override // c.d.b.a.e.a.ao
    public final long s() {
        yp ypVar = this.j;
        if (ypVar == null) {
            return -1L;
        }
        if (ypVar.m()) {
            return 0L;
        }
        return ypVar.m;
    }

    @Override // c.d.b.a.e.a.ao
    public final long t() {
        yp ypVar = this.j;
        if (ypVar != null) {
            return ypVar.p();
        }
        return -1L;
    }

    @Override // c.d.b.a.e.a.ao
    public final long u() {
        yp ypVar = this.j;
        if (ypVar != null) {
            return ypVar.q();
        }
        return -1L;
    }

    @Override // c.d.b.a.e.a.ao
    public final int v() {
        yp ypVar = this.j;
        if (ypVar != null) {
            return ypVar.n;
        }
        return -1;
    }

    @Override // c.d.b.a.e.a.ao
    public final void w(String str, String[] strArr) {
        if (str != null) {
            if (strArr == null) {
                this.k = str;
                this.l = new String[]{str};
                E();
            }
            this.k = str;
            this.l = (String[]) Arrays.copyOf(strArr, strArr.length);
            E();
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final void x(int i) {
        yp ypVar = this.j;
        if (ypVar != null) {
            np npVar = ypVar.f8604c;
            synchronized (npVar) {
                npVar.f6314b = ((long) i) * 1000;
            }
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final void y(int i) {
        yp ypVar = this.j;
        if (ypVar != null) {
            np npVar = ypVar.f8604c;
            synchronized (npVar) {
                npVar.f6315c = ((long) i) * 1000;
            }
        }
    }

    @Override // c.d.b.a.e.a.ao
    public final void z(int i) {
        yp ypVar = this.j;
        if (ypVar != null) {
            np npVar = ypVar.f8604c;
            synchronized (npVar) {
                npVar.f6316d = ((long) i) * 1000;
            }
        }
    }
}
