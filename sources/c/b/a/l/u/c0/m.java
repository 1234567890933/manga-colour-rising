package c.b.a.l.u.c0;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f2424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f2425e;
    public static final Bitmap.Config[] f;
    public static final Bitmap.Config[] g;
    public static final Bitmap.Config[] h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2426a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g<b, Bitmap> f2427b = new g<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f2428c = new HashMap();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2429a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f2429a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2429a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2429a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2429a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f2430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bitmap.Config f2432c;

        public b(c cVar) {
            this.f2430a = cVar;
        }

        @Override // c.b.a.l.u.c0.l
        public void a() {
            this.f2430a.c(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2431b == bVar.f2431b && c.b.a.r.j.b(this.f2432c, bVar.f2432c);
        }

        public int hashCode() {
            int i = this.f2431b * 31;
            Bitmap.Config config = this.f2432c;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.c(this.f2431b, this.f2432c);
        }
    }

    public static class c extends c.b.a.l.u.c0.c<b> {
        @Override // c.b.a.l.u.c0.c
        public l a() {
            return new b(this);
        }

        public b d(int i, Bitmap.Config config) {
            b bVarB = b();
            bVarB.f2431b = i;
            bVarB.f2432c = config;
            return bVarB;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f2424d = configArr;
        f2425e = configArr;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    public Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iC = c.b.a.r.j.c(i, i2, config);
        b bVarB = this.f2426a.b();
        bVarB.f2431b = iC;
        bVarB.f2432c = config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i3 = a.f2429a[config.ordinal()];
            if (i3 == 1) {
                configArr = f2424d;
            } else if (i3 == 2) {
                configArr = f;
            } else if (i3 != 3) {
                configArr = i3 != 4 ? new Bitmap.Config[]{config} : h;
            } else {
                configArr = g;
            }
        } else {
            configArr = f2425e;
        }
        for (Bitmap.Config config2 : configArr) {
            Integer numCeilingKey = d(config2).ceilingKey(Integer.valueOf(iC));
            if (numCeilingKey != null && numCeilingKey.intValue() <= iC * 8) {
                if (numCeilingKey.intValue() == iC && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                this.f2426a.c(bVarB);
                bVarB = this.f2426a.d(numCeilingKey.intValue(), config2);
                break;
            }
        }
        Bitmap bitmapA = this.f2427b.a(bVarB);
        if (bitmapA != null) {
            a(Integer.valueOf(bVarB.f2431b), bitmapA);
            bitmapA.reconfigure(i, i2, config);
        }
        return bitmapA;
    }

    public final NavigableMap<Integer, Integer> d(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f2428c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f2428c.put(config, treeMap);
        return treeMap;
    }

    public String e(Bitmap bitmap) {
        return c(c.b.a.r.j.d(bitmap), bitmap.getConfig());
    }

    public void f(Bitmap bitmap) {
        b bVarD = this.f2426a.d(c.b.a.r.j.d(bitmap), bitmap.getConfig());
        this.f2427b.b(bVarD, bitmap);
        NavigableMap<Integer, Integer> navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(bVarD.f2431b));
        navigableMapD.put(Integer.valueOf(bVarD.f2431b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("SizeConfigStrategy{groupedMap=");
        sbJ.append(this.f2427b);
        sbJ.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f2428c.entrySet()) {
            sbJ.append(entry.getKey());
            sbJ.append('[');
            sbJ.append(entry.getValue());
            sbJ.append("], ");
        }
        if (!this.f2428c.isEmpty()) {
            sbJ.replace(sbJ.length() - 2, sbJ.length(), "");
        }
        sbJ.append(")}");
        return sbJ.toString();
    }
}
