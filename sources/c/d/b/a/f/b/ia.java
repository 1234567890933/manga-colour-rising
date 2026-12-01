package c.d.b.a.f.b;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ia {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f9490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f9491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f9492e;
    public Long f;

    public ia(String str, int i) {
        this.f9488a = str;
        this.f9489b = i;
    }

    public static Boolean b(long j, c.d.b.a.e.d.n0 n0Var) {
        try {
            return f(new BigDecimal(j), n0Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean c(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    public static Boolean d(String str, c.d.b.a.e.d.n0 n0Var) {
        if (!s9.P(str)) {
            return null;
        }
        try {
            return f(new BigDecimal(str), n0Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean e(String str, c.d.b.a.e.d.p0 p0Var, s3 s3Var) {
        List<String> listX;
        boolean zStartsWith;
        c.d.b.a.e.d.p0.b bVar = c.d.b.a.e.d.p0.b.REGEXP;
        c.d.b.a.e.d.p0.b bVar2 = c.d.b.a.e.d.p0.b.IN_LIST;
        Objects.requireNonNull(p0Var, "null reference");
        if (str == null || !p0Var.r() || p0Var.s() == c.d.b.a.e.d.p0.b.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        if (p0Var.s() == bVar2) {
            if (p0Var.y() == 0) {
                return null;
            }
        } else if (!p0Var.t()) {
            return null;
        }
        c.d.b.a.e.d.p0.b bVarS = p0Var.s();
        boolean zW = p0Var.w();
        String strU = (zW || bVarS == bVar || bVarS == bVar2) ? p0Var.u() : p0Var.u().toUpperCase(Locale.ENGLISH);
        if (p0Var.y() == 0) {
            listX = null;
        } else {
            listX = p0Var.x();
            if (!zW) {
                ArrayList arrayList = new ArrayList(listX.size());
                Iterator<String> it = listX.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                }
                listX = Collections.unmodifiableList(arrayList);
            }
        }
        String str2 = bVarS == bVar ? strU : null;
        if (bVarS == bVar2) {
            if (listX == null || listX.size() == 0) {
                return null;
            }
        } else if (strU == null) {
            return null;
        }
        if (!zW && bVarS != bVar) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (ea.f9388a[bVarS.ordinal()]) {
            case 1:
                try {
                    return Boolean.valueOf(Pattern.compile(str2, zW ? 0 : 66).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (s3Var == null) {
                        return null;
                    }
                    s3Var.i.b("Invalid regular expression in REGEXP audience filter. expression", str2);
                    return null;
                }
            case 2:
                zStartsWith = str.startsWith(strU);
                break;
            case 3:
                zStartsWith = str.endsWith(strU);
                break;
            case 4:
                zStartsWith = str.contains(strU);
                break;
            case 5:
                zStartsWith = str.equals(strU);
                break;
            case 6:
                zStartsWith = listX.contains(str);
                break;
            default:
                return null;
        }
        return Boolean.valueOf(zStartsWith);
    }

    public static Boolean f(BigDecimal bigDecimal, c.d.b.a.e.d.n0 n0Var, double d2) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        Objects.requireNonNull(n0Var, "null reference");
        if (n0Var.r() && n0Var.s() != c.d.b.a.e.d.n0.a.UNKNOWN_COMPARISON_TYPE) {
            c.d.b.a.e.d.n0.a aVarS = n0Var.s();
            c.d.b.a.e.d.n0.a aVar = c.d.b.a.e.d.n0.a.BETWEEN;
            if (aVarS == aVar) {
                if (!n0Var.x() || !n0Var.z()) {
                    return null;
                }
            } else if (!n0Var.v()) {
                return null;
            }
            c.d.b.a.e.d.n0.a aVarS2 = n0Var.s();
            if (n0Var.s() == aVar) {
                if (s9.P(n0Var.y()) && s9.P(n0Var.A())) {
                    try {
                        BigDecimal bigDecimal5 = new BigDecimal(n0Var.y());
                        bigDecimal4 = new BigDecimal(n0Var.A());
                        bigDecimal3 = bigDecimal5;
                        bigDecimal2 = null;
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            }
            if (!s9.P(n0Var.w())) {
                return null;
            }
            try {
                bigDecimal2 = new BigDecimal(n0Var.w());
                bigDecimal3 = null;
                bigDecimal4 = null;
            } catch (NumberFormatException unused2) {
            }
            if (aVarS2 == aVar) {
                if (bigDecimal3 == null) {
                    return null;
                }
            } else if (bigDecimal2 != null) {
            }
            int i = ea.f9389b[aVarS2.ordinal()];
            boolean z = false;
            if (i == 1) {
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == -1);
            }
            if (i == 2) {
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 1);
            }
            if (i == 3) {
                if (d2 == 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                }
                if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d2).multiply(new BigDecimal(2)))) == 1 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d2).multiply(new BigDecimal(2)))) == -1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            if (i == 4) {
                if (bigDecimal.compareTo(bigDecimal3) != -1 && bigDecimal.compareTo(bigDecimal4) != 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    public abstract int a();

    public abstract boolean g();

    public abstract boolean h();
}
