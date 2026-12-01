package c.d.b.a.a.v.b;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f3125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f3126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f3127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3128e;

    public u(String str, double d2, double d3, double d4, int i) {
        this.f3124a = str;
        this.f3126c = d2;
        this.f3125b = d3;
        this.f3127d = d4;
        this.f3128e = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return b.v.c.w(this.f3124a, uVar.f3124a) && this.f3125b == uVar.f3125b && this.f3126c == uVar.f3126c && this.f3128e == uVar.f3128e && Double.compare(this.f3127d, uVar.f3127d) == 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3124a, Double.valueOf(this.f3125b), Double.valueOf(this.f3126c), Double.valueOf(this.f3127d), Integer.valueOf(this.f3128e)});
    }

    public final String toString() {
        c.d.b.a.b.i.i iVar = new c.d.b.a.b.i.i(this);
        iVar.a("name", this.f3124a);
        iVar.a("minBound", Double.valueOf(this.f3126c));
        iVar.a("maxBound", Double.valueOf(this.f3125b));
        iVar.a("percent", Double.valueOf(this.f3127d));
        iVar.a("count", Integer.valueOf(this.f3128e));
        return iVar.toString();
    }
}
