package c.d.b.a.e.a;

import android.content.Intent;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class ag extends uc2 implements bg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f3478b = 0;

    public ag() {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ((dv0) this).l0((Intent) vc2.a(parcel, Intent.CREATOR));
        } else if (i == 2) {
            ((dv0) this).p0(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readString(), parcel.readString());
        } else {
            if (i != 3) {
                return false;
            }
            dv0 dv0Var = (dv0) this;
            dv0Var.f.a(new ou0(dv0Var.f4204e));
        }
        parcel2.writeNoException();
        return true;
    }
}
