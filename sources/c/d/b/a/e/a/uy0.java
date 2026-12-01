package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class uy0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.b.k.b f7817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vy0 f7818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f7819c = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7820d = ((Boolean) ct2.j.f.a(w2.k4)).booleanValue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mv0 f7821e;

    public uy0(c.d.b.a.b.k.b bVar, vy0 vy0Var, mv0 mv0Var) {
        this.f7817a = bVar;
        this.f7818b = vy0Var;
        this.f7821e = mv0Var;
    }

    public static /* synthetic */ void a(uy0 uy0Var, String str, int i, long j, String str2) {
        StringBuilder sb = new StringBuilder(str.length() + 33);
        sb.append(str);
        sb.append(".");
        sb.append(i);
        sb.append(".");
        sb.append(j);
        String string = sb.toString();
        if (!TextUtils.isEmpty(str2)) {
            string = c.a.a.a.a.g(new StringBuilder(String.valueOf(string).length() + 1 + String.valueOf(str2).length()), string, ".", str2);
        }
        uy0Var.f7819c.add(string);
    }
}
