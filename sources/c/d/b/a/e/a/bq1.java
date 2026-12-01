package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class bq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yp1 f3776a;

    public bq1(yp1 yp1Var, byte[] bArr) {
        this.f3776a = yp1Var;
    }

    public static bq1 a(qp1 qp1Var) {
        return new bq1(new yp1(qp1Var), null);
    }

    public final Iterable<String> b(CharSequence charSequence) {
        Objects.requireNonNull(charSequence);
        return new zp1(this, charSequence);
    }
}
