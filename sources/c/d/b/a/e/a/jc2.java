package c.d.b.a.e.a;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public final class jc2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kc2 f5370b;

    public jc2(kc2 kc2Var) {
        this.f5370b = kc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kc2 kc2Var = this.f5370b;
        try {
            eb2 eb2Var = kc2Var.f5596a;
            Class clsLoadClass = eb2Var.f4297c.loadClass(kc2Var.a(eb2Var.f4299e, kc2Var.f5597b));
            if (clsLoadClass != null) {
                kc2Var.f5599d = clsLoadClass.getMethod(kc2Var.a(kc2Var.f5596a.f4299e, kc2Var.f5598c), kc2Var.f5600e);
            }
        } catch (ia2 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException unused) {
        } finally {
            kc2Var.f.countDown();
        }
    }
}
