package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class ld extends uc2 implements md {
    public ld() {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str;
        IInterface iInterfaceF;
        int i3;
        c.d.b.a.c.b bVar = null;
        switch (i) {
            case 2:
                str = ((ee) this).f4308b.f2937a;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 3:
                List listD = ((ee) this).d();
                parcel2.writeNoException();
                parcel2.writeList(listD);
                return true;
            case 4:
                str = ((ee) this).f4308b.f2939c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 5:
                iInterfaceF = ((ee) this).f();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceF);
                return true;
            case 6:
                str = ((ee) this).f4308b.f2941e;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 7:
                str = ((ee) this).f4308b.f;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 8:
                Double d2 = ((ee) this).f4308b.g;
                double dDoubleValue = d2 != null ? d2.doubleValue() : -1.0d;
                parcel2.writeNoException();
                parcel2.writeDouble(dDoubleValue);
                return true;
            case 9:
                str = ((ee) this).f4308b.h;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                str = ((ee) this).f4308b.i;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 11:
                iInterfaceF = ((ee) this).p();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceF);
                return true;
            case 12:
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 13:
                Objects.requireNonNull(((ee) this).f4308b);
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 14:
                ((ee) this).l();
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 15:
                Object obj = ((ee) this).f4308b.k;
                if (obj != null) {
                    bVar = new c.d.b.a.c.b(obj);
                }
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 16:
                Bundle bundle = ((ee) this).f4308b.l;
                parcel2.writeNoException();
                vc2.c(parcel2, bundle);
                return true;
            case 17:
                boolean z = ((ee) this).f4308b.m;
                parcel2.writeNoException();
                i3 = z;
                ClassLoader classLoader = vc2.f7895a;
                parcel2.writeInt(i3);
                return true;
            case 18:
                boolean z2 = ((ee) this).f4308b.n;
                parcel2.writeNoException();
                i3 = z2;
                ClassLoader classLoader2 = vc2.f7895a;
                parcel2.writeInt(i3);
                return true;
            case 19:
                Objects.requireNonNull(((ee) this).f4308b);
                parcel2.writeNoException();
                return true;
            case ModuleDescriptor.MODULE_VERSION /* 20 */:
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                c.d.a.d.h hVar = ((ee) this).f4308b;
                Objects.requireNonNull(hVar);
                parcel2.writeNoException();
                return true;
            case 21:
                ((ee) this).l1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 22:
                c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                c.d.a.d.h hVar2 = ((ee) this).f4308b;
                Objects.requireNonNull(hVar2);
                parcel2.writeNoException();
                return true;
            case 23:
                Objects.requireNonNull(((ee) this).f4308b);
                parcel2.writeNoException();
                parcel2.writeFloat(0.0f);
                return true;
            case 24:
                Objects.requireNonNull(((ee) this).f4308b);
                parcel2.writeNoException();
                parcel2.writeFloat(0.0f);
                return true;
            case 25:
                Objects.requireNonNull(((ee) this).f4308b);
                parcel2.writeNoException();
                parcel2.writeFloat(0.0f);
                return true;
            default:
                return false;
        }
    }
}
