package c.d.b.a.e.a;

import android.location.Location;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class bi1 implements ai1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f3728a;

    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0115  */
    /* JADX WARN: Code duplicated, block: B:55:0x0119  */
    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:71:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    public bi1(ds2 ds2Var, String str, int i, String str2, os2 os2Var) {
        List<String> list;
        Location location;
        List<String> list2;
        String string;
        HashSet hashSet = new HashSet(Arrays.asList(str2.split(",")));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        arrayList.add(str);
        if (hashSet.contains("networkType")) {
            arrayList.add(Integer.valueOf(i));
        }
        if (hashSet.contains("birthday")) {
            arrayList.add(Long.valueOf(ds2Var.f4173c));
        }
        if (!hashSet.contains("extras")) {
            string = hashSet.contains("npa") ? ds2Var.f4174d.getString("npa") : string;
            if (hashSet.contains("gender")) {
                arrayList.add(Integer.valueOf(ds2Var.f4175e));
            }
            if (hashSet.contains("keywords")) {
                list2 = ds2Var.f;
                if (list2 != null) {
                    arrayList.add(list2.toString());
                } else {
                    arrayList.add(null);
                }
            }
            if (hashSet.contains("isTestDevice")) {
                arrayList.add(Boolean.valueOf(ds2Var.g));
            }
            if (hashSet.contains("tagForChildDirectedTreatment")) {
                arrayList.add(Integer.valueOf(ds2Var.h));
            }
            if (hashSet.contains("manualImpressionsEnabled")) {
                arrayList.add(Boolean.valueOf(ds2Var.i));
            }
            if (hashSet.contains("publisherProvidedId")) {
                arrayList.add(ds2Var.j);
            }
            if (hashSet.contains("location")) {
                location = ds2Var.l;
                if (location != null) {
                    arrayList.add(location.toString());
                } else {
                    arrayList.add(null);
                }
            }
            if (hashSet.contains("contentUrl")) {
                arrayList.add(ds2Var.m);
            }
            if (hashSet.contains("networkExtras")) {
                arrayList.add(a(ds2Var.n));
            }
            if (hashSet.contains("customTargeting")) {
                arrayList.add(a(ds2Var.o));
            }
            if (hashSet.contains("categoryExclusions")) {
                list = ds2Var.p;
                if (list != null) {
                    arrayList.add(list.toString());
                } else {
                    arrayList.add(null);
                }
            }
            if (hashSet.contains("requestAgent")) {
                arrayList.add(ds2Var.q);
            }
            if (hashSet.contains("requestPackage")) {
                arrayList.add(ds2Var.r);
            }
            if (hashSet.contains("isDesignedForFamilies")) {
                arrayList.add(Boolean.valueOf(ds2Var.s));
            }
            if (hashSet.contains("tagForUnderAgeOfConsent")) {
                arrayList.add(Integer.valueOf(ds2Var.u));
            }
            if (hashSet.contains("maxAdContentRating")) {
                arrayList.add(ds2Var.v);
            }
            if (hashSet.contains("orientation")) {
                if (os2Var != null) {
                    arrayList.add(Integer.valueOf(os2Var.f6543b));
                } else {
                    arrayList.add(null);
                }
            }
            this.f3728a = arrayList.toArray();
        }
        string = a(ds2Var.f4174d);
        arrayList.add(string);
        if (hashSet.contains("gender")) {
            arrayList.add(Integer.valueOf(ds2Var.f4175e));
        }
        if (hashSet.contains("keywords")) {
            list2 = ds2Var.f;
            if (list2 != null) {
                arrayList.add(list2.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("isTestDevice")) {
            arrayList.add(Boolean.valueOf(ds2Var.g));
        }
        if (hashSet.contains("tagForChildDirectedTreatment")) {
            arrayList.add(Integer.valueOf(ds2Var.h));
        }
        if (hashSet.contains("manualImpressionsEnabled")) {
            arrayList.add(Boolean.valueOf(ds2Var.i));
        }
        if (hashSet.contains("publisherProvidedId")) {
            arrayList.add(ds2Var.j);
        }
        if (hashSet.contains("location")) {
            location = ds2Var.l;
            if (location != null) {
                arrayList.add(location.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("contentUrl")) {
            arrayList.add(ds2Var.m);
        }
        if (hashSet.contains("networkExtras")) {
            arrayList.add(a(ds2Var.n));
        }
        if (hashSet.contains("customTargeting")) {
            arrayList.add(a(ds2Var.o));
        }
        if (hashSet.contains("categoryExclusions")) {
            list = ds2Var.p;
            if (list != null) {
                arrayList.add(list.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("requestAgent")) {
            arrayList.add(ds2Var.q);
        }
        if (hashSet.contains("requestPackage")) {
            arrayList.add(ds2Var.r);
        }
        if (hashSet.contains("isDesignedForFamilies")) {
            arrayList.add(Boolean.valueOf(ds2Var.s));
        }
        if (hashSet.contains("tagForUnderAgeOfConsent")) {
            arrayList.add(Integer.valueOf(ds2Var.u));
        }
        if (hashSet.contains("maxAdContentRating")) {
            arrayList.add(ds2Var.v);
        }
        if (hashSet.contains("orientation")) {
            if (os2Var != null) {
                arrayList.add(Integer.valueOf(os2Var.f6543b));
            } else {
                arrayList.add(null);
            }
        }
        this.f3728a = arrayList.toArray();
    }

    public static String a(Bundle bundle) {
        String strA;
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = bundle.get((String) it.next());
            if (obj == null) {
                strA = "null";
            } else {
                strA = obj instanceof Bundle ? a((Bundle) obj) : obj.toString();
            }
            sb.append(strA);
        }
        return sb.toString();
    }

    @Override // c.d.b.a.e.a.ai1
    public final boolean equals(Object obj) {
        if (obj instanceof bi1) {
            return Arrays.equals(this.f3728a, ((bi1) obj).f3728a);
        }
        return false;
    }

    @Override // c.d.b.a.e.a.ai1
    public final int hashCode() {
        return Arrays.hashCode(this.f3728a);
    }

    public final String toString() {
        int iHashCode = Arrays.hashCode(this.f3728a);
        String string = Arrays.toString(this.f3728a);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 22);
        sb.append("[PoolKey#");
        sb.append(iHashCode);
        sb.append(" ");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }
}
