package c.d.b.a.f.b;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class i5 implements Callable<List<x9>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f9480d;

    public i5(b5 b5Var, String str, String str2, String str3) {
        this.f9480d = b5Var;
        this.f9477a = str;
        this.f9478b = str2;
        this.f9479c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<x9> call() {
        this.f9480d.f9305b.R();
        return this.f9480d.f9305b.K().E(this.f9477a, this.f9478b, this.f9479c);
    }
}
