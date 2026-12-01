package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class oi extends uc2 implements IInterface {
    public oi() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01f4 A[Catch: all -> 0x022d, TryCatch #3 {, blocks: (B:96:0x01c3, B:100:0x01db, B:104:0x01e3, B:105:0x01f4, B:107:0x01fa, B:110:0x020d), top: B:123:0x01c3, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01fa A[Catch: all -> 0x022d, TryCatch #3 {, blocks: (B:96:0x01c3, B:100:0x01db, B:104:0x01e3, B:105:0x01f4, B:107:0x01fa, B:110:0x020d), top: B:123:0x01c3, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x020c  */
    /* JADX WARN: Code duplicated, block: B:110:0x020d A[Catch: all -> 0x022d, TRY_LEAVE, TryCatch #3 {, blocks: (B:96:0x01c3, B:100:0x01db, B:104:0x01e3, B:105:0x01f4, B:107:0x01fa, B:110:0x020d), top: B:123:0x01c3, inners: #1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        k40 k40Var;
        w vVar;
        qi piVar = null;
        ni niVar = null;
        str = null;
        String str = null;
        if (i == 1) {
            ri riVar = (ri) vc2.a(parcel, ri.CREATOR);
            sf1 sf1Var = (sf1) this;
            synchronized (sf1Var) {
                b.v.c.e("loadAd must be called on the main UI thread.");
                String str2 = riVar.f7099c;
                String str3 = (String) ct2.j.f.a(w2.Y2);
                if (str3 != null && str2 != null) {
                    try {
                        if (!Pattern.matches(str3, str2)) {
                            if (sf1Var.P()) {
                                df1 df1Var = new df1();
                                sf1Var.f7268e = null;
                                kf1 kf1Var = sf1Var.f7265b;
                                kf1Var.g.o.f3884a = 1;
                                kf1Var.b(riVar.f7098b, riVar.f7099c, df1Var, new qf1(sf1Var));
                            } else if (!((Boolean) ct2.j.f.a(w2.a3)).booleanValue()) {
                                df1 df1Var2 = new df1();
                                sf1Var.f7268e = null;
                                kf1 kf1Var2 = sf1Var.f7265b;
                                kf1Var2.g.o.f3884a = 1;
                                kf1Var2.b(riVar.f7098b, riVar.f7099c, df1Var2, new qf1(sf1Var));
                            }
                        }
                    } catch (RuntimeException e2) {
                        am amVar = c.d.b.a.a.v.u.B.g;
                        ih.c(amVar.f3527e, amVar.f).a(e2, "NonagonUtil.isPatternMatched");
                    }
                } else if (sf1Var.P()) {
                    df1 df1Var3 = new df1();
                    sf1Var.f7268e = null;
                    kf1 kf1Var3 = sf1Var.f7265b;
                    kf1Var3.g.o.f3884a = 1;
                    kf1Var3.b(riVar.f7098b, riVar.f7099c, df1Var3, new qf1(sf1Var));
                } else if (!((Boolean) ct2.j.f.a(w2.a3)).booleanValue()) {
                    df1 df1Var4 = new df1();
                    sf1Var.f7268e = null;
                    kf1 kf1Var4 = sf1Var.f7265b;
                    kf1Var4.g.o.f3884a = 1;
                    kf1Var4.b(riVar.f7098b, riVar.f7099c, df1Var4, new qf1(sf1Var));
                }
                return true;
            }
        }
        if (i == 2) {
            sf1 sf1Var2 = (sf1) this;
            synchronized (sf1Var2) {
                sf1Var2.F3(null);
            }
        } else if (i != 3) {
            i = 0;
            int i3 = 0;
            if (i != 34) {
                switch (i) {
                    case 5:
                        b.v.c.e("isLoaded must be called on the main UI thread.");
                        boolean zP = ((sf1) this).P();
                        parcel2.writeNoException();
                        ClassLoader classLoader = vc2.f7895a;
                        parcel2.writeInt(zP ? 1 : 0);
                        return true;
                    case 6:
                        ((sf1) this).D(null);
                        break;
                    case 7:
                        ((sf1) this).M1(null);
                        break;
                    case 8:
                        ((sf1) this).D3(null);
                        break;
                    case 9:
                        ((sf1) this).D(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                        break;
                    case 10:
                        ((sf1) this).M1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                        break;
                    case 11:
                        ((sf1) this).D3(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                        break;
                    case 12:
                        sf1 sf1Var3 = (sf1) this;
                        synchronized (sf1Var3) {
                            mj0 mj0Var = sf1Var3.f7268e;
                            if (mj0Var != null && (k40Var = mj0Var.f) != null) {
                                str = k40Var.f5547b;
                            }
                            break;
                        }
                        parcel2.writeNoException();
                        parcel2.writeString(str);
                        return true;
                    case 13:
                        String string = parcel.readString();
                        sf1 sf1Var4 = (sf1) this;
                        synchronized (sf1Var4) {
                            b.v.c.e("setUserId must be called on the main UI thread.");
                            sf1Var4.f7267d.f5183a = string;
                            break;
                        }
                        break;
                    case 14:
                        IBinder strongBinder = parcel.readStrongBinder();
                        if (strongBinder == null) {
                            vVar = null;
                        } else {
                            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                            vVar = iInterfaceQueryLocalInterface instanceof w ? (w) iInterfaceQueryLocalInterface : new v(strongBinder);
                        }
                        sf1 sf1Var5 = (sf1) this;
                        b.v.c.e("setAdMetadataListener can only be called from the UI thread.");
                        if (vVar != null) {
                            sf1Var5.f7266c.f3697c.set(new rf1(sf1Var5, vVar));
                        } else {
                            sf1Var5.f7266c.f3697c.set(null);
                        }
                        break;
                    case 15:
                        Bundle bundleE3 = ((sf1) this).E3();
                        parcel2.writeNoException();
                        vc2.c(parcel2, bundleE3);
                        return true;
                    case 16:
                        IBinder strongBinder2 = parcel.readStrongBinder();
                        if (strongBinder2 != null) {
                            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                            niVar = iInterfaceQueryLocalInterface2 instanceof ni ? (ni) iInterfaceQueryLocalInterface2 : new ni(strongBinder2);
                        }
                        b.v.c.e("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
                        ((sf1) this).f7266c.h.set(niVar);
                        break;
                    case 17:
                        parcel.readString();
                        break;
                    case 18:
                        ((sf1) this).F3(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                        break;
                    case 19:
                        ((sf1) this).G3(parcel.readString());
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 20 */:
                        mj0 mj0Var2 = ((sf1) this).f7268e;
                        if (mj0Var2 != null) {
                            ir irVar = mj0Var2.j.get();
                            if (((irVar == null || irVar.L()) ? false : true) != false) {
                                i3 = 1;
                            }
                        }
                        parcel2.writeNoException();
                        ClassLoader classLoader2 = vc2.f7895a;
                        parcel2.writeInt(i3);
                        return true;
                    case 21:
                        x0 x0VarO = ((sf1) this).o();
                        parcel2.writeNoException();
                        vc2.d(parcel2, x0VarO);
                        return true;
                    default:
                        return false;
                }
            } else {
                ClassLoader classLoader3 = vc2.f7895a;
                ((sf1) this).H3(parcel.readInt() != 0);
            }
        } else {
            IBinder strongBinder3 = parcel.readStrongBinder();
            if (strongBinder3 != null) {
                IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                piVar = iInterfaceQueryLocalInterface3 instanceof qi ? (qi) iInterfaceQueryLocalInterface3 : new pi(strongBinder3);
            }
            b.v.c.e("setRewardedVideoAdListener can only be called from the UI thread.");
            ((sf1) this).f7266c.f.set(piVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
