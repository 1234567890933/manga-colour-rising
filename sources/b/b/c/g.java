package b.b.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import b.b.i.f1;
import java.util.ArrayList;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class g extends b.m.b.p implements h {
    public i n;

    public g() {
        this.f4e.f2095b.b("androidx:appcompat", new e(this));
        f fVar = new f(this);
        b.a.d.a aVar = this.f2c;
        if (aVar.f372b != null) {
            fVar.a(aVar.f372b);
        }
        aVar.f371a.add(fVar);
    }

    private void o() {
        getWindow().getDecorView().setTag(R.id.view_tree_lifecycle_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_view_model_store_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        o();
        t().c(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(t().e(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        u();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // b.i.b.f, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        u();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // b.b.c.h
    public void f(b.b.h.a aVar) {
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) t().f(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return t().h();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        int i = f1.f974a;
        return super.getResources();
    }

    @Override // b.b.c.h
    public void h(b.b.h.a aVar) {
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        t().k();
    }

    @Override // b.b.c.h
    public b.b.h.a k(b.b.h.a.InterfaceC0013a interfaceC0013a) {
        return null;
    }

    @Override // b.m.b.p, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        t().l(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
    }

    @Override // b.m.b.p, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        t().n();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if ((Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // b.m.b.p, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent intentU;
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        a aVarU = u();
        if (menuItem.getItemId() == 16908332 && aVarU != null && (((t) aVarU).f770e.o() & 4) != 0 && (intentU = b.i.b.e.u(this)) != null) {
            if (!shouldUpRecreateTask(intentU)) {
                navigateUpTo(intentU);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentV = v();
            if (intentV == null) {
                intentV = b.i.b.e.u(this);
            }
            if (intentV != null) {
                ComponentName component = intentV.getComponent();
                if (component == null) {
                    component = intentV.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                while (true) {
                    try {
                        Intent intentV2 = b.i.b.e.v(this, component);
                        if (intentV2 == null) {
                            break;
                        }
                        arrayList.add(size, intentV2);
                        component = intentV2.getComponent();
                    } catch (PackageManager.NameNotFoundException e2) {
                        Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                        throw new IllegalArgumentException(e2);
                    }
                }
                arrayList.add(intentV);
            }
            x();
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            Object obj = b.i.c.a.f1379a;
            b.i.c.a.C0024a.a(this, intentArr, null);
            try {
                int i2 = b.i.b.b.f1359b;
                finishAffinity();
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // b.m.b.p, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        t().o(bundle);
    }

    @Override // b.m.b.p, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        t().p();
    }

    @Override // b.m.b.p, android.app.Activity
    public void onStart() {
        super.onStart();
        t().r();
    }

    @Override // b.m.b.p, android.app.Activity
    public void onStop() {
        super.onStop();
        t().s();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        t().A(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        u();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    @Override // b.m.b.p
    public void s() {
        t().k();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        o();
        t().v(i);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        o();
        t().w(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        o();
        t().x(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        t().z(i);
    }

    public i t() {
        if (this.n == null) {
            int i = i.f716b;
            this.n = new j(this, null, this, this);
        }
        return this.n;
    }

    public a u() {
        return t().i();
    }

    public Intent v() {
        return b.i.b.e.u(this);
    }

    public void w() {
    }

    public void x() {
    }
}
