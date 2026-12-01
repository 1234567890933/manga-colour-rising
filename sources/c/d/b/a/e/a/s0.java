package c.d.b.a.e.a;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class s0<T> implements Comparable<s0<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final da f7183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7186e;
    public final Object f;
    public final e4 g;
    public Integer h;
    public f3 i;
    public boolean j;
    public of2 k;
    public ac l;
    public final bk2 m;

    public s0(int i, String str, e4 e4Var) {
        Uri uri;
        String host;
        this.f7183b = da.f4064c ? new da() : null;
        this.f = new Object();
        int iHashCode = 0;
        this.j = false;
        this.k = null;
        this.f7184c = i;
        this.f7185d = str;
        this.g = e4Var;
        this.m = new bk2();
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.f7186e = iHashCode;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.h.intValue() - ((s0) obj).h.intValue();
    }

    public final void d(String str) {
        if (da.f4064c) {
            this.f7183b.a(str, Thread.currentThread().getId());
        }
    }

    public final void f(String str) {
        f3 f3Var = this.i;
        if (f3Var != null) {
            synchronized (f3Var.f4465b) {
                f3Var.f4465b.remove(this);
            }
            synchronized (f3Var.i) {
                Iterator<g2> it = f3Var.i.iterator();
                while (it.hasNext()) {
                    it.next().zza();
                }
            }
            f3Var.c(this, 5);
        }
        if (da.f4064c) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new a(this, str, id));
            } else {
                this.f7183b.a(str, id);
                this.f7183b.b(toString());
            }
        }
    }

    public final void g(int i) {
        f3 f3Var = this.i;
        if (f3Var != null) {
            f3Var.c(this, i);
        }
    }

    public final String j() {
        String str = this.f7185d;
        if (this.f7184c == 0) {
            return str;
        }
        String string = Integer.toString(1);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 1 + String.valueOf(str).length());
        sb.append(string);
        sb.append('-');
        sb.append(str);
        return sb.toString();
    }

    public final boolean k() {
        synchronized (this.f) {
        }
        return false;
    }

    public Map<String, String> l() {
        return Collections.emptyMap();
    }

    public byte[] m() {
        return null;
    }

    public final void n() {
        synchronized (this.f) {
            this.j = true;
        }
    }

    public final boolean o() {
        boolean z;
        synchronized (this.f) {
            z = this.j;
        }
        return z;
    }

    public abstract a6<T> p(kr2 kr2Var);

    public abstract void q(T t);

    public final void r(a6<?> a6Var) {
        ac acVar;
        List<s0<?>> listRemove;
        synchronized (this.f) {
            acVar = this.l;
        }
        if (acVar != null) {
            of2 of2Var = a6Var.f3419b;
            if (of2Var != null) {
                if (!(of2Var.f6475e < System.currentTimeMillis())) {
                    String strJ = j();
                    synchronized (acVar) {
                        listRemove = acVar.f3451a.remove(strJ);
                    }
                    if (listRemove != null) {
                        if (bb.f3669a) {
                            bb.a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), strJ);
                        }
                        Iterator<s0<?>> it = listRemove.iterator();
                        while (it.hasNext()) {
                            acVar.f3454d.a(it.next(), a6Var, null);
                        }
                        return;
                    }
                    return;
                }
            }
            acVar.a(this);
        }
    }

    public final void s() {
        ac acVar;
        synchronized (this.f) {
            acVar = this.l;
        }
        if (acVar != null) {
            acVar.a(this);
        }
    }

    public final String toString() {
        String strValueOf = String.valueOf(Integer.toHexString(this.f7186e));
        String strConcat = strValueOf.length() != 0 ? "0x".concat(strValueOf) : new String("0x");
        k();
        String str = this.f7185d;
        String strValueOf2 = String.valueOf(this.h);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7 + String.valueOf(strConcat).length() + 6 + strValueOf2.length());
        c.a.a.a.a.k(sb, "[ ] ", str, " ", strConcat);
        return c.a.a.a.a.f(sb, " NORMAL ", strValueOf2);
    }
}
