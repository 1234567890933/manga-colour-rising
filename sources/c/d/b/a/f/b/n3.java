package c.d.b.a.f.b;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public abstract class n3 extends c.d.b.a.e.d.s0 implements k3 {
    public n3() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // c.d.b.a.e.d.s0
    public final boolean X(int i, Parcel parcel, Parcel parcel2, int i2) {
        ArrayList arrayList;
        Collection collectionN0;
        switch (i) {
            case 1:
                ((b5) this).j2((p) c.d.b.a.e.d.v.a(parcel, p.CREATOR), (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                v9 v9Var = (v9) c.d.b.a.e.d.v.a(parcel, v9.CREATOR);
                ba baVar = (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR);
                b5 b5Var = (b5) this;
                Objects.requireNonNull(v9Var, "null reference");
                b5Var.T1(baVar);
                b5Var.J1(new q5(b5Var, v9Var, baVar));
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                ba baVar2 = (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR);
                b5 b5Var2 = (b5) this;
                b5Var2.T1(baVar2);
                b5Var2.J1(new s5(b5Var2, baVar2));
                parcel2.writeNoException();
                return true;
            case 5:
                p pVar = (p) c.d.b.a.e.d.v.a(parcel, p.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                b5 b5Var3 = (b5) this;
                Objects.requireNonNull(pVar, "null reference");
                b.v.c.f(string);
                b5Var3.P1(string, true);
                b5Var3.J1(new o5(b5Var3, pVar, string));
                parcel2.writeNoException();
                return true;
            case 6:
                ba baVar3 = (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR);
                b5 b5Var4 = (b5) this;
                b5Var4.T1(baVar3);
                b5Var4.J1(new e5(b5Var4, baVar3));
                parcel2.writeNoException();
                return true;
            case 7:
                ba baVar4 = (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR);
                boolean z = parcel.readInt() != 0;
                b5 b5Var5 = (b5) this;
                b5Var5.T1(baVar4);
                try {
                    List<x9> list = (List) ((FutureTask) b5Var5.f9305b.n().t(new p5(b5Var5, baVar4))).get();
                    arrayList = new ArrayList(list.size());
                    for (x9 x9Var : list) {
                        if (z || !w9.r0(x9Var.f9835c)) {
                            arrayList.add(new v9(x9Var));
                        }
                        break;
                    }
                } catch (InterruptedException | ExecutionException e2) {
                    b5Var5.f9305b.l().f.c("Failed to get user properties. appId", s3.s(baVar4.f9317b), e2);
                    arrayList = null;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                byte[] bArrB0 = ((b5) this).B0((p) c.d.b.a.e.d.v.a(parcel, p.CREATOR), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrB0);
                return true;
            case 10:
                ((b5) this).W2(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                String strK2 = ((b5) this).k2((ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(strK2);
                return true;
            case 12:
                ((b5) this).h3((na) c.d.b.a.e.d.v.a(parcel, na.CREATOR), (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                ((b5) this).h0((na) c.d.b.a.e.d.v.a(parcel, na.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                ClassLoader classLoader = c.d.b.a.e.d.v.f9206a;
                collectionN0 = ((b5) this).n0(string2, string3, parcel.readInt() != 0, (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(collectionN0);
                return true;
            case 15:
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                ClassLoader classLoader2 = c.d.b.a.e.d.v.f9206a;
                collectionN0 = ((b5) this).r1(string4, string5, string6, parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeTypedList(collectionN0);
                return true;
            case 16:
                collectionN0 = ((b5) this).j3(parcel.readString(), parcel.readString(), (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(collectionN0);
                return true;
            case 17:
                collectionN0 = ((b5) this).e3(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedList(collectionN0);
                return true;
            case 18:
                ba baVar5 = (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR);
                b5 b5Var6 = (b5) this;
                b5Var6.P1(baVar5.f9317b, false);
                b5Var6.J1(new j5(b5Var6, baVar5));
                parcel2.writeNoException();
                return true;
            case 19:
                ((b5) this).s2((Bundle) c.d.b.a.e.d.v.a(parcel, Bundle.CREATOR), (ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR));
                parcel2.writeNoException();
                return true;
            case ModuleDescriptor.MODULE_VERSION /* 20 */:
                ((b5) this).C0((ba) c.d.b.a.e.d.v.a(parcel, ba.CREATOR));
                parcel2.writeNoException();
                return true;
        }
    }
}
