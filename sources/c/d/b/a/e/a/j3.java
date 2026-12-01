package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<g3> f5307a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, String> f5308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5309c;

    public j3(boolean z, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f5308b = linkedHashMap;
        this.f5309c = new Object();
        linkedHashMap.put("action", "make_wv");
        linkedHashMap.put("ad_format", str);
    }

    public static final g3 d() {
        return new g3(c.d.b.a.a.v.u.B.j.c(), null, null);
    }

    public final boolean a(g3 g3Var, long j, String... strArr) {
        synchronized (this.f5309c) {
            for (String str : strArr) {
                this.f5307a.add(new g3(j, str, g3Var));
            }
        }
        return true;
    }

    public final i3 b() {
        i3 i3Var;
        boolean zBooleanValue = ((Boolean) ct2.j.f.a(w2.d1)).booleanValue();
        StringBuilder sb = new StringBuilder();
        HashMap map = new HashMap();
        synchronized (this.f5309c) {
            try {
                for (g3 g3Var : this.f5307a) {
                    long j = g3Var.f4689a;
                    String str = g3Var.f4690b;
                    g3 g3Var2 = g3Var.f4691c;
                    if (g3Var2 != null && j > 0) {
                        long j2 = j - g3Var2.f4689a;
                        sb.append(str);
                        sb.append('.');
                        sb.append(j2);
                        sb.append(',');
                        if (zBooleanValue) {
                            if (map.containsKey(Long.valueOf(g3Var2.f4689a))) {
                                StringBuilder sb2 = (StringBuilder) map.get(Long.valueOf(g3Var2.f4689a));
                                sb2.append('+');
                                sb2.append(str);
                            } else {
                                map.put(Long.valueOf(g3Var2.f4689a), new StringBuilder(str));
                            }
                        }
                    }
                }
                this.f5307a.clear();
                String string = null;
                if (!TextUtils.isEmpty(null)) {
                    sb.append((String) null);
                } else if (sb.length() > 0) {
                    sb.setLength(sb.length() - 1);
                }
                StringBuilder sb3 = new StringBuilder();
                if (zBooleanValue) {
                    for (Map.Entry entry : map.entrySet()) {
                        sb3.append((CharSequence) entry.getValue());
                        sb3.append('.');
                        long jLongValue = ((Long) entry.getKey()).longValue();
                        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                        sb3.append((jLongValue - uVar.j.c()) + uVar.j.a());
                        sb3.append(',');
                    }
                    if (sb3.length() > 0) {
                        sb3.setLength(sb3.length() - 1);
                    }
                    string = sb3.toString();
                }
                i3Var = new i3(sb.toString(), string);
            } catch (Throwable th) {
                throw th;
            }
        }
        return i3Var;
    }

    public final void c(String str, String str2) {
        z2 z2VarA;
        if (TextUtils.isEmpty(str2) || (z2VarA = c.d.b.a.a.v.u.B.g.a()) == null) {
            return;
        }
        synchronized (this.f5309c) {
            e3 e3Var = z2VarA.f8672c.get(str);
            if (e3Var == null) {
                e3Var = e3.f4241a;
            }
            Map<String, String> map = this.f5308b;
            map.put(str, e3Var.a(map.get(str), str2));
        }
    }
}
