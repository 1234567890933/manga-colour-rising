.class public final synthetic Lc/d/b/a/e/a/vw0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/lc0;


# instance fields
.field public final a:Lc/d/b/a/e/a/dn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dn;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vw0;->a:Lc/d/b/a/e/a/dn;

    return-void
.end method


# virtual methods
.method public final a(ZLandroid/content/Context;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/vw0;->a:Lc/d/b/a/e/a/dn;

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->b:Lc/d/b/a/a/v/a/p;

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/dn;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    const/4 v0, 0x1

    invoke-static {p2, p1, v0}, Lc/d/b/a/a/v/a/p;->a(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
