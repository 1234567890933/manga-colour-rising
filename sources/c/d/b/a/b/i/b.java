package c.d.b.a.b.i;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends IInterface> {
    public static final c.d.b.a.b.c[] v = new c.d.b.a.b.c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h0 f3289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f3291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.d.b.a.b.d f3292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f3293e;
    public final Object f;
    public final Object g;

    @GuardedBy("mServiceBrokerLock")
    public h h;

    @RecentlyNonNull
    public c i;

    @GuardedBy("mLock")
    public T j;
    public final ArrayList<u<?>> k;

    @GuardedBy("mLock")
    public w l;

    @GuardedBy("mLock")
    public int m;
    public final a n;
    public final InterfaceC0081b o;
    public final int p;
    public final String q;
    public c.d.b.a.b.b r;
    public boolean s;
    public volatile z t;

    @RecentlyNonNull
    public AtomicInteger u;

    public interface a {
        void a(int i);

        void c(Bundle bundle);
    }

    /* JADX INFO: renamed from: c.d.b.a.b.i.b$b, reason: collision with other inner class name */
    public interface InterfaceC0081b {
        void b(@RecentlyNonNull c.d.b.a.b.b bVar);
    }

    public interface c {
    }

    public class d implements c {
        public d() {
        }

        public final void a(@RecentlyNonNull c.d.b.a.b.b bVar) {
            if (!(bVar.f3256c == 0)) {
                InterfaceC0081b interfaceC0081b = b.this.o;
                if (interfaceC0081b != null) {
                    interfaceC0081b.b(bVar);
                    return;
                }
                return;
            }
            b bVar2 = b.this;
            Objects.requireNonNull(bVar2);
            Set setEmptySet = Collections.emptySet();
            Bundle bundle = new Bundle();
            c.d.b.a.b.i.d dVar = new c.d.b.a.b.i.d(bVar2.p, null);
            dVar.f3302e = bVar2.f3290b.getPackageName();
            dVar.h = bundle;
            if (setEmptySet != null) {
                dVar.g = (Scope[]) setEmptySet.toArray(new Scope[setEmptySet.size()]);
            }
            dVar.j = b.v;
            dVar.k = bVar2.d();
            try {
                synchronized (bVar2.g) {
                    try {
                        h hVar = bVar2.h;
                        if (hVar != null) {
                            hVar.G1(new v(bVar2, bVar2.u.get()), dVar);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (DeadObjectException e2) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
                Handler handler = bVar2.f3293e;
                handler.sendMessage(handler.obtainMessage(6, bVar2.u.get(), 3));
            } catch (RemoteException e3) {
                e = e3;
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                int i = bVar2.u.get();
                Handler handler2 = bVar2.f3293e;
                handler2.sendMessage(handler2.obtainMessage(1, i, -1, new x(bVar2, 8, null, null)));
            } catch (SecurityException e4) {
                throw e4;
            } catch (RuntimeException e5) {
                e = e5;
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                int i2 = bVar2.u.get();
                Handler handler3 = bVar2.f3293e;
                handler3.sendMessage(handler3.obtainMessage(1, i2, -1, new x(bVar2, 8, null, null)));
            }
        }
    }

    public b(@RecentlyNonNull Context context, @RecentlyNonNull Looper looper, int i, a aVar, InterfaceC0081b interfaceC0081b, String str) {
        synchronized (e.f3308a) {
            if (e.f3309b == null) {
                e.f3309b = new g0(context.getApplicationContext());
            }
        }
        e eVar = e.f3309b;
        c.d.b.a.b.d dVar = c.d.b.a.b.d.f3267b;
        Objects.requireNonNull(aVar, "null reference");
        Objects.requireNonNull(interfaceC0081b, "null reference");
        this.f = new Object();
        this.g = new Object();
        this.k = new ArrayList<>();
        this.m = 1;
        this.r = null;
        this.s = false;
        this.t = null;
        this.u = new AtomicInteger(0);
        b.v.c.h(context, "Context must not be null");
        this.f3290b = context;
        b.v.c.h(looper, "Looper must not be null");
        b.v.c.h(eVar, "Supervisor must not be null");
        this.f3291c = eVar;
        b.v.c.h(dVar, "API availability must not be null");
        this.f3292d = dVar;
        this.f3293e = new t(this, looper);
        this.p = i;
        this.n = aVar;
        this.o = interfaceC0081b;
        this.q = null;
    }

    public static /* synthetic */ void l(b bVar, int i) {
        int i2;
        int i3;
        synchronized (bVar.f) {
            i2 = bVar.m;
        }
        if (i2 == 3) {
            bVar.s = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = bVar.f3293e;
        handler.sendMessage(handler.obtainMessage(i3, bVar.u.get(), 16));
    }

    public static /* synthetic */ boolean m(b bVar) {
        if (bVar.s || TextUtils.isEmpty(bVar.g()) || TextUtils.isEmpty(null)) {
            return false;
        }
        try {
            Class.forName(bVar.g());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean n(b bVar, int i, int i2, IInterface iInterface) {
        synchronized (bVar.f) {
            if (bVar.m != i) {
                return false;
            }
            bVar.o(i2, iInterface);
            return true;
        }
    }

    public void a() {
        int iB = this.f3292d.b(this.f3290b, e());
        if (iB == 0) {
            d dVar = new d();
            b.v.c.h(dVar, "Connection progress callbacks cannot be null.");
            this.i = dVar;
            o(2, null);
            return;
        }
        o(1, null);
        d dVar2 = new d();
        b.v.c.h(dVar2, "Connection progress callbacks cannot be null.");
        this.i = dVar2;
        Handler handler = this.f3293e;
        handler.sendMessage(handler.obtainMessage(3, this.u.get(), iB, null));
    }

    @RecentlyNullable
    public abstract T b(@RecentlyNonNull IBinder iBinder);

    public void c() {
        this.u.incrementAndGet();
        synchronized (this.k) {
            int size = this.k.size();
            for (int i = 0; i < size; i++) {
                u<?> uVar = this.k.get(i);
                synchronized (uVar) {
                    uVar.f3336a = null;
                }
            }
            this.k.clear();
        }
        synchronized (this.g) {
            this.h = null;
        }
        o(1, null);
    }

    @RecentlyNonNull
    public c.d.b.a.b.c[] d() {
        return v;
    }

    public int e() {
        return c.d.b.a.b.d.f3266a;
    }

    @RecentlyNonNull
    public final T f() {
        T t;
        synchronized (this.f) {
            try {
                if (this.m == 5) {
                    throw new DeadObjectException();
                }
                if (!i()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                t = this.j;
                b.v.c.h(t, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    public abstract String g();

    public abstract String h();

    public boolean i() {
        boolean z;
        synchronized (this.f) {
            z = this.m == 4;
        }
        return z;
    }

    public boolean j() {
        boolean z;
        synchronized (this.f) {
            int i = this.m;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    @RecentlyNonNull
    public final String k() {
        String str = this.q;
        return str == null ? this.f3290b.getClass().getName() : str;
    }

    public final void o(int i, T t) {
        h0 h0Var;
        b.v.c.b((i == 4) == (t != null));
        synchronized (this.f) {
            this.m = i;
            this.j = t;
            if (i == 1) {
                w wVar = this.l;
                if (wVar != null) {
                    e eVar = this.f3291c;
                    String str = this.f3289a.f3320a;
                    Objects.requireNonNull(str, "null reference");
                    Objects.requireNonNull(this.f3289a);
                    String strK = k();
                    Objects.requireNonNull(this.f3289a);
                    eVar.a(str, "com.google.android.gms", 4225, wVar, strK, false);
                    this.l = null;
                }
            } else if (i == 2 || i == 3) {
                w wVar2 = this.l;
                if (wVar2 != null && (h0Var = this.f3289a) != null) {
                    String str2 = h0Var.f3320a;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                    sb.append("Calling connect() while still connected, missing disconnect() for ");
                    sb.append(str2);
                    sb.append(" on ");
                    sb.append("com.google.android.gms");
                    Log.e("GmsClient", sb.toString());
                    e eVar2 = this.f3291c;
                    String str3 = this.f3289a.f3320a;
                    Objects.requireNonNull(str3, "null reference");
                    Objects.requireNonNull(this.f3289a);
                    String strK2 = k();
                    Objects.requireNonNull(this.f3289a);
                    eVar2.a(str3, "com.google.android.gms", 4225, wVar2, strK2, false);
                    this.u.incrementAndGet();
                }
                w wVar3 = new w(this, this.u.get());
                this.l = wVar3;
                String strH = h();
                Object obj = e.f3308a;
                this.f3289a = new h0("com.google.android.gms", strH, 4225, false);
                e eVar3 = this.f3291c;
                Objects.requireNonNull(strH, "null reference");
                Objects.requireNonNull(this.f3289a);
                String strK3 = k();
                Objects.requireNonNull(this.f3289a);
                if (!eVar3.b(new d0(strH, "com.google.android.gms", 4225, false), wVar3, strK3)) {
                    String str4 = this.f3289a.f3320a;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 34 + "com.google.android.gms".length());
                    sb2.append("unable to connect to service: ");
                    sb2.append(str4);
                    sb2.append(" on ");
                    sb2.append("com.google.android.gms");
                    Log.e("GmsClient", sb2.toString());
                    int i2 = this.u.get();
                    Handler handler = this.f3293e;
                    handler.sendMessage(handler.obtainMessage(7, i2, -1, new y(this, 16)));
                }
            } else if (i == 4) {
                Objects.requireNonNull(t, "null reference");
                System.currentTimeMillis();
            }
        }
    }
}
