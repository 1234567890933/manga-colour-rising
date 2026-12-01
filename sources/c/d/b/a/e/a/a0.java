package c.d.b.a.e.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.ClientApi;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 extends uc2 implements b0 {
    public a0() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        sf1 sf1VarH0;
        IInterface q11Var;
        x8 w8Var = null;
        switch (i) {
            case 1:
                sf1VarH0 = ((ClientApi) this).H0(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), (hs2) vc2.a(parcel, hs2.CREATOR), parcel.readString(), wc.D3(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 2:
                sf1VarH0 = ((ClientApi) this).A1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), (hs2) vc2.a(parcel, hs2.CREATOR), parcel.readString(), wc.D3(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 3:
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                String string = parcel.readString();
                xc xcVarD3 = wc.D3(parcel.readStrongBinder());
                int i3 = parcel.readInt();
                Context context = (Context) c.d.b.a.c.b.J1(aVarH0);
                q11Var = new q11(ct.c(context, xcVarD3, i3), context, string);
                parcel2.writeNoException();
                vc2.d(parcel2, q11Var);
                return true;
            case 4:
            case 7:
                c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                parcel2.writeNoException();
                vc2.d(parcel2, null);
                return true;
            case 5:
                ff0 ff0Var = new ff0((FrameLayout) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder())), (FrameLayout) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder())), 210402000);
                parcel2.writeNoException();
                vc2.d(parcel2, ff0Var);
                return true;
            case 6:
                c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                xc xcVarD4 = wc.D3(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                Context context2 = (Context) c.d.b.a.c.b.J1(aVarH1);
                bv bvVarU = ct.c(context2, xcVarD4, i4).u();
                Objects.requireNonNull(bvVarU);
                Objects.requireNonNull(context2);
                bvVarU.f3803a = context2;
                sf1VarH0 = bvVarU.a().f.a();
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 8:
                sf1VarH0 = ((ClientApi) this).M(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 9:
                sf1VarH0 = ct.d((Context) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder())), parcel.readInt()).k();
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 10:
                sf1VarH0 = ((ClientApi) this).N0(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), (hs2) vc2.a(parcel, hs2.CREATOR), parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 11:
                q11Var = new df0((View) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder())), (HashMap) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder())), (HashMap) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder())));
                parcel2.writeNoException();
                vc2.d(parcel2, q11Var);
                return true;
            case 12:
                c.d.b.a.c.a aVarH2 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                String string2 = parcel.readString();
                xc xcVarD5 = wc.D3(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                Context context3 = (Context) c.d.b.a.c.b.J1(aVarH2);
                bv bvVarU2 = ct.c(context3, xcVarD5, i5).u();
                Objects.requireNonNull(bvVarU2);
                Objects.requireNonNull(context3);
                bvVarU2.f3803a = context3;
                bvVarU2.f3804b = string2;
                sf1VarH0 = bvVarU2.a().h.a();
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 13:
                c.d.b.a.c.a aVarH3 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                String string3 = parcel.readString();
                xc xcVarD6 = wc.D3(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                Context context4 = (Context) c.d.b.a.c.b.J1(aVarH3);
                lu luVarP = ct.c(context4, xcVarD6, i6).p();
                Objects.requireNonNull(luVarP);
                Objects.requireNonNull(string3);
                luVarP.f5920b = string3;
                Objects.requireNonNull(context4);
                luVarP.f5919a = context4;
                wh1.T0(context4, Context.class);
                wh1.T0(luVarP.f5920b, String.class);
                hv hvVar = luVarP.f5921c;
                Context context5 = luVarP.f5919a;
                String str = luVarP.f5920b;
                Objects.requireNonNull(context5, "instance cannot be null");
                r92 r92Var = new r92(context5);
                Objects.requireNonNull(str, "instance cannot be null");
                r92 r92Var2 = new r92(str);
                w92<nh1> w92Var = hvVar.r0;
                sd1 sd1Var = new sd1(r92Var, w92Var, hvVar.s0);
                zb1 zb1Var = new zb1(w92Var);
                Object obj = p92.f6633c;
                w92 p92Var = zb1Var instanceof p92 ? zb1Var : new p92(zb1Var);
                w92<Executor> w92Var2 = hvVar.o;
                w92<ct> w92Var3 = hvVar.M;
                og1 og1Var = ng1.f6258a;
                ya1 ya1Var = new ya1(r92Var, w92Var2, w92Var3, sd1Var, p92Var, og1Var);
                w92 fb1Var = new fb1(hvVar.M, r92Var, r92Var2, ya1Var instanceof p92 ? ya1Var : new p92(ya1Var), p92Var, hvVar.h);
                if (!(fb1Var instanceof p92)) {
                    fb1Var = new p92(fb1Var);
                }
                bc1 bc1Var = new bc1(r92Var, hvVar.o, hvVar.M, new rd1(r92Var, hvVar.r0, hvVar.s0), p92Var, og1Var);
                w92 hc1Var = new hc1(hvVar.M, r92Var, r92Var2, bc1Var instanceof p92 ? bc1Var : new p92(bc1Var), p92Var);
                if (!(hc1Var instanceof p92)) {
                    hc1Var = new p92(hc1Var);
                }
                sf1VarH0 = i6 >= ((Integer) ct2.j.f.a(w2.X2)).intValue() ? (gc1) hc1Var.a() : (eb1) fb1Var.a();
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 14:
                sf1VarH0 = ct.c((Context) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder())), wc.D3(parcel.readStrongBinder()), parcel.readInt()).w();
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 15:
                sf1VarH0 = ct.c((Context) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder())), wc.D3(parcel.readStrongBinder()), parcel.readInt()).x();
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            case 16:
                c.d.b.a.c.a aVarH4 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                xc xcVarD7 = wc.D3(parcel.readStrongBinder());
                int i7 = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
                    w8Var = iInterfaceQueryLocalInterface instanceof x8 ? (x8) iInterfaceQueryLocalInterface : new w8(strongBinder);
                }
                Context context6 = (Context) c.d.b.a.c.b.J1(aVarH4);
                ru ruVarB = ct.c(context6, xcVarD7, i7).b();
                Objects.requireNonNull(ruVarB);
                Objects.requireNonNull(context6);
                ruVarB.f7163a = context6;
                Objects.requireNonNull(w8Var);
                ruVarB.f7164b = w8Var;
                wh1.T0(ruVarB.f7163a, Context.class);
                wh1.T0(ruVarB.f7164b, x8.class);
                sf1VarH0 = new uu(ruVarB.f7165c, ruVarB.f7163a, ruVarB.f7164b).f.a();
                parcel2.writeNoException();
                vc2.d(parcel2, sf1VarH0);
                return true;
            default:
                return false;
        }
    }
}
