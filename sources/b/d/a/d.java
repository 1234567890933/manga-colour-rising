package b.d.a;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import c.d.b.a.a.v.b.a1;
import c.d.b.a.e.a.p3;
import c.d.b.a.e.a.q3;
import c.d.b.a.e.a.x92;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements ServiceConnection {

    public class a extends b {
        public a(d dVar, a.a.a.b bVar, ComponentName componentName) {
            super(bVar, componentName);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a.a.a.b c0001a;
        e eVar;
        a.a.a.a.AbstractBinderC0000a abstractBinderC0000a;
        int i = a.a.a.b.a.f0b;
        if (iBinder == null) {
            c0001a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
            c0001a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a.a.a.b)) ? new a.a.a.b.a.C0001a(iBinder) : (a.a.a.b) iInterfaceQueryLocalInterface;
        }
        a aVar = new a(this, c0001a, componentName);
        q3 q3Var = ((x92) this).f8328a.get();
        if (q3Var != null) {
            q3Var.f6802b = aVar;
            try {
                aVar.f1132a.b3(0L);
            } catch (RemoteException unused) {
            }
            p3 p3Var = q3Var.f6804d;
            if (p3Var != null) {
                a1 a1Var = (a1) p3Var;
                q3 q3Var2 = a1Var.f3044a;
                b bVar = q3Var2.f6802b;
                if (bVar == null) {
                    eVar = null;
                    q3Var2.f6801a = eVar;
                } else if (q3Var2.f6801a == null) {
                    b.d.a.a aVar2 = new b.d.a.a(bVar);
                    try {
                        if (bVar.f1132a.Y0(aVar2)) {
                            eVar = new e(bVar.f1132a, aVar2, bVar.f1133b);
                        } else {
                            eVar = null;
                        }
                    } catch (RemoteException unused2) {
                    }
                    q3Var2.f6801a = eVar;
                }
                e eVar2 = q3Var2.f6801a;
                Intent intent = new Intent("android.intent.action.VIEW");
                if (eVar2 != null) {
                    intent.setPackage(eVar2.f1137c.getPackageName());
                }
                Bundle bundle = new Bundle();
                if (eVar2 == null) {
                    abstractBinderC0000a = null;
                } else {
                    abstractBinderC0000a = (a.a.a.a.AbstractBinderC0000a) eVar2.f1136b;
                    Objects.requireNonNull(abstractBinderC0000a);
                }
                bundle.putBinder("android.support.customtabs.extra.SESSION", abstractBinderC0000a);
                intent.putExtras(bundle);
                intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                Context context = a1Var.f3045b;
                intent.setData(a1Var.f3046c);
                Object obj = b.i.c.a.f1379a;
                b.i.c.a.C0024a.b(context, intent, null);
                q3 q3Var3 = a1Var.f3044a;
                Activity activity = (Activity) a1Var.f3045b;
                d dVar = q3Var3.f6803c;
                if (dVar == null) {
                    return;
                }
                activity.unbindService(dVar);
                q3Var3.f6802b = null;
                q3Var3.f6801a = null;
                q3Var3.f6803c = null;
            }
        }
    }
}
