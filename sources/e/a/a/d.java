package e.a.a;

import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import c.d.b.a.e.a.p1;
import c.d.b.a.e.a.xf;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAdView;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.BookActivity;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class d implements c.d.b.a.a.y.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BookActivity f10851a;

    public d(BookActivity bookActivity) {
        this.f10851a = bookActivity;
    }

    @Override // c.d.b.a.a.y.b.c
    public void a(c.d.b.a.a.y.b bVar) {
        c.d.b.a.a.y.b bVar2 = this.f10851a.C;
        if (bVar2 != null) {
            bVar2.a();
        }
        BookActivity bookActivity = this.f10851a;
        bookActivity.C = bVar;
        bookActivity.B = (FrameLayout) bookActivity.findViewById(R.id.ad_placeholder);
        NativeAdView nativeAdView = (NativeAdView) this.f10851a.getLayoutInflater().inflate(R.layout.book_activity_nativead, (ViewGroup) null);
        Objects.requireNonNull(this.f10851a);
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
        ((p1) bVar.e()).a();
        this.f10851a.B.removeAllViews();
        this.f10851a.B.addView(nativeAdView);
    }
}
