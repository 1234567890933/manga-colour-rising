package c.d.b.a.e.a;

import java.lang.Throwable;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class ir1<V, X extends Throwable, F, T> extends ps1<V> implements Runnable {

    @NullableDecl
    public ct1<? extends V> i;

    @NullableDecl
    public Class<X> j;

    @NullableDecl
    public F k;

    public ir1(ct1<? extends V> ct1Var, Class<X> cls, F f) {
        Objects.requireNonNull(ct1Var);
        this.i = ct1Var;
        this.j = cls;
        Objects.requireNonNull(f);
        this.k = f;
    }

    @Override // c.d.b.a.e.a.ur1
    public final String g() {
        String strG;
        ct1<? extends V> ct1Var = this.i;
        Class<X> cls = this.j;
        F f = this.k;
        String strG2 = super.g();
        if (ct1Var != null) {
            String strValueOf = String.valueOf(ct1Var);
            strG = c.a.a.a.a.g(new StringBuilder(strValueOf.length() + 16), "inputFuture=[", strValueOf, "], ");
        } else {
            strG = "";
        }
        if (cls == null || f == null) {
            if (strG2 == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(strG);
            return strG2.length() != 0 ? strValueOf2.concat(strG2) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(f);
        StringBuilder sb = new StringBuilder(c.a.a.a.a.b(String.valueOf(strG).length(), 29, strValueOf3.length(), strValueOf4.length()));
        c.a.a.a.a.k(sb, strG, "exceptionType=[", strValueOf3, "], fallback=[");
        return c.a.a.a.a.f(sb, strValueOf4, "]");
    }

    @Override // c.d.b.a.e.a.ur1
    public final void h() {
        n(this.i);
        this.i = null;
        this.j = null;
        this.k = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [F, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        Object objX;
        ct1<? extends V> ct1Var = this.i;
        Class<X> cls = this.j;
        F f = this.k;
        if (((f == null) || ((ct1Var == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        ?? r3 = (Class<X>) null;
        this.i = null;
        try {
            th = ct1Var instanceof rt1 ? ((rt1) ct1Var).a() : null;
            objX = th == null ? hu0.x(ct1Var) : null;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(ct1Var.getClass());
                String strValueOf2 = String.valueOf(e2.getClass());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 35 + strValueOf2.length());
                c.a.a.a.a.k(sb, "Future type ", strValueOf, " threw ", strValueOf2);
                sb.append(" without a cause");
                cause = new NullPointerException(sb.toString());
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            k(objX);
            return;
        }
        if (!cls.isInstance(th)) {
            m(ct1Var);
            return;
        }
        try {
            Object objZ = z(f, th);
            this.j = null;
            this.k = null;
            y(objZ);
        } catch (Throwable th2) {
            try {
                l(th2);
            } finally {
                this.j = null;
                this.k = null;
            }
        }
    }

    public abstract void y(@NullableDecl T t);

    @NullableDecl
    public abstract T z(F f, X x);
}
