package c.d.b.a.e.d;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class g5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g5 f8974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g5 f8975e;
    public static final g5 f;
    public static final g5 g;
    public static final g5 h;
    public static final g5 i;
    public static final g5 j;
    public static final g5 k;
    public static final g5 l;
    public static final g5 m;
    public static final /* synthetic */ g5[] n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<?> f8976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8977c;

    static {
        g5 g5Var = new g5("VOID", 0, Void.class, Void.class, null);
        f8974d = g5Var;
        Class cls = Integer.TYPE;
        g5 g5Var2 = new g5("INT", 1, cls, Integer.class, 0);
        f8975e = g5Var2;
        g5 g5Var3 = new g5("LONG", 2, Long.TYPE, Long.class, 0L);
        f = g5Var3;
        g5 g5Var4 = new g5("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        g = g5Var4;
        g5 g5Var5 = new g5("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        h = g5Var5;
        g5 g5Var6 = new g5("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        i = g5Var6;
        g5 g5Var7 = new g5("STRING", 6, String.class, String.class, "");
        j = g5Var7;
        g5 g5Var8 = new g5("BYTE_STRING", 7, t3.class, t3.class, t3.f9176c);
        k = g5Var8;
        g5 g5Var9 = new g5("ENUM", 8, cls, Integer.class, null);
        l = g5Var9;
        g5 g5Var10 = new g5("MESSAGE", 9, Object.class, Object.class, null);
        m = g5Var10;
        n = new g5[]{g5Var, g5Var2, g5Var3, g5Var4, g5Var5, g5Var6, g5Var7, g5Var8, g5Var9, g5Var10};
    }

    public g5(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.f8976b = cls2;
        this.f8977c = obj;
    }

    public static g5[] values() {
        return (g5[]) n.clone();
    }
}
