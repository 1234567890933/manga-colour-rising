.class public final synthetic Lc/d/b/a/a/y/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/a5;


# instance fields
.field public final a:Lcom/google/android/gms/ads/nativead/NativeAdView;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/ads/nativead/NativeAdView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/y/e;->a:Lcom/google/android/gms/ads/nativead/NativeAdView;

    return-void
.end method


# virtual methods
.method public final a(Landroid/widget/ImageView$ScaleType;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/a/y/e;->a:Lcom/google/android/gms/ads/nativead/NativeAdView;

    .line 1
    iget-object v0, v0, Lcom/google/android/gms/ads/nativead/NativeAdView;->c:Lc/d/b/a/e/a/p5;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    .line 2
    :try_start_0
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/p5;->Q2(Lc/d/b/a/c/a;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "Unable to call setMediaViewImageScaleType on delegate"

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return-void
.end method
