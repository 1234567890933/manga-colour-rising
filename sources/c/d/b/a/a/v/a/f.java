package c.d.b.a.a.v.a;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<f> CREATOR = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3018e;
    public final String f;
    public final String g;
    public final String h;
    public final Intent i;
    public final w j;
    public final boolean k;

    public f(Intent intent, w wVar) {
        this(null, null, null, null, null, null, null, intent, new c.d.b.a.c.b(wVar), false);
    }

    public f(String str, String str2, String str3, String str4, String str5, String str6, String str7, Intent intent, IBinder iBinder, boolean z) {
        this.f3015b = str;
        this.f3016c = str2;
        this.f3017d = str3;
        this.f3018e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = intent;
        this.j = (w) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder));
        this.k = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 2, this.f3015b, false);
        b.v.c.c0(parcel, 3, this.f3016c, false);
        b.v.c.c0(parcel, 4, this.f3017d, false);
        b.v.c.c0(parcel, 5, this.f3018e, false);
        b.v.c.c0(parcel, 6, this.f, false);
        b.v.c.c0(parcel, 7, this.g, false);
        b.v.c.c0(parcel, 8, this.h, false);
        b.v.c.b0(parcel, 9, this.i, i, false);
        b.v.c.a0(parcel, 10, new c.d.b.a.c.b(this.j), false);
        boolean z = this.k;
        parcel.writeInt(262155);
        parcel.writeInt(z ? 1 : 0);
        b.v.c.X0(parcel, iD0);
    }

    public f(String str, String str2, String str3, String str4, String str5, String str6, String str7, w wVar) {
        this(str, str2, str3, str4, str5, str6, str7, null, new c.d.b.a.c.b(wVar), false);
    }
}
