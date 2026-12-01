package c.d.b.a.e.d;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class r7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r7 f9144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r7 f9145e;
    public static final r7 f;
    public static final r7 g;
    public static final r7 h;
    public static final r7 i;
    public static final r7 j;
    public static final r7 k;
    public static final r7 l;
    public static final r7 m;
    public static final r7 n;
    public static final r7 o;
    public static final r7 p;
    public static final r7 q;
    public static final r7 r;
    public static final r7 s;
    public static final r7 t;
    public static final r7 u;
    public static final /* synthetic */ r7[] v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y7 f9146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9147c;

    static {
        r7 r7Var = new r7("DOUBLE", 0, y7.DOUBLE, 1);
        f9144d = r7Var;
        r7 r7Var2 = new r7("FLOAT", 1, y7.FLOAT, 5);
        f9145e = r7Var2;
        y7 y7Var = y7.LONG;
        r7 r7Var3 = new r7("INT64", 2, y7Var, 0);
        f = r7Var3;
        r7 r7Var4 = new r7("UINT64", 3, y7Var, 0);
        g = r7Var4;
        y7 y7Var2 = y7.INT;
        r7 r7Var5 = new r7("INT32", 4, y7Var2, 0);
        h = r7Var5;
        r7 r7Var6 = new r7("FIXED64", 5, y7Var, 1);
        i = r7Var6;
        r7 r7Var7 = new r7("FIXED32", 6, y7Var2, 5);
        j = r7Var7;
        r7 r7Var8 = new r7("BOOL", 7, y7.BOOLEAN, 0);
        k = r7Var8;
        final y7 y7Var3 = y7.STRING;
        final String str = "STRING";
        r7 r7Var9 = new r7(str, y7Var3) { // from class: c.d.b.a.e.d.u7
        };
        l = r7Var9;
        final y7 y7Var4 = y7.MESSAGE;
        final String str2 = "GROUP";
        r7 r7Var10 = new r7(str2, y7Var4) { // from class: c.d.b.a.e.d.t7
        };
        m = r7Var10;
        final String str3 = "MESSAGE";
        r7 r7Var11 = new r7(str3, y7Var4) { // from class: c.d.b.a.e.d.w7
        };
        n = r7Var11;
        final y7 y7Var5 = y7.BYTE_STRING;
        final String str4 = "BYTES";
        r7 r7Var12 = new r7(str4, y7Var5) { // from class: c.d.b.a.e.d.v7
        };
        o = r7Var12;
        r7 r7Var13 = new r7("UINT32", 12, y7Var2, 0);
        p = r7Var13;
        r7 r7Var14 = new r7("ENUM", 13, y7.ENUM, 0);
        q = r7Var14;
        r7 r7Var15 = new r7("SFIXED32", 14, y7Var2, 5);
        r = r7Var15;
        r7 r7Var16 = new r7("SFIXED64", 15, y7Var, 1);
        s = r7Var16;
        r7 r7Var17 = new r7("SINT32", 16, y7Var2, 0);
        t = r7Var17;
        r7 r7Var18 = new r7("SINT64", 17, y7Var, 0);
        u = r7Var18;
        v = new r7[]{r7Var, r7Var2, r7Var3, r7Var4, r7Var5, r7Var6, r7Var7, r7Var8, r7Var9, r7Var10, r7Var11, r7Var12, r7Var13, r7Var14, r7Var15, r7Var16, r7Var17, r7Var18};
    }

    public r7(String str, int i2, y7 y7Var, int i3) {
        super(str, i2);
        this.f9146b = y7Var;
        this.f9147c = i3;
    }

    public r7(String str, int i2, y7 y7Var, int i3, s7 s7Var) {
        super(str, i2);
        this.f9146b = y7Var;
        this.f9147c = i3;
    }

    public static r7[] values() {
        return (r7[]) v.clone();
    }
}
