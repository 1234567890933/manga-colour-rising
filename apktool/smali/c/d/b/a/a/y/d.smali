.class public final synthetic Lc/d/b/a/a/y/d;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lcom/google/android/gms/ads/nativead/NativeAdView;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/ads/nativead/NativeAdView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/y/d;->a:Lcom/google/android/gms/ads/nativead/NativeAdView;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/a/m;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/a/y/d;->a:Lcom/google/android/gms/ads/nativead/NativeAdView;

    .line 1
    iget-object v0, v0, Lcom/google/android/gms/ads/nativead/NativeAdView;->c:Lc/d/b/a/e/a/p5;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    instance-of v1, p1, Lc/d/b/a/e/a/p1;

    if-eqz v1, :cond_1

    check-cast p1, Lc/d/b/a/e/a/p1;

    .line 2
    iget-object p1, p1, Lc/d/b/a/e/a/p1;->a:Lc/d/b/a/e/a/j5;

    .line 3
    invoke-interface {v0, p1}, Lc/d/b/a/e/a/p5;->l3(Lc/d/b/a/e/a/j5;)V

    goto :goto_0

    :cond_1
    if-nez p1, :cond_2

    const/4 p1, 0x0

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/p5;->l3(Lc/d/b/a/e/a/j5;)V

    goto :goto_0

    :cond_2
    const-string p1, "Use MediaContent provided by NativeAd.getMediaContent"

    invoke-static {p1}, Lb/v/c;->h1(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "Unable to call setMediaContent on delegate"

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
