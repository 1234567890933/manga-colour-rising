package c.d.e;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements c.d.e.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f10597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f10598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f10599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f10600e;
    public static final c f;
    public static final c g;
    public static final /* synthetic */ c[] h;

    public final enum a extends c {
        public a(String str, int i) {
            super(str, i, null);
        }

        @Override // c.d.e.d
        public String d(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f10597b = aVar;
        c cVar = new c("UPPER_CAMEL_CASE", 1) { // from class: c.d.e.c.b
            @Override // c.d.e.d
            public String d(Field field) {
                return c.g(field.getName());
            }
        };
        f10598c = cVar;
        c cVar2 = new c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: c.d.e.c.c
            @Override // c.d.e.d
            public String d(Field field) {
                return c.g(c.f(field.getName(), " "));
            }
        };
        f10599d = cVar2;
        c cVar3 = new c("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: c.d.e.c.d
            @Override // c.d.e.d
            public String d(Field field) {
                return c.f(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        f10600e = cVar3;
        c cVar4 = new c("LOWER_CASE_WITH_DASHES", 4) { // from class: c.d.e.c.e
            @Override // c.d.e.d
            public String d(Field field) {
                return c.f(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        f = cVar4;
        c cVar5 = new c("LOWER_CASE_WITH_DOTS", 5) { // from class: c.d.e.c.f
            @Override // c.d.e.d
            public String d(Field field) {
                return c.f(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        g = cVar5;
        h = new c[]{aVar, cVar, cVar2, cVar3, cVar4, cVar5};
    }

    public c(String str, int i, a aVar) {
        super(str, i);
    }

    public static String f(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String g(String str) {
        int length = str.length() - 1;
        int i = 0;
        while (!Character.isLetter(str.charAt(i)) && i < length) {
            i++;
        }
        char cCharAt = str.charAt(i);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        if (i == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i) + upperCase + str.substring(i + 1);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) h.clone();
    }
}
