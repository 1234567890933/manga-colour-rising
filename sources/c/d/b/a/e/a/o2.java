package c.d.b.a.e.a;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class o2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f6395c;

    /* JADX WARN: Multi-variable type inference failed */
    public o2(int i, String str, Object obj) {
        this.f6393a = i;
        this.f6394b = str;
        this.f6395c = obj;
        ct2.j.f3979d.f6593a.add(this);
    }

    public static o2<Boolean> e(int i, String str, Boolean bool) {
        return new j2(i, str, bool);
    }

    public static o2<Integer> f(int i, String str, int i2) {
        return new k2(str, Integer.valueOf(i2));
    }

    public static o2<Long> g(int i, String str, long j) {
        return new l2(str, Long.valueOf(j));
    }

    public static o2<Float> h(int i, String str, float f) {
        return new m2(str, Float.valueOf(f));
    }

    public static o2<String> i(int i, String str, String str2) {
        return new n2(str, str2);
    }

    public static o2 j(int i) {
        n2 n2Var = new n2("gads:sdk_core_constants:experiment_id", null);
        ct2.j.f3979d.f6594b.add(n2Var);
        return n2Var;
    }

    public abstract T a(Bundle bundle);

    public abstract void b(SharedPreferences.Editor editor, T t);

    public abstract T c(JSONObject jSONObject);

    public abstract T d(SharedPreferences sharedPreferences);
}
