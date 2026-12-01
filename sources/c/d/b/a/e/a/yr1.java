package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class yr1<I, O, F, T> extends ps1<O> implements Runnable {
    public static final /* synthetic */ int k = 0;

    @NullableDecl
    public ct1<? extends I> i;

    @NullableDecl
    public F j;

    public yr1(ct1<? extends I> ct1Var, F f) {
        Objects.requireNonNull(ct1Var);
        this.i = ct1Var;
        Objects.requireNonNull(f);
        this.j = f;
    }

    @Override // c.d.b.a.e.a.ur1
    public final String g() {
        String strG;
        ct1<? extends I> ct1Var = this.i;
        F f = this.j;
        String strG2 = super.g();
        if (ct1Var != null) {
            String strValueOf = String.valueOf(ct1Var);
            strG = c.a.a.a.a.g(new StringBuilder(strValueOf.length() + 16), "inputFuture=[", strValueOf, "], ");
        } else {
            strG = "";
        }
        if (f != null) {
            String strValueOf2 = String.valueOf(f);
            return c.a.a.a.a.h(new StringBuilder(String.valueOf(strG).length() + 11 + strValueOf2.length()), strG, "function=[", strValueOf2, "]");
        }
        if (strG2 == null) {
            return null;
        }
        String strValueOf3 = String.valueOf(strG);
        return strG2.length() != 0 ? strValueOf3.concat(strG2) : new String(strValueOf3);
    }

    @Override // c.d.b.a.e.a.ur1
    public final void h() {
        n(this.i);
        this.i = null;
        this.j = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ct1<? extends I> ct1Var = this.i;
        F f = this.j;
        if ((isCancelled() | (ct1Var == null)) || (f == null)) {
            return;
        }
        this.i = null;
        if (ct1Var.isCancelled()) {
            m(ct1Var);
            return;
        }
        try {
            try {
                Object objZ = z(f, hu0.x(ct1Var));
                this.j = null;
                y(objZ);
            } catch (Throwable th) {
                try {
                    l(th);
                } finally {
                    this.j = null;
                }
            }
        } catch (Error e2) {
            l(e2);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e3) {
            l(e3);
        } catch (ExecutionException e4) {
            l(e4.getCause());
        }
    }

    public abstract void y(@NullableDecl T t);

    @NullableDecl
    public abstract T z(F f, @NullableDecl I i);
}
