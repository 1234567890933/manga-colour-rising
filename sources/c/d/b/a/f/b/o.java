package c.d.b.a.f.b;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class o extends c.d.b.a.b.i.k.a implements Iterable<String> {
    public static final Parcelable.Creator<o> CREATOR = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f9632b;

    public o(Bundle bundle) {
        this.f9632b = bundle;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new n(this);
    }

    public final Object t(String str) {
        return this.f9632b.get(str);
    }

    public final String toString() {
        return this.f9632b.toString();
    }

    public final Bundle u() {
        return new Bundle(this.f9632b);
    }

    public final Long v(String str) {
        return Long.valueOf(this.f9632b.getLong(str));
    }

    public final Double w(String str) {
        return Double.valueOf(this.f9632b.getDouble(str));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.Y(parcel, 2, u(), false);
        b.v.c.X0(parcel, iD0);
    }

    public final String x(String str) {
        return this.f9632b.getString(str);
    }
}
