package b.i.g;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class h implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f1447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f1448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1449d;

    public h(String str, Context context, e eVar, int i) {
        this.f1446a = str;
        this.f1447b = context;
        this.f1448c = eVar;
        this.f1449d = i;
    }

    @Override // java.util.concurrent.Callable
    public j.a call() {
        return j.a(this.f1446a, this.f1447b, this.f1448c, this.f1449d);
    }
}
