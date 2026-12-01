package c.b.a.m;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import b.m.b.c0;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class l implements Handler.Callback {
    public static final b g = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c.b.a.h f2813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<FragmentManager, k> f2814c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<c0, o> f2815d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f2816e;
    public final b f;

    public class a implements b {
    }

    public interface b {
    }

    public l(b bVar) {
        new Bundle();
        this.f = bVar == null ? g : bVar;
        this.f2816e = new Handler(Looper.getMainLooper(), this);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean f(Context context) {
        Activity activityA = a(context);
        return activityA == null || !activityA.isFinishing();
    }

    public c.b.a.h b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (c.b.a.r.j.h() && !(context instanceof Application)) {
            if (context instanceof b.m.b.p) {
                return c((b.m.b.p) context);
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (c.b.a.r.j.g()) {
                    return b(activity.getApplicationContext());
                }
                if (activity.isDestroyed()) {
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                }
                k kVarD = d(activity.getFragmentManager(), null, f(activity));
                c.b.a.h hVar = kVarD.f2811e;
                if (hVar != null) {
                    return hVar;
                }
                c.b.a.b bVarB = c.b.a.b.b(activity);
                b bVar = this.f;
                c.b.a.m.a aVar = kVarD.f2808b;
                m mVar = kVarD.f2809c;
                Objects.requireNonNull((a) bVar);
                c.b.a.h hVar2 = new c.b.a.h(bVarB, aVar, mVar, activity);
                kVarD.f2811e = hVar2;
                return hVar2;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return b(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f2813b == null) {
            synchronized (this) {
                if (this.f2813b == null) {
                    c.b.a.b bVarB2 = c.b.a.b.b(context.getApplicationContext());
                    b bVar2 = this.f;
                    c.b.a.m.b bVar3 = new c.b.a.m.b();
                    g gVar = new g();
                    Context applicationContext = context.getApplicationContext();
                    Objects.requireNonNull((a) bVar2);
                    this.f2813b = new c.b.a.h(bVarB2, bVar3, gVar, applicationContext);
                }
            }
        }
        return this.f2813b;
    }

    public c.b.a.h c(b.m.b.p pVar) {
        if (c.b.a.r.j.g()) {
            return b(pVar.getApplicationContext());
        }
        if (pVar.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        o oVarE = e(pVar.p(), null, f(pVar));
        c.b.a.h hVar = oVarE.Y;
        if (hVar != null) {
            return hVar;
        }
        c.b.a.b bVarB = c.b.a.b.b(pVar);
        b bVar = this.f;
        c.b.a.m.a aVar = oVarE.U;
        m mVar = oVarE.V;
        Objects.requireNonNull((a) bVar);
        c.b.a.h hVar2 = new c.b.a.h(bVarB, aVar, mVar, pVar);
        oVarE.Y = hVar2;
        return hVar2;
    }

    public final k d(FragmentManager fragmentManager, Fragment fragment, boolean z) {
        k kVar = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar == null && (kVar = this.f2814c.get(fragmentManager)) == null) {
            kVar = new k();
            kVar.g = fragment;
            if (fragment != null && fragment.getActivity() != null) {
                kVar.a(fragment.getActivity());
            }
            if (z) {
                kVar.f2808b.d();
            }
            this.f2814c.put(fragmentManager, kVar);
            fragmentManager.beginTransaction().add(kVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f2816e.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return kVar;
    }

    public final o e(c0 c0Var, b.m.b.m mVar, boolean z) {
        o oVar = (o) c0Var.I("com.bumptech.glide.manager");
        if (oVar == null && (oVar = this.f2815d.get(c0Var)) == null) {
            oVar = new o();
            oVar.Z = mVar;
            if (mVar != null && mVar.k() != null) {
                b.m.b.m mVar2 = mVar;
                while (true) {
                    b.m.b.m mVar3 = mVar2.v;
                    if (mVar3 == null) {
                        break;
                    }
                    mVar2 = mVar3;
                }
                c0 c0Var2 = mVar2.s;
                if (c0Var2 != null) {
                    oVar.z0(mVar.k(), c0Var2);
                }
            }
            if (z) {
                oVar.U.d();
            }
            this.f2815d.put(c0Var, oVar);
            b.m.b.a aVar = new b.m.b.a(c0Var);
            aVar.d(0, oVar, "com.bumptech.glide.manager", 1);
            aVar.g(true);
            this.f2816e.obtainMessage(2, c0Var).sendToTarget();
        }
        return oVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        Object obj2;
        int i = message.what;
        Object objRemove = null;
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                z = false;
                obj2 = null;
            } else {
                obj = (c0) message.obj;
                map = this.f2815d;
            }
            if (z && objRemove == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
            }
            return z;
        }
        obj = (FragmentManager) message.obj;
        map = this.f2814c;
        Object obj3 = obj;
        objRemove = map.remove(obj);
        obj2 = obj3;
        if (z) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }
}
