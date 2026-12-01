package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class l92 {
    public static final l92 j = new l92(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final l92 k = new l92(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final l92 l = new l92(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final l92 m = new l92(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f5791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f5792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f5793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f5794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f5795e;
    public final double f;
    public final double g;
    public final double h;
    public final double i;

    public l92(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
        this.f5791a = d6;
        this.f5792b = d7;
        this.f5793c = d8;
        this.f5794d = d2;
        this.f5795e = d3;
        this.f = d4;
        this.g = d5;
        this.h = d9;
        this.i = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l92.class != obj.getClass()) {
            return false;
        }
        l92 l92Var = (l92) obj;
        return Double.compare(l92Var.f5794d, this.f5794d) == 0 && Double.compare(l92Var.f5795e, this.f5795e) == 0 && Double.compare(l92Var.f, this.f) == 0 && Double.compare(l92Var.g, this.g) == 0 && Double.compare(l92Var.h, this.h) == 0 && Double.compare(l92Var.i, this.i) == 0 && Double.compare(l92Var.f5791a, this.f5791a) == 0 && Double.compare(l92Var.f5792b, this.f5792b) == 0 && Double.compare(l92Var.f5793c, this.f5793c) == 0;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f5791a);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f5792b);
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.f5793c);
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.f5794d);
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.f5795e);
        long jDoubleToLongBits6 = Double.doubleToLongBits(this.f);
        long jDoubleToLongBits7 = Double.doubleToLongBits(this.g);
        long jDoubleToLongBits8 = Double.doubleToLongBits(this.h);
        long jDoubleToLongBits9 = Double.doubleToLongBits(this.i);
        return (((((((((((((((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3))) * 31) + ((int) ((jDoubleToLongBits4 >>> 32) ^ jDoubleToLongBits4))) * 31) + ((int) ((jDoubleToLongBits5 >>> 32) ^ jDoubleToLongBits5))) * 31) + ((int) ((jDoubleToLongBits6 >>> 32) ^ jDoubleToLongBits6))) * 31) + ((int) ((jDoubleToLongBits7 >>> 32) ^ jDoubleToLongBits7))) * 31) + ((int) (jDoubleToLongBits8 ^ (jDoubleToLongBits8 >>> 32)))) * 31) + ((int) ((jDoubleToLongBits9 >>> 32) ^ jDoubleToLongBits9));
    }

    public final String toString() {
        if (equals(j)) {
            return "Rotate 0°";
        }
        if (equals(k)) {
            return "Rotate 90°";
        }
        if (equals(l)) {
            return "Rotate 180°";
        }
        if (equals(m)) {
            return "Rotate 270°";
        }
        double d2 = this.f5791a;
        double d3 = this.f5792b;
        double d4 = this.f5793c;
        double d5 = this.f5794d;
        double d6 = this.f5795e;
        double d7 = this.f;
        double d8 = this.g;
        double d9 = this.h;
        double d10 = this.i;
        StringBuilder sb = new StringBuilder(260);
        sb.append("Matrix{u=");
        sb.append(d2);
        sb.append(", v=");
        sb.append(d3);
        sb.append(", w=");
        sb.append(d4);
        sb.append(", a=");
        sb.append(d5);
        sb.append(", b=");
        sb.append(d6);
        sb.append(", c=");
        sb.append(d7);
        sb.append(", d=");
        sb.append(d8);
        sb.append(", tx=");
        sb.append(d9);
        sb.append(", ty=");
        sb.append(d10);
        sb.append("}");
        return sb.toString();
    }
}
