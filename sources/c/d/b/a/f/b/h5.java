package c.d.b.a.f.b;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class h5 implements Callable<List<na>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ba f9450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f9453d;

    public h5(b5 b5Var, ba baVar, String str, String str2) {
        this.f9453d = b5Var;
        this.f9450a = baVar;
        this.f9451b = str;
        this.f9452c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<na> call() {
        this.f9453d.f9305b.R();
        return this.f9453d.f9305b.K().U(this.f9450a.f9317b, this.f9451b, this.f9452c);
    }
}
