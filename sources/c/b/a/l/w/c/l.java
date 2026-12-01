package c.b.a.l.w.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f2710a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f2711b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f2712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f2713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f2714e;
    public static final c.b.a.l.n<l> f;
    public static final boolean g;

    public static class a extends l {
        @Override // c.b.a.l.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            e eVar = e.QUALITY;
            return (b(i, i2, i3, i4) == 1.0f || l.g) ? eVar : e.MEMORY;
        }

        @Override // c.b.a.l.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, l.f2710a.b(i, i2, i3, i4));
        }
    }

    public static class b extends l {
        @Override // c.b.a.l.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // c.b.a.l.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    public static class c extends l {
        @Override // c.b.a.l.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            return l.g ? e.QUALITY : e.MEMORY;
        }

        @Override // c.b.a.l.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            if (l.g) {
                return Math.min(i3 / i, i4 / i2);
            }
            int iMax = Math.max(i2 / i4, i / i3);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    public static class d extends l {
        @Override // c.b.a.l.w.c.l
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // c.b.a.l.w.c.l
        public float b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    public enum e {
        MEMORY,
        QUALITY
    }

    static {
        b bVar = new b();
        f2712c = bVar;
        f2713d = new d();
        f2714e = bVar;
        f = c.b.a.l.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", bVar);
        g = true;
    }

    public abstract e a(int i, int i2, int i3, int i4);

    public abstract float b(int i, int i2, int i3, int i4);
}
