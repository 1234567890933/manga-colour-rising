package c.d.b.a.e.a;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class ml1 {
    public static ml1 f(nl1 nl1Var, ol1 ol1Var) {
        if (kl1.f5669a.f5883a) {
            return new ql1(nl1Var, ol1Var);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public abstract void a();

    public abstract void b(View view);

    public abstract void c();

    public abstract void d(View view, sl1 sl1Var, String str);

    @Deprecated
    public abstract void e(View view);
}
