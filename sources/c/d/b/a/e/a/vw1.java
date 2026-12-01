package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class vw1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ky1 f8051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public rx1 f8052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8053e;
    public vy1 f;

    public vw1(j02 j02Var) throws GeneralSecurityException {
        String strV = j02Var.v();
        this.f8049a = strV;
        if (strV.equals(wu1.f8250b)) {
            try {
                ny1 ny1VarW = ny1.w(j02Var.w(), k42.a());
                this.f8051c = (ky1) uu1.f(j02Var);
                this.f8050b = ny1VarW.v();
                return;
            } catch (j52 e2) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesGcmKeyFormat", e2);
            }
        }
        if (strV.equals(wu1.f8249a)) {
            try {
                tx1 tx1VarX = tx1.x(j02Var.w(), k42.a());
                this.f8052d = (rx1) uu1.f(j02Var);
                this.f8053e = tx1VarX.v().w();
                this.f8050b = this.f8053e + tx1VarX.w().w();
                return;
            } catch (j52 e3) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e3);
            }
        }
        if (!strV.equals(hw1.f5092a)) {
            String strValueOf = String.valueOf(strV);
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "unsupported AEAD DEM key type: ".concat(strValueOf) : new String("unsupported AEAD DEM key type: "));
        }
        try {
            xy1 xy1VarW = xy1.w(j02Var.w(), k42.a());
            this.f = (vy1) uu1.f(j02Var);
            this.f8050b = xy1VarW.v();
        } catch (j52 e4) {
            throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e4);
        }
    }
}
