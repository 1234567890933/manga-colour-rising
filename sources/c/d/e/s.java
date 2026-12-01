package c.d.e;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class s extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10624a;

    public s(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f10624a = bool;
    }

    public static boolean m(s sVar) {
        Object obj = sVar.f10624a;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f10624a == null) {
            return sVar.f10624a == null;
        }
        if (m(this) && m(sVar)) {
            return j().longValue() == sVar.j().longValue();
        }
        Object obj2 = this.f10624a;
        if (!(obj2 instanceof Number) || !(sVar.f10624a instanceof Number)) {
            return obj2.equals(sVar.f10624a);
        }
        double dDoubleValue = j().doubleValue();
        double dDoubleValue2 = sVar.j().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public boolean g() {
        Object obj = this.f10624a;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(k());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f10624a == null) {
            return 31;
        }
        if (m(this)) {
            jDoubleToLongBits = j().longValue();
        } else {
            Object obj = this.f10624a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(j().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public Number j() {
        Object obj = this.f10624a;
        return obj instanceof String ? new c.d.e.a0.r((String) this.f10624a) : (Number) obj;
    }

    public String k() {
        Object obj = this.f10624a;
        if (obj instanceof Number) {
            return j().toString();
        }
        return obj instanceof Boolean ? ((Boolean) obj).toString() : (String) obj;
    }

    public s(Number number) {
        Objects.requireNonNull(number);
        this.f10624a = number;
    }

    public s(String str) {
        Objects.requireNonNull(str);
        this.f10624a = str;
    }
}
