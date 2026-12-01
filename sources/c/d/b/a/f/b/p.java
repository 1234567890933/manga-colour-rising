package c.d.b.a.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<p> CREATOR = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f9650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9652e;

    public p(p pVar, long j) {
        Objects.requireNonNull(pVar, "null reference");
        this.f9649b = pVar.f9649b;
        this.f9650c = pVar.f9650c;
        this.f9651d = pVar.f9651d;
        this.f9652e = j;
    }

    public p(String str, o oVar, String str2, long j) {
        this.f9649b = str;
        this.f9650c = oVar;
        this.f9651d = str2;
        this.f9652e = j;
    }

    public final String toString() {
        String str = this.f9651d;
        String str2 = this.f9649b;
        String strValueOf = String.valueOf(this.f9650c);
        StringBuilder sb = new StringBuilder(strValueOf.length() + String.valueOf(str2).length() + String.valueOf(str).length() + 21);
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        return c.a.a.a.a.f(sb, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 2, this.f9649b, false);
        b.v.c.b0(parcel, 3, this.f9650c, i, false);
        b.v.c.c0(parcel, 4, this.f9651d, false);
        long j = this.f9652e;
        parcel.writeInt(524293);
        parcel.writeLong(j);
        b.v.c.X0(parcel, iD0);
    }
}
