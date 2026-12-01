package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ud0 implements q92<ux> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<cl2> f7664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Executor> f7665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<Context> f7666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<c.d.b.a.b.k.b> f7667d;

    public ud0(w92<cl2> w92Var, w92<Executor> w92Var2, w92<Context> w92Var3, w92<c.d.b.a.b.k.b> w92Var4) {
        this.f7664a = w92Var;
        this.f7665b = w92Var2;
        this.f7666c = w92Var3;
        this.f7667d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        cl2 cl2VarA = this.f7664a.a();
        Executor executorA = this.f7665b.a();
        Context contextA = this.f7666c.a();
        return new ux(executorA, new gx(contextA, cl2VarA), this.f7667d.a());
    }
}
