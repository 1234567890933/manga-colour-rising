package c.d.b.a.e.a;

import android.os.RemoteException;
import com.google.ads.mediation.AdUrlAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uc extends wc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Class<? extends Object>, Object> f7658b;

    @Override // c.d.b.a.e.a.xc
    public final ue E(String str) throws RemoteException {
        try {
            return new ff((RtbAdapter) Class.forName(str, false, ye.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (Throwable unused) {
            throw new RemoteException();
        }
    }

    @Override // c.d.b.a.e.a.xc
    public final boolean i0(String str) {
        try {
            return c.d.b.a.a.x.a.class.isAssignableFrom(Class.forName(str, false, uc.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 104);
            sb.append("Could not load custom event implementation class as Adapter: ");
            sb.append(str);
            sb.append(", assuming old custom event implementation.");
            b.v.c.t1(sb.toString());
            return false;
        }
    }

    @Override // c.d.b.a.e.a.xc
    public final ad t(String str) throws RemoteException {
        ad aeVar;
        try {
            try {
                Class<?> cls = Class.forName(str, false, uc.class.getClassLoader());
                if (c.d.a.d.b.class.isAssignableFrom(cls)) {
                    c.d.a.d.b bVar = (c.d.a.d.b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    return new ae(bVar, (c.d.a.d.f) this.f7658b.get(bVar.getAdditionalParametersType()));
                }
                if (c.d.b.a.a.x.f.class.isAssignableFrom(cls)) {
                    return new vd((c.d.b.a.a.x.f) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                }
                if (c.d.b.a.a.x.a.class.isAssignableFrom(cls)) {
                    return new vd((c.d.b.a.a.x.a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                }
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 64);
                sb.append("Could not instantiate mediation adapter: ");
                sb.append(str);
                sb.append(" (not a valid adapter).");
                b.v.c.t1(sb.toString());
                throw new RemoteException();
            } catch (Throwable th) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 43);
                sb2.append("Could not instantiate mediation adapter: ");
                sb2.append(str);
                sb2.append(". ");
                b.v.c.w1(sb2.toString(), th);
                throw new RemoteException();
            }
        } catch (Throwable unused) {
            b.v.c.h1("Reflection failed, retrying using direct instantiation");
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                aeVar = new vd(new AdMobAdapter());
            } else if ("com.google.ads.mediation.AdUrlAdapter".equals(str)) {
                aeVar = new vd(new AdUrlAdapter());
            } else {
                if (!"com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                        CustomEventAdapter customEventAdapter = new CustomEventAdapter();
                        aeVar = new ae(customEventAdapter, (c.d.b.a.a.x.s.c) this.f7658b.get(customEventAdapter.getAdditionalParametersType()));
                    }
                    throw new RemoteException();
                }
                aeVar = new vd(new com.google.android.gms.ads.mediation.customevent.CustomEventAdapter());
            }
            return aeVar;
        }
    }

    @Override // c.d.b.a.e.a.xc
    public final boolean w(String str) {
        try {
            return c.d.b.a.a.x.s.a.class.isAssignableFrom(Class.forName(str, false, uc.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88);
            sb.append("Could not load custom event implementation class: ");
            sb.append(str);
            sb.append(", trying Adapter implementation class.");
            b.v.c.t1(sb.toString());
            return false;
        }
    }
}
