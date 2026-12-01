package c.d.b.a.e.a;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f4464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<s0<?>> f4465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityBlockingQueue<s0<?>> f4466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PriorityBlockingQueue<s0<?>> f4467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kg2 f4468e;
    public final oo2 f;
    public final mp2[] g;
    public ji2 h;
    public final List<g2> i;
    public final List<n1> j;
    public final um2 k;

    public f3(kg2 kg2Var, oo2 oo2Var, int i) {
        um2 um2Var = new um2(new Handler(Looper.getMainLooper()));
        this.f4464a = new AtomicInteger();
        this.f4465b = new HashSet();
        this.f4466c = new PriorityBlockingQueue<>();
        this.f4467d = new PriorityBlockingQueue<>();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.f4468e = kg2Var;
        this.f = oo2Var;
        this.g = new mp2[4];
        this.k = um2Var;
    }

    public final void a() {
        ji2 ji2Var = this.h;
        if (ji2Var != null) {
            ji2Var.f5419e = true;
            ji2Var.interrupt();
        }
        mp2[] mp2VarArr = this.g;
        for (int i = 0; i < 4; i++) {
            mp2 mp2Var = mp2VarArr[i];
            if (mp2Var != null) {
                mp2Var.f6120e = true;
                mp2Var.interrupt();
            }
        }
        ji2 ji2Var2 = new ji2(this.f4466c, this.f4467d, this.f4468e, this.k);
        this.h = ji2Var2;
        ji2Var2.start();
        for (int i2 = 0; i2 < 4; i2++) {
            mp2 mp2Var2 = new mp2(this.f4467d, this.f, this.f4468e, this.k);
            this.g[i2] = mp2Var2;
            mp2Var2.start();
        }
    }

    public final <T> s0<T> b(s0<T> s0Var) {
        s0Var.i = this;
        synchronized (this.f4465b) {
            this.f4465b.add(s0Var);
        }
        s0Var.h = Integer.valueOf(this.f4464a.incrementAndGet());
        s0Var.d("add-to-queue");
        c(s0Var, 0);
        this.f4466c.add(s0Var);
        return s0Var;
    }

    public final void c(s0<?> s0Var, int i) {
        synchronized (this.j) {
            Iterator<n1> it = this.j.iterator();
            while (it.hasNext()) {
                it.next().zza();
            }
        }
    }
}
