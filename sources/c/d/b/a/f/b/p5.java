package c.d.b.a.f.b;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class p5 implements Callable<List<x9>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ba f9660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b5 f9661b;

    public p5(b5 b5Var, ba baVar) {
        this.f9661b = b5Var;
        this.f9660a = baVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<x9> call() {
        this.f9661b.f9305b.R();
        return this.f9661b.f9305b.K().C(this.f9660a.f9317b);
    }
}
