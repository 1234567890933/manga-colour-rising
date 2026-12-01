package c.d.b.a.e.a;

import c.d.b.a.e.a.l22;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public final class f22<T_WRAPPER extends l22<T_ENGINE>, T_ENGINE> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f4459c = Logger.getLogger(f22.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<Provider> f4460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f22<g22, Cipher> f4461e;
    public static final f22<k22, Mac> f;
    public static final f22<h22, KeyAgreement> g;
    public static final f22<j22, KeyPairGenerator> h;
    public static final f22<i22, KeyFactory> i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T_WRAPPER f4462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Provider> f4463b = f4460d;

    static {
        if (wh1.a0()) {
            String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 2; i2++) {
                String str = strArr[i2];
                Provider provider = Security.getProvider(str);
                if (provider != null) {
                    arrayList.add(provider);
                } else {
                    f4459c.logp(Level.INFO, "com.google.crypto.tink.subtle.EngineFactory", "toProviderList", String.format("Provider %s not available", str));
                }
            }
            f4460d = arrayList;
        } else {
            f4460d = new ArrayList();
        }
        f4461e = new f22<>(new g22());
        f = new f22<>(new k22());
        g = new f22<>(new h22());
        h = new f22<>(new j22());
        i = new f22<>(new i22());
    }

    public f22(T_WRAPPER t_wrapper) {
        this.f4462a = t_wrapper;
    }

    public final T_ENGINE a(String str) {
        Iterator<Provider> it = this.f4463b.iterator();
        while (it.hasNext()) {
            try {
                return (T_ENGINE) this.f4462a.a(str, it.next());
            } catch (Exception unused) {
            }
        }
        return (T_ENGINE) this.f4462a.a(str, null);
    }
}
