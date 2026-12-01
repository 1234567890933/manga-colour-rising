package c.d.b.a.f.b;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, Long> f9271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, Integer> f9272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9273d;

    public a(w4 w4Var) {
        super(w4Var);
        this.f9272c = new b.f.a();
        this.f9271b = new b.f.a();
    }

    public final void t(long j) {
        k7 k7VarW = q().w(false);
        for (String str : this.f9271b.keySet()) {
            w(str, j - this.f9271b.get(str).longValue(), k7VarW);
        }
        if (!this.f9271b.isEmpty()) {
            u(j - this.f9273d, k7VarW);
        }
        x(j);
    }

    public final void u(long j, k7 k7Var) {
        if (k7Var == null) {
            l().n.a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            l().n.b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        j7.A(k7Var, bundle, true);
        i().H("am", "_xa", bundle);
    }

    public final void v(String str, long j) {
        if (str == null || str.length() == 0) {
            l().f.a("Ad unit id must be a non-empty string");
        } else {
            n().v(new a1(this, str, j));
        }
    }

    public final void w(String str, long j, k7 k7Var) {
        if (k7Var == null) {
            l().n.a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            l().n.b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        j7.A(k7Var, bundle, true);
        i().H("am", "_xu", bundle);
    }

    public final void x(long j) {
        Iterator<String> it = this.f9271b.keySet().iterator();
        while (it.hasNext()) {
            this.f9271b.put(it.next(), Long.valueOf(j));
        }
        if (this.f9271b.isEmpty()) {
            return;
        }
        this.f9273d = j;
    }

    public final void y(String str, long j) {
        if (str == null || str.length() == 0) {
            l().f.a("Ad unit id must be a non-empty string");
        } else {
            n().v(new z(this, str, j));
        }
    }
}
