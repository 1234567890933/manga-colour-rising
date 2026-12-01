package c.d.b.a.e.a;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class xh1 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<xh1> CREATOR = new yh1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vh1[] f8379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Context f8380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vh1 f8382e;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final int j;
    public final int k;
    public final int[] l;
    public final int[] m;
    public final int n;

    public xh1(int i, int i2, int i3, int i4, String str, int i5, int i6) {
        vh1[] vh1VarArrValues = vh1.values();
        this.f8379b = vh1VarArrValues;
        int[] iArr = {1, 2, 3};
        this.l = iArr;
        int[] iArr2 = {1};
        this.m = iArr2;
        this.f8380c = null;
        this.f8381d = i;
        this.f8382e = vh1VarArrValues[i];
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = str;
        this.j = i5;
        this.n = iArr[i5];
        this.k = i6;
        int i7 = iArr2[i6];
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f8381d;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = this.f;
        parcel.writeInt(262146);
        parcel.writeInt(i3);
        int i4 = this.g;
        parcel.writeInt(262147);
        parcel.writeInt(i4);
        int i5 = this.h;
        parcel.writeInt(262148);
        parcel.writeInt(i5);
        b.v.c.c0(parcel, 5, this.i, false);
        int i6 = this.j;
        parcel.writeInt(262150);
        parcel.writeInt(i6);
        int i7 = this.k;
        parcel.writeInt(262151);
        parcel.writeInt(i7);
        b.v.c.X0(parcel, iD0);
    }

    public xh1(@Nullable Context context, vh1 vh1Var, int i, int i2, int i3, String str, String str2, String str3) {
        this.f8379b = vh1.values();
        int i4 = 3;
        this.l = new int[]{1, 2, 3};
        this.m = new int[]{1};
        this.f8380c = context;
        this.f8381d = vh1Var.ordinal();
        this.f8382e = vh1Var;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = str;
        if ("oldest".equals(str2)) {
            i4 = 1;
        } else if ("lru".equals(str2) || !"lfu".equals(str2)) {
            i4 = 2;
        }
        this.n = i4;
        this.j = i4 - 1;
        "onAdClosed".equals(str3);
        this.k = 0;
    }
}
