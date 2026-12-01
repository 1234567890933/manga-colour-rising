package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes.dex */
public final class gw1 extends du1<vy1> {
    public gw1() {
        super(vy1.class, new ew1(wt1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.SYMMETRIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return vy1.x(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        vy1 vy1Var = (vy1) b62Var;
        v22.b(vy1Var.v(), 0);
        if (vy1Var.w().m() == 64) {
            return;
        }
        int iM = vy1Var.w().m();
        StringBuilder sb = new StringBuilder(61);
        sb.append("invalid key size: ");
        sb.append(iM);
        sb.append(". Valid keys must have 64 bytes.");
        throw new InvalidKeyException(sb.toString());
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<xy1, vy1> g() {
        return new fw1(this, xy1.class);
    }
}
