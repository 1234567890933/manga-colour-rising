package c.b.a.l.w.g;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import c.b.a.l.s;
import c.b.a.l.u.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.k.a f2776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<b> f2778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.b.a.h f2779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.b.a.l.u.c0.d f2780e;
    public boolean f;
    public boolean g;
    public c.b.a.g<Bitmap> h;
    public a i;
    public boolean j;
    public a k;
    public Bitmap l;
    public s<Bitmap> m;
    public a n;
    public int o;
    public int p;
    public int q;

    public static class a extends c.b.a.p.h.c<Bitmap> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Handler f2781e;
        public final int f;
        public final long g;
        public Bitmap h;

        public a(Handler handler, int i, long j) {
            this.f2781e = handler;
            this.f = i;
            this.g = j;
        }

        @Override // c.b.a.p.h.h
        public void b(Object obj, c.b.a.p.i.b bVar) {
            this.h = (Bitmap) obj;
            this.f2781e.sendMessageAtTime(this.f2781e.obtainMessage(1, this), this.g);
        }

        @Override // c.b.a.p.h.h
        public void g(Drawable drawable) {
            this.h = null;
        }
    }

    public interface b {
        void a();
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                g.this.b((a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            g.this.f2779d.m((a) message.obj);
            return false;
        }
    }

    public g(c.b.a.b bVar, c.b.a.k.a aVar, int i, int i2, s<Bitmap> sVar, Bitmap bitmap) {
        c.b.a.l.u.c0.d dVar = bVar.f2249b;
        c.b.a.h hVarD = c.b.a.b.d(bVar.f2251d.getBaseContext());
        c.b.a.g<Bitmap> gVarP = c.b.a.b.d(bVar.f2251d.getBaseContext()).k().a(c.b.a.p.e.p(k.f2510a).o(true).l(true).g(i, i2));
        this.f2778c = new ArrayList();
        this.f2779d = hVarD;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.f2780e = dVar;
        this.f2777b = handler;
        this.h = gVarP;
        this.f2776a = aVar;
        c(sVar, bitmap);
    }

    public final void a() {
        if (!this.f || this.g) {
            return;
        }
        a aVar = this.n;
        if (aVar != null) {
            this.n = null;
            b(aVar);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f2776a.e());
        this.f2776a.c();
        this.k = new a(this.f2777b, this.f2776a.a(), jUptimeMillis);
        c.b.a.g<Bitmap> gVarP = this.h.a(new c.b.a.p.e().k(new c.b.a.q.d(Double.valueOf(Math.random()))));
        gVarP.G = this.f2776a;
        gVarP.J = true;
        gVarP.r(this.k, null, gVarP, c.b.a.r.e.f2882a);
    }

    public void b(a aVar) {
        this.g = false;
        if (this.j) {
            this.f2777b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f) {
            this.n = aVar;
            return;
        }
        if (aVar.h != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.f2780e.e(bitmap);
                this.l = null;
            }
            a aVar2 = this.i;
            this.i = aVar;
            int size = this.f2778c.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    this.f2778c.get(size).a();
                }
            }
            if (aVar2 != null) {
                this.f2777b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        a();
    }

    public void c(s<Bitmap> sVar, Bitmap bitmap) {
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.m = sVar;
        Objects.requireNonNull(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.h = this.h.a(new c.b.a.p.e().m(sVar, true));
        this.o = c.b.a.r.j.d(bitmap);
        this.p = bitmap.getWidth();
        this.q = bitmap.getHeight();
    }
}
