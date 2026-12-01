package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ri2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ri2 f7102d = new ri2(new qi2[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qi2[] f7104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7105c;

    public ri2(qi2... qi2VarArr) {
        this.f7104b = qi2VarArr;
        this.f7103a = qi2VarArr.length;
    }

    public final int a(qi2 qi2Var) {
        for (int i = 0; i < this.f7103a; i++) {
            if (this.f7104b[i] == qi2Var) {
                return i;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ri2.class == obj.getClass()) {
            ri2 ri2Var = (ri2) obj;
            if (this.f7103a == ri2Var.f7103a && Arrays.equals(this.f7104b, ri2Var.f7104b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f7105c;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f7104b);
        this.f7105c = iHashCode;
        return iHashCode;
    }
}
