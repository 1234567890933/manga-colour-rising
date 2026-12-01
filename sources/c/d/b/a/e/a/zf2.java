package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zf2 extends bg2 {
    public final long P0;
    public final List<ag2> Q0;
    public final List<zf2> R0;

    public zf2(int i, long j) {
        super(i);
        this.P0 = j;
        this.Q0 = new ArrayList();
        this.R0 = new ArrayList();
    }

    public final ag2 b(int i) {
        int size = this.Q0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ag2 ag2Var = this.Q0.get(i2);
            if (ag2Var.f3714a == i) {
                return ag2Var;
            }
        }
        return null;
    }

    public final zf2 c(int i) {
        int size = this.R0.size();
        for (int i2 = 0; i2 < size; i2++) {
            zf2 zf2Var = this.R0.get(i2);
            if (zf2Var.f3714a == i) {
                return zf2Var;
            }
        }
        return null;
    }

    @Override // c.d.b.a.e.a.bg2
    public final String toString() {
        String strA = bg2.a(this.f3714a);
        String string = Arrays.toString(this.Q0.toArray());
        String string2 = Arrays.toString(this.R0.toArray());
        StringBuilder sb = new StringBuilder(c.a.a.a.a.b(String.valueOf(strA).length(), 22, String.valueOf(string).length(), String.valueOf(string2).length()));
        c.a.a.a.a.k(sb, strA, " leaves: ", string, " containers: ");
        sb.append(string2);
        return sb.toString();
    }
}
