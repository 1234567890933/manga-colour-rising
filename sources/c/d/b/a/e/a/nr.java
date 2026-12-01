package c.d.b.a.e.a;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class nr implements us1<Map<String, String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f6334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f6336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pr f6337d;

    public nr(pr prVar, List list, String str, Uri uri) {
        this.f6337d = prVar;
        this.f6334a = list;
        this.f6335b = str;
        this.f6336c = uri;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        String strValueOf = String.valueOf(this.f6336c);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 33);
        sb.append("Failed to parse gmsg params for: ");
        sb.append(strValueOf);
        b.v.c.t1(sb.toString());
    }

    @Override // c.d.b.a.e.a.us1
    public final /* synthetic */ void b(Map<String, String> map) {
        this.f6337d.g(map, this.f6334a, this.f6335b);
    }
}
