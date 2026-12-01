.class public final Lc/d/b/a/e/a/i1;
.super Lc/d/b/a/a/c;
.source ""


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Lc/d/b/a/a/c;

.field public final synthetic c:Lc/d/b/a/e/a/j1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/j1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/i1;->c:Lc/d/b/a/e/a/j1;

    .line 1
    invoke-direct {p0}, Lc/d/b/a/a/c;-><init>()V

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/i1;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/i1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/i1;->b:Lc/d/b/a/a/c;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/a/c;->b()V

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final c(Lc/d/b/a/a/l;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/i1;->c:Lc/d/b/a/e/a/j1;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/j1;->c:Lc/d/b/a/a/q;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-interface {v0}, Lc/d/b/a/e/a/t;->O()Lc/d/b/a/e/a/a1;

    move-result-object v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v2, "#007 Could not call remote method."

    invoke-static {v2, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    invoke-virtual {v1, v0}, Lc/d/b/a/a/q;->c(Lc/d/b/a/e/a/a1;)V

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/i1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_1
    iget-object v1, p0, Lc/d/b/a/e/a/i1;->b:Lc/d/b/a/a/c;

    if-eqz v1, :cond_1

    invoke-virtual {v1, p1}, Lc/d/b/a/a/c;->c(Lc/d/b/a/a/l;)V

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/i1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/i1;->b:Lc/d/b/a/a/c;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/a/c;->d()V

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final e()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/i1;->c:Lc/d/b/a/e/a/j1;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/j1;->c:Lc/d/b/a/a/q;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/j1;->i:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-interface {v0}, Lc/d/b/a/e/a/t;->O()Lc/d/b/a/e/a/a1;

    move-result-object v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v2, "#007 Could not call remote method."

    invoke-static {v2, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    invoke-virtual {v1, v0}, Lc/d/b/a/a/q;->c(Lc/d/b/a/e/a/a1;)V

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/i1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_1
    iget-object v1, p0, Lc/d/b/a/e/a/i1;->b:Lc/d/b/a/a/c;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lc/d/b/a/a/c;->e()V

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public final g()V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/i1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/i1;->b:Lc/d/b/a/a/c;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/a/c;->g()V

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
