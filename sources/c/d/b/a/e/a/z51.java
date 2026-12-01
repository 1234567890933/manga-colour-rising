package c.d.b.a.e.a;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z51 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Callable f8691a = new z51();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        c.d.b.a.a.v.b.o oVar = uVar.m;
        synchronized (oVar.f3098a) {
            str = oVar.f3100c;
        }
        return new b61(str, uVar.m.c());
    }
}
