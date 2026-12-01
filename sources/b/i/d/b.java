package b.i.d;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f1406e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1410d;

    public b(int i, int i2, int i3, int i4) {
        this.f1407a = i;
        this.f1408b = i2;
        this.f1409c = i3;
        this.f1410d = i4;
    }

    public static b a(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f1406e : new b(i, i2, i3, i4);
    }

    public static b b(Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets c() {
        return Insets.of(this.f1407a, this.f1408b, this.f1409c, this.f1410d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1410d == bVar.f1410d && this.f1407a == bVar.f1407a && this.f1409c == bVar.f1409c && this.f1408b == bVar.f1408b;
    }

    public int hashCode() {
        return (((((this.f1407a * 31) + this.f1408b) * 31) + this.f1409c) * 31) + this.f1410d;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("Insets{left=");
        sbJ.append(this.f1407a);
        sbJ.append(", top=");
        sbJ.append(this.f1408b);
        sbJ.append(", right=");
        sbJ.append(this.f1409c);
        sbJ.append(", bottom=");
        sbJ.append(this.f1410d);
        sbJ.append('}');
        return sbJ.toString();
    }
}
