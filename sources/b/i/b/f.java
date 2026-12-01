package b.i.b;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import b.p.p;

/* JADX INFO: loaded from: classes.dex */
public class f extends Activity implements b.p.g, b.i.j.e.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.p.h f1375b = new b.p.h(this);

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !b.i.j.e.a(decorView, keyEvent)) {
            return b.i.j.e.b(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !b.i.j.e.a(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    @Override // b.i.j.e.a
    public boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p.c(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        b.p.h hVar = this.f1375b;
        b.p.d.b bVar = b.p.d.b.CREATED;
        hVar.c("markState");
        hVar.c("setCurrentState");
        hVar.f(bVar);
        super.onSaveInstanceState(bundle);
    }
}
