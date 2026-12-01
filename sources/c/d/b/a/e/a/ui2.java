package c.d.b.a.e.a;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ui2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qi2 f7705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f7707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nd2[] f7708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7709e;

    public ui2(qi2 qi2Var, int... iArr) {
        int length = iArr.length;
        wh1.h1(length > 0);
        Objects.requireNonNull(qi2Var);
        this.f7705a = qi2Var;
        this.f7706b = length;
        this.f7708d = new nd2[length];
        for (int i = 0; i < iArr.length; i++) {
            this.f7708d[i] = qi2Var.f6885b[iArr[i]];
        }
        Arrays.sort(this.f7708d, new ti2());
        this.f7707c = new int[this.f7706b];
        for (int i2 = 0; i2 < this.f7706b; i2++) {
            int[] iArr2 = this.f7707c;
            nd2 nd2Var = this.f7708d[i2];
            int i3 = 0;
            while (true) {
                nd2[] nd2VarArr = qi2Var.f6885b;
                if (i3 >= nd2VarArr.length) {
                    i3 = -1;
                    break;
                } else if (nd2Var == nd2VarArr[i3]) {
                    break;
                } else {
                    i3++;
                }
            }
            iArr2[i2] = i3;
        }
    }

    public final int a() {
        return this.f7707c.length;
    }

    public final nd2 b(int i) {
        return this.f7708d[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ui2 ui2Var = (ui2) obj;
            if (this.f7705a == ui2Var.f7705a && Arrays.equals(this.f7707c, ui2Var.f7707c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f7709e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f7707c) + (System.identityHashCode(this.f7705a) * 31);
        this.f7709e = iHashCode;
        return iHashCode;
    }
}
