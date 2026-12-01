package b.s.l;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, a> f2069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<b> f2070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<d> f2071d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2076e;
        public final String f;
        public final int g;

        public a(String str, String str2, boolean z, int i, String str3, int i2) {
            this.f2072a = str;
            this.f2073b = str2;
            this.f2075d = z;
            this.f2076e = i;
            int i3 = 5;
            if (str2 != null) {
                String upperCase = str2.toUpperCase(Locale.US);
                if (upperCase.contains("INT")) {
                    i3 = 3;
                } else if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                    i3 = 2;
                } else if (!upperCase.contains("BLOB")) {
                    i3 = (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
                }
            }
            this.f2074c = i3;
            this.f = str3;
            this.g = i2;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f2076e != aVar.f2076e || !this.f2072a.equals(aVar.f2072a) || this.f2075d != aVar.f2075d) {
                return false;
            }
            if (this.g == 1 && aVar.g == 2 && (str3 = this.f) != null && !str3.equals(aVar.f)) {
                return false;
            }
            if (this.g == 2 && aVar.g == 1 && (str2 = aVar.f) != null && !str2.equals(this.f)) {
                return false;
            }
            int i = this.g;
            return (i == 0 || i != aVar.g || ((str = this.f) == null ? aVar.f == null : str.equals(aVar.f))) && this.f2074c == aVar.f2074c;
        }

        public int hashCode() {
            return (((((this.f2072a.hashCode() * 31) + this.f2074c) * 31) + (this.f2075d ? 1231 : 1237)) * 31) + this.f2076e;
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("Column{name='");
            sbJ.append(this.f2072a);
            sbJ.append('\'');
            sbJ.append(", type='");
            sbJ.append(this.f2073b);
            sbJ.append('\'');
            sbJ.append(", affinity='");
            sbJ.append(this.f2074c);
            sbJ.append('\'');
            sbJ.append(", notNull=");
            sbJ.append(this.f2075d);
            sbJ.append(", primaryKeyPosition=");
            sbJ.append(this.f2076e);
            sbJ.append(", defaultValue='");
            sbJ.append(this.f);
            sbJ.append('\'');
            sbJ.append('}');
            return sbJ.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f2079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<String> f2080d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<String> f2081e;

        public b(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.f2077a = str;
            this.f2078b = str2;
            this.f2079c = str3;
            this.f2080d = Collections.unmodifiableList(list);
            this.f2081e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f2077a.equals(bVar.f2077a) && this.f2078b.equals(bVar.f2078b) && this.f2079c.equals(bVar.f2079c) && this.f2080d.equals(bVar.f2080d)) {
                return this.f2081e.equals(bVar.f2081e);
            }
            return false;
        }

        public int hashCode() {
            return this.f2081e.hashCode() + ((this.f2080d.hashCode() + ((this.f2079c.hashCode() + ((this.f2078b.hashCode() + (this.f2077a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("ForeignKey{referenceTable='");
            sbJ.append(this.f2077a);
            sbJ.append('\'');
            sbJ.append(", onDelete='");
            sbJ.append(this.f2078b);
            sbJ.append('\'');
            sbJ.append(", onUpdate='");
            sbJ.append(this.f2079c);
            sbJ.append('\'');
            sbJ.append(", columnNames=");
            sbJ.append(this.f2080d);
            sbJ.append(", referenceColumnNames=");
            sbJ.append(this.f2081e);
            sbJ.append('}');
            return sbJ.toString();
        }
    }

    /* JADX INFO: renamed from: b.s.l.c$c, reason: collision with other inner class name */
    public static class C0043c implements Comparable<C0043c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f2084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f2085e;

        public C0043c(int i, int i2, String str, String str2) {
            this.f2082b = i;
            this.f2083c = i2;
            this.f2084d = str;
            this.f2085e = str2;
        }

        @Override // java.lang.Comparable
        public int compareTo(C0043c c0043c) {
            C0043c c0043c2 = c0043c;
            int i = this.f2082b - c0043c2.f2082b;
            return i == 0 ? this.f2083c - c0043c2.f2083c : i;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<String> f2088c;

        public d(String str, boolean z, List<String> list) {
            this.f2086a = str;
            this.f2087b = z;
            this.f2088c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f2087b == dVar.f2087b && this.f2088c.equals(dVar.f2088c)) {
                return this.f2086a.startsWith("index_") ? dVar.f2086a.startsWith("index_") : this.f2086a.equals(dVar.f2086a);
            }
            return false;
        }

        public int hashCode() {
            return this.f2088c.hashCode() + ((((this.f2086a.startsWith("index_") ? -1184239155 : this.f2086a.hashCode()) * 31) + (this.f2087b ? 1 : 0)) * 31);
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("Index{name='");
            sbJ.append(this.f2086a);
            sbJ.append('\'');
            sbJ.append(", unique=");
            sbJ.append(this.f2087b);
            sbJ.append(", columns=");
            sbJ.append(this.f2088c);
            sbJ.append('}');
            return sbJ.toString();
        }
    }

    public c(String str, Map<String, a> map, Set<b> set, Set<d> set2) {
        this.f2068a = str;
        this.f2069b = Collections.unmodifiableMap(map);
        this.f2070c = Collections.unmodifiableSet(set);
        this.f2071d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static c a(b.u.a.b bVar, String str) {
        List<C0043c> list;
        int i;
        b.u.a.f.a aVar = (b.u.a.f.a) bVar;
        Cursor cursorD = aVar.d(c.a.a.a.a.e("PRAGMA table_info(`", str, "`)"));
        HashMap map = new HashMap();
        try {
            if (cursorD.getColumnCount() > 0) {
                int columnIndex = cursorD.getColumnIndex("name");
                int columnIndex2 = cursorD.getColumnIndex("type");
                int columnIndex3 = cursorD.getColumnIndex("notnull");
                int columnIndex4 = cursorD.getColumnIndex("pk");
                int columnIndex5 = cursorD.getColumnIndex("dflt_value");
                while (cursorD.moveToNext()) {
                    String string = cursorD.getString(columnIndex);
                    int i2 = columnIndex;
                    map.put(string, new a(string, cursorD.getString(columnIndex2), cursorD.getInt(columnIndex3) != 0, cursorD.getInt(columnIndex4), cursorD.getString(columnIndex5), 2));
                    columnIndex = i2;
                }
            }
            cursorD.close();
            HashSet hashSet = new HashSet();
            Cursor cursorD2 = aVar.d("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorD2.getColumnIndex("id");
                int columnIndex7 = cursorD2.getColumnIndex("seq");
                int columnIndex8 = cursorD2.getColumnIndex("table");
                int columnIndex9 = cursorD2.getColumnIndex("on_delete");
                int columnIndex10 = cursorD2.getColumnIndex("on_update");
                List<C0043c> listB = b(cursorD2);
                int count = cursorD2.getCount();
                int i3 = 0;
                while (i3 < count) {
                    cursorD2.moveToPosition(i3);
                    if (cursorD2.getInt(columnIndex7) != 0) {
                        list = listB;
                        i = count;
                    } else {
                        int i4 = cursorD2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (C0043c c0043c : (ArrayList) listB) {
                            List<C0043c> list2 = listB;
                            int i5 = count;
                            if (c0043c.f2082b == i4) {
                                arrayList.add(c0043c.f2084d);
                                arrayList2.add(c0043c.f2085e);
                            }
                            listB = list2;
                            count = i5;
                        }
                        list = listB;
                        i = count;
                        hashSet.add(new b(cursorD2.getString(columnIndex8), cursorD2.getString(columnIndex9), cursorD2.getString(columnIndex10), arrayList, arrayList2));
                    }
                    i3++;
                    columnIndex6 = columnIndex6;
                    columnIndex7 = columnIndex7;
                    listB = list;
                    count = i;
                }
                cursorD2.close();
                Cursor cursorD3 = aVar.d("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = cursorD3.getColumnIndex("name");
                    int columnIndex12 = cursorD3.getColumnIndex("origin");
                    int columnIndex13 = cursorD3.getColumnIndex("unique");
                    HashSet hashSet2 = null;
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        cursorD3.close();
                        break;
                    }
                    HashSet hashSet3 = new HashSet();
                    while (true) {
                        if (!cursorD3.moveToNext()) {
                            cursorD3.close();
                            hashSet2 = hashSet3;
                            break;
                        }
                        if ("c".equals(cursorD3.getString(columnIndex12))) {
                            String string2 = cursorD3.getString(columnIndex11);
                            boolean z = true;
                            if (cursorD3.getInt(columnIndex13) != 1) {
                                z = false;
                            }
                            d dVarC = c(aVar, string2, z);
                            if (dVarC == null) {
                                cursorD3.close();
                                break;
                            }
                            hashSet3.add(dVarC);
                        }
                    }
                    return new c(str, map, hashSet, hashSet2);
                } catch (Throwable th) {
                    cursorD3.close();
                    throw th;
                }
            } catch (Throwable th2) {
                cursorD2.close();
                throw th2;
            }
        } catch (Throwable th3) {
            cursorD.close();
            throw th3;
        }
    }

    public static List<C0043c> b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new C0043c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static d c(b.u.a.b bVar, String str, boolean z) {
        Cursor cursorD = ((b.u.a.f.a) bVar).d(c.a.a.a.a.e("PRAGMA index_xinfo(`", str, "`)"));
        try {
            int columnIndex = cursorD.getColumnIndex("seqno");
            int columnIndex2 = cursorD.getColumnIndex("cid");
            int columnIndex3 = cursorD.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorD.moveToNext()) {
                    if (cursorD.getInt(columnIndex2) >= 0) {
                        int i = cursorD.getInt(columnIndex);
                        treeMap.put(Integer.valueOf(i), cursorD.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new d(str, z, arrayList);
            }
            return null;
        } finally {
            cursorD.close();
        }
    }

    public boolean equals(Object obj) {
        Set<d> set;
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.f2068a;
        if (str == null ? cVar.f2068a != null : !str.equals(cVar.f2068a)) {
            return false;
        }
        Map<String, a> map = this.f2069b;
        if (map == null ? cVar.f2069b != null : !map.equals(cVar.f2069b)) {
            return false;
        }
        Set<b> set2 = this.f2070c;
        if (set2 == null ? cVar.f2070c != null : !set2.equals(cVar.f2070c)) {
            return false;
        }
        Set<d> set3 = this.f2071d;
        if (set3 == null || (set = cVar.f2071d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f2068a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, a> map = this.f2069b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<b> set = this.f2070c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("TableInfo{name='");
        sbJ.append(this.f2068a);
        sbJ.append('\'');
        sbJ.append(", columns=");
        sbJ.append(this.f2069b);
        sbJ.append(", foreignKeys=");
        sbJ.append(this.f2070c);
        sbJ.append(", indices=");
        sbJ.append(this.f2071d);
        sbJ.append('}');
        return sbJ.toString();
    }
}
