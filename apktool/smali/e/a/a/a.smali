.class public Le/a/a/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/y/b$c;


# instance fields
.field public final synthetic a:Ltech/maryandrew/mangacolorizer/AddFileActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V
    .locals 0

    iput-object p1, p0, Le/a/a/a;->a:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/b/a/a/y/b;)V
    .locals 5

    iget-object v0, p0, Le/a/a/a;->a:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 1
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->X:Lc/d/b/a/a/y/b;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/a/y/b;->a()V

    :cond_0
    iget-object v0, p0, Le/a/a/a;->a:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 3
    iput-object p1, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->X:Lc/d/b/a/a/y/b;

    const v1, 0x7f0a00ef

    .line 4
    invoke-virtual {v0, v1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    iput-object v1, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->J:Landroid/widget/FrameLayout;

    iget-object v0, p0, Le/a/a/a;->a:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0d0022

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/ads/nativead/NativeAdView;

    iget-object v1, p0, Le/a/a/a;->a:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 5
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const v1, 0x7f0a004b

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/ads/nativead/MediaView;

    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setMediaView(Lcom/google/android/gms/ads/nativead/MediaView;)V

    const v1, 0x7f0a004a

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setHeadlineView(Landroid/view/View;)V

    const v1, 0x7f0a0047

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setBodyView(Landroid/view/View;)V

    const v1, 0x7f0a0048

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setCallToActionView(Landroid/view/View;)V

    const v1, 0x7f0a0046

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setIconView(Landroid/view/View;)V

    const v1, 0x7f0a004d

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setStarRatingView(Landroid/view/View;)V

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getHeadlineView()Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getMediaView()Lcom/google/android/gms/ads/nativead/MediaView;

    move-result-object v1

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->e()Lc/d/b/a/a/m;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/android/gms/ads/nativead/MediaView;->setMediaContent(Lc/d/b/a/a/m;)V

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->b()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x4

    const/4 v3, 0x0

    if-nez v1, :cond_1

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getBodyView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getBodyView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getBodyView()Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->b()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_0
    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->c()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getCallToActionView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getCallToActionView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getCallToActionView()Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->c()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    move-object v1, p1

    check-cast v1, Lc/d/b/a/e/a/xf;

    .line 6
    iget-object v4, v1, Lc/d/b/a/e/a/xf;->c:Lc/d/b/a/e/a/wf;

    if-nez v4, :cond_3

    .line 7
    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getIconView()Landroid/view/View;

    move-result-object v1

    const/16 v4, 0x8

    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getIconView()Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/ImageView;

    .line 8
    iget-object v1, v1, Lc/d/b/a/e/a/xf;->c:Lc/d/b/a/e/a/wf;

    .line 9
    iget-object v1, v1, Lc/d/b/a/e/a/wf;->b:Landroid/graphics/drawable/Drawable;

    .line 10
    invoke-virtual {v4, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getIconView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    :goto_2
    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->f()Ljava/lang/Double;

    move-result-object v1

    if-nez v1, :cond_4

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_3

    :cond_4
    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RatingBar;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->f()Ljava/lang/Double;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Double;->floatValue()F

    move-result v4

    invoke-virtual {v1, v4}, Landroid/widget/RatingBar;->setRating(F)V

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    :goto_3
    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->f()Ljava/lang/Double;

    move-result-object v1

    if-nez v1, :cond_5

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_4

    :cond_5
    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/RatingBar;

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->f()Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/RatingBar;->setRating(F)V

    invoke-virtual {v0}, Lcom/google/android/gms/ads/nativead/NativeAdView;->getStarRatingView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    :goto_4
    invoke-virtual {v0, p1}, Lcom/google/android/gms/ads/nativead/NativeAdView;->setNativeAd(Lc/d/b/a/a/y/b;)V

    invoke-virtual {p1}, Lc/d/b/a/a/y/b;->e()Lc/d/b/a/a/m;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/p1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/p1;->a()Lc/d/b/a/a/q;

    .line 11
    iget-object p1, p0, Le/a/a/a;->a:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->J:Landroid/widget/FrameLayout;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->removeAllViews()V

    iget-object p1, p0, Le/a/a/a;->a:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->J:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    return-void
.end method
