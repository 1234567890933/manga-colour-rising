package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n91 implements q92<l91> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f6212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<String> f6213b;

    public n91(w92<Object> w92Var, w92<Context> w92Var2, w92<String> w92Var3, w92<dt1> w92Var4) {
        this.f6212a = w92Var2;
        this.f6213b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Context contextB = ((gt) this.f6212a).b();
        String str = ((oa1) this.f6213b).f6439a.f6219a.f8374e;
        Objects.requireNonNull(str, "Cannot return null from a non-@Nullable @Provides method");
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new l91(contextB, str, dt1Var);
    }
}
