package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class uu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f7794a = Logger.getLogger(uu1.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentMap<String, su1> f7795b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentMap<String, ru1> f7796c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentMap<String, Boolean> f7797d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentMap<String, tt1<?>> f7798e = new ConcurrentHashMap();
    public static final ConcurrentMap<Class<?>, lu1<?, ?>> f = new ConcurrentHashMap();

    @Deprecated
    public static tt1<?> a(String str) {
        String strValueOf;
        String str2;
        if (str == null) {
            throw new IllegalArgumentException("catalogueName must be non-null.");
        }
        ConcurrentMap<String, tt1<?>> concurrentMap = f7798e;
        Locale locale = Locale.US;
        tt1<?> tt1Var = concurrentMap.get(str.toLowerCase(locale));
        if (tt1Var != null) {
            return tt1Var;
        }
        String strConcat = String.format("no catalogue found for %s. ", str);
        if (str.toLowerCase(locale).startsWith("tinkaead")) {
            strConcat = String.valueOf(strConcat).concat("Maybe call AeadConfig.register().");
        }
        if (str.toLowerCase(locale).startsWith("tinkdeterministicaead")) {
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call DeterministicAeadConfig.register().";
        } else if (str.toLowerCase(locale).startsWith("tinkstreamingaead")) {
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call StreamingAeadConfig.register().";
        } else if (str.toLowerCase(locale).startsWith("tinkhybriddecrypt") || str.toLowerCase(locale).startsWith("tinkhybridencrypt")) {
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call HybridConfig.register().";
        } else if (str.toLowerCase(locale).startsWith("tinkmac")) {
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call MacConfig.register().";
        } else {
            if (!str.toLowerCase(locale).startsWith("tinkpublickeysign") && !str.toLowerCase(locale).startsWith("tinkpublickeyverify")) {
                if (str.toLowerCase(locale).startsWith("tink")) {
                    strValueOf = String.valueOf(strConcat);
                    str2 = "Maybe call TinkConfig.register().";
                }
                throw new GeneralSecurityException(strConcat);
            }
            strValueOf = String.valueOf(strConcat);
            str2 = "Maybe call SignatureConfig.register().";
        }
        strConcat = strValueOf.concat(str2);
        throw new GeneralSecurityException(strConcat);
    }

    public static synchronized <P> void b(zt1<P> zt1Var, boolean z) {
        try {
            if (zt1Var == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            String strA = ((au1) zt1Var).f3588a.a();
            i(strA, zt1Var.getClass(), z);
            f7795b.putIfAbsent(strA, new ou1(zt1Var));
            f7797d.put(strA, Boolean.valueOf(z));
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized <KeyProtoT extends b62> void c(du1<KeyProtoT> du1Var, boolean z) {
        String strA = du1Var.a();
        i(strA, du1Var.getClass(), true);
        ConcurrentMap<String, su1> concurrentMap = f7795b;
        if (!concurrentMap.containsKey(strA)) {
            concurrentMap.put(strA, new pu1(du1Var));
            f7796c.put(strA, new ru1(du1Var));
        }
        f7797d.put(strA, Boolean.TRUE);
    }

    public static synchronized <KeyProtoT extends b62, PublicKeyProtoT extends b62> void d(nu1<KeyProtoT, PublicKeyProtoT> nu1Var, du1<PublicKeyProtoT> du1Var, boolean z) {
        Class<?> clsC;
        i("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", nu1Var.getClass(), true);
        i("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", du1Var.getClass(), false);
        ConcurrentMap<String, su1> concurrentMap = f7795b;
        if (concurrentMap.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") && (clsC = concurrentMap.get("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").c()) != null && !clsC.equals(du1Var.getClass())) {
            f7794a.logp(Level.WARNING, "com.google.crypto.tink.Registry", "registerAsymmetricKeyManagers", "Attempted overwrite of a registered key manager for key type type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey with inconsistent public key type type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
            throw new GeneralSecurityException(String.format("public key manager corresponding to %s is already registered with %s, cannot be re-registered with %s", nu1Var.getClass().getName(), clsC.getName(), du1Var.getClass().getName()));
        }
        if (!concurrentMap.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") || concurrentMap.get("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").c() == null) {
            concurrentMap.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new qu1(nu1Var, du1Var));
            f7796c.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new ru1(nu1Var));
        }
        ConcurrentMap<String, Boolean> concurrentMap2 = f7797d;
        concurrentMap2.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", Boolean.TRUE);
        if (!concurrentMap.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
            concurrentMap.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", new pu1(du1Var));
        }
        concurrentMap2.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", Boolean.FALSE);
    }

    public static synchronized <B, P> void e(lu1<B, P> lu1Var) {
        try {
            if (lu1Var == null) {
                throw new IllegalArgumentException("wrapper must be non-null");
            }
            Class<P> clsA = lu1Var.a();
            ConcurrentMap<Class<?>, lu1<?, ?>> concurrentMap = f;
            if (concurrentMap.containsKey(clsA)) {
                lu1<?, ?> lu1Var2 = concurrentMap.get(clsA);
                if (!lu1Var.getClass().equals(lu1Var2.getClass())) {
                    Logger logger = f7794a;
                    Level level = Level.WARNING;
                    String strValueOf = String.valueOf(clsA);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 56);
                    sb.append("Attempted overwrite of a registered SetWrapper for type ");
                    sb.append(strValueOf);
                    logger.logp(level, "com.google.crypto.tink.Registry", "registerPrimitiveWrapper", sb.toString());
                    throw new GeneralSecurityException(String.format("SetWrapper for primitive (%s) is already registered to be %s, cannot be re-registered with %s", clsA.getName(), lu1Var2.getClass().getName(), lu1Var.getClass().getName()));
                }
            }
            concurrentMap.put(clsA, lu1Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized b62 f(j02 j02Var) {
        zt1<?> zt1VarA;
        zt1VarA = h(j02Var.v()).a();
        if (!f7797d.get(j02Var.v()).booleanValue()) {
            String strValueOf = String.valueOf(j02Var.v());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(strValueOf) : new String("newKey-operation not permitted for key type "));
        }
        return ((au1) zt1VarA).a(j02Var.w());
    }

    public static <P> P g(String str, b62 b62Var, Class<P> cls) throws GeneralSecurityException {
        au1 au1Var = (au1) j(str, cls);
        String name = au1Var.f3588a.f4194a.getName();
        String strConcat = name.length() != 0 ? "Expected proto of type ".concat(name) : new String("Expected proto of type ");
        if (au1Var.f3588a.f4194a.isInstance(b62Var)) {
            return (P) au1Var.c(b62Var);
        }
        throw new GeneralSecurityException(strConcat);
    }

    public static synchronized su1 h(String str) {
        ConcurrentMap<String, su1> concurrentMap;
        concurrentMap = f7795b;
        if (!concurrentMap.containsKey(str)) {
            String strValueOf = String.valueOf(str);
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "No key manager found for key type ".concat(strValueOf) : new String("No key manager found for key type "));
        }
        return concurrentMap.get(str);
    }

    public static synchronized void i(String str, Class<?> cls, boolean z) {
        ConcurrentMap<String, su1> concurrentMap = f7795b;
        if (concurrentMap.containsKey(str)) {
            su1 su1Var = concurrentMap.get(str);
            if (!su1Var.b().equals(cls)) {
                f7794a.logp(Level.WARNING, "com.google.crypto.tink.Registry", "ensureKeyManagerInsertable", str.length() != 0 ? "Attempted overwrite of a registered key manager for key type ".concat(str) : new String("Attempted overwrite of a registered key manager for key type "));
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", str, su1Var.b().getName(), cls.getName()));
            }
            if (!z || f7797d.get(str).booleanValue()) {
            } else {
                throw new GeneralSecurityException(str.length() != 0 ? "New keys are already disallowed for key type ".concat(str) : new String("New keys are already disallowed for key type "));
            }
        }
    }

    public static <P> zt1<P> j(String str, Class<P> cls) throws GeneralSecurityException {
        su1 su1VarH = h(str);
        if (su1VarH.e().contains(cls)) {
            return su1VarH.d(cls);
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(su1VarH.b());
        Set<Class<?>> setE = su1VarH.e();
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Class<?> cls2 : setE) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(cls2.getCanonicalName());
            z = false;
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder(c.a.a.a.a.b(name.length(), 77, strValueOf.length(), String.valueOf(string).length()));
        c.a.a.a.a.k(sb2, "Primitive type ", name, " not supported by key manager of type ", strValueOf);
        throw new GeneralSecurityException(c.a.a.a.a.f(sb2, ", supported primitives: ", string));
    }

    public static <P> P k(String str, x32 x32Var, Class<P> cls) {
        au1 au1Var = (au1) j(str, cls);
        Objects.requireNonNull(au1Var);
        try {
            return (P) au1Var.c(au1Var.f3588a.c(x32Var));
        } catch (j52 e2) {
            String name = au1Var.f3588a.f4194a.getName();
            throw new GeneralSecurityException(name.length() != 0 ? "Failures parsing proto of type ".concat(name) : new String("Failures parsing proto of type "), e2);
        }
    }
}
