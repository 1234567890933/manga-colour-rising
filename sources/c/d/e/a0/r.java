package c.d.e.a0;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public final class r extends Number {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10513b;

    public r(String str) {
        this.f10513b = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f10513b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        String str = this.f10513b;
        String str2 = ((r) obj).f10513b;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f10513b);
    }

    public int hashCode() {
        return this.f10513b.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f10513b);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f10513b);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f10513b).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f10513b);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f10513b).longValue();
        }
    }

    public String toString() {
        return this.f10513b;
    }
}
