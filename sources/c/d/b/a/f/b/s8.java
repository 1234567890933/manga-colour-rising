package c.d.b.a.f.b;

import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class s8 extends k9 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9724e;
    public long f;

    public s8(m9 m9Var) {
        super(m9Var);
    }

    @Override // c.d.b.a.f.b.k9
    public final boolean p() {
        return false;
    }

    public final Pair<String, Boolean> s(String str, d dVar) {
        return (c.d.b.a.e.d.v8.a() && this.f9757a.g.j(r.J0) && !dVar.j()) ? new Pair<>("", Boolean.FALSE) : u(str);
    }

    @Deprecated
    public final String t(String str) {
        b();
        String str2 = (String) u(str).first;
        MessageDigest messageDigestX0 = w9.x0();
        if (messageDigestX0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestX0.digest(str2.getBytes())));
    }

    @Deprecated
    public final Pair<String, Boolean> u(String str) {
        b();
        long jC = this.f9757a.n.c();
        if (this.f9723d != null && jC < this.f) {
            return new Pair<>(this.f9723d, Boolean.valueOf(this.f9724e));
        }
        c cVar = this.f9757a.g;
        Objects.requireNonNull(cVar);
        this.f = jC + cVar.i(str, r.f9690b);
        try {
            c.d.b.a.a.u.a.C0078a c0078aB = c.d.b.a.a.u.a.b(this.f9757a.f9794a);
            String str2 = c0078aB.f3007a;
            this.f9723d = str2;
            this.f9724e = c0078aB.f3008b;
            if (str2 == null) {
                this.f9723d = "";
            }
        } catch (Exception e2) {
            l().m.b("Unable to get advertising id", e2);
            this.f9723d = "";
        }
        return new Pair<>(this.f9723d, Boolean.valueOf(this.f9724e));
    }
}
