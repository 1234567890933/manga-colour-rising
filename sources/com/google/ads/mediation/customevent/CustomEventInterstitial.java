package com.google.ads.mediation.customevent;

import android.app.Activity;
import androidx.annotation.RecentlyNonNull;
import c.d.a.d.a;
import c.d.a.d.g.b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface CustomEventInterstitial {
    /* synthetic */ void destroy();

    void requestInterstitialAd(@RecentlyNonNull b bVar, @RecentlyNonNull Activity activity, @RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull a aVar, @RecentlyNonNull Object obj);

    void showInterstitial();
}
