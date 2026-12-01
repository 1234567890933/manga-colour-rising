package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class vk1 implements q92<uk1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f7955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f7956b;

    public vk1(w92<Context> w92Var, w92<tm> w92Var2) {
        this.f7955a = w92Var;
        this.f7956b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final uk1 a() {
        return new uk1(((gt) this.f7955a).b(), ((pt) this.f7956b).b());
    }
}
