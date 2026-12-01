package c.d.b.a.e.a;

import android.content.Context;
import android.view.ViewGroup;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g61 implements q92<e61> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<dt1> f4707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<ViewGroup> f4708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<Context> f4709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<Set<String>> f4710d;

    public g61(w92<dt1> w92Var, w92<ViewGroup> w92Var2, w92<Context> w92Var3, w92<Set<String>> w92Var4) {
        this.f4707a = w92Var;
        this.f4708b = w92Var2;
        this.f4709c = w92Var3;
        this.f4710d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        return new e61(this.f4707a.a(), ((wy) this.f4708b).f8268a.f8055a, this.f4709c.a(), ((u92) this.f4710d).a());
    }
}
