.class public Le/a/a/z;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/y/b$c;


# instance fields
.field public final synthetic a:Le/a/a/b0;


# direct methods
.method public constructor <init>(Le/a/a/b0;)V
    .locals 0

    iput-object p1, p0, Le/a/a/z;->a:Le/a/a/b0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/b/a/a/y/b;)V
    .locals 6

    iget-object v0, p0, Le/a/a/z;->a:Le/a/a/b0;

    .line 1
    iget-object v0, v0, Le/a/a/b0;->U:Lc/d/b/a/a/y/b;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/a/y/b;->a()V

    :cond_0
    iget-object v0, p0, Le/a/a/z;->a:Le/a/a/b0;

    .line 3
    iput-object p1, v0, Le/a/a/b0;->U:Lc/d/b/a/a/y/b;

    .line 4
    iget-object v1, v0, Le/a/a/b0;->V:Lcom/google/android/gms/ads/nativead/NativeAdView;

    const v2, 0x7f0a004b

    .line 5
    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/ads/nativead/MediaView;

    invoke-virtual {v1, v2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setMediaView(Lcom/google/android/gms/ads/nativead/MediaView;)V

    const v2, 0x7f0a004a

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setHeadlineView(Landroid/view/View;)V

    const v2, 0x7f0a0047

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setBodyView(Landroid/view/View;)V

    const v2, 0x7f0a0048

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setCallToActionView(Landroid/view/View;)V

    const v2, 0x7f0a0046

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setIconView(Landroid/view/View;)V

    const v2, 0x7f0a004d

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setStarRatingView(Landroid/view/View;)V

    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getHeadlineView()Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->d()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getMediaView()Lcom/google/android/gms/ads/nativead/MediaView;

    move-result-object v2

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->e()Lc/d/b/a/a/m;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/google/android/gms/ads/nativead/MediaView;->setMediaContent(Lc/d/b/a/a/m;)V

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->b()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x4

    const/4 v4, 0x0

    if-nez v2, :cond_1

    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getBodyView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getBodyView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getBodyView()Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->b()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_0
    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->c()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_2

    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getCallToActionView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getCallToActionView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getCallToActionView()Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    move-object v2, p1

    check-cast v2, Lc/d/b/a/e/a/xf;

    .line 6
    iget-object v5, v2, Lc/d/b/a/e/a/xf;->c:Lc/d/b/a/e/a/wf;

    if-nez v5, :cond_3

    .line 7
    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getIconView()Landroid/view/View;

    move-result-object v2

    const/16 v5, 0x8

    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    goto :goto_2

    :cond_3
    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getIconView()Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/ImageView;

    .line 8
    iget-object v2, v2, Lc/d/b/a/e/a/xf;->c:Lc/d/b/a/e/a/wf;

    .line 9
    iget-object v2, v2, Lc/d/b/a/e/a/wf;->b:Landroid/graphics/drawable/Drawable;

    .line 10
    invoke-virtual {v5, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getIconView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    :goto_2
    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->f()Ljava/lang/Double;

    move-result-object v2

    if-nez v2, :cond_4

    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_3

    :cond_4
    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RatingBar;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->f()Ljava/lang/Double;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Double;->floatValue()F

    move-result v3

    invoke-virtual {v2, v3}, Landroid/widget/RatingBar;->setRating(F)V

    invoke-virtual {v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    iget-object v2, v0, Le/a/a/b0;->X:Landroid/widget/TextView;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->f()Ljava/lang/Double;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Double;->floatValue()F

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v2, v0, Le/a/a/b0;->X:Landroid/widget/TextView;

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setVisibility(I)V

    :goto_3
    invoke-virtual {v1, p1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setNativeAd(Lc/d/b/a/a/y/b;)V

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->e()Lc/d/b/a/a/m;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/p1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/p1;->a()Lc/d/b/a/a/q;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/a/q;->a()Z

    move-result v1

    if-eqz v1, :cond_5

    new-instance v1, Le/a/a/y;

    invoke-direct {v1, v0}, Le/a/a/y;-><init>(Le/a/a/b0;)V

    invoke-virtual {p1, v1}, Lc/d/b/a/a/q;->b(Lc/d/b/a/a/q$a;)V

    .line 11
    :cond_5
    iget-object p1, p0, Le/a/a/z;->a:Le/a/a/b0;

    iget-object p1, p1, Le/a/a/b0;->W:Landroid/widget/FrameLayout;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->removeAllViews()V

    iget-object p1, p0, Le/a/a/z;->a:Le/a/a/b0;

    iget-object p1, p1, Le/a/a/b0;->V:Lcom/google/android/gms/ads/nativead/NativeAdView;

    invoke-virtual {p1, v4}, Landroid/widget/FrameLayout;->setVisibility(I)V

    iget-object p1, p0, Le/a/a/z;->a:Le/a/a/b0;

    iget-object v0, p1, Le/a/a/b0;->W:Landroid/widget/FrameLayout;

    iget-object p1, p1, Le/a/a/b0;->V:Lcom/google/android/gms/ads/nativead/NativeAdView;

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    return-void
.end method
