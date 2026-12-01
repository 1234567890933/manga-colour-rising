package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class mj2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6076d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public gj2[] f6077e = new gj2[100];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gj2[] f6073a = new gj2[1];

    public final synchronized void a(int i) {
        int i2 = this.f6074b;
        this.f6074b = i;
        if (i < i2) {
            d();
        }
    }

    public final synchronized void b(gj2 gj2Var) {
        gj2[] gj2VarArr = this.f6073a;
        gj2VarArr[0] = gj2Var;
        c(gj2VarArr);
    }

    public final synchronized void c(gj2[] gj2VarArr) {
        int length = this.f6076d + gj2VarArr.length;
        gj2[] gj2VarArr2 = this.f6077e;
        int length2 = gj2VarArr2.length;
        if (length >= length2) {
            this.f6077e = (gj2[]) Arrays.copyOf(gj2VarArr2, Math.max(length2 + length2, length));
        }
        for (gj2 gj2Var : gj2VarArr) {
            wh1.Y(gj2Var.f4793a.length == 65536);
            gj2[] gj2VarArr3 = this.f6077e;
            int i = this.f6076d;
            this.f6076d = i + 1;
            gj2VarArr3[i] = gj2Var;
        }
        this.f6075c -= gj2VarArr.length;
        notifyAll();
    }

    public final synchronized void d() {
        int iMax = Math.max(0, hk2.b(this.f6074b, 65536) - this.f6075c);
        int i = this.f6076d;
        if (iMax >= i) {
            return;
        }
        Arrays.fill(this.f6077e, iMax, i, (Object) null);
        this.f6076d = iMax;
    }
}
