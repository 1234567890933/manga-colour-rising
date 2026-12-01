package c.d.b.b.z;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static p f10329e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10330a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f10331b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f10332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f10333d;

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            p pVar = p.this;
            c cVar = (c) message.obj;
            synchronized (pVar.f10330a) {
                if (pVar.f10332c == cVar || pVar.f10333d == cVar) {
                    pVar.a(cVar, 2);
                }
            }
            return true;
        }
    }

    public interface b {
        void a();

        void b(int i);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<b> f10335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10337c;

        public c(int i, b bVar) {
            this.f10335a = new WeakReference<>(bVar);
            this.f10336b = i;
        }
    }

    public static p b() {
        if (f10329e == null) {
            f10329e = new p();
        }
        return f10329e;
    }

    public final boolean a(c cVar, int i) {
        b bVar = cVar.f10335a.get();
        if (bVar == null) {
            return false;
        }
        this.f10331b.removeCallbacksAndMessages(cVar);
        bVar.b(i);
        return true;
    }

    public final boolean c(b bVar) {
        c cVar = this.f10332c;
        if (cVar != null) {
            if (bVar != null && cVar.f10335a.get() == bVar) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(b bVar) {
        c cVar = this.f10333d;
        if (cVar != null) {
            if (bVar != null && cVar.f10335a.get() == bVar) {
                return true;
            }
        }
        return false;
    }

    public void e(b bVar) {
        synchronized (this.f10330a) {
            if (c(bVar)) {
                c cVar = this.f10332c;
                if (!cVar.f10337c) {
                    cVar.f10337c = true;
                    this.f10331b.removeCallbacksAndMessages(cVar);
                }
            }
        }
    }

    public void f(b bVar) {
        synchronized (this.f10330a) {
            if (c(bVar)) {
                c cVar = this.f10332c;
                if (cVar.f10337c) {
                    cVar.f10337c = false;
                    g(cVar);
                }
            }
        }
    }

    public final void g(c cVar) {
        int i = cVar.f10336b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        this.f10331b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f10331b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i);
    }

    public final void h() {
        c cVar = this.f10333d;
        if (cVar != null) {
            this.f10332c = cVar;
            this.f10333d = null;
            b bVar = cVar.f10335a.get();
            if (bVar != null) {
                bVar.a();
            } else {
                this.f10332c = null;
            }
        }
    }
}
