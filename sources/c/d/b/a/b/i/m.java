package c.d.b.a.b.i;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends c.d.b.a.e.c.b implements g {
    public m() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // c.d.b.a.e.c.b
    public final boolean X(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ((v) this).h0(parcel.readInt(), parcel.readStrongBinder(), (Bundle) c.d.b.a.e.c.c.a(parcel, Bundle.CREATOR));
        } else if (i == 2) {
            parcel.readInt();
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            z zVar = (z) c.d.b.a.e.c.c.a(parcel, z.CREATOR);
            v vVar = (v) this;
            b bVar = vVar.f3339b;
            b.v.c.h(bVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            Objects.requireNonNull(zVar, "null reference");
            bVar.t = zVar;
            vVar.h0(i3, strongBinder, zVar.f3343b);
        }
        parcel2.writeNoException();
        return true;
    }
}
