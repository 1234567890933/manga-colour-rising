package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class uu implements co0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x8 f7788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<co0> f7789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<x8> f7790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<yn0> f7791e;
    public final w92<ao0> f;
    public final /* synthetic */ hv g;

    public uu(hv hvVar, Context context, x8 x8Var) {
        this.g = hvVar;
        this.f7787a = context;
        this.f7788b = x8Var;
        r92 r92Var = new r92(this);
        this.f7789c = r92Var;
        Objects.requireNonNull(x8Var, "instance cannot be null");
        r92 r92Var2 = new r92(x8Var);
        this.f7790d = r92Var2;
        zn0 zn0Var = new zn0(r92Var2);
        this.f7791e = zn0Var;
        w92<ao0> bo0Var = new bo0(r92Var, zn0Var);
        Object obj = p92.f6633c;
        this.f = bo0Var instanceof p92 ? bo0Var : new p92(bo0Var);
    }

    @Override // c.d.b.a.e.a.co0
    public final su a() {
        return new su(this);
    }
}
