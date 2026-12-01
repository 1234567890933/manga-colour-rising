package c.d.b.a.e.a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class xh extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<xh> CREATOR = new yh();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f8371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tm f8372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ApplicationInfo f8373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8374e;
    public final List<String> f;
    public final PackageInfo g;
    public final String h;
    public final String i;
    public xh1 j;
    public String k;

    public xh(Bundle bundle, tm tmVar, ApplicationInfo applicationInfo, String str, List<String> list, PackageInfo packageInfo, String str2, String str3, xh1 xh1Var, String str4) {
        this.f8371b = bundle;
        this.f8372c = tmVar;
        this.f8374e = str;
        this.f8373d = applicationInfo;
        this.f = list;
        this.g = packageInfo;
        this.h = str2;
        this.i = str3;
        this.j = xh1Var;
        this.k = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.Y(parcel, 1, this.f8371b, false);
        b.v.c.b0(parcel, 2, this.f8372c, i, false);
        b.v.c.b0(parcel, 3, this.f8373d, i, false);
        b.v.c.c0(parcel, 4, this.f8374e, false);
        b.v.c.e0(parcel, 5, this.f, false);
        b.v.c.b0(parcel, 6, this.g, i, false);
        b.v.c.c0(parcel, 7, this.h, false);
        b.v.c.c0(parcel, 9, this.i, false);
        b.v.c.b0(parcel, 10, this.j, i, false);
        b.v.c.c0(parcel, 11, this.k, false);
        b.v.c.X0(parcel, iD0);
    }
}
