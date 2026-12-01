.class public final Lc/d/b/a/a/v/a/x;
.super Lc/d/b/a/e/a/ng;
.source ""


# instance fields
.field public final c:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

.field public final d:Landroid/app/Activity;

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;)V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/ng;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/x;->e:Z

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/x;->f:Z

    iput-object p2, p0, Lc/d/b/a/a/v/a/x;->c:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iput-object p1, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public final H(Lc/d/b/a/c/a;)V
    .locals 0

    return-void
.end method

.method public final S1(Landroid/os/Bundle;)V
    .locals 2

    iget-boolean v0, p0, Lc/d/b/a/a/v/a/x;->e:Z

    const-string v1, "com.google.android.gms.ads.internal.overlay.hasResumed"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    return-void
.end method

.method public final Z1(IILandroid/content/Intent;)V
    .locals 0

    return-void
.end method

.method public final declared-synchronized a()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/a/v/a/x;->f:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->c:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz v0, :cond_0

    const/4 v1, 0x4

    invoke-interface {v0, v1}, Lc/d/b/a/a/v/a/r;->f3(I)V

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/x;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final a3(Landroid/os/Bundle;)V
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/w2;->e5:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    invoke-virtual {v0, v1}, Landroid/app/Activity;->requestWindowFeature(I)Z

    :cond_0
    const/4 v0, 0x0

    if-eqz p1, :cond_1

    const-string v2, "com.google.android.gms.ads.internal.overlay.hasResumed"

    invoke-virtual {p1, v2, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_1

    move v0, v1

    :cond_1
    iget-object v2, p0, Lc/d/b/a/a/v/a/x;->c:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    if-eqz v0, :cond_3

    goto :goto_0

    :cond_3
    if-nez p1, :cond_5

    iget-object p1, v2, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->c:Lc/d/b/a/e/a/tr2;

    if-eqz p1, :cond_4

    invoke-interface {p1}, Lc/d/b/a/e/a/tr2;->z()V

    :cond_4
    iget-object p1, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    if-eqz p1, :cond_5

    iget-object p1, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    const-string v0, "shouldCallOnOverlayOpened"

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, p0, Lc/d/b/a/a/v/a/x;->c:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object p1, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz p1, :cond_5

    invoke-interface {p1}, Lc/d/b/a/a/v/a/r;->h0()V

    .line 3
    :cond_5
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->a:Lc/d/b/a/a/v/a/a;

    .line 4
    iget-object p1, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->c:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v1, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->b:Lc/d/b/a/a/v/a/f;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->j:Lc/d/b/a/a/v/a/y;

    iget-object v2, v1, Lc/d/b/a/a/v/a/f;->j:Lc/d/b/a/a/v/a/w;

    invoke-static {p1, v1, v0, v2}, Lc/d/b/a/a/v/a/a;->b(Landroid/content/Context;Lc/d/b/a/a/v/a/f;Lc/d/b/a/a/v/a/y;Lc/d/b/a/a/v/a/w;)Z

    move-result p1

    if-nez p1, :cond_6

    :goto_0
    iget-object p1, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    :cond_6
    return-void
.end method

.method public final c()V
    .locals 0

    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->c:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/a/v/a/r;->p2()V

    :cond_0
    return-void
.end method

.method public final g()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final h()V
    .locals 0

    return-void
.end method

.method public final i()V
    .locals 0

    return-void
.end method

.method public final j()V
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/a/v/a/x;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/x;->e:Z

    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->c:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lc/d/b/a/a/v/a/r;->R2()V

    :cond_1
    return-void
.end method

.method public final k()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->c:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/a/v/a/r;->n3()V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/a/v/a/x;->a()V

    :cond_1
    return-void
.end method

.method public final l()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/a/v/a/x;->a()V

    :cond_0
    return-void
.end method

.method public final n()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/a/v/a/x;->d:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/a/v/a/x;->a()V

    :cond_0
    return-void
.end method

.method public final r()V
    .locals 0

    return-void
.end method
