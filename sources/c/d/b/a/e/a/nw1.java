package c.d.b.a.e.a;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class nw1 extends cu1<yt1, qz1> {
    public nw1(Class cls) {
        super(cls);
    }

    @Override // c.d.b.a.e.a.cu1
    public final yt1 a(qz1 qz1Var) throws GeneralSecurityException {
        qz1 qz1Var2 = qz1Var;
        kz1 kz1VarW = qz1Var2.w();
        sz1 sz1VarV = kz1VarW.v();
        int iJ0 = wh1.J0(sz1VarV.v());
        byte[] bArrH = qz1Var2.x().H();
        byte[] bArrH2 = qz1Var2.y().H();
        ECParameterSpec eCParameterSpecG1 = wh1.g1(iJ0);
        ECPoint eCPoint = new ECPoint(new BigInteger(1, bArrH), new BigInteger(1, bArrH2));
        wh1.X(eCPoint, eCParameterSpecG1.getCurve());
        return new c22((ECPublicKey) f22.i.a("EC").generatePublic(new ECPublicKeySpec(eCPoint, eCParameterSpecG1)), sz1VarV.x().H(), wh1.u0(sz1VarV.w()), wh1.Z0(kz1VarW.x()), new vw1(kz1VarW.w().v()));
    }
}
