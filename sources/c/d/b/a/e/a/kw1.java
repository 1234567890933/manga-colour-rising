package c.d.b.a.e.a;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class kw1 extends cu1<xt1, nz1> {
    public kw1(Class cls) {
        super(cls);
    }

    @Override // c.d.b.a.e.a.cu1
    public final /* bridge */ /* synthetic */ xt1 a(nz1 nz1Var) throws GeneralSecurityException {
        nz1 nz1Var2 = nz1Var;
        kz1 kz1VarW = nz1Var2.w().w();
        sz1 sz1VarV = kz1VarW.v();
        int iJ0 = wh1.J0(sz1VarV.v());
        byte[] bArrH = nz1Var2.x().H();
        return new b22((ECPrivateKey) f22.i.a("EC").generatePrivate(new ECPrivateKeySpec(new BigInteger(1, bArrH), wh1.g1(iJ0))), sz1VarV.x().H(), wh1.u0(sz1VarV.w()), wh1.Z0(kz1VarW.x()), new vw1(kz1VarW.w().v()));
    }
}
