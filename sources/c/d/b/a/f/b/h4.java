package c.d.b.a.f.b;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f9449e;

    public h4(f4 f4Var, String str, boolean z) {
        this.f9449e = f4Var;
        b.v.c.f(str);
        this.f9445a = str;
        this.f9446b = z;
    }

    public final void a(boolean z) {
        SharedPreferences.Editor editorEdit = this.f9449e.w().edit();
        editorEdit.putBoolean(this.f9445a, z);
        editorEdit.apply();
        this.f9448d = z;
    }

    public final boolean b() {
        if (!this.f9447c) {
            this.f9447c = true;
            this.f9448d = this.f9449e.w().getBoolean(this.f9445a, this.f9446b);
        }
        return this.f9448d;
    }
}
