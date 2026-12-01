package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class mj extends uc2 implements aj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6071c;

    public mj(String str, int i) {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
        this.f6070b = str;
        this.f6071c = i;
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            String str = this.f6070b;
            parcel2.writeNoException();
            parcel2.writeString(str);
            return true;
        }
        if (i != 2) {
            return false;
        }
        int i3 = this.f6071c;
        parcel2.writeNoException();
        parcel2.writeInt(i3);
        return true;
    }

    @Override // c.d.b.a.e.a.aj
    public final String c() {
        return this.f6070b;
    }

    @Override // c.d.b.a.e.a.aj
    public final int d() {
        return this.f6071c;
    }
}
