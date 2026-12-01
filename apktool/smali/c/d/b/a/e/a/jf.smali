.class public final Lc/d/b/a/e/a/jf;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

.field public final synthetic c:Lcom/google/android/gms/internal/ads/zzasu;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/zzasu;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/jf;->c:Lcom/google/android/gms/internal/ads/zzasu;

    iput-object p2, p0, Lc/d/b/a/e/a/jf;->b:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->b:Lc/d/b/a/a/v/a/p;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/jf;->c:Lcom/google/android/gms/internal/ads/zzasu;

    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/zzasu;->a:Landroid/app/Activity;

    .line 4
    iget-object v1, p0, Lc/d/b/a/e/a/jf;->b:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lc/d/b/a/a/v/a/p;->a(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;Z)V

    return-void
.end method
