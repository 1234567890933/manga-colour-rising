package c.d.b.a.f.b;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class k5 implements Callable<List<na>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f9530d;

    public k5(b5 b5Var, String str, String str2, String str3) {
        this.f9530d = b5Var;
        this.f9527a = str;
        this.f9528b = str2;
        this.f9529c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<na> call() {
        this.f9530d.f9305b.R();
        return this.f9530d.f9305b.K().U(this.f9527a, this.f9528b, this.f9529c);
    }
}
