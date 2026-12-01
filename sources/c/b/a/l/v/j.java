package c.b.a.l.v;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<i>> f2600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Map<String, String> f2601c;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f2602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Map<String, List<i>> f2603c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map<String, List<i>> f2604a = f2603c;

        static {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
                int length = property.length();
                StringBuilder sb = new StringBuilder(property.length());
                for (int i = 0; i < length; i++) {
                    char cCharAt = property.charAt(i);
                    if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                        cCharAt = '?';
                    }
                    sb.append(cCharAt);
                }
                property = sb.toString();
            }
            f2602b = property;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                map.put("User-Agent", Collections.singletonList(new b(property)));
            }
            f2603c = Collections.unmodifiableMap(map);
        }
    }

    public static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2605a;

        public b(String str) {
            this.f2605a = str;
        }

        @Override // c.b.a.l.v.i
        public String a() {
            return this.f2605a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f2605a.equals(((b) obj).f2605a);
            }
            return false;
        }

        public int hashCode() {
            return this.f2605a.hashCode();
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("StringHeaderFactory{value='");
            sbJ.append(this.f2605a);
            sbJ.append('\'');
            sbJ.append('}');
            return sbJ.toString();
        }
    }

    public j(Map<String, List<i>> map) {
        this.f2600b = Collections.unmodifiableMap(map);
    }

    @Override // c.b.a.l.v.h
    public Map<String, String> a() {
        if (this.f2601c == null) {
            synchronized (this) {
                if (this.f2601c == null) {
                    this.f2601c = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.f2601c;
    }

    public final Map<String, String> b() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f2600b.entrySet()) {
            List<i> value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = value.size();
            for (int i = 0; i < size; i++) {
                String strA = value.get(i).a();
                if (!TextUtils.isEmpty(strA)) {
                    sb.append(strA);
                    if (i != value.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f2600b.equals(((j) obj).f2600b);
        }
        return false;
    }

    public int hashCode() {
        return this.f2600b.hashCode();
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("LazyHeaders{headers=");
        sbJ.append(this.f2600b);
        sbJ.append('}');
        return sbJ.toString();
    }
}
