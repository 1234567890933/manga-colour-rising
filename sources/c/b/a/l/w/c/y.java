package c.b.a.l.w.c;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class y implements c.b.a.l.q<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f2748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.u.c0.b f2749b;

    public static class a implements m.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w f2750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c.b.a.r.d f2751b;

        public a(w wVar, c.b.a.r.d dVar) {
            this.f2750a = wVar;
            this.f2751b = dVar;
        }

        @Override // c.b.a.l.w.c.m.b
        public void a(c.b.a.l.u.c0.d dVar, Bitmap bitmap) throws IOException {
            IOException iOException = this.f2751b.f2881c;
            if (iOException != null) {
                if (bitmap == null) {
                    throw iOException;
                }
                dVar.e(bitmap);
                throw iOException;
            }
        }

        @Override // c.b.a.l.w.c.m.b
        public void b() {
            w wVar = this.f2750a;
            synchronized (wVar) {
                wVar.f2744d = wVar.f2742b.length;
            }
        }
    }

    public y(m mVar, c.b.a.l.u.c0.b bVar) {
        this.f2748a = mVar;
        this.f2749b = bVar;
    }

    @Override // c.b.a.l.q
    public c.b.a.l.u.w<Bitmap> a(InputStream inputStream, int i, int i2, c.b.a.l.o oVar) {
        boolean z;
        w wVar;
        c.b.a.r.d dVarPoll;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof w) {
            wVar = (w) inputStream2;
            z = false;
        } else {
            z = true;
            wVar = new w(inputStream2, this.f2749b);
        }
        Queue<c.b.a.r.d> queue = c.b.a.r.d.f2879d;
        synchronized (queue) {
            dVarPoll = queue.poll();
        }
        if (dVarPoll == null) {
            dVarPoll = new c.b.a.r.d();
        }
        dVarPoll.f2880b = wVar;
        try {
            return this.f2748a.b(new c.b.a.r.h(dVarPoll), i, i2, oVar, new a(wVar, dVarPoll));
        } finally {
            dVarPoll.a();
            if (z) {
                wVar.c();
            }
        }
    }

    @Override // c.b.a.l.q
    public boolean b(InputStream inputStream, c.b.a.l.o oVar) {
        Objects.requireNonNull(this.f2748a);
        return true;
    }
}
