package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class mt1<V> extends ps1<V> {

    @NullableDecl
    public ct1<V> i;

    @NullableDecl
    public ScheduledFuture<?> j;

    public mt1(ct1<V> ct1Var) {
        Objects.requireNonNull(ct1Var);
        this.i = ct1Var;
    }

    @Override // c.d.b.a.e.a.ur1
    public final String g() {
        ct1<V> ct1Var = this.i;
        ScheduledFuture<?> scheduledFuture = this.j;
        if (ct1Var == null) {
            return null;
        }
        String strValueOf = String.valueOf(ct1Var);
        String strG = c.a.a.a.a.g(new StringBuilder(strValueOf.length() + 14), "inputFuture=[", strValueOf, "]");
        if (scheduledFuture == null) {
            return strG;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return strG;
        }
        String strValueOf2 = String.valueOf(strG);
        StringBuilder sb = new StringBuilder(strValueOf2.length() + 43);
        sb.append(strValueOf2);
        sb.append(", remaining delay=[");
        sb.append(delay);
        sb.append(" ms]");
        return sb.toString();
    }

    @Override // c.d.b.a.e.a.ur1
    public final void h() {
        n(this.i);
        ScheduledFuture<?> scheduledFuture = this.j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.i = null;
        this.j = null;
    }
}
