package c.d.d.k;

import android.text.TextUtils;
import android.util.Log;
import c.d.b.a.g.t;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c implements d {
    public static final Object k = new Object();
    public static final ThreadFactory l = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.d.c f10415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.d.k.k.c f10416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.d.k.j.c f10417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f10418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.d.d.k.j.b f10419e;
    public final g f;
    public final Object g;
    public final ExecutorService h;
    public String i;
    public final List<h> j;

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f10420a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f10420a.getAndIncrement())));
        }
    }

    public c(c.d.d.c cVar, c.d.d.m.f fVar, c.d.d.i.c cVar2) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        ThreadFactory threadFactory = l;
        new ThreadPoolExecutor(0, 1, 30L, timeUnit, linkedBlockingQueue, threadFactory);
        cVar.a();
        c.d.d.k.k.c cVar3 = new c.d.d.k.k.c(cVar.f10340a, fVar, cVar2);
        c.d.d.k.j.c cVar4 = new c.d.d.k.j.c(cVar);
        i iVar = new i();
        c.d.d.k.j.b bVar = new c.d.d.k.j.b(cVar);
        g gVar = new g();
        this.g = new Object();
        this.i = null;
        this.j = new ArrayList();
        this.f10415a = cVar;
        this.f10416b = cVar3;
        this.f10417c = cVar4;
        this.f10418d = iVar;
        this.f10419e = bVar;
        this.f = gVar;
        this.h = new ThreadPoolExecutor(0, 1, 30L, timeUnit, new LinkedBlockingQueue(), threadFactory);
    }

    public static c e() {
        c.d.d.c cVarB = c.d.d.c.b();
        b.v.c.c(true, "Null is not a valid value of FirebaseApp.");
        cVarB.a();
        return (c) cVarB.f10343d.a(d.class);
    }

    public final c.d.d.k.j.d a(c.d.d.k.j.d dVar) throws IOException {
        c.d.d.k.k.e eVarE;
        c.d.d.k.k.e.b bVar;
        c.d.d.k.k.b.C0099b c0099b;
        c.d.d.k.k.c cVar = this.f10416b;
        String strB = b();
        c.d.d.k.j.a aVar = (c.d.d.k.j.a) dVar;
        String str = aVar.f10428b;
        String strF = f();
        String str2 = aVar.f10431e;
        Objects.requireNonNull(cVar);
        int i = 0;
        URL url = new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", String.format("projects/%s/installations/%s/authTokens:generate", strF, str)));
        while (true) {
            if (i > 1) {
                throw new IOException();
            }
            HttpURLConnection httpURLConnectionB = cVar.b(url, strB);
            try {
                httpURLConnectionB.setRequestMethod("POST");
                httpURLConnectionB.addRequestProperty("Authorization", "FIS_v2 " + str2);
                cVar.g(httpURLConnectionB);
                int responseCode = httpURLConnectionB.getResponseCode();
                if (responseCode == 200) {
                    eVarE = cVar.e(httpURLConnectionB);
                } else {
                    c.d.d.k.k.c.a(httpURLConnectionB, null, strB, strF);
                    if (responseCode == 401 || responseCode == 404) {
                        c.d.d.k.k.e.a aVarA = c.d.d.k.k.e.a();
                        bVar = c.d.d.k.k.e.b.AUTH_ERROR;
                        c0099b = (c.d.d.k.k.b.C0099b) aVarA;
                    } else {
                        if (responseCode != 429 && (responseCode < 500 || responseCode >= 600)) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            c.d.d.k.k.e.a aVarA2 = c.d.d.k.k.e.a();
                            bVar = c.d.d.k.k.e.b.BAD_CONFIG;
                            c0099b = (c.d.d.k.k.b.C0099b) aVarA2;
                        }
                        i++;
                        httpURLConnectionB.disconnect();
                    }
                    c0099b.f10457c = bVar;
                    eVarE = c0099b.a();
                }
                httpURLConnectionB.disconnect();
                c.d.d.k.k.b bVar2 = (c.d.d.k.k.b) eVarE;
                int iOrdinal = bVar2.f10454c.ordinal();
                if (iOrdinal == 0) {
                    String str3 = bVar2.f10452a;
                    long j = bVar2.f10453b;
                    long jA = this.f10418d.a();
                    c.d.d.k.j.a.b bVar3 = (c.d.d.k.j.a.b) dVar.i();
                    bVar3.f10434c = str3;
                    bVar3.f10436e = Long.valueOf(j);
                    bVar3.f = Long.valueOf(jA);
                    return bVar3.a();
                }
                if (iOrdinal == 1) {
                    c.d.d.k.j.a.b bVar4 = (c.d.d.k.j.a.b) dVar.i();
                    bVar4.g = "BAD CONFIG";
                    bVar4.b(c.d.d.k.j.c.a.REGISTER_ERROR);
                    return bVar4.a();
                }
                if (iOrdinal != 2) {
                    throw new IOException();
                }
                this.i = null;
                c.d.d.k.j.d.a aVarI = dVar.i();
                aVarI.b(c.d.d.k.j.c.a.NOT_GENERATED);
                return aVarI.a();
            } catch (Throwable th) {
                httpURLConnectionB.disconnect();
                throw th;
            }
        }
    }

    public String b() {
        c.d.d.c cVar = this.f10415a;
        cVar.a();
        return cVar.f10342c.f10349a;
    }

    public String c() {
        c.d.d.c cVar = this.f10415a;
        cVar.a();
        return cVar.f10342c.f10350b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public c.d.b.a.g.f<String> d() {
        c.d.d.k.j.d dVarB;
        b.v.c.f(c());
        b.v.c.f(f());
        b.v.c.f(b());
        String strC = c();
        Pattern pattern = i.f10427b;
        b.v.c.c(strC.contains(":"), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        b.v.c.c(i.f10427b.matcher(b()).matches(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        t tVar = new t();
        TResult tresult = this.i;
        if (tresult == 0) {
            synchronized (k) {
                c.d.d.c cVar = this.f10415a;
                cVar.a();
                c.d.d.k.a aVarA = c.d.d.k.a.a(cVar.f10340a, "generatefid.lock");
                try {
                    dVarB = this.f10417c.b();
                    if (dVarB.h()) {
                        String strG = g(dVarB);
                        c.d.d.k.j.c cVar2 = this.f10417c;
                        c.d.d.k.j.a.b bVar = (c.d.d.k.j.a.b) dVarB.i();
                        bVar.f10432a = strG;
                        bVar.b(c.d.d.k.j.c.a.UNREGISTERED);
                        dVarB = bVar.a();
                        cVar2.a(dVarB);
                    }
                    if (aVarA != null) {
                        aVarA.b();
                    }
                } catch (Throwable th) {
                    if (aVarA != null) {
                        aVarA.b();
                    }
                    throw th;
                }
            }
            this.h.execute(new Runnable(this) { // from class: c.d.d.k.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final c f10414b;

                {
                    this.f10414b = this;
                }

                /* JADX WARN: Code duplicated, block: B:28:0x0069 A[Catch: IOException -> 0x00f0, TryCatch #3 {IOException -> 0x00f0, blocks: (B:9:0x0023, B:14:0x0032, B:20:0x0040, B:28:0x0069, B:23:0x0050, B:29:0x006e), top: B:88:0x0023 }] */
                /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                public void run() {
                    c.d.d.k.j.d dVarB2;
                    c.d.d.k.j.d dVarH;
                    Exception iOException;
                    boolean z;
                    c cVar3 = this.f10414b;
                    Object obj = c.k;
                    Objects.requireNonNull(cVar3);
                    Object obj2 = c.k;
                    synchronized (obj2) {
                        c.d.d.c cVar4 = cVar3.f10415a;
                        cVar4.a();
                        a aVarA2 = a.a(cVar4.f10340a, "generatefid.lock");
                        try {
                            dVarB2 = cVar3.f10417c.b();
                            if (aVarA2 != null) {
                                aVarA2.b();
                            }
                        } catch (Throwable th2) {
                            if (aVarA2 != null) {
                                aVarA2.b();
                            }
                            throw th2;
                        }
                    }
                    try {
                        c.d.d.k.j.c.a aVarF = dVarB2.f();
                        c.d.d.k.j.c.a aVar = c.d.d.k.j.c.a.REGISTER_ERROR;
                        if (aVarF == aVar) {
                            dVarH = cVar3.h(dVarB2);
                        } else {
                            if (dVarB2.f() == c.d.d.k.j.c.a.UNREGISTERED) {
                                dVarH = cVar3.h(dVarB2);
                            } else {
                                i iVar = cVar3.f10418d;
                                Objects.requireNonNull(iVar);
                                if (!TextUtils.isEmpty(dVarB2.a())) {
                                    if (dVarB2.b() + dVarB2.g() >= iVar.a() + i.f10426a) {
                                        z = false;
                                    }
                                    if (z) {
                                        return;
                                    } else {
                                        dVarH = cVar3.a(dVarB2);
                                    }
                                }
                                z = true;
                                if (z) {
                                    return;
                                } else {
                                    dVarH = cVar3.a(dVarB2);
                                }
                            }
                        }
                        synchronized (obj2) {
                            c.d.d.c cVar5 = cVar3.f10415a;
                            cVar5.a();
                            a aVarA3 = a.a(cVar5.f10340a, "generatefid.lock");
                            try {
                                cVar3.f10417c.a(dVarH);
                                if (aVarA3 != null) {
                                    aVarA3.b();
                                }
                            } catch (Throwable th3) {
                                if (aVarA3 != null) {
                                    aVarA3.b();
                                }
                                throw th3;
                            }
                        }
                        if (dVarH.f() == c.d.d.k.j.c.a.REGISTERED) {
                            cVar3.i = ((c.d.d.k.j.a) dVarH).f10428b;
                        }
                        if (dVarH.f() == aVar) {
                            iOException = new e(e.a.BAD_CONFIG);
                        } else {
                            if (!dVarH.h()) {
                                synchronized (cVar3.g) {
                                    Iterator<h> it = cVar3.j.iterator();
                                    while (it.hasNext()) {
                                        if (it.next().b(dVarH)) {
                                            it.remove();
                                        }
                                    }
                                }
                                return;
                            }
                            iOException = new IOException("cleared fid due to auth error");
                        }
                        cVar3.i(dVarH, iOException);
                    } catch (IOException e2) {
                        cVar3.i(dVarB2, e2);
                    }
                }
            });
            tresult = ((c.d.d.k.j.a) dVarB).f10428b;
        }
        synchronized (tVar.f9897a) {
            if (!tVar.f9899c) {
                tVar.f9899c = true;
                tVar.f9901e = tresult;
                tVar.f9898b.a(tVar);
            }
        }
        return tVar;
    }

    public String f() {
        c.d.d.c cVar = this.f10415a;
        cVar.a();
        return cVar.f10342c.g;
    }

    public final String g(c.d.d.k.j.d dVar) {
        String string;
        c.d.d.c cVar = this.f10415a;
        cVar.a();
        if (cVar.f10341b.equals("CHIME_ANDROID_SDK") || this.f10415a.f()) {
            if (((c.d.d.k.j.a) dVar).f10429c == c.d.d.k.j.c.a.ATTEMPT_MIGRATION) {
                c.d.d.k.j.b bVar = this.f10419e;
                synchronized (bVar.f10438a) {
                    synchronized (bVar.f10438a) {
                        string = bVar.f10438a.getString("|S|id", null);
                    }
                    if (string == null) {
                        string = bVar.a();
                    }
                }
                return TextUtils.isEmpty(string) ? this.f.a() : string;
            }
        }
        return this.f.a();
    }

    public final c.d.d.k.j.d h(c.d.d.k.j.d dVar) throws IOException {
        HttpURLConnection httpURLConnectionB;
        c.d.d.k.k.d dVarD;
        c.d.d.k.j.a aVar = (c.d.d.k.j.a) dVar;
        int i = 0;
        String string = null;
        if (aVar.f10428b.length() == 11) {
            c.d.d.k.j.b bVar = this.f10419e;
            synchronized (bVar.f10438a) {
                for (String str : c.d.d.k.j.b.f10437c) {
                    String string2 = bVar.f10438a.getString("|T|" + bVar.f10439b + "|" + str, null);
                    if (string2 != null && !string2.isEmpty()) {
                        if (!string2.startsWith("{")) {
                            string = string2;
                            break;
                        }
                        try {
                            string = new JSONObject(string2).getString("token");
                            break;
                        } catch (JSONException unused) {
                            break;
                        }
                    }
                }
            }
        }
        c.d.d.k.k.c cVar = this.f10416b;
        String strB = b();
        String str2 = aVar.f10428b;
        String strF = f();
        String strC = c();
        Objects.requireNonNull(cVar);
        URL url = new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", String.format("projects/%s/installations", strF)));
        while (true) {
            if (i > 1) {
                throw new IOException();
            }
            httpURLConnectionB = cVar.b(url, strB);
            try {
                httpURLConnectionB.setRequestMethod("POST");
                httpURLConnectionB.setDoOutput(true);
                if (string != null) {
                    httpURLConnectionB.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                }
                cVar.f(httpURLConnectionB, str2, strC);
                int responseCode = httpURLConnectionB.getResponseCode();
                if (responseCode == 200) {
                    dVarD = cVar.d(httpURLConnectionB);
                    break;
                }
                c.d.d.k.k.c.a(httpURLConnectionB, strC, strB, strF);
                if (responseCode != 429 && (responseCode < 500 || responseCode >= 600)) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    dVarD = new c.d.d.k.k.a(null, null, null, null, c.d.d.k.k.d.a.BAD_CONFIG, null);
                    break;
                }
                i++;
                httpURLConnectionB.disconnect();
            } catch (Throwable th) {
                httpURLConnectionB.disconnect();
                throw th;
            }
        }
        httpURLConnectionB.disconnect();
        c.d.d.k.k.a aVar2 = (c.d.d.k.k.a) dVarD;
        int iOrdinal = aVar2.f10451e.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new IOException();
            }
            c.d.d.k.j.a.b bVar2 = (c.d.d.k.j.a.b) dVar.i();
            bVar2.g = "BAD CONFIG";
            bVar2.b(c.d.d.k.j.c.a.REGISTER_ERROR);
            return bVar2.a();
        }
        String str3 = aVar2.f10448b;
        String str4 = aVar2.f10449c;
        long jA = this.f10418d.a();
        String strC2 = aVar2.f10450d.c();
        long jD = aVar2.f10450d.d();
        c.d.d.k.j.a.b bVar3 = (c.d.d.k.j.a.b) dVar.i();
        bVar3.f10432a = str3;
        bVar3.b(c.d.d.k.j.c.a.REGISTERED);
        bVar3.f10434c = strC2;
        bVar3.f10435d = str4;
        bVar3.f10436e = Long.valueOf(jD);
        bVar3.f = Long.valueOf(jA);
        return bVar3.a();
    }

    public final void i(c.d.d.k.j.d dVar, Exception exc) {
        synchronized (this.g) {
            Iterator<h> it = this.j.iterator();
            while (it.hasNext()) {
                if (it.next().a(dVar, exc)) {
                    it.remove();
                }
            }
        }
    }
}
