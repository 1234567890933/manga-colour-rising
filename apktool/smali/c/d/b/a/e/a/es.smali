.class public final Lc/d/b/a/e/a/es;
.super Lc/d/b/a/e/a/z0;
.source ""


# instance fields
.field public final b:Lc/d/b/a/e/a/so;

.field public final c:Ljava/lang/Object;

.field public final d:Z

.field public final e:Z

.field public f:I
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public g:Lc/d/b/a/e/a/d1;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public h:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public i:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public j:F
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public k:F
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public l:F
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public m:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public n:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public o:Lc/d/b/a/e/a/m6;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/so;FZZ)V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/z0;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/es;->i:Z

    iput-object p1, p0, Lc/d/b/a/e/a/es;->b:Lc/d/b/a/e/a/so;

    iput p2, p0, Lc/d/b/a/e/a/es;->j:F

    iput-boolean p3, p0, Lc/d/b/a/e/a/es;->d:Z

    iput-boolean p4, p0, Lc/d/b/a/e/a/es;->e:Z

    return-void
.end method


# virtual methods
.method public final E3(Lc/d/b/a/e/a/d2;)V
    .locals 8

    iget-boolean v0, p1, Lc/d/b/a/e/a/d2;->b:Z

    iget-boolean v1, p1, Lc/d/b/a/e/a/d2;->c:Z

    iget-boolean p1, p1, Lc/d/b/a/e/a/d2;->d:Z

    iget-object v2, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iput-boolean v1, p0, Lc/d/b/a/e/a/es;->m:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/es;->n:Z

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x1

    if-eq v2, v0, :cond_0

    const-string v0, "0"

    goto :goto_0

    :cond_0
    const-string v0, "1"

    :goto_0
    if-eq v2, v1, :cond_1

    const-string v1, "0"

    goto :goto_1

    :cond_1
    const-string v1, "1"

    :goto_1
    if-eq v2, p1, :cond_2

    const-string p1, "0"

    goto :goto_2

    :cond_2
    const-string p1, "1"

    :goto_2
    const-string v2, "initialState"

    const-string v3, "muteStart"

    const-string v4, "customControlsRequested"

    const-string v5, "clickToExpandRequested"

    .line 1
    new-instance v6, Lb/f/a;

    const/4 v7, 0x3

    invoke-direct {v6, v7}, Lb/f/a;-><init>(I)V

    .line 2
    invoke-virtual {v6, v3, v0}, Lb/f/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v6, v4, v1}, Lb/f/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v6, v5, p1}, Lb/f/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v6}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    .line 3
    invoke-virtual {p0, v2, p1}, Lc/d/b/a/e/a/es;->G3(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final F3(FFIZF)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/e/a/es;->j:F

    cmpl-float v1, p2, v1

    const/4 v2, 0x1

    if-nez v1, :cond_1

    iget v1, p0, Lc/d/b/a/e/a/es;->l:F

    cmpl-float v1, p5, v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    iput p2, p0, Lc/d/b/a/e/a/es;->j:F

    iput p1, p0, Lc/d/b/a/e/a/es;->k:F

    iget-boolean p1, p0, Lc/d/b/a/e/a/es;->i:Z

    iput-boolean p4, p0, Lc/d/b/a/e/a/es;->i:Z

    iget p2, p0, Lc/d/b/a/e/a/es;->f:I

    iput p3, p0, Lc/d/b/a/e/a/es;->f:I

    iget v1, p0, Lc/d/b/a/e/a/es;->l:F

    iput p5, p0, Lc/d/b/a/e/a/es;->l:F

    sub-float/2addr p5, v1

    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    move-result p5

    const v1, 0x38d1b717    # 1.0E-4f

    cmpl-float p5, p5, v1

    if-lez p5, :cond_2

    iget-object p5, p0, Lc/d/b/a/e/a/es;->b:Lc/d/b/a/e/a/so;

    invoke-interface {p5}, Lc/d/b/a/e/a/rs;->J()Landroid/view/View;

    move-result-object p5

    invoke-virtual {p5}, Landroid/view/View;->invalidate()V

    :cond_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_3

    :try_start_1
    iget-object p5, p0, Lc/d/b/a/e/a/es;->o:Lc/d/b/a/e/a/m6;

    if-eqz p5, :cond_3

    .line 1
    invoke-virtual {p5}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {p5, v1, v0}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception p5

    const-string v0, "#007 Could not call remote method."

    .line 2
    invoke-static {v0, p5}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_3
    :goto_1
    invoke-virtual {p0, p2, p3, p1, p4}, Lc/d/b/a/e/a/es;->H3(IIZZ)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final G3(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    if-nez p2, :cond_0

    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, p2}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    move-object p2, v0

    :goto_0
    const-string v0, "action"

    invoke-interface {p2, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    new-instance v0, Lc/d/b/a/e/a/cs;

    invoke-direct {v0, p0, p2}, Lc/d/b/a/e/a/cs;-><init>(Lc/d/b/a/e/a/es;Ljava/util/Map;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final H3(IIZZ)V
    .locals 8

    sget-object v0, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    new-instance v7, Lc/d/b/a/e/a/ds;

    move-object v1, v7

    move-object v2, p0

    move v3, p1

    move v4, p2

    move v5, p3

    move v6, p4

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/ds;-><init>(Lc/d/b/a/e/a/es;IIZZ)V

    invoke-interface {v0, v7}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final N(Z)V
    .locals 1

    const/4 v0, 0x1

    if-eq v0, p1, :cond_0

    const-string p1, "unmute"

    goto :goto_0

    :cond_0
    const-string p1, "mute"

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/es;->G3(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final b2(Lc/d/b/a/e/a/d1;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p0, Lc/d/b/a/e/a/es;->g:Lc/d/b/a/e/a/d1;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final c()V
    .locals 2

    const-string v0, "play"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/es;->G3(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final d()V
    .locals 2

    const-string v0, "pause"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/es;->G3(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final f()Z
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lc/d/b/a/e/a/es;->i:Z

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final h()F
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/e/a/es;->j:F

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final i()I
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/e/a/es;->f:I

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final j()F
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/e/a/es;->k:F

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final l()V
    .locals 2

    const-string v0, "stop"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/es;->G3(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final m()F
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/e/a/es;->l:F

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final n()Z
    .locals 3

    invoke-virtual {p0}, Lc/d/b/a/e/a/es;->p()Z

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/es;->n:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lc/d/b/a/e/a/es;->e:Z

    if-eqz v0, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    return v2

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final p()Z
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lc/d/b/a/e/a/es;->d:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Lc/d/b/a/e/a/es;->m:Z

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    :cond_0
    monitor-exit v0

    return v2

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final u()Lc/d/b/a/e/a/d1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/es;->g:Lc/d/b/a/e/a/d1;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
