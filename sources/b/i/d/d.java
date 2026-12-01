package b.i.d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import b.i.g.m;
import b.i.g.o;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f1413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b.f.f<String, Typeface> f1414b;

    public static class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b.i.c.b.h.a f1415a;

        public a(b.i.c.b.h.a aVar) {
            this.f1415a = aVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    static {
        k eVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            eVar = new i();
        } else if (i >= 28) {
            eVar = new h();
        } else if (i >= 26) {
            eVar = new g();
        } else if (i < 24) {
            eVar = new e();
        } else {
            Method method = f.f1422d;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                eVar = new f();
            } else {
                eVar = new e();
            }
        }
        f1413a = eVar;
        f1414b = new b.f.f<>(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static Typeface a(Context context, b.i.c.b.c cVar, Resources resources, int i, int i2, b.i.c.b.h.a aVar, Handler handler, boolean z) {
        Typeface typefaceA;
        Typeface typefaceCreate;
        if (cVar instanceof b.i.c.b.f) {
            b.i.c.b.f fVar = (b.i.c.b.f) cVar;
            String str = fVar.f1393d;
            typefaceA = null;
            boolean z2 = false;
            if (str == null || str.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (aVar != null) {
                    aVar.b(typefaceCreate, handler);
                }
                return typefaceCreate;
            }
            if (!z ? aVar == null : fVar.f1392c == 0) {
                z2 = true;
            }
            int i3 = z ? fVar.f1391b : -1;
            Handler handlerC = b.i.c.b.h.a.c(handler);
            a aVar2 = new a(aVar);
            b.i.g.e eVar = fVar.f1390a;
            b.i.g.c cVar2 = new b.i.g.c(aVar2, handlerC);
            if (z2) {
                b.f.f<String, Typeface> fVar2 = b.i.g.j.f1451a;
                String str2 = eVar.f1440e + "-" + i2;
                Typeface typefaceA2 = b.i.g.j.f1451a.a(str2);
                if (typefaceA2 != null) {
                    cVar2.f1434b.post(new b.i.g.a(cVar2, cVar2.f1433a, typefaceA2));
                    typefaceA = typefaceA2;
                } else if (i3 == -1) {
                    b.i.g.j.a aVarA = b.i.g.j.a(str2, context, eVar, i2);
                    cVar2.a(aVarA);
                    typefaceA = aVarA.f1455a;
                } else {
                    try {
                        try {
                            try {
                                b.i.g.j.a aVar3 = (b.i.g.j.a) b.i.g.j.f1452b.submit(new b.i.g.f(str2, context, eVar, i2)).get(i3, TimeUnit.MILLISECONDS);
                                cVar2.a(aVar3);
                                typefaceA = aVar3.f1455a;
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException e2) {
                            throw e2;
                        } catch (ExecutionException e3) {
                            throw new RuntimeException(e3);
                        }
                    } catch (InterruptedException unused2) {
                        cVar2.f1434b.post(new b.i.g.b(cVar2, cVar2.f1433a, -3));
                    }
                }
            } else {
                b.f.f<String, Typeface> fVar3 = b.i.g.j.f1451a;
                String str3 = eVar.f1440e + "-" + i2;
                Typeface typefaceA3 = b.i.g.j.f1451a.a(str3);
                if (typefaceA3 != null) {
                    cVar2.f1434b.post(new b.i.g.a(cVar2, cVar2.f1433a, typefaceA3));
                    typefaceA = typefaceA3;
                } else {
                    b.i.g.g gVar = new b.i.g.g(cVar2);
                    synchronized (b.i.g.j.f1453c) {
                        b.f.h<String, ArrayList<b.i.i.a<b.i.g.j.a>>> hVar = b.i.g.j.f1454d;
                        ArrayList<b.i.i.a<b.i.g.j.a>> orDefault = hVar.getOrDefault(str3, null);
                        if (orDefault != null) {
                            orDefault.add(gVar);
                        } else {
                            ArrayList<b.i.i.a<b.i.g.j.a>> arrayList = new ArrayList<>();
                            arrayList.add(gVar);
                            hVar.put(str3, arrayList);
                            b.i.g.j.f1452b.execute(new o(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new b.i.g.h(str3, context, eVar, i2), new b.i.g.i(str3)));
                        }
                    }
                }
            }
        } else {
            typefaceA = f1413a.a(context, (b.i.c.b.d) cVar, resources, i2);
            if (aVar != null) {
                if (typefaceA != null) {
                    aVar.b(typefaceA, handler);
                } else {
                    aVar.a(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f1414b.b(c(resources, i, i2), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface b(Context context, Resources resources, int i, String str, int i2) {
        Typeface typefaceD = f1413a.d(context, resources, i, str, i2);
        if (typefaceD != null) {
            f1414b.b(c(resources, i, i2), typefaceD);
        }
        return typefaceD;
    }

    public static String c(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }
}
