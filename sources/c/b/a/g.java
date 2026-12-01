package c.b.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import c.b.a.l.m;
import c.b.a.l.u.k;
import c.b.a.l.w.c.j;
import c.b.a.l.w.c.l;
import c.b.a.l.w.c.q;
import c.b.a.m.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<c.b.a.g<TranscodeType>>] */
/* JADX INFO: loaded from: classes.dex */
public class g<TranscodeType> extends c.b.a.p.a<g<TranscodeType>> implements Cloneable {
    public final Context B;
    public final h C;
    public final Class<TranscodeType> D;
    public final d E;
    public i<?, ? super TranscodeType> F;
    public Object G;
    public List<c.b.a.p.d<TranscodeType>> H;
    public boolean I = true;
    public boolean J;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f2273b;

        static {
            e.values();
            int[] iArr = new int[4];
            f2273b = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2273b[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2273b[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2273b[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f2272a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2272a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2272a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2272a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2272a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2272a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2272a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2272a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        new c.b.a.p.e().d(k.f2511b).h(e.LOW).l(true);
    }

    @SuppressLint({"CheckResult"})
    public g(b bVar, h hVar, Class<TranscodeType> cls, Context context) {
        c.b.a.p.e eVar;
        this.C = hVar;
        this.D = cls;
        this.B = context;
        d dVar = hVar.f2274b.f2251d;
        i iVar = dVar.f.get(cls);
        if (iVar == null) {
            for (Map.Entry<Class<?>, i<?, ?>> entry : dVar.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    iVar = (i) entry.getValue();
                }
            }
        }
        this.F = iVar == null ? d.k : iVar;
        this.E = bVar.f2251d;
        for (c.b.a.p.d<Object> dVar2 : hVar.k) {
            if (dVar2 != null) {
                if (this.H == null) {
                    this.H = new ArrayList();
                }
                this.H.add((c.b.a.p.d<TranscodeType>) dVar2);
            }
        }
        synchronized (hVar) {
            eVar = hVar.l;
        }
        a(eVar);
    }

    @Override // c.b.a.p.a
    /* JADX INFO: renamed from: b */
    public c.b.a.p.a clone() {
        g gVar = (g) super.clone();
        gVar.F = gVar.F.a();
        return gVar;
    }

    @Override // c.b.a.p.a
    public Object clone() {
        g gVar = (g) super.clone();
        gVar.F = gVar.F.a();
        return gVar;
    }

    @Override // c.b.a.p.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public g<TranscodeType> a(c.b.a.p.a<?> aVar) {
        Objects.requireNonNull(aVar, "Argument must not be null");
        return (g) super.a(aVar);
    }

    public final c.b.a.p.b q(Object obj, c.b.a.p.h.h<TranscodeType> hVar, c.b.a.p.d<TranscodeType> dVar, c.b.a.p.c cVar, i<?, ? super TranscodeType> iVar, e eVar, int i, int i2, c.b.a.p.a<?> aVar, Executor executor) {
        return v(obj, hVar, dVar, aVar, null, iVar, eVar, i, i2, executor);
    }

    public final <Y extends c.b.a.p.h.h<TranscodeType>> Y r(Y y, c.b.a.p.d<TranscodeType> dVar, c.b.a.p.a<?> aVar, Executor executor) {
        Objects.requireNonNull(y, "Argument must not be null");
        if (!this.J) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        c.b.a.p.b bVarQ = q(new Object(), y, dVar, null, this.F, aVar.f2842e, aVar.l, aVar.k, aVar, executor);
        c.b.a.p.b bVarF = y.f();
        c.b.a.p.g gVar = (c.b.a.p.g) bVarQ;
        if (gVar.j(bVarF)) {
            if (!(!aVar.j && bVarF.d())) {
                Objects.requireNonNull(bVarF, "Argument must not be null");
                if (!bVarF.isRunning()) {
                    bVarF.c();
                }
                return y;
            }
        }
        this.C.m(y);
        y.j(bVarQ);
        h hVar = this.C;
        synchronized (hVar) {
            hVar.g.f2821b.add(y);
            n nVar = hVar.f2277e;
            nVar.f2817a.add(bVarQ);
            if (nVar.f2819c) {
                gVar.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                nVar.f2818b.add(bVarQ);
            } else {
                gVar.c();
            }
        }
        return y;
    }

    public c.b.a.p.h.i<ImageView, TranscodeType> s(ImageView imageView) {
        c.b.a.p.a aVarF;
        c.b.a.p.h.i<ImageView, TranscodeType> dVar;
        c.b.a.p.a aVarClone;
        l lVar;
        j jVar;
        c.b.a.r.j.a();
        Objects.requireNonNull(imageView, "Argument must not be null");
        if (!c.b.a.p.a.e(this.f2839b, 2048) && this.o && imageView.getScaleType() != null) {
            switch (a.f2272a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarF = clone().f(l.f2712c, new c.b.a.l.w.c.i());
                    break;
                case 2:
                    aVarClone = clone();
                    lVar = l.f2711b;
                    jVar = new j();
                    aVarF = aVarClone.f(lVar, jVar);
                    aVarF.z = true;
                    break;
                case 3:
                case 4:
                case 5:
                    aVarF = clone().f(l.f2710a, new q());
                    aVarF.z = true;
                    break;
                case 6:
                    aVarClone = clone();
                    lVar = l.f2711b;
                    jVar = new j();
                    aVarF = aVarClone.f(lVar, jVar);
                    aVarF.z = true;
                    break;
                default:
                    aVarF = this;
                    break;
            }
        } else {
            aVarF = this;
        }
        d dVar2 = this.E;
        Class<TranscodeType> cls = this.D;
        Objects.requireNonNull(dVar2.f2260c);
        if (Bitmap.class.equals(cls)) {
            dVar = new c.b.a.p.h.b(imageView);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
            }
            dVar = new c.b.a.p.h.d(imageView);
        }
        r(dVar, null, aVarF, c.b.a.r.e.f2882a);
        return dVar;
    }

    public g<TranscodeType> t(Bitmap bitmap) {
        this.G = bitmap;
        this.J = true;
        return a(c.b.a.p.e.p(k.f2510a));
    }

    public g<TranscodeType> u(Integer num) {
        PackageInfo packageInfo;
        this.G = num;
        this.J = true;
        Context context = this.B;
        int i = c.b.a.q.a.f2865d;
        ConcurrentMap<String, m> concurrentMap = c.b.a.q.b.f2868a;
        String packageName = context.getPackageName();
        m mVarPutIfAbsent = c.b.a.q.b.f2868a.get(packageName);
        if (mVarPutIfAbsent == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e2) {
                StringBuilder sbJ = c.a.a.a.a.j("Cannot resolve info for");
                sbJ.append(context.getPackageName());
                Log.e("AppVersionSignature", sbJ.toString(), e2);
                packageInfo = null;
            }
            c.b.a.q.d dVar = new c.b.a.q.d(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            mVarPutIfAbsent = c.b.a.q.b.f2868a.putIfAbsent(packageName, dVar);
            if (mVarPutIfAbsent == null) {
                mVarPutIfAbsent = dVar;
            }
        }
        return a(new c.b.a.p.e().k(new c.b.a.q.a(context.getResources().getConfiguration().uiMode & 48, mVarPutIfAbsent)));
    }

    public final c.b.a.p.b v(Object obj, c.b.a.p.h.h<TranscodeType> hVar, c.b.a.p.d<TranscodeType> dVar, c.b.a.p.a<?> aVar, c.b.a.p.c cVar, i<?, ? super TranscodeType> iVar, e eVar, int i, int i2, Executor executor) {
        Context context = this.B;
        d dVar2 = this.E;
        Object obj2 = this.G;
        Class<TranscodeType> cls = this.D;
        List<c.b.a.p.d<TranscodeType>> list = this.H;
        c.b.a.l.u.l lVar = dVar2.g;
        Objects.requireNonNull(iVar);
        return new c.b.a.p.g(context, dVar2, obj, obj2, cls, aVar, i, i2, eVar, hVar, dVar, list, cVar, lVar, c.b.a.p.i.a.f2864b, executor);
    }
}
