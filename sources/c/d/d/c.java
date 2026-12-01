package c.d.d;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.util.Base64;
import android.util.Log;
import c.d.b.a.b.i.i;
import c.d.d.g.e;
import c.d.d.g.g;
import c.d.d.g.k;
import c.d.d.g.o;
import c.d.d.g.s;
import c.d.d.g.t;
import c.d.d.g.v;
import c.d.d.m.f;
import com.google.firebase.components.ComponentDiscoveryService;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final Object i = new Object();
    public static final Executor j = new d(null);

    @GuardedBy("LOCK")
    public static final Map<String, c> k = new b.f.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.d.e f10342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f10343d;
    public final t<c.d.d.l.a> g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f10344e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final List<b> h = new CopyOnWriteArrayList();

    public interface b {
        void a(boolean z);
    }

    /* JADX INFO: renamed from: c.d.d.c$c, reason: collision with other inner class name */
    @TargetApi(14)
    public static class C0096c implements c.d.b.a.b.h.a.a.InterfaceC0080a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static AtomicReference<C0096c> f10345a = new AtomicReference<>();

        @Override // c.d.b.a.b.h.a.a.InterfaceC0080a
        public void a(boolean z) {
            Object obj = c.i;
            synchronized (c.i) {
                for (c cVar : new ArrayList(c.k.values())) {
                    if (cVar.f10344e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        Iterator<b> it = cVar.h.iterator();
                        while (it.hasNext()) {
                            it.next().a(z);
                        }
                    }
                }
            }
        }
    }

    public static class d implements Executor {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Handler f10346b = new Handler(Looper.getMainLooper());

        public d(a aVar) {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            f10346b.post(runnable);
        }
    }

    @TargetApi(24)
    public static class e extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static AtomicReference<e> f10347b = new AtomicReference<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10348a;

        public e(Context context) {
            this.f10348a = context;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Object obj = c.i;
            synchronized (c.i) {
                Iterator<c> it = c.k.values().iterator();
                while (it.hasNext()) {
                    it.next().d();
                }
            }
            this.f10348a.unregisterReceiver(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0076  */
    /* JADX WARN: Code duplicated, block: B:20:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x016f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3 A[SYNTHETIC] */
    public c(final Context context, String str, c.d.d.e eVar) {
        Bundle bundle;
        List<String> listEmptyList;
        ArrayList arrayList;
        String str2;
        Class<?> cls;
        String str3;
        new CopyOnWriteArrayList();
        Objects.requireNonNull(context, "null reference");
        this.f10340a = context;
        b.v.c.f(str);
        this.f10341b = str;
        Objects.requireNonNull(eVar, "null reference");
        this.f10342c = eVar;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    str3 = ComponentDiscoveryService.class + " has no service info.";
                } else {
                    bundle = serviceInfo.metaData;
                }
                if (bundle == null) {
                    Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                    listEmptyList = Collections.emptyList();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str4 : bundle.keySet()) {
                        if (!"com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str4)) && str4.startsWith("com.google.firebase.components:")) {
                            arrayList2.add(str4.substring(31));
                        }
                    }
                    listEmptyList = arrayList2;
                }
                arrayList = new ArrayList();
                for (String str5 : listEmptyList) {
                    try {
                        cls = Class.forName(str5);
                        if (g.class.isAssignableFrom(cls)) {
                            arrayList.add((g) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                        } else {
                            Log.w("ComponentDiscovery", String.format("Class %s is not an instance of %s", str5, "com.google.firebase.components.ComponentRegistrar"));
                        }
                    } catch (ClassNotFoundException e2) {
                        e = e2;
                        str2 = String.format("Class %s is not an found.", str5);
                        Log.w("ComponentDiscovery", str2, e);
                    } catch (IllegalAccessException e3) {
                        e = e3;
                        str2 = String.format("Could not instantiate %s.", str5);
                        Log.w("ComponentDiscovery", str2, e);
                    } catch (InstantiationException e4) {
                        e = e4;
                        str2 = String.format("Could not instantiate %s.", str5);
                        Log.w("ComponentDiscovery", str2, e);
                    } catch (NoSuchMethodException e5) {
                        e = e5;
                        str2 = String.format("Could not instantiate %s", str5);
                        Log.w("ComponentDiscovery", str2, e);
                    } catch (InvocationTargetException e6) {
                        e = e6;
                        str2 = String.format("Could not instantiate %s", str5);
                        Log.w("ComponentDiscovery", str2, e);
                    }
                }
                String strG = c.d.b.b.a.g();
                Executor executor = j;
                c.d.d.g.d[] dVarArr = new c.d.d.g.d[8];
                dVarArr[0] = c.d.d.g.d.c(context, Context.class, new Class[0]);
                dVarArr[1] = c.d.d.g.d.c(this, c.class, new Class[0]);
                dVarArr[2] = c.d.d.g.d.c(eVar, c.d.d.e.class, new Class[0]);
                dVarArr[3] = c.d.b.b.a.d("fire-android", "");
                dVarArr[4] = c.d.b.b.a.d("fire-core", "19.3.0");
                dVarArr[5] = strG != null ? c.d.b.b.a.d("kotlin", strG) : null;
                c.d.d.g.d.b bVarA = c.d.d.g.d.a(f.class);
                bVarA.a(new o(c.d.d.m.e.class, 2, 0));
                bVarA.c(new c.d.d.g.f() { // from class: c.d.d.m.b
                    @Override // c.d.d.g.f
                    public Object a(c.d.d.g.e eVar2) {
                        Set setB = ((v) eVar2).b(e.class);
                        d dVar = d.f10479b;
                        if (dVar == null) {
                            synchronized (d.class) {
                                dVar = d.f10479b;
                                if (dVar == null) {
                                    dVar = new d();
                                    d.f10479b = dVar;
                                }
                            }
                        }
                        return new c(setB, dVar);
                    }
                });
                dVarArr[6] = bVarA.b();
                c.d.d.g.d.b bVarA2 = c.d.d.g.d.a(c.d.d.i.c.class);
                bVarA2.a(new o(Context.class, 1, 0));
                bVarA2.c(new c.d.d.g.f() { // from class: c.d.d.i.a
                    @Override // c.d.d.g.f
                    public Object a(e eVar2) {
                        return new b((Context) ((v) eVar2).a(Context.class));
                    }
                });
                dVarArr[7] = bVarA2.b();
                this.f10343d = new k(executor, arrayList, dVarArr);
                this.g = new t<>(new c.d.d.j.a(this, context) { // from class: c.d.d.b

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final c f10338a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final Context f10339b;

                    {
                        this.f10338a = this;
                        this.f10339b = context;
                    }

                    @Override // c.d.d.j.a
                    public Object get() {
                        c cVar = this.f10338a;
                        Context context2 = this.f10339b;
                        Object obj = c.i;
                        return new c.d.d.l.a(context2, cVar.c(), (c.d.d.h.c) cVar.f10343d.a(c.d.d.h.c.class));
                    }
                });
            }
            str3 = "Context has no PackageManager.";
            Log.w("ComponentDiscovery", str3);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        bundle = null;
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList();
            while (r5.hasNext()) {
                if (!"com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str4))) {
                }
            }
            listEmptyList = arrayList3;
        }
        arrayList = new ArrayList();
        while (r14.hasNext()) {
            cls = Class.forName(str5);
            if (g.class.isAssignableFrom(cls)) {
                Log.w("ComponentDiscovery", String.format("Class %s is not an instance of %s", str5, "com.google.firebase.components.ComponentRegistrar"));
            } else {
                arrayList.add((g) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            }
        }
        String strG2 = c.d.b.b.a.g();
        Executor executor2 = j;
        c.d.d.g.d[] dVarArr2 = new c.d.d.g.d[8];
        dVarArr2[0] = c.d.d.g.d.c(context, Context.class, new Class[0]);
        dVarArr2[1] = c.d.d.g.d.c(this, c.class, new Class[0]);
        dVarArr2[2] = c.d.d.g.d.c(eVar, c.d.d.e.class, new Class[0]);
        dVarArr2[3] = c.d.b.b.a.d("fire-android", "");
        dVarArr2[4] = c.d.b.b.a.d("fire-core", "19.3.0");
        dVarArr2[5] = strG2 != null ? c.d.b.b.a.d("kotlin", strG2) : null;
        c.d.d.g.d.b bVarA3 = c.d.d.g.d.a(f.class);
        bVarA3.a(new o(c.d.d.m.e.class, 2, 0));
        bVarA3.c(new c.d.d.g.f() { // from class: c.d.d.m.b
            @Override // c.d.d.g.f
            public Object a(c.d.d.g.e eVar2) {
                Set setB = ((v) eVar2).b(e.class);
                d dVar = d.f10479b;
                if (dVar == null) {
                    synchronized (d.class) {
                        dVar = d.f10479b;
                        if (dVar == null) {
                            dVar = new d();
                            d.f10479b = dVar;
                        }
                    }
                }
                return new c(setB, dVar);
            }
        });
        dVarArr2[6] = bVarA3.b();
        c.d.d.g.d.b bVarA4 = c.d.d.g.d.a(c.d.d.i.c.class);
        bVarA4.a(new o(Context.class, 1, 0));
        bVarA4.c(new c.d.d.g.f() { // from class: c.d.d.i.a
            @Override // c.d.d.g.f
            public Object a(e eVar2) {
                return new b((Context) ((v) eVar2).a(Context.class));
            }
        });
        dVarArr2[7] = bVarA4.b();
        this.f10343d = new k(executor2, arrayList, dVarArr2);
        this.g = new t<>(new c.d.d.j.a(this, context) { // from class: c.d.d.b

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final c f10338a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Context f10339b;

            {
                this.f10338a = this;
                this.f10339b = context;
            }

            @Override // c.d.d.j.a
            public Object get() {
                c cVar = this.f10338a;
                Context context2 = this.f10339b;
                Object obj = c.i;
                return new c.d.d.l.a(context2, cVar.c(), (c.d.d.h.c) cVar.f10343d.a(c.d.d.h.c.class));
            }
        });
    }

    public static c b() {
        c cVar;
        synchronized (i) {
            cVar = k.get("[DEFAULT]");
            if (cVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + c.d.b.a.b.k.f.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return cVar;
    }

    public static c e(Context context, c.d.d.e eVar) {
        c cVar;
        AtomicReference<C0096c> atomicReference = C0096c.f10345a;
        boolean z = true;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            if (C0096c.f10345a.get() == null) {
                C0096c c0096c = new C0096c();
                if (C0096c.f10345a.compareAndSet(null, c0096c)) {
                    c.d.b.a.b.h.a.a aVar = c.d.b.a.b.h.a.a.f;
                    synchronized (aVar) {
                        if (!aVar.f3282e) {
                            application.registerActivityLifecycleCallbacks(aVar);
                            application.registerComponentCallbacks(aVar);
                            aVar.f3282e = true;
                        }
                    }
                    synchronized (aVar) {
                        aVar.f3281d.add(c0096c);
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (i) {
            Map<String, c> map = k;
            if (map.containsKey("[DEFAULT]")) {
                z = false;
            }
            b.v.c.k(z, "FirebaseApp name [DEFAULT] already exists!");
            b.v.c.h(context, "Application context cannot be null.");
            cVar = new c(context, "[DEFAULT]", eVar);
            map.put("[DEFAULT]", cVar);
        }
        cVar.d();
        return cVar;
    }

    public final void a() {
        b.v.c.k(!this.f.get(), "FirebaseApp was deleted");
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.f10341b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        a();
        byte[] bytes2 = this.f10342c.f10350b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void d() {
        Queue<c.d.d.h.a<?>> queue;
        Set<Map.Entry<c.d.d.h.b<Object>, Executor>> setEmptySet;
        if (!(Build.VERSION.SDK_INT >= 24 ? ((UserManager) this.f10340a.getSystemService(UserManager.class)).isUserUnlocked() : true)) {
            Context context = this.f10340a;
            if (e.f10347b.get() == null) {
                e eVar = new e(context);
                if (e.f10347b.compareAndSet(null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                    return;
                }
                return;
            }
            return;
        }
        k kVar = this.f10343d;
        boolean zF = f();
        for (Map.Entry<c.d.d.g.d<?>, t<?>> entry : kVar.f10377a.entrySet()) {
            c.d.d.g.d<?> key = entry.getKey();
            t<?> value = entry.getValue();
            int i2 = key.f10364c;
            if (!(i2 == 1)) {
                if (!(i2 == 2) || !zF) {
                }
            }
            value.get();
        }
        s sVar = kVar.f10380d;
        synchronized (sVar) {
            queue = sVar.f10393b;
            if (queue != null) {
                sVar.f10393b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            for (final c.d.d.h.a<?> aVar : queue) {
                Objects.requireNonNull(aVar);
                synchronized (sVar) {
                    Queue<c.d.d.h.a<?>> queue2 = sVar.f10393b;
                    if (queue2 != null) {
                        queue2.add(aVar);
                    } else {
                        synchronized (sVar) {
                            ConcurrentHashMap<c.d.d.h.b<Object>, Executor> concurrentHashMap = sVar.f10392a.get(null);
                            setEmptySet = concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
                        }
                        for (final Map.Entry<c.d.d.h.b<Object>, Executor> entry2 : setEmptySet) {
                            entry2.getValue().execute(new Runnable(entry2, aVar) { // from class: c.d.d.g.r

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final Map.Entry f10390b;

                                /* JADX INFO: renamed from: c, reason: collision with root package name */
                                public final c.d.d.h.a f10391c;

                                {
                                    this.f10390b = entry2;
                                    this.f10391c = aVar;
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    Map.Entry entry3 = this.f10390b;
                                    ((c.d.d.h.b) entry3.getKey()).a(this.f10391c);
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        String str = this.f10341b;
        c cVar = (c) obj;
        cVar.a();
        return str.equals(cVar.f10341b);
    }

    public boolean f() {
        a();
        return "[DEFAULT]".equals(this.f10341b);
    }

    public int hashCode() {
        return this.f10341b.hashCode();
    }

    public String toString() {
        i iVar = new i(this);
        iVar.a("name", this.f10341b);
        iVar.a("options", this.f10342c);
        return iVar.toString();
    }
}
