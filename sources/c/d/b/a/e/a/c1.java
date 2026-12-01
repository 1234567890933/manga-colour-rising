package c.d.b.a.e.a;

import android.os.Parcel;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class c1 extends uc2 implements d1 {
    public c1() {
        super("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ((c2) this).f3827b.c();
        } else if (i == 2) {
            Objects.requireNonNull(((c2) this).f3827b);
        } else if (i == 3) {
            ((c2) this).f3827b.b();
        } else if (i == 4) {
            ((c2) this).f3827b.a();
        } else {
            if (i != 5) {
                return false;
            }
            ClassLoader classLoader = vc2.f7895a;
            parcel.readInt();
            Objects.requireNonNull(((c2) this).f3827b);
        }
        parcel2.writeNoException();
        return true;
    }
}
