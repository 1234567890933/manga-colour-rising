package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcel;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class xs extends uc2 implements ys {
    public xs() {
        super("com.google.android.gms.ads.measurement.IAppMeasurementProxy");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        String strJ;
        switch (i) {
            case 1:
                ((nc) this).f6229b.f9270a.a((Bundle) vc2.a(parcel, Bundle.CREATOR), false);
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundleA = ((nc) this).f6229b.f9270a.a((Bundle) vc2.a(parcel, Bundle.CREATOR), true);
                parcel2.writeNoException();
                vc2.c(parcel2, bundleA);
                return true;
            case 3:
                ((nc) this).f6229b.f9270a.e(parcel.readString(), parcel.readString(), (Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 4:
                String string = parcel.readString();
                String string2 = parcel.readString();
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                c.d.b.a.f.a.a aVar = ((nc) this).f6229b;
                Object objJ1 = aVarH0 != null ? c.d.b.a.c.b.J1(aVarH0) : null;
                c.d.b.a.e.d.g gVar = aVar.f9270a;
                Objects.requireNonNull(gVar);
                gVar.f8962c.execute(new c.d.b.a.e.d.b0(gVar, string, string2, objJ1, true));
                parcel2.writeNoException();
                return true;
            case 5:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                ClassLoader classLoader = vc2.f7895a;
                Map<String, Object> mapC = ((nc) this).f6229b.f9270a.c(string3, string4, parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeMap(mapC);
                return true;
            case 6:
                int i3 = ((nc) this).f6229b.f9270a.i(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 7:
                Bundle bundle = (Bundle) vc2.a(parcel, Bundle.CREATOR);
                c.d.b.a.e.d.g gVar2 = ((nc) this).f6229b.f9270a;
                Objects.requireNonNull(gVar2);
                gVar2.f8962c.execute(new c.d.b.a.e.d.i(gVar2, bundle));
                parcel2.writeNoException();
                return true;
            case 8:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                Bundle bundle2 = (Bundle) vc2.a(parcel, Bundle.CREATOR);
                c.d.b.a.e.d.g gVar3 = ((nc) this).f6229b.f9270a;
                Objects.requireNonNull(gVar3);
                gVar3.f8962c.execute(new c.d.b.a.e.d.l(gVar3, string5, string6, bundle2));
                parcel2.writeNoException();
                return true;
            case 9:
                List<Bundle> listF = ((nc) this).f6229b.f9270a.f(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeList(listF);
                return true;
            case 10:
                strJ = ((nc) this).j();
                parcel2.writeNoException();
                parcel2.writeString(strJ);
                return true;
            case 11:
                strJ = ((nc) this).k();
                parcel2.writeNoException();
                parcel2.writeString(strJ);
                return true;
            case 12:
                long j = ((nc) this).f6229b.f9270a.j();
                parcel2.writeNoException();
                parcel2.writeLong(j);
                return true;
            case 13:
                String string7 = parcel.readString();
                c.d.b.a.e.d.g gVar4 = ((nc) this).f6229b.f9270a;
                Objects.requireNonNull(gVar4);
                gVar4.f8962c.execute(new c.d.b.a.e.d.q(gVar4, string7));
                parcel2.writeNoException();
                return true;
            case 14:
                String string8 = parcel.readString();
                c.d.b.a.e.d.g gVar5 = ((nc) this).f6229b.f9270a;
                Objects.requireNonNull(gVar5);
                gVar5.f8962c.execute(new c.d.b.a.e.d.p(gVar5, string8));
                parcel2.writeNoException();
                return true;
            case 15:
                ((nc) this).P2(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 16:
                strJ = ((nc) this).z();
                parcel2.writeNoException();
                parcel2.writeString(strJ);
                return true;
            case 17:
                strJ = ((nc) this).r();
                parcel2.writeNoException();
                parcel2.writeString(strJ);
                return true;
            case 18:
                strJ = ((nc) this).f6229b.f9270a.g;
                parcel2.writeNoException();
                parcel2.writeString(strJ);
                return true;
            case 19:
                Bundle bundle3 = (Bundle) vc2.a(parcel, Bundle.CREATOR);
                c.d.b.a.e.d.g gVar6 = ((nc) this).f6229b.f9270a;
                Objects.requireNonNull(gVar6);
                gVar6.f8962c.execute(new c.d.b.a.e.d.n(gVar6, bundle3));
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
