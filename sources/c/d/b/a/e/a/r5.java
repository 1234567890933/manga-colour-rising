package c.d.b.a.e.a;

import android.os.IInterface;
import android.os.Parcel;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class r5 extends uc2 implements IInterface {
    public r5() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
            df0 df0Var = (df0) this;
            synchronized (df0Var) {
                Object objJ1 = c.d.b.a.c.b.J1(aVarH0);
                if (objJ1 instanceof fe0) {
                    fe0 fe0Var = df0Var.f;
                    if (fe0Var != null) {
                        fe0Var.k(df0Var);
                    }
                    fe0 fe0Var2 = (fe0) objJ1;
                    if (fe0Var2.m.b()) {
                        df0Var.f = fe0Var2;
                        fe0Var2.j(df0Var);
                        df0Var.f.d(df0Var.T1());
                    } else {
                        b.v.c.n1("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
                    }
                } else {
                    b.v.c.t1("Not an instance of InternalNativeAd. This is most likely a transient error");
                }
            }
        } else if (i == 2) {
            df0 df0Var2 = (df0) this;
            synchronized (df0Var2) {
                fe0 fe0Var3 = df0Var2.f;
                if (fe0Var3 != null) {
                    fe0Var3.k(df0Var2);
                    df0Var2.f = null;
                }
            }
        } else {
            if (i != 3) {
                return false;
            }
            c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
            df0 df0Var3 = (df0) this;
            synchronized (df0Var3) {
                if (df0Var3.f != null) {
                    Object objJ2 = c.d.b.a.c.b.J1(aVarH1);
                    if (!(objJ2 instanceof View)) {
                        b.v.c.t1("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                    }
                    fe0 fe0Var4 = df0Var3.f;
                    View view = (View) objJ2;
                    synchronized (fe0Var4) {
                        fe0Var4.k.j(view);
                    }
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
