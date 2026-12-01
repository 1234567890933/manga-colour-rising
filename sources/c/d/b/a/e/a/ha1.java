package c.d.b.a.e.a;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ha1 implements o81<ia1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f4946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f4947b;

    public ha1(i2 i2Var, dt1 dt1Var, List<String> list) {
        this.f4946a = dt1Var;
        this.f4947b = list;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<ia1> zza() {
        return this.f4946a.d(new Callable(this) { // from class: c.d.b.a.e.a.ga1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ha1 f4730a;

            {
                this.f4730a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new ia1(this.f4730a.f4947b);
            }
        });
    }
}
