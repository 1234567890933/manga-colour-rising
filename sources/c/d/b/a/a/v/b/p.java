package c.d.b.a.a.v.b;

import android.content.Context;
import c.d.b.a.e.a.bd;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.im;
import c.d.b.a.e.a.kr2;
import c.d.b.a.e.a.l9;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.zd;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class p extends zd {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3105b;

    public p(Context context, bd bdVar) {
        super(bdVar);
        this.f3105b = context;
    }

    @Override // c.d.b.a.e.a.zd, c.d.b.a.e.a.oo2
    public final kr2 a(c.d.b.a.e.a.s0<?> s0Var) {
        if (s0Var.f7184c == 0) {
            if (Pattern.matches((String) ct2.j.f.a(w2.l2), s0Var.f7185d) && im.f(this.f3105b, 13400000)) {
                kr2 kr2VarA = new l9(this.f3105b).a(s0Var);
                if (kr2VarA != null) {
                    String strValueOf = String.valueOf(s0Var.f7185d);
                    b.v.c.w0(strValueOf.length() != 0 ? "Got gmscore asset response: ".concat(strValueOf) : new String("Got gmscore asset response: "));
                    return kr2VarA;
                }
                String strValueOf2 = String.valueOf(s0Var.f7185d);
                b.v.c.w0(strValueOf2.length() != 0 ? "Failed to get gmscore asset response: ".concat(strValueOf2) : new String("Failed to get gmscore asset response: "));
            }
        }
        return super.a(s0Var);
    }
}
