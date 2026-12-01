package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.a.x.e;
import c.d.b.a.a.x.s.a;
import c.d.b.a.a.x.s.d;

/* JADX INFO: loaded from: classes.dex */
public interface CustomEventInterstitial extends a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(@RecentlyNonNull Context context, @RecentlyNonNull d dVar, String str, @RecentlyNonNull e eVar, Bundle bundle);

    void showInterstitial();
}
