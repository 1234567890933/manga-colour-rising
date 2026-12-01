package c.d.b.a.e.a;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ei1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<vh1, di1<? extends x00>> f4335a = new HashMap<>();

    public final <AdT extends x00> di1<AdT> a(vh1 vh1Var, Context context, nh1 nh1Var, uc1<AdT> uc1Var) {
        xh1 xh1Var;
        di1<AdT> di1Var = (di1) this.f4335a.get(vh1Var);
        if (di1Var != null) {
            return di1Var;
        }
        if (vh1Var == vh1.Rewarded) {
            o2<Integer> o2Var = w2.O3;
            ct2 ct2Var = ct2.j;
            xh1Var = new xh1(context, vh1Var, ((Integer) ct2Var.f.a(o2Var)).intValue(), ((Integer) ct2Var.f.a(w2.U3)).intValue(), ((Integer) ct2Var.f.a(w2.W3)).intValue(), (String) ct2Var.f.a(w2.Y3), (String) ct2Var.f.a(w2.Q3), (String) ct2Var.f.a(w2.S3));
        } else if (vh1Var == vh1.Interstitial) {
            o2<Integer> o2Var2 = w2.P3;
            ct2 ct2Var2 = ct2.j;
            xh1Var = new xh1(context, vh1Var, ((Integer) ct2Var2.f.a(o2Var2)).intValue(), ((Integer) ct2Var2.f.a(w2.V3)).intValue(), ((Integer) ct2Var2.f.a(w2.X3)).intValue(), (String) ct2Var2.f.a(w2.Z3), (String) ct2Var2.f.a(w2.R3), (String) ct2Var2.f.a(w2.T3));
        } else if (vh1Var == vh1.AppOpen) {
            o2<Integer> o2Var3 = w2.c4;
            ct2 ct2Var3 = ct2.j;
            xh1Var = new xh1(context, vh1Var, ((Integer) ct2Var3.f.a(o2Var3)).intValue(), ((Integer) ct2Var3.f.a(w2.e4)).intValue(), ((Integer) ct2Var3.f.a(w2.f4)).intValue(), (String) ct2Var3.f.a(w2.a4), (String) ct2Var3.f.a(w2.b4), (String) ct2Var3.f.a(w2.d4));
        } else {
            xh1Var = null;
        }
        sh1 sh1Var = new sh1(xh1Var);
        di1<AdT> di1Var2 = new di1<>(sh1Var, new ni1(sh1Var, nh1Var, uc1Var));
        this.f4335a.put(vh1Var, di1Var2);
        return di1Var2;
    }
}
