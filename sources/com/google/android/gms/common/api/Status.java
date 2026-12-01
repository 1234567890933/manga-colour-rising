package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.b.b;
import c.d.b.a.b.h.c;
import c.d.b.a.b.i.i;
import c.d.b.a.b.i.k.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends a implements ReflectedParcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PendingIntent f10651e;
    public final b f;

    @RecentlyNonNull
    public static final Status g = new Status(0);

    @RecentlyNonNull
    public static final Parcelable.Creator<Status> CREATOR = new c();

    public Status(int i) {
        this.f10648b = 1;
        this.f10649c = i;
        this.f10650d = null;
        this.f10651e = null;
        this.f = null;
    }

    public Status(int i, int i2, String str, PendingIntent pendingIntent, b bVar) {
        this.f10648b = i;
        this.f10649c = i2;
        this.f10650d = str;
        this.f10651e = pendingIntent;
        this.f = bVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f10648b == status.f10648b && this.f10649c == status.f10649c && b.v.c.w(this.f10650d, status.f10650d) && b.v.c.w(this.f10651e, status.f10651e) && b.v.c.w(this.f, status.f);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10648b), Integer.valueOf(this.f10649c), this.f10650d, this.f10651e, this.f});
    }

    @RecentlyNonNull
    public String toString() {
        i iVar = new i(this);
        String strO = this.f10650d;
        if (strO == null) {
            int i = this.f10649c;
            switch (i) {
                case -1:
                    strO = "SUCCESS_CACHE";
                    break;
                case 0:
                    strO = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strO = c.a.a.a.a.o(32, "unknown status code: ", i);
                    break;
                case 2:
                    strO = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strO = "SERVICE_DISABLED";
                    break;
                case 4:
                    strO = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strO = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strO = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strO = "NETWORK_ERROR";
                    break;
                case 8:
                    strO = "INTERNAL_ERROR";
                    break;
                case 10:
                    strO = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strO = "ERROR";
                    break;
                case 14:
                    strO = "INTERRUPTED";
                    break;
                case 15:
                    strO = "TIMEOUT";
                    break;
                case 16:
                    strO = "CANCELED";
                    break;
                case 17:
                    strO = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strO = "DEAD_CLIENT";
                    break;
                case 19:
                    strO = "REMOTE_EXCEPTION";
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    strO = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strO = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strO = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        iVar.a("statusCode", strO);
        iVar.a("resolution", this.f10651e);
        return iVar.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f10649c;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        b.v.c.c0(parcel, 2, this.f10650d, false);
        b.v.c.b0(parcel, 3, this.f10651e, i, false);
        b.v.c.b0(parcel, 4, this.f, i, false);
        int i3 = this.f10648b;
        parcel.writeInt(263144);
        parcel.writeInt(i3);
        b.v.c.X0(parcel, iD0);
    }

    public Status(int i, String str) {
        this.f10648b = 1;
        this.f10649c = i;
        this.f10650d = str;
        this.f10651e = null;
        this.f = null;
    }
}
