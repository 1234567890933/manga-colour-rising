package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class ki extends uc2 implements mi {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5645c;

    public ki(String str, int i) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardItem");
        this.f5644b = str;
        this.f5645c = i;
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            String str = this.f5644b;
            parcel2.writeNoException();
            parcel2.writeString(str);
            return true;
        }
        if (i != 2) {
            return false;
        }
        int i3 = this.f5645c;
        parcel2.writeNoException();
        parcel2.writeInt(i3);
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof ki)) {
            ki kiVar = (ki) obj;
            if (b.v.c.w(this.f5644b, kiVar.f5644b) && b.v.c.w(Integer.valueOf(this.f5645c), Integer.valueOf(kiVar.f5645c))) {
                return true;
            }
        }
        return false;
    }
}
