package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class bt2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f3795a;

    static {
        b0 zVar = null;
        try {
            Object objNewInstance = at2.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                    zVar = iInterfaceQueryLocalInterface instanceof b0 ? (b0) iInterfaceQueryLocalInterface : new z(iBinder);
                }
            } else {
                b.v.c.t1("ClientApi class is not an instance of IBinder.");
            }
        } catch (Exception unused) {
            b.v.c.t1("Failed to instantiate ClientApi class.");
        }
        f3795a = zVar;
    }

    public abstract T a();

    public abstract T b();

    public abstract T c(b0 b0Var);

    public final T d(Context context, boolean z) {
        boolean z2;
        T tE;
        if (!z) {
            im imVar = ct2.j.f3976a;
            if (!im.f(context, 12451000)) {
                b.v.c.h1("Google Play Services is not available.");
                z = true;
            }
        }
        boolean z3 = false;
        boolean z4 = z | (!(DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) <= DynamiteModule.b(context, ModuleDescriptor.MODULE_ID)));
        w2.a(context);
        if (c4.f3835a.d().booleanValue()) {
            z2 = false;
        } else if (c4.f3836b.d().booleanValue()) {
            z2 = true;
            z3 = true;
        } else {
            z3 = z4;
            z2 = false;
        }
        T tB = null;
        if (z3) {
            tE = e();
            if (tE == null && !z2) {
                try {
                    tB = b();
                } catch (RemoteException e2) {
                    b.v.c.w1("Cannot invoke remote loader.", e2);
                }
            }
        } else {
            try {
                tB = b();
            } catch (RemoteException e3) {
                b.v.c.w1("Cannot invoke remote loader.", e3);
            }
            if (tB == null) {
                int iIntValue = n4.f6187a.d().intValue();
                ct2 ct2Var = ct2.j;
                if (ct2Var.h.nextInt(iIntValue) == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", "dynamite_load");
                    bundle.putInt("is_missing", 1);
                    im imVar2 = ct2Var.f3976a;
                    String str = ct2Var.g.f7519b;
                    Objects.requireNonNull(imVar2);
                    im.j(context, str, "gmob-apps", bundle, new gm());
                }
            }
            tE = tB == null ? e() : tB;
        }
        return tE == null ? a() : tE;
    }

    public final T e() {
        b0 b0Var = f3795a;
        if (b0Var == null) {
            b.v.c.t1("ClientApi class cannot be loaded.");
            return null;
        }
        try {
            return c(b0Var);
        } catch (RemoteException e2) {
            b.v.c.w1("Cannot invoke local loader using ClientApi class.", e2);
            return null;
        }
    }
}
