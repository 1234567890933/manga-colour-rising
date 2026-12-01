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
public final class w72 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w72 f8100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w72 f8101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w72 f8102e;
    public static final w72 f;
    public static final w72 g;
    public static final w72 h;
    public static final w72 i;
    public static final w72 j;
    public static final w72 k;
    public static final w72 l;
    public static final w72 m;
    public static final w72 n;
    public static final w72 o;
    public static final w72 p;
    public static final w72 q;
    public static final w72 r;
    public static final w72 s;
    public static final w72 t;
    public static final /* synthetic */ w72[] u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x72 f8103b;

    static {
        w72 w72Var = new w72("DOUBLE", 0, x72.DOUBLE);
        f8100c = w72Var;
        w72 w72Var2 = new w72("FLOAT", 1, x72.FLOAT);
        f8101d = w72Var2;
        x72 x72Var = x72.LONG;
        w72 w72Var3 = new w72("INT64", 2, x72Var);
        f8102e = w72Var3;
        w72 w72Var4 = new w72("UINT64", 3, x72Var);
        f = w72Var4;
        x72 x72Var2 = x72.INT;
        w72 w72Var5 = new w72("INT32", 4, x72Var2);
        g = w72Var5;
        w72 w72Var6 = new w72("FIXED64", 5, x72Var);
        h = w72Var6;
        w72 w72Var7 = new w72("FIXED32", 6, x72Var2);
        i = w72Var7;
        w72 w72Var8 = new w72("BOOL", 7, x72.BOOLEAN);
        j = w72Var8;
        w72 w72Var9 = new w72("STRING", 8, x72.STRING);
        k = w72Var9;
        x72 x72Var3 = x72.MESSAGE;
        w72 w72Var10 = new w72("GROUP", 9, x72Var3);
        l = w72Var10;
        w72 w72Var11 = new w72("MESSAGE", 10, x72Var3);
        m = w72Var11;
        w72 w72Var12 = new w72("BYTES", 11, x72.BYTE_STRING);
        n = w72Var12;
        w72 w72Var13 = new w72("UINT32", 12, x72Var2);
        o = w72Var13;
        w72 w72Var14 = new w72("ENUM", 13, x72.ENUM);
        p = w72Var14;
        w72 w72Var15 = new w72("SFIXED32", 14, x72Var2);
        q = w72Var15;
        w72 w72Var16 = new w72("SFIXED64", 15, x72Var);
        r = w72Var16;
        w72 w72Var17 = new w72("SINT32", 16, x72Var2);
        s = w72Var17;
        w72 w72Var18 = new w72("SINT64", 17, x72Var);
        t = w72Var18;
        u = new w72[]{w72Var, w72Var2, w72Var3, w72Var4, w72Var5, w72Var6, w72Var7, w72Var8, w72Var9, w72Var10, w72Var11, w72Var12, w72Var13, w72Var14, w72Var15, w72Var16, w72Var17, w72Var18};
    }

    public w72(String str, int i2, x72 x72Var) {
        super(str, i2);
        this.f8103b = x72Var;
    }

    public static w72[] values() {
        return (w72[]) u.clone();
    }
}
