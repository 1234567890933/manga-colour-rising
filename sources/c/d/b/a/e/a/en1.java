package c.d.b.a.e.a;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes.dex */
public abstract class en1 extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public fn1 f4379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wm1 f4380b;

    public en1(wm1 wm1Var) {
        this.f4380b = wm1Var;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        fn1 fn1Var = this.f4379a;
        if (fn1Var != null) {
            fn1Var.f4602d = null;
            fn1Var.b();
        }
    }
}
