package c.d.b.a.f.b;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class n5 implements Callable<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f9618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b5 f9620c;

    public n5(b5 b5Var, p pVar, String str) {
        this.f9620c = b5Var;
        this.f9618a = pVar;
        this.f9619b = str;
    }

    @Override // java.util.concurrent.Callable
    public final byte[] call() {
        this.f9620c.f9305b.R();
        m9 m9Var = this.f9620c.f9305b;
        m9.C(m9Var.h);
        i7 i7Var = m9Var.h;
        i7Var.b();
        i7Var.f9757a.g();
        throw null;
    }
}
