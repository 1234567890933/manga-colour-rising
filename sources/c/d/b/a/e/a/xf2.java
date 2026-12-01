package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class xf2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dk2 f8365a = new dk2(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8366b;

    public final long a(if2 if2Var) {
        int i = 0;
        if2Var.c(this.f8365a.f4128a, 0, 1);
        int i2 = this.f8365a.f4128a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        if2Var.c(this.f8365a.f4128a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f8365a.f4128a[i] & 255) + (i5 << 8);
        }
        this.f8366b = i4 + 1 + this.f8366b;
        return i5;
    }
}
