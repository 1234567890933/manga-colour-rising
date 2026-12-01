package c.d.b.a.f.b;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class na extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<na> CREATOR = new ma();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v9 f9630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9631e;
    public boolean f;
    public String g;
    public p h;
    public long i;
    public p j;
    public long k;
    public p l;

    public na(na naVar) {
        this.f9628b = naVar.f9628b;
        this.f9629c = naVar.f9629c;
        this.f9630d = naVar.f9630d;
        this.f9631e = naVar.f9631e;
        this.f = naVar.f;
        this.g = naVar.g;
        this.h = naVar.h;
        this.i = naVar.i;
        this.j = naVar.j;
        this.k = naVar.k;
        this.l = naVar.l;
    }

    public na(String str, String str2, v9 v9Var, long j, boolean z, String str3, p pVar, long j2, p pVar2, long j3, p pVar3) {
        this.f9628b = str;
        this.f9629c = str2;
        this.f9630d = v9Var;
        this.f9631e = j;
        this.f = z;
        this.g = str3;
        this.h = pVar;
        this.i = j2;
        this.j = pVar2;
        this.k = j3;
        this.l = pVar3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 2, this.f9628b, false);
        b.v.c.c0(parcel, 3, this.f9629c, false);
        b.v.c.b0(parcel, 4, this.f9630d, i, false);
        long j = this.f9631e;
        parcel.writeInt(524293);
        parcel.writeLong(j);
        boolean z = this.f;
        parcel.writeInt(262150);
        parcel.writeInt(z ? 1 : 0);
        b.v.c.c0(parcel, 7, this.g, false);
        b.v.c.b0(parcel, 8, this.h, i, false);
        long j2 = this.i;
        parcel.writeInt(524297);
        parcel.writeLong(j2);
        b.v.c.b0(parcel, 10, this.j, i, false);
        long j3 = this.k;
        parcel.writeInt(524299);
        parcel.writeLong(j3);
        b.v.c.b0(parcel, 12, this.l, i, false);
        b.v.c.X0(parcel, iD0);
    }
}
