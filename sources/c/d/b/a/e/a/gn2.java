package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.InputStream;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class gn2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<gn2> CREATOR = new hn2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public ParcelFileDescriptor f4820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public final boolean f4821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("this")
    public final boolean f4822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    public final long f4823e;

    @GuardedBy("this")
    public final boolean f;

    public gn2() {
        this.f4820b = null;
        this.f4821c = false;
        this.f4822d = false;
        this.f4823e = 0L;
        this.f = false;
    }

    public gn2(ParcelFileDescriptor parcelFileDescriptor, boolean z, boolean z2, long j, boolean z3) {
        this.f4820b = parcelFileDescriptor;
        this.f4821c = z;
        this.f4822d = z2;
        this.f4823e = j;
        this.f = z3;
    }

    public final synchronized InputStream t() {
        ParcelFileDescriptor parcelFileDescriptor = this.f4820b;
        if (parcelFileDescriptor == null) {
            return null;
        }
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        this.f4820b = null;
        return autoCloseInputStream;
    }

    public final synchronized boolean u() {
        return this.f4821c;
    }

    public final synchronized boolean v() {
        return this.f4822d;
    }

    public final synchronized long w() {
        return this.f4823e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ParcelFileDescriptor parcelFileDescriptor;
        int iD0 = b.v.c.D0(parcel, 20293);
        synchronized (this) {
            parcelFileDescriptor = this.f4820b;
        }
        b.v.c.b0(parcel, 2, parcelFileDescriptor, i, false);
        boolean zU = u();
        parcel.writeInt(262147);
        parcel.writeInt(zU ? 1 : 0);
        boolean zV = v();
        parcel.writeInt(262148);
        parcel.writeInt(zV ? 1 : 0);
        long jW = w();
        parcel.writeInt(524293);
        parcel.writeLong(jW);
        boolean zX = x();
        parcel.writeInt(262150);
        parcel.writeInt(zX ? 1 : 0);
        b.v.c.X0(parcel, iD0);
    }

    public final synchronized boolean x() {
        return this.f;
    }

    public final synchronized boolean zza() {
        return this.f4820b != null;
    }
}
