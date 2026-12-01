package b.i.h;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f1472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f1473e;
    public static final String f;
    public static final a g;
    public static final a h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f1476c;

    /* JADX INFO: renamed from: b.i.h.a$a, reason: collision with other inner class name */
    public static class C0027a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f1477e = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f1478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public char f1481d;

        static {
            for (int i = 0; i < 1792; i++) {
                f1477e[i] = Character.getDirectionality(i);
            }
        }

        public C0027a(CharSequence charSequence, boolean z) {
            this.f1478a = charSequence;
            this.f1479b = charSequence.length();
        }

        public byte a() {
            char cCharAt = this.f1478a.charAt(this.f1480c - 1);
            this.f1481d = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f1478a, this.f1480c);
                this.f1480c -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f1480c--;
            char c2 = this.f1481d;
            return c2 < 1792 ? f1477e[c2] : Character.getDirectionality(c2);
        }
    }

    static {
        c cVar = d.f1488c;
        f1472d = cVar;
        f1473e = Character.toString((char) 8206);
        f = Character.toString((char) 8207);
        g = new a(false, 2, cVar);
        h = new a(true, 2, cVar);
    }

    public a(boolean z, int i, c cVar) {
        this.f1474a = z;
        this.f1475b = i;
        this.f1476c = cVar;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        C0027a c0027a = new C0027a(charSequence, false);
        c0027a.f1480c = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = c0027a.f1480c;
            if (i4 < c0027a.f1479b && i == 0) {
                char cCharAt = c0027a.f1478a.charAt(i4);
                c0027a.f1481d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(c0027a.f1478a, c0027a.f1480c);
                    c0027a.f1480c = Character.charCount(iCodePointAt) + c0027a.f1480c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c0027a.f1480c++;
                    char c2 = c0027a.f1481d;
                    directionality = c2 < 1792 ? C0027a.f1477e[c2] : Character.getDirectionality(c2);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i2 != 0) {
            return i2;
        }
        while (c0027a.f1480c > 0) {
            switch (c0027a.a()) {
                case 14:
                case 15:
                    if (i == i3) {
                        return -1;
                    }
                    i3--;
                    break;
                case 16:
                case 17:
                    if (i == i3) {
                        return 1;
                    }
                    i3--;
                    break;
                case 18:
                    i3++;
                    break;
                default:
                    break;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        C0027a c0027a = new C0027a(charSequence, false);
        c0027a.f1480c = c0027a.f1479b;
        int i = 0;
        while (true) {
            int i2 = i;
            while (c0027a.f1480c > 0) {
                byte bA = c0027a.a();
                if (bA == 0) {
                    if (i2 == 0) {
                        return -1;
                    }
                    if (i == 0) {
                        i = i2;
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i2 == 0) {
                        return 1;
                    }
                    if (i == 0) {
                        i = i2;
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i == i2) {
                                return -1;
                            }
                            i2--;
                            break;
                        case 16:
                        case 17:
                            if (i == i2) {
                                return 1;
                            }
                            i2--;
                            break;
                        case 18:
                            i2++;
                            break;
                        default:
                            if (i == 0) {
                                i = i2;
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public static a c() {
        Locale locale = Locale.getDefault();
        Locale locale2 = e.f1493a;
        boolean z = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
        c cVar = f1472d;
        if (cVar == f1472d) {
            return z ? h : g;
        }
        return new a(z, 2, cVar);
    }

    public CharSequence d(CharSequence charSequence, c cVar, boolean z) {
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean zB = ((d.c) cVar).b(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str2 = "";
        if (((this.f1475b & 2) != 0) && z) {
            boolean zB2 = ((d.c) (zB ? d.f1487b : d.f1486a)).b(charSequence, 0, charSequence.length());
            if (this.f1474a || !(zB2 || a(charSequence) == 1)) {
                str = (!this.f1474a || (zB2 && a(charSequence) != -1)) ? "" : f;
            } else {
                str = f1473e;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (zB != this.f1474a) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            boolean zB3 = ((d.c) (zB ? d.f1487b : d.f1486a)).b(charSequence, 0, charSequence.length());
            if (!this.f1474a && (zB3 || b(charSequence) == 1)) {
                str2 = f1473e;
            } else if (this.f1474a && (!zB3 || b(charSequence) == -1)) {
                str2 = f;
            }
            spannableStringBuilder.append((CharSequence) str2);
        }
        return spannableStringBuilder;
    }
}
