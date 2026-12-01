package c.d.b.a.e.a;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class dn1 extends en1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet<String> f4150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f4151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4152e;

    public dn1(wm1 wm1Var, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(wm1Var);
        this.f4150c = new HashSet<>(hashSet);
        this.f4151d = jSONObject;
        this.f4152e = j;
    }

    @Override // c.d.b.a.e.a.en1, android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(String str) {
        onPostExecute(str);
    }
}
