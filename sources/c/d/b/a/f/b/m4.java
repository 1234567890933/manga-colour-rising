package c.d.b.a.f.b;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f9588e;

    public m4(f4 f4Var, String str, long j, i4 i4Var) {
        this.f9588e = f4Var;
        b.v.c.f(str);
        b.v.c.b(j > 0);
        this.f9584a = str.concat(":start");
        this.f9585b = str.concat(":count");
        this.f9586c = str.concat(":value");
        this.f9587d = j;
    }

    public final void a() {
        this.f9588e.b();
        long jA = this.f9588e.f9757a.n.a();
        SharedPreferences.Editor editorEdit = this.f9588e.w().edit();
        editorEdit.remove(this.f9585b);
        editorEdit.remove(this.f9586c);
        editorEdit.putLong(this.f9584a, jA);
        editorEdit.apply();
    }
}
