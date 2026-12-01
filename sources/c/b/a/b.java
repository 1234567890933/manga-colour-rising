package c.b.a;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import c.b.a.l.q;
import c.b.a.l.v.s;
import c.b.a.l.v.u;
import c.b.a.l.v.w;
import c.b.a.l.w.c.a0;
import c.b.a.l.w.c.b0;
import c.b.a.l.w.c.k;
import c.b.a.l.w.c.m;
import c.b.a.l.w.c.p;
import c.b.a.l.w.c.t;
import c.b.a.l.w.c.v;
import c.b.a.l.w.c.x;
import c.b.a.l.w.c.y;
import c.b.a.l.w.g.j;
import c.b.a.m.l;
import com.bumptech.glide.GeneratedAppGlideModule;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class b implements ComponentCallbacks2 {
    public static volatile b j;
    public static volatile boolean k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.u.c0.d f2249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.l.u.d0.i f2250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f2251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f2252e;
    public final c.b.a.l.u.c0.b f;
    public final l g;
    public final c.b.a.m.d h;
    public final List<h> i = new ArrayList();

    public interface a {
    }

    public b(Context context, c.b.a.l.u.l lVar, c.b.a.l.u.d0.i iVar, c.b.a.l.u.c0.d dVar, c.b.a.l.u.c0.b bVar, l lVar2, c.b.a.m.d dVar2, int i, a aVar, Map<Class<?>, i<?, ?>> map, List<c.b.a.p.d<Object>> list, boolean z, boolean z2) {
        q gVar;
        q yVar;
        this.f2249b = dVar;
        this.f = bVar;
        this.f2250c = iVar;
        this.g = lVar2;
        this.h = dVar2;
        Resources resources = context.getResources();
        f fVar = new f();
        this.f2252e = fVar;
        k kVar = new k();
        c.b.a.o.b bVar2 = fVar.g;
        synchronized (bVar2) {
            bVar2.f2825a.add(kVar);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            p pVar = new p();
            c.b.a.o.b bVar3 = fVar.g;
            synchronized (bVar3) {
                bVar3.f2825a.add(pVar);
            }
        }
        List<ImageHeaderParser> listE = fVar.e();
        c.b.a.l.w.g.a aVar2 = new c.b.a.l.w.g.a(context, listE, dVar, bVar);
        b0 b0Var = new b0(dVar, new b0.g());
        m mVar = new m(fVar.e(), resources.getDisplayMetrics(), dVar, bVar);
        if (!z2 || i2 < 28) {
            gVar = new c.b.a.l.w.c.g(mVar);
            yVar = new y(mVar, bVar);
        } else {
            yVar = new t();
            gVar = new c.b.a.l.w.c.h();
        }
        c.b.a.l.w.e.d dVar3 = new c.b.a.l.w.e.d(context);
        s.c cVar = new s.c(resources);
        s.d dVar4 = new s.d(resources);
        s.b bVar4 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        c.b.a.l.w.c.c cVar2 = new c.b.a.l.w.c.c(bVar);
        c.b.a.l.w.h.a aVar4 = new c.b.a.l.w.h.a();
        c.b.a.l.w.h.d dVar5 = new c.b.a.l.w.h.d();
        ContentResolver contentResolver = context.getContentResolver();
        fVar.a(ByteBuffer.class, new c.b.a.l.v.c());
        fVar.a(InputStream.class, new c.b.a.l.v.t(bVar));
        fVar.d("Bitmap", ByteBuffer.class, Bitmap.class, gVar);
        fVar.d("Bitmap", InputStream.class, Bitmap.class, yVar);
        fVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new v(mVar));
        fVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, b0Var);
        fVar.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new b0(dVar, new b0.c(null)));
        c.b.a.l.v.v.a<?> aVar5 = c.b.a.l.v.v.a.f2646a;
        fVar.c(Bitmap.class, Bitmap.class, aVar5);
        fVar.d("Bitmap", Bitmap.class, Bitmap.class, new a0());
        fVar.b(Bitmap.class, cVar2);
        fVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new c.b.a.l.w.c.a(resources, gVar));
        fVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new c.b.a.l.w.c.a(resources, yVar));
        fVar.d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new c.b.a.l.w.c.a(resources, b0Var));
        fVar.b(BitmapDrawable.class, new c.b.a.l.w.c.b(dVar, cVar2));
        fVar.d("Gif", InputStream.class, c.b.a.l.w.g.c.class, new j(listE, aVar2, bVar));
        fVar.d("Gif", ByteBuffer.class, c.b.a.l.w.g.c.class, aVar2);
        fVar.b(c.b.a.l.w.g.c.class, new c.b.a.l.w.g.d());
        fVar.c(c.b.a.k.a.class, c.b.a.k.a.class, aVar5);
        fVar.d("Bitmap", c.b.a.k.a.class, Bitmap.class, new c.b.a.l.w.g.h(dVar));
        fVar.d("legacy_append", Uri.class, Drawable.class, dVar3);
        fVar.d("legacy_append", Uri.class, Bitmap.class, new x(dVar3, dVar));
        fVar.g(new c.b.a.l.w.d.a.C0070a());
        fVar.c(File.class, ByteBuffer.class, new c.b.a.l.v.d.b());
        fVar.c(File.class, InputStream.class, new c.b.a.l.v.f.e());
        fVar.d("legacy_append", File.class, File.class, new c.b.a.l.w.f.a());
        fVar.c(File.class, ParcelFileDescriptor.class, new c.b.a.l.v.f.b());
        fVar.c(File.class, File.class, aVar5);
        fVar.g(new c.b.a.l.t.k.a(bVar));
        fVar.g(new c.b.a.l.t.m.a());
        Class cls = Integer.TYPE;
        fVar.c(cls, InputStream.class, cVar);
        fVar.c(cls, ParcelFileDescriptor.class, bVar4);
        fVar.c(Integer.class, InputStream.class, cVar);
        fVar.c(Integer.class, ParcelFileDescriptor.class, bVar4);
        fVar.c(Integer.class, Uri.class, dVar4);
        fVar.c(cls, AssetFileDescriptor.class, aVar3);
        fVar.c(Integer.class, AssetFileDescriptor.class, aVar3);
        fVar.c(cls, Uri.class, dVar4);
        fVar.c(String.class, InputStream.class, new c.b.a.l.v.e.c());
        fVar.c(Uri.class, InputStream.class, new c.b.a.l.v.e.c());
        fVar.c(String.class, InputStream.class, new u.c());
        fVar.c(String.class, ParcelFileDescriptor.class, new u.b());
        fVar.c(String.class, AssetFileDescriptor.class, new u.a());
        fVar.c(Uri.class, InputStream.class, new c.b.a.l.v.y.b.a());
        fVar.c(Uri.class, InputStream.class, new c.b.a.l.v.a.c(context.getAssets()));
        fVar.c(Uri.class, ParcelFileDescriptor.class, new c.b.a.l.v.a.b(context.getAssets()));
        fVar.c(Uri.class, InputStream.class, new c.b.a.l.v.y.c.a(context));
        fVar.c(Uri.class, InputStream.class, new c.b.a.l.v.y.d.a(context));
        if (i2 >= 29) {
            fVar.c(Uri.class, InputStream.class, new c.b.a.l.v.y.e.c(context));
            fVar.c(Uri.class, ParcelFileDescriptor.class, new c.b.a.l.v.y.e.b(context));
        }
        fVar.c(Uri.class, InputStream.class, new w.d(contentResolver));
        fVar.c(Uri.class, ParcelFileDescriptor.class, new w.b(contentResolver));
        fVar.c(Uri.class, AssetFileDescriptor.class, new w.a(contentResolver));
        fVar.c(Uri.class, InputStream.class, new c.b.a.l.v.x.a());
        fVar.c(URL.class, InputStream.class, new c.b.a.l.v.y.f.a());
        fVar.c(Uri.class, File.class, new c.b.a.l.v.k.a(context));
        fVar.c(c.b.a.l.v.g.class, InputStream.class, new c.b.a.l.v.y.a.C0067a());
        fVar.c(byte[].class, ByteBuffer.class, new c.b.a.l.v.b.a());
        fVar.c(byte[].class, InputStream.class, new c.b.a.l.v.b.d());
        fVar.c(Uri.class, Uri.class, aVar5);
        fVar.c(Drawable.class, Drawable.class, aVar5);
        fVar.d("legacy_append", Drawable.class, Drawable.class, new c.b.a.l.w.e.e());
        fVar.h(Bitmap.class, BitmapDrawable.class, new c.b.a.l.w.h.b(resources));
        fVar.h(Bitmap.class, byte[].class, aVar4);
        fVar.h(Drawable.class, byte[].class, new c.b.a.l.w.h.c(dVar, aVar4, dVar5));
        fVar.h(c.b.a.l.w.g.c.class, byte[].class, dVar5);
        b0 b0Var2 = new b0(dVar, new b0.d());
        fVar.d("legacy_append", ByteBuffer.class, Bitmap.class, b0Var2);
        fVar.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new c.b.a.l.w.c.a(resources, b0Var2));
        this.f2251d = new d(context, bVar, fVar, new c.b.a.p.h.f(), aVar, map, list, lVar, z, i);
    }

    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (k) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        k = true;
        c cVar = new c();
        Context applicationContext = context.getApplicationContext();
        Collections.emptyList();
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList<c.b.a.n.c> arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(c.b.a.n.e.a(str));
                        if (Log.isLoggable("ManifestParser", 3)) {
                            Log.d("ManifestParser", "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
            if (generatedAppGlideModule != null && !generatedAppGlideModule.c().isEmpty()) {
                Set<Class<?>> setC = generatedAppGlideModule.c();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c.b.a.n.c cVar2 = (c.b.a.n.c) it.next();
                    if (setC.contains(cVar2.getClass())) {
                        if (Log.isLoggable("Glide", 3)) {
                            Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + cVar2);
                        }
                        it.remove();
                    }
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                for (c.b.a.n.c cVar3 : arrayList) {
                    StringBuilder sbJ = c.a.a.a.a.j("Discovered GlideModule from manifest: ");
                    sbJ.append(cVar3.getClass());
                    Log.d("Glide", sbJ.toString());
                }
            }
            cVar.l = null;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((c.b.a.n.c) it2.next()).a(applicationContext, cVar);
            }
            c.b.a.l.u.e0.a.b bVar = c.b.a.l.u.e0.a.b.f2476b;
            if (cVar.f == null) {
                int iA = c.b.a.l.u.e0.a.a();
                if (TextUtils.isEmpty("source")) {
                    throw new IllegalArgumentException(c.a.a.a.a.d("Name must be non-null and non-empty, but given: ", "source"));
                }
                cVar.f = new c.b.a.l.u.e0.a(new ThreadPoolExecutor(iA, iA, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new c.b.a.l.u.e0.a.ThreadFactoryC0059a("source", bVar, false)));
            }
            if (cVar.g == null) {
                int i = c.b.a.l.u.e0.a.f2469d;
                if (TextUtils.isEmpty("disk-cache")) {
                    throw new IllegalArgumentException(c.a.a.a.a.d("Name must be non-null and non-empty, but given: ", "disk-cache"));
                }
                cVar.g = new c.b.a.l.u.e0.a(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new c.b.a.l.u.e0.a.ThreadFactoryC0059a("disk-cache", bVar, true)));
            }
            if (cVar.m == null) {
                int i2 = c.b.a.l.u.e0.a.a() >= 4 ? 2 : 1;
                if (TextUtils.isEmpty("animation")) {
                    throw new IllegalArgumentException(c.a.a.a.a.d("Name must be non-null and non-empty, but given: ", "animation"));
                }
                cVar.m = new c.b.a.l.u.e0.a(new ThreadPoolExecutor(i2, i2, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new c.b.a.l.u.e0.a.ThreadFactoryC0059a("animation", bVar, true)));
            }
            if (cVar.i == null) {
                cVar.i = new c.b.a.l.u.d0.j(new c.b.a.l.u.d0.j.a(applicationContext));
            }
            if (cVar.j == null) {
                cVar.j = new c.b.a.m.f();
            }
            if (cVar.f2255c == null) {
                int i3 = cVar.i.f2452a;
                if (i3 > 0) {
                    cVar.f2255c = new c.b.a.l.u.c0.j(i3);
                } else {
                    cVar.f2255c = new c.b.a.l.u.c0.e();
                }
            }
            if (cVar.f2256d == null) {
                cVar.f2256d = new c.b.a.l.u.c0.i(cVar.i.f2455d);
            }
            if (cVar.f2257e == null) {
                cVar.f2257e = new c.b.a.l.u.d0.h(cVar.i.f2453b);
            }
            if (cVar.h == null) {
                cVar.h = new c.b.a.l.u.d0.g(applicationContext);
            }
            if (cVar.f2254b == null) {
                cVar.f2254b = new c.b.a.l.u.l(cVar.f2257e, cVar.h, cVar.g, cVar.f, new c.b.a.l.u.e0.a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, c.b.a.l.u.e0.a.f2468c, TimeUnit.MILLISECONDS, new SynchronousQueue(), new c.b.a.l.u.e0.a.ThreadFactoryC0059a("source-unlimited", bVar, false))), cVar.m, false);
            }
            List<c.b.a.p.d<Object>> list = cVar.n;
            cVar.n = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            Context context2 = applicationContext;
            b bVar2 = new b(applicationContext, cVar.f2254b, cVar.f2257e, cVar.f2255c, cVar.f2256d, new l(cVar.l), cVar.j, 4, cVar.k, cVar.f2253a, cVar.n, false, false);
            for (c.b.a.n.c cVar4 : arrayList) {
                try {
                    Context context3 = context2;
                    cVar4.b(context3, bVar2, bVar2.f2252e);
                    context2 = context3;
                } catch (AbstractMethodError e2) {
                    StringBuilder sbJ2 = c.a.a.a.a.j("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ");
                    sbJ2.append(cVar4.getClass().getName());
                    throw new IllegalStateException(sbJ2.toString(), e2);
                }
            }
            context2.registerComponentCallbacks(bVar2);
            j = bVar2;
            k = false;
        } catch (PackageManager.NameNotFoundException e3) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e3);
        }
    }

    public static b b(Context context) {
        if (j == null) {
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
            } catch (IllegalAccessException e2) {
                c(e2);
                throw null;
            } catch (InstantiationException e3) {
                c(e3);
                throw null;
            } catch (NoSuchMethodException e4) {
                c(e4);
                throw null;
            } catch (InvocationTargetException e5) {
                c(e5);
                throw null;
            }
            synchronized (b.class) {
                if (j == null) {
                    a(context, generatedAppGlideModule);
                }
            }
        }
        return j;
    }

    public static void c(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static h d(Context context) {
        Objects.requireNonNull(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(context).g.b(context);
    }

    public static h e(b.m.b.p pVar) {
        return b(pVar).g.c(pVar);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c.b.a.r.j.a();
        ((c.b.a.r.g) this.f2250c).e(0L);
        this.f2249b.b();
        this.f.b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        long j2;
        c.b.a.r.j.a();
        Iterator<h> it = this.i.iterator();
        while (it.hasNext()) {
            Objects.requireNonNull(it.next());
        }
        c.b.a.l.u.d0.h hVar = (c.b.a.l.u.d0.h) this.f2250c;
        Objects.requireNonNull(hVar);
        if (i >= 40) {
            hVar.e(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (hVar) {
                j2 = hVar.f2888b;
            }
            hVar.e(j2 / 2);
        }
        this.f2249b.a(i);
        this.f.a(i);
    }
}
