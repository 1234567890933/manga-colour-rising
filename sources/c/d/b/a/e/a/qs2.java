package c.d.b.a.e.a;

import android.app.Activity;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qs2 extends bt2<og> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f6944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ at2 f6945c;

    public qs2(at2 at2Var, Activity activity) {
        this.f6945c = at2Var;
        this.f6944b = activity;
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* bridge */ /* synthetic */ og a() {
        at2.b(this.f6944b, "ad_overlay");
        return null;
    }

    @Override // c.d.b.a.e.a.bt2
    public final og b() {
        lg lgVar = this.f6945c.f3582d;
        Activity activity = this.f6944b;
        Objects.requireNonNull(lgVar);
        try {
            c.d.b.a.c.b bVar = new c.d.b.a.c.b(activity);
            pg pgVarB = lgVar.b(activity);
            Parcel parcelX = pgVarB.X();
            vc2.d(parcelX, bVar);
            Parcel parcelH0 = pgVarB.h0(1, parcelX);
            IBinder strongBinder = parcelH0.readStrongBinder();
            parcelH0.recycle();
            if (strongBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
            return iInterfaceQueryLocalInterface instanceof og ? (og) iInterfaceQueryLocalInterface : new mg(strongBinder);
        } catch (RemoteException | c.d.b.a.c.c.a e2) {
            b.v.c.w1("Could not create remote AdOverlay.", e2);
            return null;
        }
    }

    @Override // c.d.b.a.e.a.bt2
    public final og c(b0 b0Var) {
        return b0Var.M(new c.d.b.a.c.b(this.f6944b));
    }
}
