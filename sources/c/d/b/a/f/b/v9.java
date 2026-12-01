package c.d.b.a.f.b;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class v9 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<v9> CREATOR = new u9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f9785e;
    public final String f;
    public final String g;
    public final Double h;

    public v9(int i, String str, long j, Long l, Float f, String str2, String str3, Double d2) {
        this.f9782b = i;
        this.f9783c = str;
        this.f9784d = j;
        this.f9785e = l;
        if (i == 1) {
            this.h = f != null ? Double.valueOf(f.doubleValue()) : null;
        } else {
            this.h = d2;
        }
        this.f = str2;
        this.g = str3;
    }

    public v9(x9 x9Var) {
        this(x9Var.f9835c, x9Var.f9836d, x9Var.f9837e, x9Var.f9834b);
    }

    public v9(String str, long j, Object obj, String str2) {
        b.v.c.f(str);
        this.f9782b = 2;
        this.f9783c = str;
        this.f9784d = j;
        this.g = str2;
        if (obj == null) {
            this.f9785e = null;
            this.h = null;
            this.f = null;
            return;
        }
        if (obj instanceof Long) {
            this.f9785e = (Long) obj;
            this.h = null;
            this.f = null;
        } else if (obj instanceof String) {
            this.f9785e = null;
            this.h = null;
            this.f = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("User attribute given of un-supported type");
            }
            this.f9785e = null;
            this.h = (Double) obj;
            this.f = null;
        }
    }

    public final Object t() {
        Long l = this.f9785e;
        if (l != null) {
            return l;
        }
        Double d2 = this.h;
        if (d2 != null) {
            return d2;
        }
        String str = this.f;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f9782b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        b.v.c.c0(parcel, 2, this.f9783c, false);
        long j = this.f9784d;
        parcel.writeInt(524291);
        parcel.writeLong(j);
        Long l = this.f9785e;
        if (l != null) {
            parcel.writeInt(524292);
            parcel.writeLong(l.longValue());
        }
        b.v.c.c0(parcel, 6, this.f, false);
        b.v.c.c0(parcel, 7, this.g, false);
        Double d2 = this.h;
        if (d2 != null) {
            parcel.writeInt(524296);
            parcel.writeDouble(d2.doubleValue());
        }
        b.v.c.X0(parcel, iD0);
    }
}
