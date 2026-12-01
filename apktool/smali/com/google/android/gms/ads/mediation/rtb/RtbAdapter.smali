.class public abstract Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;
.super Lc/d/b/a/a/x/a;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/a/x/a;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract collectSignals(Lc/d/b/a/a/x/t/a;Lc/d/b/a/a/x/t/b;)V
    .param p1    # Lc/d/b/a/a/x/t/a;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lc/d/b/a/a/x/t/b;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
.end method

.method public loadRtbBannerAd(Lc/d/b/a/a/x/g;Lc/d/b/a/a/x/d;)V
    .locals 0
    .param p1    # Lc/d/b/a/a/x/g;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lc/d/b/a/a/x/d;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/a/x/g;",
            "Lc/d/b/a/a/x/d<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/a/x/a;->loadBannerAd(Lc/d/b/a/a/x/g;Lc/d/b/a/a/x/d;)V

    return-void
.end method

.method public loadRtbInterscrollerAd(Lc/d/b/a/a/x/g;Lc/d/b/a/a/x/d;)V
    .locals 3
    .param p1    # Lc/d/b/a/a/x/g;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lc/d/b/a/a/x/d;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/a/x/g;",
            "Lc/d/b/a/a/x/d<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    new-instance p1, Lc/d/b/a/a/a;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, " does not support interscroller ads."

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x7

    const-string v2, "com.google.android.gms.ads"

    invoke-direct {p1, v1, v0, v2}, Lc/d/b/a/a/a;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    invoke-interface {p2, p1}, Lc/d/b/a/a/x/d;->a(Lc/d/b/a/a/a;)V

    return-void
.end method

.method public loadRtbInterstitialAd(Lc/d/b/a/a/x/j;Lc/d/b/a/a/x/d;)V
    .locals 0
    .param p1    # Lc/d/b/a/a/x/j;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lc/d/b/a/a/x/d;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/a/x/j;",
            "Lc/d/b/a/a/x/d<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/a/x/a;->loadInterstitialAd(Lc/d/b/a/a/x/j;Lc/d/b/a/a/x/d;)V

    return-void
.end method

.method public loadRtbNativeAd(Lc/d/b/a/a/x/l;Lc/d/b/a/a/x/d;)V
    .locals 0
    .param p1    # Lc/d/b/a/a/x/l;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lc/d/b/a/a/x/d;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/a/x/l;",
            "Lc/d/b/a/a/x/d<",
            "Lc/d/a/d/h;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/a/x/a;->loadNativeAd(Lc/d/b/a/a/x/l;Lc/d/b/a/a/x/d;)V

    return-void
.end method

.method public loadRtbRewardedAd(Lc/d/b/a/a/x/n;Lc/d/b/a/a/x/d;)V
    .locals 0
    .param p1    # Lc/d/b/a/a/x/n;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lc/d/b/a/a/x/d;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/a/x/n;",
            "Lc/d/b/a/a/x/d<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/a/x/a;->loadRewardedAd(Lc/d/b/a/a/x/n;Lc/d/b/a/a/x/d;)V

    return-void
.end method

.method public loadRtbRewardedInterstitialAd(Lc/d/b/a/a/x/n;Lc/d/b/a/a/x/d;)V
    .locals 0
    .param p1    # Lc/d/b/a/a/x/n;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lc/d/b/a/a/x/d;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/a/x/n;",
            "Lc/d/b/a/a/x/d<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/a/x/a;->loadRewardedInterstitialAd(Lc/d/b/a/a/x/n;Lc/d/b/a/a/x/d;)V

    return-void
.end method
