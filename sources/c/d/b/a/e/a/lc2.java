package c.d.b.a.e.a;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public abstract class lc2 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final eb2 f5814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xl0 f5817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Method f5818e;
    public final int f;
    public final int g;

    public lc2(eb2 eb2Var, String str, String str2, xl0 xl0Var, int i, int i2) {
        getClass().getSimpleName();
        this.f5814a = eb2Var;
        this.f5815b = str;
        this.f5816c = str2;
        this.f5817d = xl0Var;
        this.f = i;
        this.g = i2;
    }

    public abstract void a();

    public Void b() {
        int i;
        try {
            long jNanoTime = System.nanoTime();
            Method methodC = this.f5814a.c(this.f5815b, this.f5816c);
            this.f5818e = methodC;
            if (methodC == null) {
                return null;
            }
            a();
            d72 d72Var = this.f5814a.l;
            if (d72Var != null && (i = this.f) != Integer.MIN_VALUE) {
                d72Var.a(this.g, i, (System.nanoTime() - jNanoTime) / 1000, null, null);
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        b();
        return null;
    }
}
