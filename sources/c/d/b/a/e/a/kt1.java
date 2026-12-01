package c.d.b.a.e.a;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class kt1<V> implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    public mt1<V> f5719b;

    public kt1(mt1<V> mt1Var) {
        this.f5719b = mt1Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        ct1<V> ct1Var;
        mt1<V> mt1Var = this.f5719b;
        if (mt1Var == null || (ct1Var = mt1Var.i) == null) {
            return;
        }
        this.f5719b = null;
        if (ct1Var.isDone()) {
            mt1Var.m((ct1<? extends V>) ct1Var);
            return;
        }
        try {
            ScheduledFuture<?> scheduledFuture = mt1Var.j;
            mt1Var.j = null;
            String string = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        StringBuilder sb = new StringBuilder(75);
                        sb.append("Timed out");
                        sb.append(" (timeout delayed by ");
                        sb.append(jAbs);
                        sb.append(" ms after scheduled time)");
                        string = sb.toString();
                    }
                } catch (Throwable th) {
                    mt1Var.l(new lt1("Timed out"));
                    throw th;
                }
            }
            String strValueOf = String.valueOf(string);
            String strValueOf2 = String.valueOf(ct1Var);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append(": ");
            sb2.append(strValueOf2);
            mt1Var.l(new lt1(sb2.toString()));
            ct1Var.cancel(true);
        } catch (Throwable th2) {
            ct1Var.cancel(true);
            throw th2;
        }
    }
}
