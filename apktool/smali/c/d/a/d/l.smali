.class public final Lc/d/a/d/l;
.super Lc/d/b/a/a/c;
.source ""

# interfaces
.implements Lc/d/b/a/a/t/g$a;
.implements Lc/d/b/a/a/t/e$b;
.implements Lc/d/b/a/a/t/e$a;


# instance fields
.field public final b:Lcom/google/ads/mediation/AbstractAdViewAdapter;

.field public final c:Lc/d/b/a/a/x/m;


# direct methods
.method public constructor <init>(Lcom/google/ads/mediation/AbstractAdViewAdapter;Lc/d/b/a/a/x/m;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/a/c;-><init>()V

    iput-object p1, p0, Lc/d/a/d/l;->b:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    iput-object p2, p0, Lc/d/a/d/l;->c:Lc/d/b/a/a/x/m;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/l;->c:Lc/d/b/a/a/x/m;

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

    iget-object v0, p0, Lc/d/a/d/l;->c:Lc/d/b/a/a/x/m;

    iget-object v1, p0, Lc/d/a/d/l;->b:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    check-cast v0, Lc/d/b/a/e/a/wd;

    invoke-virtual {v0, v1, p1}, Lc/d/b/a/e/a/wd;->e(Lcom/google/android/gms/ads/mediation/MediationNativeAdapter;Lc/d/b/a/a/a;)V

    return-void
.end method

.method public final d()V
    .locals 4

    iget-object v0, p0, Lc/d/a/d/l;->c:Lc/d/b/a/a/x/m;

    check-cast v0, Lc/d/b/a/e/a/wd;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "#008 Must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v1, v0, Lc/d/b/a/e/a/wd;->b:Lc/d/a/d/h;

    iget-object v2, v0, Lc/d/b/a/e/a/wd;->c:Lc/d/b/a/a/t/e;

    const-string v3, "#007 Could not call remote method."

    if-nez v2, :cond_2

    if-nez v1, :cond_0

    const/4 v0, 0x0

    :goto_0
    invoke-static {v3, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    .line 2
    :cond_0
    iget-boolean v1, v1, Lc/d/a/d/h;->m:Z

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    const-string v0, "Could not call onAdImpression since setOverrideImpressionRecording is not set to true"

    .line 3
    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    goto :goto_2

    :cond_2
    :goto_1
    const-string v1, "Adapter called onAdImpression."

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    invoke-interface {v0}, Lc/d/b/a/e/a/ed;->j()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_0

    :goto_2
    return-void
.end method

.method public final e()V
    .locals 0

    return-void
.end method

.method public final g()V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/l;->c:Lc/d/b/a/a/x/m;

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
    .locals 4

    iget-object v0, p0, Lc/d/a/d/l;->c:Lc/d/b/a/a/x/m;

    check-cast v0, Lc/d/b/a/e/a/wd;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "#008 Must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v1, v0, Lc/d/b/a/e/a/wd;->b:Lc/d/a/d/h;

    iget-object v2, v0, Lc/d/b/a/e/a/wd;->c:Lc/d/b/a/a/t/e;

    const-string v3, "#007 Could not call remote method."

    if-nez v2, :cond_2

    if-nez v1, :cond_0

    const/4 v0, 0x0

    :goto_0
    invoke-static {v3, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    .line 2
    :cond_0
    iget-boolean v1, v1, Lc/d/a/d/h;->n:Z

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    const-string v0, "Could not call onAdClicked since setOverrideClickHandling is not set to true"

    .line 3
    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    goto :goto_2

    :cond_2
    :goto_1
    const-string v1, "Adapter called onAdClicked."

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    invoke-interface {v0}, Lc/d/b/a/e/a/ed;->c()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_0

    :goto_2
    return-void
.end method
