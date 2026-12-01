package c.d.b.a.e.a;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class r80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<la0<i60>> f7026a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<la0<j70>> f7027b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<la0<tr2>> f7028c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<la0<r40>> f7029d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set<la0<k50>> f7030e = new HashSet();
    public final Set<la0<p60>> f = new HashSet();
    public final Set<la0<e60>> g = new HashSet();
    public final Set<la0<u40>> h = new HashSet();
    public final Set<la0<ln1>> i = new HashSet();
    public final Set<la0<zc2>> j = new HashSet();
    public final Set<la0<g50>> k = new HashSet();
    public final Set<la0<b70>> l = new HashSet();
    public final Set<la0<c.d.b.a.a.v.a.r>> m = new HashSet();
    public md1 n;

    public final r80 a(r40 r40Var, Executor executor) {
        this.f7029d.add(new la0<>(r40Var, executor));
        return this;
    }

    public final r80 b(e60 e60Var, Executor executor) {
        this.g.add(new la0<>(e60Var, executor));
        return this;
    }

    public final r80 c(u40 u40Var, Executor executor) {
        this.h.add(new la0<>(u40Var, executor));
        return this;
    }

    public final r80 d(zc2 zc2Var, Executor executor) {
        this.j.add(new la0<>(zc2Var, executor));
        return this;
    }

    public final r80 e(tr2 tr2Var, Executor executor) {
        this.f7028c.add(new la0<>(tr2Var, executor));
        return this;
    }

    public final r80 f(b70 b70Var, Executor executor) {
        this.l.add(new la0<>(b70Var, executor));
        return this;
    }

    public final r80 g(j70 j70Var, Executor executor) {
        this.f7027b.add(new la0<>(j70Var, executor));
        return this;
    }
}
