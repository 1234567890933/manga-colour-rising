package c.d.b.a.e.a;

import android.location.Location;
import android.os.Bundle;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Date f4899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f4900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<String> f4902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Location f4903e;
    public final Bundle f;
    public final Map<Class<? extends Object>, Object> g;
    public final int h;
    public final Set<String> i;
    public final Bundle j;
    public final Set<String> k;
    public final boolean l;
    public final int m;

    public h1(g1 g1Var) {
        this.f4899a = g1Var.g;
        this.f4900b = g1Var.h;
        this.f4901c = g1Var.i;
        this.f4902d = Collections.unmodifiableSet(g1Var.f4676a);
        this.f4903e = g1Var.j;
        this.f = g1Var.f4677b;
        this.g = Collections.unmodifiableMap(g1Var.f4678c);
        this.h = g1Var.k;
        this.i = Collections.unmodifiableSet(g1Var.f4679d);
        this.j = g1Var.f4680e;
        this.k = Collections.unmodifiableSet(g1Var.f);
        this.l = g1Var.l;
        this.m = g1Var.m;
    }
}
