package c.d.b.a.e.d;

import android.net.Uri;
import android.util.Log;
import c.d.b.a.e.a.wh1;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class l2<T> {
    public static final Object g = new Object();

    @Nullable
    public static volatile t2 h;
    public static u2 i;
    public static final AtomicInteger j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q2 f9044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f9046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f9047d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile T f9048e;
    public final boolean f;

    static {
        new AtomicReference();
        i = new u2(n2.f9076a);
        j = new AtomicInteger();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l2(q2 q2Var, String str, Object obj, boolean z, m2 m2Var) {
        if (q2Var.f9119a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f9044a = q2Var;
        this.f9045b = str;
        this.f9046c = obj;
        this.f = z;
    }

    public abstract T a(Object obj);

    public final String b(String str) {
        if (str != null && str.isEmpty()) {
            return this.f9045b;
        }
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf(this.f9045b);
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    public final String c() {
        Objects.requireNonNull(this.f9044a);
        return b("");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2 A[Catch: all -> 0x0146, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00db A[Catch: all -> 0x0146, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e4 A[Catch: all -> 0x0146, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6 A[Catch: all -> 0x0146, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x010c A[Catch: all -> 0x0146, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x011a  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b A[Catch: all -> 0x0146, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0125 A[Catch: all -> 0x0146, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x012a A[Catch: all -> 0x0146, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0139 A[Catch: all -> 0x0146, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013c A[Catch: all -> 0x0146, TryCatch #0 {, blocks: (B:8:0x0021, B:10:0x0025, B:14:0x002d, B:16:0x0044, B:22:0x0055, B:24:0x005b, B:26:0x0069, B:30:0x0086, B:32:0x0090, B:52:0x00e6, B:54:0x00f6, B:56:0x0105, B:58:0x010c, B:61:0x011b, B:63:0x0125, B:65:0x0130, B:64:0x012a, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:43:0x00c2, B:45:0x00d1, B:47:0x00db, B:51:0x00e4, B:28:0x007c, B:33:0x0095, B:35:0x009e, B:37:0x00b0, B:39:0x00bb, B:38:0x00b5, B:70:0x0144), top: B:77:0x0021 }] */
    public final T d() {
        T tA;
        Object objG;
        x2<h2> x2VarZza;
        h2 h2VarC;
        Uri uri;
        String str;
        Map<String, String> map;
        String strValueOf;
        String str2;
        b2 b2VarA;
        Object objG2;
        boolean z = true;
        if (!this.f) {
            u2 u2Var = i;
            String str3 = this.f9045b;
            Objects.requireNonNull(u2Var);
            Objects.requireNonNull(str3, "flagName must not be null");
            wh1.H0(true, "Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.");
        }
        int i2 = j.get();
        if (this.f9047d < i2) {
            synchronized (this) {
                if (this.f9047d < i2) {
                    t2 t2Var = h;
                    wh1.H0(t2Var != null, "Must call PhenotypeFlag.init() first");
                    String str4 = (String) c2.a(t2Var.a()).g("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
                    if (str4 == null || !u1.f9192c.matcher(str4).matches()) {
                        z = false;
                    }
                    String str5 = null;
                    if (!z) {
                        if (this.f9044a.f9119a != null) {
                            b2VarA = j2.a(t2Var.a(), this.f9044a.f9119a) ? y1.a(t2Var.a().getContentResolver(), this.f9044a.f9119a) : null;
                        } else {
                            b2VarA = s2.a(t2Var.a());
                        }
                        if (b2VarA != null && (objG2 = b2VarA.g(c())) != null) {
                            tA = a(objG2);
                        }
                        if (tA != null) {
                            c2 c2VarA = c2.a(t2Var.a());
                            Objects.requireNonNull(this.f9044a);
                            objG = c2VarA.g(b(""));
                            if (objG != null) {
                                tA = a(objG);
                            } else {
                                tA = null;
                            }
                            if (tA != null) {
                                tA = this.f9046c;
                            }
                        }
                        x2VarZza = t2Var.b().zza();
                        if (x2VarZza.b()) {
                            h2VarC = x2VarZza.c();
                            q2 q2Var = this.f9044a;
                            uri = q2Var.f9119a;
                            Objects.requireNonNull(q2Var);
                            str = this.f9045b;
                            Objects.requireNonNull(h2VarC);
                            if (uri != null) {
                                map = h2VarC.f8988a.get(uri.toString());
                                if (map == null) {
                                    strValueOf = String.valueOf(str);
                                    if (strValueOf.length() != 0) {
                                        str2 = "".concat(strValueOf);
                                    } else {
                                        str2 = new String("");
                                    }
                                    str5 = map.get(str2);
                                }
                            }
                            if (str5 == null) {
                                tA = this.f9046c;
                            } else {
                                tA = a(str5);
                            }
                        }
                        this.f9048e = tA;
                        this.f9047d = i2;
                    } else if (Log.isLoggable("PhenotypeFlag", 3)) {
                        String strValueOf2 = String.valueOf(c());
                        Log.d("PhenotypeFlag", strValueOf2.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf2) : new String("Bypass reading Phenotype values for flag: "));
                    }
                    tA = null;
                    if (tA != null) {
                        c2 c2VarA2 = c2.a(t2Var.a());
                        Objects.requireNonNull(this.f9044a);
                        objG = c2VarA2.g(b(""));
                        if (objG != null) {
                            tA = a(objG);
                        } else {
                            tA = null;
                        }
                        if (tA != null) {
                            tA = this.f9046c;
                        }
                    }
                    x2VarZza = t2Var.b().zza();
                    if (x2VarZza.b()) {
                        h2VarC = x2VarZza.c();
                        q2 q2Var2 = this.f9044a;
                        uri = q2Var2.f9119a;
                        Objects.requireNonNull(q2Var2);
                        str = this.f9045b;
                        Objects.requireNonNull(h2VarC);
                        if (uri != null) {
                            map = h2VarC.f8988a.get(uri.toString());
                            if (map == null) {
                                strValueOf = String.valueOf(str);
                                if (strValueOf.length() != 0) {
                                    str2 = "".concat(strValueOf);
                                } else {
                                    str2 = new String("");
                                }
                                str5 = map.get(str2);
                            }
                        }
                        if (str5 == null) {
                            tA = this.f9046c;
                        } else {
                            tA = a(str5);
                        }
                    }
                    this.f9048e = tA;
                    this.f9047d = i2;
                }
            }
        }
        return this.f9048e;
    }
}
