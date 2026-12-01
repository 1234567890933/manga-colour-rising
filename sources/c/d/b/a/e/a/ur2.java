package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class ur2 extends uc2 implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tr2 f7779b;

    public ur2(tr2 tr2Var) {
        super("com.google.android.gms.ads.internal.client.IAdClickListener");
        this.f7779b = tr2Var;
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        this.f7779b.z();
        parcel2.writeNoException();
        return true;
    }

    @Override // c.d.b.a.e.a.d
    public final void a() {
        this.f7779b.z();
    }
}
