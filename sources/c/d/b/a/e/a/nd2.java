package c.d.b.a.e.a;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class nd2 implements Parcelable {
    public static final Parcelable.Creator<nd2> CREATOR = new md2();
    public final int A;
    public int B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hh2 f6250e;
    public final String f;
    public final String g;
    public final int h;
    public final List<byte[]> i;
    public final ff2 j;
    public final int k;
    public final int l;
    public final float m;
    public final int n;
    public final float o;
    public final int p;
    public final byte[] q;
    public final kk2 r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final long x;
    public final int y;
    public final String z;

    public nd2(Parcel parcel) {
        this.f6247b = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.f6249d = parcel.readString();
        this.f6248c = parcel.readInt();
        this.h = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.m = parcel.readFloat();
        this.n = parcel.readInt();
        this.o = parcel.readFloat();
        this.q = parcel.readInt() != 0 ? parcel.createByteArray() : null;
        this.p = parcel.readInt();
        this.r = (kk2) parcel.readParcelable(kk2.class.getClassLoader());
        this.s = parcel.readInt();
        this.t = parcel.readInt();
        this.u = parcel.readInt();
        this.v = parcel.readInt();
        this.w = parcel.readInt();
        this.y = parcel.readInt();
        this.z = parcel.readString();
        this.A = parcel.readInt();
        this.x = parcel.readLong();
        int i = parcel.readInt();
        this.i = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.i.add(parcel.createByteArray());
        }
        this.j = (ff2) parcel.readParcelable(ff2.class.getClassLoader());
        this.f6250e = (hh2) parcel.readParcelable(hh2.class.getClassLoader());
    }

    public nd2(String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, float f, int i5, float f2, byte[] bArr, int i6, kk2 kk2Var, int i7, int i8, int i9, int i10, int i11, int i12, String str5, int i13, long j, List<byte[]> list, ff2 ff2Var, hh2 hh2Var) {
        this.f6247b = str;
        this.f = str2;
        this.g = str3;
        this.f6249d = str4;
        this.f6248c = i;
        this.h = i2;
        this.k = i3;
        this.l = i4;
        this.m = f;
        this.n = i5;
        this.o = f2;
        this.q = bArr;
        this.p = i6;
        this.r = kk2Var;
        this.s = i7;
        this.t = i8;
        this.u = i9;
        this.v = i10;
        this.w = i11;
        this.y = i12;
        this.z = str5;
        this.A = i13;
        this.x = j;
        this.i = list == null ? Collections.emptyList() : list;
        this.j = ff2Var;
        this.f6250e = hh2Var;
    }

    public static nd2 a(String str, String str2, String str3, int i, int i2, int i3, List list, int i4, float f, byte[] bArr, int i5, kk2 kk2Var, ff2 ff2Var) {
        return new nd2(str, null, str2, null, -1, i, i2, i3, -1.0f, i4, f, bArr, i5, kk2Var, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, list, ff2Var, null);
    }

    public static nd2 b(String str, String str2, int i, int i2, ff2 ff2Var, String str3) {
        return c(str, str2, null, -1, i, i2, -1, null, ff2Var, 0, str3);
    }

    public static nd2 c(String str, String str2, String str3, int i, int i2, int i3, int i4, List list, ff2 ff2Var, int i5, String str4) {
        return new nd2(str, null, str2, null, -1, i, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i2, i3, i4, -1, -1, i5, str4, -1, Long.MAX_VALUE, list, ff2Var, null);
    }

    public static nd2 e(String str, String str2, String str3, int i, String str4, ff2 ff2Var, long j, List list) {
        return new nd2(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i, str4, -1, j, list, ff2Var, null);
    }

    @TargetApi(16)
    public static void l(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nd2.class == obj.getClass()) {
            nd2 nd2Var = (nd2) obj;
            if (this.f6248c == nd2Var.f6248c && this.h == nd2Var.h && this.k == nd2Var.k && this.l == nd2Var.l && this.m == nd2Var.m && this.n == nd2Var.n && this.o == nd2Var.o && this.p == nd2Var.p && this.s == nd2Var.s && this.t == nd2Var.t && this.u == nd2Var.u && this.v == nd2Var.v && this.w == nd2Var.w && this.x == nd2Var.x && this.y == nd2Var.y && hk2.a(this.f6247b, nd2Var.f6247b) && hk2.a(this.z, nd2Var.z) && this.A == nd2Var.A && hk2.a(this.f, nd2Var.f) && hk2.a(this.g, nd2Var.g) && hk2.a(this.f6249d, nd2Var.f6249d) && hk2.a(this.j, nd2Var.j) && hk2.a(this.f6250e, nd2Var.f6250e) && hk2.a(this.r, nd2Var.r) && Arrays.equals(this.q, nd2Var.q) && this.i.size() == nd2Var.i.size()) {
                for (int i = 0; i < this.i.size(); i++) {
                    if (!Arrays.equals(this.i.get(i), nd2Var.i.get(i))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final nd2 f(hh2 hh2Var) {
        return new nd2(this.f6247b, this.f, this.g, this.f6249d, this.f6248c, this.h, this.k, this.l, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.y, this.z, this.A, this.x, this.i, this.j, hh2Var);
    }

    public final int h() {
        int i;
        int i2 = this.k;
        if (i2 == -1 || (i = this.l) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final int hashCode() {
        int i = this.B;
        if (i != 0) {
            return i;
        }
        String str = this.f6247b;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 527) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f6249d;
        int iHashCode4 = (((((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.f6248c) * 31) + this.k) * 31) + this.l) * 31) + this.s) * 31) + this.t) * 31;
        String str5 = this.z;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.A) * 31;
        ff2 ff2Var = this.j;
        int iHashCode6 = (iHashCode5 + (ff2Var == null ? 0 : ff2Var.hashCode())) * 31;
        hh2 hh2Var = this.f6250e;
        int iHashCode7 = iHashCode6 + (hh2Var != null ? hh2Var.hashCode() : 0);
        this.B = iHashCode7;
        return iHashCode7;
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(16)
    public final MediaFormat i() {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", this.g);
        String str = this.z;
        if (str != null) {
            mediaFormat.setString("language", str);
        }
        l(mediaFormat, "max-input-size", this.h);
        l(mediaFormat, "width", this.k);
        l(mediaFormat, "height", this.l);
        float f = this.m;
        if (f != -1.0f) {
            mediaFormat.setFloat("frame-rate", f);
        }
        l(mediaFormat, "rotation-degrees", this.n);
        l(mediaFormat, "channel-count", this.s);
        l(mediaFormat, "sample-rate", this.t);
        l(mediaFormat, "encoder-delay", this.v);
        l(mediaFormat, "encoder-padding", this.w);
        for (int i = 0; i < this.i.size(); i++) {
            mediaFormat.setByteBuffer(c.a.a.a.a.o(15, "csd-", i), ByteBuffer.wrap(this.i.get(i)));
        }
        kk2 kk2Var = this.r;
        if (kk2Var != null) {
            l(mediaFormat, "color-transfer", kk2Var.f5665d);
            l(mediaFormat, "color-standard", kk2Var.f5663b);
            l(mediaFormat, "color-range", kk2Var.f5664c);
            byte[] bArr = kk2Var.f5666e;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        return mediaFormat;
    }

    public final String toString() {
        String str = this.f6247b;
        String str2 = this.f;
        String str3 = this.g;
        int i = this.f6248c;
        String str4 = this.z;
        int i2 = this.k;
        int i3 = this.l;
        float f = this.m;
        int i4 = this.s;
        int i5 = this.t;
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(str2).length();
        StringBuilder sb = new StringBuilder(length + 100 + length2 + String.valueOf(str3).length() + String.valueOf(str4).length());
        c.a.a.a.a.k(sb, "Format(", str, ", ", str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(str4);
        sb.append(", [");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(f);
        sb.append("], [");
        sb.append(i4);
        sb.append(", ");
        sb.append(i5);
        sb.append("])");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f6247b);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.f6249d);
        parcel.writeInt(this.f6248c);
        parcel.writeInt(this.h);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeFloat(this.m);
        parcel.writeInt(this.n);
        parcel.writeFloat(this.o);
        parcel.writeInt(this.q != null ? 1 : 0);
        byte[] bArr = this.q;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.p);
        parcel.writeParcelable(this.r, i);
        parcel.writeInt(this.s);
        parcel.writeInt(this.t);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.y);
        parcel.writeString(this.z);
        parcel.writeInt(this.A);
        parcel.writeLong(this.x);
        int size = this.i.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.i.get(i2));
        }
        parcel.writeParcelable(this.j, 0);
        parcel.writeParcelable(this.f6250e, 0);
    }
}
