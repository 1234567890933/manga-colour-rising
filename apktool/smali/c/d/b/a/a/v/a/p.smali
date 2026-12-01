.class public final Lc/d/b/a/a/v/a/p;
.super Ljava/lang/Object;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;Z)V
    .locals 3

    iget v0, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->l:I

    const/4 v1, 0x4

    if-ne v0, v1, :cond_3

    iget-object v0, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-nez v0, :cond_3

    iget-object p2, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->c:Lc/d/b/a/e/a/tr2;

    if-eqz p2, :cond_0

    invoke-interface {p2}, Lc/d/b/a/e/a/tr2;->z()V

    :cond_0
    iget-object p2, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {p2}, Lc/d/b/a/e/a/ir;->h()Landroid/app/Activity;

    move-result-object p2

    iget-object v0, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->b:Lc/d/b/a/a/v/a/f;

    if-eqz v0, :cond_1

    iget-boolean v1, v0, Lc/d/b/a/a/v/a/f;->k:Z

    if-eqz v1, :cond_1

    if-eqz p2, :cond_1

    move-object p0, p2

    .line 1
    :cond_1
    sget-object p2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p2, p2, Lc/d/b/a/a/v/u;->a:Lc/d/b/a/a/v/a/a;

    .line 2
    iget-object p1, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->j:Lc/d/b/a/a/v/a/y;

    if-eqz v0, :cond_2

    iget-object p2, v0, Lc/d/b/a/a/v/a/f;->j:Lc/d/b/a/a/v/a/w;

    goto :goto_0

    :cond_2
    const/4 p2, 0x0

    :goto_0
    invoke-static {p0, v0, p1, p2}, Lc/d/b/a/a/v/a/a;->b(Landroid/content/Context;Lc/d/b/a/a/v/a/f;Lc/d/b/a/a/v/a/y;Lc/d/b/a/a/v/a/w;)Z

    return-void

    :cond_3
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const-string v1, "com.google.android.gms.ads.AdActivity"

    invoke-virtual {v0, p0, v1}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->n:Lc/d/b/a/e/a/tm;

    iget-boolean v1, v1, Lc/d/b/a/e/a/tm;->e:Z

    const-string v2, "com.google.android.gms.ads.internal.overlay.useClientJar"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const-string v1, "shouldCallOnOverlayOpened"

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    new-instance p2, Landroid/os/Bundle;

    const/4 v1, 0x1

    invoke-direct {p2, v1}, Landroid/os/Bundle;-><init>(I)V

    const-string v1, "com.google.android.gms.ads.inernal.overlay.AdOverlayInfo"

    invoke-virtual {p2, v1, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    instance-of p1, p0, Landroid/app/Activity;

    if-nez p1, :cond_4

    const/high16 p1, 0x10000000

    invoke-virtual {v0, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 3
    :cond_4
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 4
    invoke-static {p0, v0}, Lc/d/b/a/a/v/b/g1;->k(Landroid/content/Context;Landroid/content/Intent;)V

    return-void
.end method
