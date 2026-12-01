.class public final Lc/d/b/a/e/a/je0;
.super Lc/d/b/a/e/a/z0;
.source ""


# instance fields
.field public final b:Ljava/lang/Object;

.field public final c:Lc/d/b/a/e/a/a1;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/md;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/a1;Lc/d/b/a/e/a/md;)V
    .locals 1
    .param p1    # Lc/d/b/a/e/a/a1;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p2    # Lc/d/b/a/e/a/md;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    invoke-direct {p0}, Lc/d/b/a/e/a/z0;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/je0;->b:Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/e/a/je0;->c:Lc/d/b/a/e/a/a1;

    iput-object p2, p0, Lc/d/b/a/e/a/je0;->d:Lc/d/b/a/e/a/md;

    return-void
.end method


# virtual methods
.method public final N(Z)V
    .locals 0

    new-instance p1, Landroid/os/RemoteException;

    invoke-direct {p1}, Landroid/os/RemoteException;-><init>()V

    throw p1
.end method

.method public final b2(Lc/d/b/a/e/a/d1;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/je0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/je0;->c:Lc/d/b/a/e/a/a1;

    if-eqz v1, :cond_0

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/a1;->b2(Lc/d/b/a/e/a/d1;)V

    :cond_0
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
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final d()V
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final f()Z
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final h()F
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/je0;->d:Lc/d/b/a/e/a/md;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/md;->Q()F

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final i()I
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final j()F
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/je0;->d:Lc/d/b/a/e/a/md;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/md;->C()F

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final l()V
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final m()F
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final n()Z
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final p()Z
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final u()Lc/d/b/a/e/a/d1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/je0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/je0;->c:Lc/d/b/a/e/a/a1;

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lc/d/b/a/e/a/a1;->u()Lc/d/b/a/e/a/d1;

    move-result-object v1

    monitor-exit v0

    return-object v1

    :cond_0
    monitor-exit v0

    const/4 v0, 0x0

    return-object v0

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
