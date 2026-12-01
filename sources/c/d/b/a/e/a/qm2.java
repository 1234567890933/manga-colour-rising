package c.d.b.a.e.a;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class qm2 implements Comparator<hm2> {
    @Override // java.util.Comparator
    public final int compare(hm2 hm2Var, hm2 hm2Var2) {
        hm2 hm2Var3 = hm2Var;
        hm2 hm2Var4 = hm2Var2;
        float f = hm2Var3.f5039b;
        float f2 = hm2Var4.f5039b;
        if (f >= f2) {
            if (f <= f2) {
                float f3 = hm2Var3.f5038a;
                float f4 = hm2Var4.f5038a;
                if (f3 >= f4) {
                    if (f3 <= f4) {
                        float f5 = (hm2Var3.f5040c - f3) * (hm2Var3.f5041d - f);
                        float f6 = (hm2Var4.f5040c - f4) * (hm2Var4.f5041d - f2);
                        if (f5 <= f6) {
                            if (f5 >= f6) {
                                return 0;
                            }
                        }
                    }
                }
            }
            return 1;
        }
        return -1;
    }
}
