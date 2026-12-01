package c.d.b.a.e.a;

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
public final class k52 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k52 f5560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k52 f5561e;
    public static final k52 f;
    public static final k52 g;
    public static final k52 h;
    public static final k52 i;
    public static final k52 j;
    public static final k52 k;
    public static final k52 l;
    public static final k52 m;
    public static final /* synthetic */ k52[] n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<?> f5562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5563c;

    static {
        k52 k52Var = new k52("VOID", 0, Void.class, Void.class, null);
        f5560d = k52Var;
        Class cls = Integer.TYPE;
        k52 k52Var2 = new k52("INT", 1, cls, Integer.class, 0);
        f5561e = k52Var2;
        k52 k52Var3 = new k52("LONG", 2, Long.TYPE, Long.class, 0L);
        f = k52Var3;
        k52 k52Var4 = new k52("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        g = k52Var4;
        k52 k52Var5 = new k52("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        h = k52Var5;
        k52 k52Var6 = new k52("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        i = k52Var6;
        k52 k52Var7 = new k52("STRING", 6, String.class, String.class, "");
        j = k52Var7;
        k52 k52Var8 = new k52("BYTE_STRING", 7, x32.class, x32.class, x32.f8300c);
        k = k52Var8;
        k52 k52Var9 = new k52("ENUM", 8, cls, Integer.class, null);
        l = k52Var9;
        k52 k52Var10 = new k52("MESSAGE", 9, Object.class, Object.class, null);
        m = k52Var10;
        n = new k52[]{k52Var, k52Var2, k52Var3, k52Var4, k52Var5, k52Var6, k52Var7, k52Var8, k52Var9, k52Var10};
    }

    public k52(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.f5562b = cls2;
        this.f5563c = obj;
    }

    public static k52[] values() {
        return (k52[]) n.clone();
    }
}
