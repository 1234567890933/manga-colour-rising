package c.d.b.a.e.a;

import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class rd0 implements q92<na0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f7070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<wf1> f7071b;

    public rd0(w92<Context> w92Var, w92<wf1> w92Var2) {
        this.f7070a = w92Var;
        this.f7071b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        return new na0(this.f7070a.a(), new HashSet(), ((n10) this.f7071b).b());
    }
}
