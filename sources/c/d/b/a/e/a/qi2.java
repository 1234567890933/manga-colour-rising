package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class qi2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nd2[] f6885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6886c;

    public qi2(nd2... nd2VarArr) {
        int length = nd2VarArr.length;
        wh1.h1(length > 0);
        this.f6885b = nd2VarArr;
        this.f6884a = length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qi2.class == obj.getClass()) {
            qi2 qi2Var = (qi2) obj;
            if (this.f6884a == qi2Var.f6884a && Arrays.equals(this.f6885b, qi2Var.f6885b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f6886c;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f6885b) + 527;
        this.f6886c = iHashCode;
        return iHashCode;
    }
}
