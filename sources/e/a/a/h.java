package e.a.a;

import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import c.d.b.a.e.a.p1;
import c.d.b.a.e.a.xf;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAdView;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class h implements c.d.b.a.a.y.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f10858a;

    public h(j jVar) {
        this.f10858a = jVar;
    }

    @Override // c.d.b.a.a.y.b.c
    public void a(c.d.b.a.a.y.b bVar) {
        c.d.b.a.a.y.b bVar2 = this.f10858a.k0;
        if (bVar2 != null) {
            bVar2.a();
        }
        j jVar = this.f10858a;
        jVar.k0 = bVar;
        NativeAdView nativeAdView = jVar.l0;
        nativeAdView.setMediaView((MediaView) nativeAdView.findViewById(R.id.ad_media));
        nativeAdView.setHeadlineView(nativeAdView.findViewById(R.id.ad_headline));
        nativeAdView.setBodyView(nativeAdView.findViewById(R.id.ad_body));
        nativeAdView.setCallToActionView(nativeAdView.findViewById(R.id.ad_call_to_action));
        nativeAdView.setIconView(nativeAdView.findViewById(R.id.ad_app_icon));
        nativeAdView.setStarRatingView(nativeAdView.findViewById(R.id.ad_stars));
        ((TextView) nativeAdView.getHeadlineView()).setText(bVar.d());
        nativeAdView.getMediaView().setMediaContent(bVar.e());
        if (bVar.b() == null) {
            nativeAdView.getBodyView().setVisibility(4);
        } else {
            nativeAdView.getBodyView().setVisibility(0);
            ((TextView) nativeAdView.getBodyView()).setText(bVar.b());
        }
        if (bVar.c() == null) {
            nativeAdView.getCallToActionView().setVisibility(4);
        } else {
            nativeAdView.getCallToActionView().setVisibility(0);
            ((Button) nativeAdView.getCallToActionView()).setText(bVar.c());
        }
        xf xfVar = (xf) bVar;
        if (xfVar.f8357c == null) {
            nativeAdView.getIconView().setVisibility(8);
        } else {
            ((ImageView) nativeAdView.getIconView()).setImageDrawable(xfVar.f8357c.f8141b);
            nativeAdView.getIconView().setVisibility(0);
        }
        if (bVar.f() == null) {
            nativeAdView.getStarRatingView().setVisibility(4);
        } else {
            ((RatingBar) nativeAdView.getStarRatingView()).setRating(bVar.f().floatValue());
            nativeAdView.getStarRatingView().setVisibility(0);
        }
        nativeAdView.setNativeAd(bVar);
        c.d.b.a.a.q qVarA = ((p1) bVar.e()).a();
        if (qVarA.a()) {
            qVarA.b(new m(jVar));
        }
        this.f10858a.h0.removeAllViews();
        this.f10858a.l0.setVisibility(0);
        j jVar2 = this.f10858a;
        jVar2.h0.addView(jVar2.l0);
    }
}
