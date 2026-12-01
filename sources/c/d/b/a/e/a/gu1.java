package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class gu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList<fu1> f4868a = new CopyOnWriteArrayList<>();

    public static fu1 a(String str) throws GeneralSecurityException {
        for (fu1 fu1Var : f4868a) {
            if (fu1Var.zza()) {
                return fu1Var;
            }
        }
        String strValueOf = String.valueOf(str);
        throw new GeneralSecurityException(strValueOf.length() != 0 ? "No KMS client does support: ".concat(strValueOf) : new String("No KMS client does support: "));
    }
}
