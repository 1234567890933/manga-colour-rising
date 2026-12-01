package c.d.b.a.e.a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import c.d.b.a.e.a.vh2;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"HandlerLeak"})
public final class sj2<T extends vh2> extends Handler implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f7303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yh2<T> f7304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7306e;
    public IOException f;
    public int g;
    public volatile Thread h;
    public volatile boolean i;
    public final /* synthetic */ uj2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj2(uj2 uj2Var, Looper looper, T t, yh2<T> yh2Var, int i, long j) {
        super(looper);
        this.j = uj2Var;
        this.f7303b = t;
        this.f7304c = yh2Var;
        this.f7305d = i;
        this.f7306e = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(long j) {
        wh1.h1(this.j.f7715b == null);
        uj2 uj2Var = this.j;
        uj2Var.f7715b = this;
        if (j > 0) {
            sendEmptyMessageDelayed(0, j);
        } else {
            this.f = null;
            uj2Var.f7714a.execute(this);
        }
    }

    public final void b(boolean z) {
        this.i = z;
        this.f = null;
        if (hasMessages(0)) {
            removeMessages(0);
            if (!z) {
                sendEmptyMessage(1);
                return;
            }
        } else {
            this.f7303b.f = true;
            if (this.h != null) {
                this.h.interrupt();
            }
            if (!z) {
                return;
            }
        }
        this.j.f7715b = null;
        SystemClock.elapsedRealtime();
        this.f7304c.r(this.f7303b, true);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        pf2 pf2Var;
        if (this.i) {
            return;
        }
        int i = message.what;
        if (i == 0) {
            this.f = null;
            uj2 uj2Var = this.j;
            uj2Var.f7714a.execute(uj2Var.f7715b);
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.j.f7715b = null;
        SystemClock.elapsedRealtime();
        char c2 = 0;
        if (this.f7303b.f) {
            this.f7304c.r(this.f7303b, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 1) {
            this.f7304c.r(this.f7303b, false);
            return;
        }
        if (i2 == 2) {
            yh2<T> yh2Var = this.f7304c;
            yh2Var.b(this.f7303b);
            yh2Var.F = true;
            if (yh2Var.x == -9223372036854775807L) {
                long jM = yh2Var.m();
                long j = jM != Long.MIN_VALUE ? 10000 + jM : 0L;
                yh2Var.x = j;
                di2 di2Var = yh2Var.g;
                yh2Var.q.zza();
                di2Var.f(new pi2(j), null);
            }
            yh2Var.p.e(yh2Var);
            return;
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f = iOException;
        yh2<T> yh2Var2 = this.f7304c;
        T t = this.f7303b;
        yh2Var2.b(t);
        Handler handler = yh2Var2.f8563e;
        if (handler != null) {
            handler.post(new uh2(yh2Var2, iOException));
        }
        if (iOException instanceof si2) {
            c2 = 3;
        } else {
            int iL = yh2Var2.l();
            int i3 = yh2Var2.E;
            if (yh2Var2.B == -1 && ((pf2Var = yh2Var2.q) == null || pf2Var.a() == -9223372036854775807L)) {
                yh2Var2.C = 0L;
                yh2Var2.u = yh2Var2.s;
                int size = yh2Var2.o.size();
                for (int i4 = 0; i4 < size; i4++) {
                    yh2Var2.o.valueAt(i4).e(!yh2Var2.s || yh2Var2.y[i4]);
                }
                t.f7944e.f6040a = 0L;
                t.h = 0L;
                t.g = true;
            }
            yh2Var2.E = yh2Var2.l();
            if (iL > i3) {
                c2 = 1;
            }
        }
        if (c2 == 3) {
            this.j.f7716c = this.f;
        } else if (c2 != 2) {
            int i5 = c2 != 1 ? 1 + this.g : 1;
            this.g = i5;
            a(Math.min((i5 - 1) * 1000, 5000));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object e2;
        try {
            this.h = Thread.currentThread();
            if (!this.f7303b.f) {
                String simpleName = this.f7303b.getClass().getSimpleName();
                wh1.U(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                try {
                    this.f7303b.a();
                    wh1.w0();
                } catch (Throwable th) {
                    wh1.w0();
                    throw th;
                }
            }
            if (this.i) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e3) {
            e2 = e3;
            if (this.i) {
                return;
            }
            obtainMessage(3, e2).sendToTarget();
        } catch (Error e4) {
            Log.e("LoadTask", "Unexpected error loading stream", e4);
            if (!this.i) {
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        } catch (InterruptedException unused) {
            wh1.h1(this.f7303b.f);
            if (this.i) {
                return;
            }
            sendEmptyMessage(2);
        } catch (Exception e5) {
            Log.e("LoadTask", "Unexpected exception loading stream", e5);
            if (this.i) {
                return;
            }
            e2 = new tj2(e5);
            obtainMessage(3, e2).sendToTarget();
        } catch (OutOfMemoryError e6) {
            Log.e("LoadTask", "OutOfMemory error loading stream", e6);
            if (this.i) {
                return;
            }
            e2 = new tj2(e6);
            obtainMessage(3, e2).sendToTarget();
        }
    }
}
