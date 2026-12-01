.class public final Lc/d/b/a/e/a/r11;
.super Lc/d/b/a/e/a/l;
.source ""


# instance fields
.field public final b:Lc/d/b/a/e/a/x21;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/ct;Lc/d/b/a/e/a/lg1;Lc/d/b/a/e/a/ue0;Lc/d/b/a/e/a/g;)V
    .locals 2

    invoke-direct {p0}, Lc/d/b/a/e/a/l;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/a31;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ct;->e()Lc/d/b/a/e/a/mk1;

    move-result-object v1

    invoke-direct {v0, p4, v1}, Lc/d/b/a/e/a/a31;-><init>(Lc/d/b/a/e/a/ue0;Lc/d/b/a/e/a/mk1;)V

    .line 1
    iget-object p4, v0, Lc/d/b/a/e/a/a31;->b:Lc/d/b/a/e/a/m21;

    .line 2
    iget-object p4, p4, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p4, p5}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 3
    new-instance p4, Lc/d/b/a/e/a/k31;

    invoke-direct {p4, p2, p1, v0, p3}, Lc/d/b/a/e/a/k31;-><init>(Lc/d/b/a/e/a/ct;Landroid/content/Context;Lc/d/b/a/e/a/a31;Lc/d/b/a/e/a/lg1;)V

    new-instance p1, Lc/d/b/a/e/a/x21;

    .line 4
    iget-object p2, p3, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    .line 5
    invoke-direct {p1, p4, p2}, Lc/d/b/a/e/a/x21;-><init>(Lc/d/b/a/e/a/d31;Ljava/lang/String;)V

    iput-object p1, p0, Lc/d/b/a/e/a/r11;->b:Lc/d/b/a/e/a/x21;

    return-void
.end method


# virtual methods
.method public final T(Lc/d/b/a/e/a/ds2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/r11;->b:Lc/d/b/a/e/a/x21;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Lc/d/b/a/e/a/x21;->a(Lc/d/b/a/e/a/ds2;I)V

    return-void
.end method

.method public final declared-synchronized d()Ljava/lang/String;
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/r11;->b:Lc/d/b/a/e/a/x21;

    .line 1
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v1, 0x0

    :try_start_1
    iget-object v2, v0, Lc/d/b/a/e/a/x21;->c:Lc/d/b/a/e/a/x0;

    if-eqz v2, :cond_0

    invoke-interface {v2}, Lc/d/b/a/e/a/x0;->c()Ljava/lang/String;

    move-result-object v1
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_0
    :goto_0
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :catch_0
    move-exception v2

    :try_start_3
    const-string v3, "#007 Could not call remote method."

    invoke-static {v3, v2}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_0

    .line 2
    :goto_1
    monitor-exit p0

    return-object v1

    .line 3
    :goto_2
    :try_start_4
    monitor-exit v0

    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized d1(Lc/d/b/a/e/a/ds2;I)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/r11;->b:Lc/d/b/a/e/a/x21;

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/x21;->a(Lc/d/b/a/e/a/ds2;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized f()Ljava/lang/String;
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/r11;->b:Lc/d/b/a/e/a/x21;

    .line 1
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v1, 0x0

    :try_start_1
    iget-object v2, v0, Lc/d/b/a/e/a/x21;->c:Lc/d/b/a/e/a/x0;

    if-eqz v2, :cond_0

    invoke-interface {v2}, Lc/d/b/a/e/a/x0;->c()Ljava/lang/String;

    move-result-object v1
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_0
    :goto_0
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :catch_0
    move-exception v2

    :try_start_3
    const-string v3, "#007 Could not call remote method."

    invoke-static {v3, v2}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_0

    .line 2
    :goto_1
    monitor-exit p0

    return-object v1

    .line 3
    :goto_2
    :try_start_4
    monitor-exit v0

    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized g()Z
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/r11;->b:Lc/d/b/a/e/a/x21;

    .line 1
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v1, v0, Lc/d/b/a/e/a/x21;->a:Lc/d/b/a/e/a/d31;

    invoke-interface {v1}, Lc/d/b/a/e/a/d31;->a()Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 2
    monitor-exit p0

    return v1

    :catchall_0
    move-exception v1

    .line 3
    :try_start_3
    monitor-exit v0

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method
