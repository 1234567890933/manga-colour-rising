package b.i.g;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class f implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f1442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f1443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1444d;

    public f(String str, Context context, e eVar, int i) {
        this.f1441a = str;
        this.f1442b = context;
        this.f1443c = eVar;
        this.f1444d = i;
    }

    @Override // java.util.concurrent.Callable
    public j.a call() {
        return j.a(this.f1441a, this.f1442b, this.f1443c, this.f1444d);
    }
}
