package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class oh extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<oh> CREATOR = new ph();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f6482c;

    public oh(boolean z, List<String> list) {
        this.f6481b = z;
        this.f6482c = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        boolean z = this.f6481b;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        b.v.c.e0(parcel, 3, this.f6482c, false);
        b.v.c.X0(parcel, iD0);
    }
}
