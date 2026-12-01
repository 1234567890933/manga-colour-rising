package c.d.b.a.e.a;

import android.os.Parcel;
import android.view.View;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class y5 extends uc2 implements z5 {
    public y5() {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        b.f.h<String, String> hVar;
        String orDefault;
        b.f.h<String, y4> hVar2;
        y4 orDefault2;
        b.f.h<String, y4> hVar3;
        b.f.h<String, String> hVar4;
        fe0 fe0Var;
        int i3 = 0;
        switch (i) {
            case 1:
                String string = parcel.readString();
                ke0 ke0Var = ((mi0) this).f6062c;
                synchronized (ke0Var) {
                    hVar = ke0Var.s;
                }
                orDefault = hVar.getOrDefault(string, null);
                parcel2.writeNoException();
                parcel2.writeString(orDefault);
                return true;
            case 2:
                String string2 = parcel.readString();
                ke0 ke0Var2 = ((mi0) this).f6062c;
                synchronized (ke0Var2) {
                    hVar2 = ke0Var2.r;
                }
                orDefault2 = hVar2.getOrDefault(string2, null);
                parcel2.writeNoException();
                vc2.d(parcel2, orDefault2);
                return true;
            case 3:
                mi0 mi0Var = (mi0) this;
                ke0 ke0Var3 = mi0Var.f6062c;
                synchronized (ke0Var3) {
                    hVar3 = ke0Var3.r;
                }
                ke0 ke0Var4 = mi0Var.f6062c;
                synchronized (ke0Var4) {
                    hVar4 = ke0Var4.s;
                }
                String[] strArr = new String[hVar3.f1180d + hVar4.f1180d];
                int i4 = 0;
                int i5 = 0;
                while (i4 < hVar3.f1180d) {
                    strArr[i5] = hVar3.h(i4);
                    i4++;
                    i5++;
                }
                while (i3 < hVar4.f1180d) {
                    strArr[i5] = hVar4.h(i3);
                    i3++;
                    i5++;
                }
                List<String> listAsList = Arrays.asList(strArr);
                parcel2.writeNoException();
                parcel2.writeStringList(listAsList);
                return true;
            case 4:
                orDefault = ((mi0) this).f6062c.h();
                parcel2.writeNoException();
                parcel2.writeString(orDefault);
                return true;
            case 5:
                ((mi0) this).D3(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 6:
                ((mi0) this).h();
                parcel2.writeNoException();
                return true;
            case 7:
                orDefault2 = ((mi0) this).f6062c.s();
                parcel2.writeNoException();
                vc2.d(parcel2, orDefault2);
                return true;
            case 8:
                mi0 mi0Var2 = (mi0) this;
                fe0 fe0Var2 = mi0Var2.f6064e;
                if (fe0Var2 != null) {
                    fe0Var2.b();
                }
                mi0Var2.f6064e = null;
                mi0Var2.f6063d = null;
                parcel2.writeNoException();
                return true;
            case 9:
                c.d.b.a.c.b bVar = new c.d.b.a.c.b(((mi0) this).f6061b);
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 10:
                boolean zH = ((mi0) this).H(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                ClassLoader classLoader = vc2.f7895a;
                parcel2.writeInt(zH ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                vc2.d(parcel2, null);
                return true;
            case 12:
                mi0 mi0Var3 = (mi0) this;
                fe0 fe0Var3 = mi0Var3.f6064e;
                if ((fe0Var3 == null || fe0Var3.m.c()) && mi0Var3.f6062c.j() != null && mi0Var3.f6062c.i() == null) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = vc2.f7895a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                mi0 mi0Var4 = (mi0) this;
                c.d.b.a.c.a aVarK = mi0Var4.f6062c.k();
                if (aVarK != null) {
                    c.d.b.a.a.v.u.B.v.Z(aVarK);
                    if (((Boolean) ct2.j.f.a(w2.U2)).booleanValue() && mi0Var4.f6062c.j() != null) {
                        mi0Var4.f6062c.j().c("onSdkLoaded", new b.f.a());
                    }
                    i3 = 1;
                } else {
                    b.v.c.t1("Trying to start OMID session before creation.");
                }
                parcel2.writeNoException();
                ClassLoader classLoader3 = vc2.f7895a;
                parcel2.writeInt(i3);
                return true;
            case 14:
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                mi0 mi0Var5 = (mi0) this;
                Object objJ1 = c.d.b.a.c.b.J1(aVarH0);
                if ((objJ1 instanceof View) && mi0Var5.f6062c.k() != null && (fe0Var = mi0Var5.f6064e) != null) {
                    fe0Var.d((View) objJ1);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                ((mi0) this).E3();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
