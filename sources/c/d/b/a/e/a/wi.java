package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class wi extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<wi> CREATOR = new yi();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8162c;

    public wi(String str, int i) {
        this.f8161b = str;
        this.f8162c = i;
    }

    public static wi t(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new wi(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof wi)) {
            wi wiVar = (wi) obj;
            if (b.v.c.w(this.f8161b, wiVar.f8161b) && b.v.c.w(Integer.valueOf(this.f8162c), Integer.valueOf(wiVar.f8162c))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8161b, Integer.valueOf(this.f8162c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 2, this.f8161b, false);
        int i2 = this.f8162c;
        parcel.writeInt(262147);
        parcel.writeInt(i2);
        b.v.c.X0(parcel, iD0);
    }
}
