package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class ma1 implements q92<ka1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f6010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f6011b;

    public ma1(w92<qg> w92Var, w92<ScheduledExecutorService> w92Var2, w92<Context> w92Var3) {
        this.f6010a = w92Var2;
        this.f6011b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        return new ka1(new qg(), this.f6010a.a(), ((gt) this.f6011b).b());
    }
}
