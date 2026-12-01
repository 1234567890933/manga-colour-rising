package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.a.x.o;
import c.d.b.a.a.x.s.a;
import c.d.b.a.a.x.s.e;

/* JADX INFO: loaded from: classes.dex */
public interface CustomEventNative extends a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestNativeAd(@RecentlyNonNull Context context, @RecentlyNonNull e eVar, String str, @RecentlyNonNull o oVar, Bundle bundle);
}
