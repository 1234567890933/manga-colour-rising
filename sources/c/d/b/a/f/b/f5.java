package c.d.b.a.f.b;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class f5 implements Callable<List<x9>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ba f9402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f9405d;

    public f5(b5 b5Var, ba baVar, String str, String str2) {
        this.f9405d = b5Var;
        this.f9402a = baVar;
        this.f9403b = str;
        this.f9404c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<x9> call() {
        this.f9405d.f9305b.R();
        return this.f9405d.f9305b.K().E(this.f9402a.f9317b, this.f9403b, this.f9404c);
    }
}
