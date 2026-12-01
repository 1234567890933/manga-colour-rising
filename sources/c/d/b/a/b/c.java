package c.d.b.a.b;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.b.i.i;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c extends c.d.b.a.b.i.k.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<c> CREATOR = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final int f3260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3261d;

    public c(@RecentlyNonNull String str, int i, long j) {
        this.f3259b = str;
        this.f3260c = i;
        this.f3261d = j;
    }

    public c(@RecentlyNonNull String str, long j) {
        this.f3259b = str;
        this.f3261d = j;
        this.f3260c = -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            String str = this.f3259b;
            if (((str != null && str.equals(cVar.f3259b)) || (this.f3259b == null && cVar.f3259b == null)) && t() == cVar.t()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3259b, Long.valueOf(t())});
    }

    public long t() {
        long j = this.f3261d;
        return j == -1 ? this.f3260c : j;
    }

    @RecentlyNonNull
    public final String toString() {
        i iVar = new i(this);
        iVar.a("name", this.f3259b);
        iVar.a("version", Long.valueOf(t()));
        return iVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f3259b, false);
        int i2 = this.f3260c;
        parcel.writeInt(262146);
        parcel.writeInt(i2);
        long jT = t();
        parcel.writeInt(524291);
        parcel.writeLong(jT);
        b.v.c.X0(parcel, iD0);
    }
}
