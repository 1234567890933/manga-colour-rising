package c.d.b.a.e.a;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class fa2 extends ea2 {
    public fa2(Context context, String str, boolean z, int i) {
        super(context, str, z, i);
    }

    public static fa2 r(String str, Context context, boolean z, int i) {
        synchronized (ea2.class) {
            if (!ea2.E) {
                ea2.F = System.currentTimeMillis() / 1000;
                z82.u = ea2.l(context, z);
                ea2.E = true;
            }
        }
        synchronized (ea2.class) {
            if (ea2.z == null && ea2.q(i)) {
                Boolean bool = Boolean.TRUE;
                Objects.requireNonNull(str, "Null clientVersion");
                Boolean boolValueOf = Boolean.valueOf(z);
                String strConcat = boolValueOf == null ? "".concat(" shouldGetAdvertisingId") : "";
                if (bool == null) {
                    strConcat = String.valueOf(strConcat).concat(" isGooglePlayServicesAvailable");
                }
                if (!strConcat.isEmpty()) {
                    throw new IllegalStateException(strConcat.length() != 0 ? "Missing required properties:".concat(strConcat) : new String("Missing required properties:"));
                }
                rn1 rn1Var = new rn1(str, boolValueOf.booleanValue(), true);
                pn1 pn1VarA = pn1.a(context, Executors.newFixedThreadPool(1));
                ea2.B = pn1VarA;
                ea2.z = g52.l(context, pn1VarA, rn1Var, Executors.newCachedThreadPool());
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
                ea2.A = executorServiceNewFixedThreadPool;
                executorServiceNewFixedThreadPool.execute(new s92());
            }
        }
        return new fa2(context, str, z, i);
    }

    @Override // c.d.b.a.e.a.ea2
    public final List<Callable<Void>> n(eb2 eb2Var, Context context, xl0 xl0Var, xc0 xc0Var) {
        if (eb2Var.f4296b == null || !this.v) {
            return super.n(eb2Var, context, xl0Var, null);
        }
        int iD = eb2Var.d();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.n(eb2Var, context, xl0Var, null));
        arrayList.add(new sb2(eb2Var, xl0Var, iD));
        return arrayList;
    }
}
