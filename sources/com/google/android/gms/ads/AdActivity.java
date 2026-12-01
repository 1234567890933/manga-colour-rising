package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RecentlyNonNull;
import b.v.c;
import c.d.b.a.c.b;
import c.d.b.a.e.a.at2;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.og;
import c.d.b.a.e.a.qs2;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class AdActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public og f10630b;

    public final void a() {
        og ogVar = this.f10630b;
        if (ogVar != null) {
            try {
                ogVar.r();
            } catch (RemoteException e2) {
                c.z1("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, @RecentlyNonNull Intent intent) {
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.Z1(i, i2, intent);
            }
        } catch (Exception e2) {
            c.z1("#007 Could not call remote method.", e2);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            og ogVar = this.f10630b;
            if (ogVar != null && !ogVar.g()) {
                return;
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
        }
        super.onBackPressed();
        try {
            og ogVar2 = this.f10630b;
            if (ogVar2 != null) {
                ogVar2.c();
            }
        } catch (RemoteException e3) {
            c.z1("#007 Could not call remote method.", e3);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@RecentlyNonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.H(new b(configuration));
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        at2 at2Var = ct2.j.f3977b;
        Objects.requireNonNull(at2Var);
        qs2 qs2Var = new qs2(at2Var, this);
        Intent intent = getIntent();
        boolean booleanExtra = false;
        if (intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            booleanExtra = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        } else {
            c.n1("useClientJar flag not found in activity intent extras.");
        }
        og ogVarD = qs2Var.d(this, booleanExtra);
        this.f10630b = ogVarD;
        if (ogVarD != null) {
            try {
                ogVarD.a3(bundle);
                return;
            } catch (RemoteException e2) {
                e = e2;
            }
        } else {
            e = null;
        }
        c.z1("#007 Could not call remote method.", e);
        finish();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.l();
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.k();
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.i();
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.j();
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(@RecentlyNonNull Bundle bundle) {
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.S1(bundle);
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.h();
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.n();
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            og ogVar = this.f10630b;
            if (ogVar != null) {
                ogVar.d();
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        a();
    }

    @Override // android.app.Activity
    public final void setContentView(@RecentlyNonNull View view) {
        super.setContentView(view);
        a();
    }

    @Override // android.app.Activity
    public final void setContentView(@RecentlyNonNull View view, @RecentlyNonNull ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        a();
    }
}
