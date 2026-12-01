package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ax1 extends cu1<hu1, xz1> {
    public ax1(Class cls) {
        super(cls);
    }

    @Override // c.d.b.a.e.a.cu1
    public final /* bridge */ /* synthetic */ hu1 a(xz1 xz1Var) throws GeneralSecurityException {
        xz1 xz1Var2 = xz1Var;
        uz1 uz1VarV = xz1Var2.w().v();
        SecretKeySpec secretKeySpec = new SecretKeySpec(xz1Var2.x().H(), "HMAC");
        int iW = xz1Var2.w().w();
        int iOrdinal = uz1VarV.ordinal();
        if (iOrdinal == 1) {
            return new s22(new r22("HMACSHA1", secretKeySpec), iW);
        }
        if (iOrdinal == 3) {
            return new s22(new r22("HMACSHA256", secretKeySpec), iW);
        }
        if (iOrdinal == 4) {
            return new s22(new r22("HMACSHA512", secretKeySpec), iW);
        }
        throw new GeneralSecurityException("unknown hash");
    }
}
