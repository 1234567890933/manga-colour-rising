package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class cj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ui2[] f3907b;

    public cj2(ui2... ui2VarArr) {
        this.f3907b = ui2VarArr;
    }

    public final ui2 a(int i) {
        return this.f3907b[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cj2.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f3907b, ((cj2) obj).f3907b);
    }

    public final int hashCode() {
        int i = this.f3906a;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f3907b) + 527;
        this.f3906a = iHashCode;
        return iHashCode;
    }
}
