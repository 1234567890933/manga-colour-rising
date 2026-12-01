package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class l62 implements z52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b62 f5779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f5781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5782d;

    public l62(b62 b62Var, String str, Object[] objArr) {
        char cCharAt;
        this.f5779a = b62Var;
        this.f5780b = str;
        this.f5781c = objArr;
        int i = 1;
        try {
            cCharAt = str.charAt(0);
        } catch (ArrayIndexOutOfBoundsException unused) {
            char[] charArray = str.toCharArray();
            String str2 = new String(charArray);
            try {
                try {
                    cCharAt = str2.charAt(0);
                    str = str2;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    e = e2;
                    throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
                }
            } catch (ArrayIndexOutOfBoundsException unused2) {
                char[] cArr = new char[str2.length()];
                str2.getChars(0, str2.length(), cArr, 0);
                String str3 = new String(cArr);
                try {
                    cCharAt = str3.charAt(0);
                    str = str3;
                } catch (ArrayIndexOutOfBoundsException e3) {
                    e = e3;
                    str2 = str3;
                    throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
                }
            }
        }
        if (cCharAt < 55296) {
            this.f5782d = cCharAt;
            return;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        while (true) {
            int i4 = i + 1;
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 55296) {
                this.f5782d = (cCharAt2 << i3) | i2;
                return;
            } else {
                i2 |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i = i4;
            }
        }
    }

    @Override // c.d.b.a.e.a.z52
    public final b62 a() {
        return this.f5779a;
    }

    @Override // c.d.b.a.e.a.z52
    public final int b() {
        return (this.f5782d & 1) == 1 ? 1 : 2;
    }

    @Override // c.d.b.a.e.a.z52
    public final boolean zza() {
        return (this.f5782d & 2) == 2;
    }
}
