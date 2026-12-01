.class public final Lc/d/a/d/i;
.super Lc/d/b/a/a/c;
.source ""

# interfaces
.implements Lc/d/b/a/a/s/c;
.implements Lc/d/b/a/e/a/tr2;


# instance fields
.field public final b:Lcom/google/ads/mediation/AbstractAdViewAdapter;

.field public final c:Lc/d/b/a/a/x/h;


# direct methods
.method public constructor <init>(Lcom/google/ads/mediation/AbstractAdViewAdapter;Lc/d/b/a/a/x/h;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/a/c;-><init>()V

    iput-object p1, p0, Lc/d/a/d/i;->b:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    iput-object p2, p0, Lc/d/a/d/i;->c:Lc/d/b/a/a/x/h;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/i;->c:Lc/d/b/a/a/x/h;

    check-cast v0, Lc/d/b/a/e/a/wd;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "#008 Must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    const-string v1, "Adapter called onAppEvent."

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ed;->D2(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string p2, "#007 Could not call remote method."

    invoke-static {p2, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/i;->c:Lc/d/b/a/a/x/h;

    check-cast v0, Lc/d/b/a/e/a/wd;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "#008 Must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    const-string v1, "Adapter called onAdClosed."

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    invoke-interface {v0}, Lc/d/b/a/e/a/ed;->d()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public final c(Lc/d/b/a/a/l;)V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/i;->c:Lc/d/b/a/a/x/h;

    iget-object v1, p0, Lc/d/a/d/i;->b:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    check-cast v0, Lc/d/b/a/e/a/wd;

    invoke-virtual {v0, v1, p1}, Lc/d/b/a/e/a/wd;->b(Lcom/google/android/gms/ads/mediation/MediationBannerAdapter;Lc/d/b/a/a/a;)V

    return-void
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/i;->c:Lc/d/b/a/a/x/h;

    check-cast v0, Lc/d/b/a/e/a/wd;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "#008 Must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    const-string v1, "Adapter called onAdLoaded."

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    invoke-interface {v0}, Lc/d/b/a/e/a/ed;->h()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public final g()V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/i;->c:Lc/d/b/a/a/x/h;

    check-cast v0, Lc/d/b/a/e/a/wd;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "#008 Must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    const-string v1, "Adapter called onAdOpened."

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    invoke-interface {v0}, Lc/d/b/a/e/a/ed;->i()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public final z()V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/i;->c:Lc/d/b/a/a/x/h;

    check-cast v0, Lc/d/b/a/e/a/wd;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "#008 Must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    const-string v1, "Adapter called onAdClicked."

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    invoke-interface {v0}, Lc/d/b/a/e/a/ed;->c()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
