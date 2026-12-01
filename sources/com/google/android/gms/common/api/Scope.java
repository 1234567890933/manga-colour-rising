package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.RecentlyNonNull;
import b.v.c;
import c.d.b.a.b.h.b;
import c.d.b.a.b.i.k.a;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends a implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<Scope> CREATOR = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10647c;

    public Scope(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("scopeUri must not be null or empty");
        }
        this.f10646b = i;
        this.f10647c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f10647c.equals(((Scope) obj).f10647c);
        }
        return false;
    }

    public int hashCode() {
        return this.f10647c.hashCode();
    }

    @RecentlyNonNull
    public String toString() {
        return this.f10647c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iD0 = c.D0(parcel, 20293);
        int i2 = this.f10646b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        c.c0(parcel, 2, this.f10647c, false);
        c.X0(parcel, iD0);
    }
}
