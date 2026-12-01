package c.d.b.a.f.b;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f9503e;

    public j4(f4 f4Var, String str, long j) {
        this.f9503e = f4Var;
        b.v.c.f(str);
        this.f9499a = str;
        this.f9500b = j;
    }

    public final long a() {
        if (!this.f9501c) {
            this.f9501c = true;
            this.f9502d = this.f9503e.w().getLong(this.f9499a, this.f9500b);
        }
        return this.f9502d;
    }

    public final void b(long j) {
        SharedPreferences.Editor editorEdit = this.f9503e.w().edit();
        editorEdit.putLong(this.f9499a, j);
        editorEdit.apply();
        this.f9502d = j;
    }
}
