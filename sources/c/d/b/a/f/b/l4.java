package c.d.b.a.f.b;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f4 f9560d;

    public l4(f4 f4Var, String str) {
        this.f9560d = f4Var;
        b.v.c.f(str);
        this.f9557a = str;
    }

    public final String a() {
        if (!this.f9558b) {
            this.f9558b = true;
            this.f9559c = this.f9560d.w().getString(this.f9557a, null);
        }
        return this.f9559c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f9560d.w().edit();
        editorEdit.putString(this.f9557a, str);
        editorEdit.apply();
        this.f9559c = str;
    }
}
