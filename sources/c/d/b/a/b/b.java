package c.d.b.a.b;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.b.i.i;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c.d.b.a.b.i.k.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f3257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3258e;

    @RecentlyNonNull
    public static final b f = new b(0);

    @RecentlyNonNull
    public static final Parcelable.Creator<b> CREATOR = new m();

    public b(int i) {
        this.f3255b = 1;
        this.f3256c = i;
        this.f3257d = null;
        this.f3258e = null;
    }

    public b(int i, int i2, PendingIntent pendingIntent, String str) {
        this.f3255b = i;
        this.f3256c = i2;
        this.f3257d = pendingIntent;
        this.f3258e = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3256c == bVar.f3256c && b.v.c.w(this.f3257d, bVar.f3257d) && b.v.c.w(this.f3258e, bVar.f3258e);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3256c), this.f3257d, this.f3258e});
    }

    @RecentlyNonNull
    public String toString() {
        String string;
        i iVar = new i(this);
        int i = this.f3256c;
        if (i == 99) {
            string = "UNFINISHED";
        } else if (i != 1500) {
            switch (i) {
                case -1:
                    string = "UNKNOWN";
                    break;
                case 0:
                    string = "SUCCESS";
                    break;
                case 1:
                    string = "SERVICE_MISSING";
                    break;
                case 2:
                    string = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    string = "SERVICE_DISABLED";
                    break;
                case 4:
                    string = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    string = "INVALID_ACCOUNT";
                    break;
                case 6:
                    string = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    string = "NETWORK_ERROR";
                    break;
                case 8:
                    string = "INTERNAL_ERROR";
                    break;
                case 9:
                    string = "SERVICE_INVALID";
                    break;
                case 10:
                    string = "DEVELOPER_ERROR";
                    break;
                case 11:
                    string = "LICENSE_CHECK_FAILED";
                    break;
                default:
                    switch (i) {
                        case 13:
                            string = "CANCELED";
                            break;
                        case 14:
                            string = "TIMEOUT";
                            break;
                        case 15:
                            string = "INTERRUPTED";
                            break;
                        case 16:
                            string = "API_UNAVAILABLE";
                            break;
                        case 17:
                            string = "SIGN_IN_FAILED";
                            break;
                        case 18:
                            string = "SERVICE_UPDATING";
                            break;
                        case 19:
                            string = "SERVICE_MISSING_PERMISSION";
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 20 */:
                            string = "RESTRICTED_PROFILE";
                            break;
                        case 21:
                            string = "API_VERSION_UPDATE_REQUIRED";
                            break;
                        case 22:
                            string = "RESOLUTION_ACTIVITY_NOT_FOUND";
                            break;
                        case 23:
                            string = "API_DISABLED";
                            break;
                        case 24:
                            string = "API_DISABLED_FOR_CONNECTION";
                            break;
                        default:
                            StringBuilder sb = new StringBuilder(31);
                            sb.append("UNKNOWN_ERROR_CODE(");
                            sb.append(i);
                            sb.append(")");
                            string = sb.toString();
                            break;
                    }
                    break;
            }
        } else {
            string = "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        iVar.a("statusCode", string);
        iVar.a("resolution", this.f3257d);
        iVar.a("message", this.f3258e);
        return iVar.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f3255b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = this.f3256c;
        parcel.writeInt(262146);
        parcel.writeInt(i3);
        b.v.c.b0(parcel, 3, this.f3257d, i, false);
        b.v.c.c0(parcel, 4, this.f3258e, false);
        b.v.c.X0(parcel, iD0);
    }

    public b(int i, PendingIntent pendingIntent) {
        this.f3255b = 1;
        this.f3256c = i;
        this.f3257d = pendingIntent;
        this.f3258e = null;
    }
}
