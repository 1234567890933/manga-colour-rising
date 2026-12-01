.class public final Lc/d/b/a/e/a/kx;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gl2;
.implements Lc/d/b/a/e/a/l50;
.implements Lc/d/b/a/a/v/a/r;
.implements Lc/d/b/a/e/a/k50;


# instance fields
.field public final b:Lc/d/b/a/e/a/fx;

.field public final c:Lc/d/b/a/e/a/gx;

.field public final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/ir;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/mc;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/mc<",
            "Lorg/json/JSONObject;",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/concurrent/Executor;

.field public final g:Lc/d/b/a/b/k/b;

.field public final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final i:Lc/d/b/a/e/a/jx;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public j:Z

.field public k:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/jc;Lc/d/b/a/e/a/gx;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/fx;Lc/d/b/a/b/k/b;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/kx;->d:Ljava/util/Set;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lc/d/b/a/e/a/kx;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Lc/d/b/a/e/a/jx;

    invoke-direct {v0}, Lc/d/b/a/e/a/jx;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/kx;->i:Lc/d/b/a/e/a/jx;

    iput-boolean v1, p0, Lc/d/b/a/e/a/kx;->j:Z

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lc/d/b/a/e/a/kx;->k:Ljava/lang/ref/WeakReference;

    iput-object p4, p0, Lc/d/b/a/e/a/kx;->b:Lc/d/b/a/e/a/fx;

    sget-object p4, Lc/d/b/a/e/a/wb;->b:Lc/d/b/a/e/a/vb;

    .line 1
    invoke-virtual {p1}, Lc/d/b/a/e/a/jc;->a()V

    new-instance v0, Lc/d/b/a/e/a/mc;

    iget-object p1, p1, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    invoke-direct {v0, p1, p4, p4}, Lc/d/b/a/e/a/mc;-><init>(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tb;Lc/d/b/a/e/a/sb;)V

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/kx;->e:Lc/d/b/a/e/a/mc;

    iput-object p2, p0, Lc/d/b/a/e/a/kx;->c:Lc/d/b/a/e/a/gx;

    iput-object p3, p0, Lc/d/b/a/e/a/kx;->f:Ljava/util/concurrent/Executor;

    iput-object p5, p0, Lc/d/b/a/e/a/kx;->g:Lc/d/b/a/b/k/b;

    return-void
.end method


# virtual methods
.method public final declared-synchronized R2()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/kx;->i:Lc/d/b/a/e/a/jx;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lc/d/b/a/e/a/jx;->b:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/kx;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized Y(Lc/d/b/a/e/a/fl2;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/kx;->i:Lc/d/b/a/e/a/jx;

    iget-boolean v1, p1, Lc/d/b/a/e/a/fl2;->j:Z

    iput-boolean v1, v0, Lc/d/b/a/e/a/jx;->a:Z

    iput-object p1, v0, Lc/d/b/a/e/a/jx;->e:Lc/d/b/a/e/a/fl2;

    invoke-virtual {p0}, Lc/d/b/a/e/a/kx;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized a()V
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/kx;->k:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lc/d/b/a/e/a/kx;->j:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/kx;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_1

    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/kx;->i:Lc/d/b/a/e/a/jx;

    iget-object v1, p0, Lc/d/b/a/e/a/kx;->g:Lc/d/b/a/b/k/b;

    invoke-interface {v1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v1

    iput-wide v1, v0, Lc/d/b/a/e/a/jx;->c:J

    iget-object v0, p0, Lc/d/b/a/e/a/kx;->c:Lc/d/b/a/e/a/gx;

    iget-object v1, p0, Lc/d/b/a/e/a/kx;->i:Lc/d/b/a/e/a/jx;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/gx;->a(Lc/d/b/a/e/a/jx;)Lorg/json/JSONObject;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/kx;->d:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ir;

    iget-object v3, p0, Lc/d/b/a/e/a/kx;->f:Ljava/util/concurrent/Executor;

    new-instance v4, Lc/d/b/a/e/a/ix;

    invoke-direct {v4, v2, v0}, Lc/d/b/a/e/a/ix;-><init>(Lc/d/b/a/e/a/ir;Lorg/json/JSONObject;)V

    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/kx;->e:Lc/d/b/a/e/a/mc;

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/mc;->a:Lc/d/b/a/e/a/ct1;

    new-instance v3, Lc/d/b/a/e/a/kc;

    invoke-direct {v3, v1, v0}, Lc/d/b/a/e/a/kc;-><init>(Lc/d/b/a/e/a/mc;Ljava/lang/Object;)V

    sget-object v0, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v2, v3, v0}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    .line 2
    new-instance v2, Lc/d/b/a/e/a/bn;

    invoke-direct {v2}, Lc/d/b/a/e/a/bn;-><init>()V

    .line 3
    new-instance v3, Lc/d/b/a/e/a/vs1;

    invoke-direct {v3, v1, v2}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    check-cast v1, Lc/d/b/a/e/a/ur1;

    :try_start_2
    invoke-virtual {v1, v3, v0}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 4
    monitor-exit p0

    return-void

    :catch_0
    move-exception v0

    :try_start_3
    const-string v1, "Failed to call ActiveViewJS"

    invoke-static {v1, v0}, Lb/v/c;->O0(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    monitor-exit p0

    return-void

    :cond_1
    monitor-exit p0

    return-void

    .line 5
    :cond_2
    :try_start_4
    monitor-enter p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    invoke-virtual {p0}, Lc/d/b/a/e/a/kx;->b()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/kx;->j:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 6
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    .line 7
    :try_start_7
    monitor-exit p0

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final b()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/kx;->d:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const-string v2, "/untrackActiveViewUnit"

    const-string v3, "/updateActiveView"

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ir;

    iget-object v4, p0, Lc/d/b/a/e/a/kx;->b:Lc/d/b/a/e/a/fx;

    .line 1
    iget-object v5, v4, Lc/d/b/a/e/a/fx;->e:Lc/d/b/a/e/a/f8;

    invoke-interface {v1, v3, v5}, Lc/d/b/a/e/a/ir;->A0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    iget-object v3, v4, Lc/d/b/a/e/a/fx;->f:Lc/d/b/a/e/a/f8;

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/ir;->A0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/kx;->b:Lc/d/b/a/e/a/fx;

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/fx;->b:Lc/d/b/a/e/a/jc;

    iget-object v4, v0, Lc/d/b/a/e/a/fx;->e:Lc/d/b/a/e/a/f8;

    .line 4
    iget-object v5, v1, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    new-instance v6, Lc/d/b/a/e/a/ic;

    invoke-direct {v6, v3, v4}, Lc/d/b/a/e/a/ic;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v3, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v5, v6, v3}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v4

    iput-object v4, v1, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    .line 5
    iget-object v1, v0, Lc/d/b/a/e/a/fx;->b:Lc/d/b/a/e/a/jc;

    iget-object v0, v0, Lc/d/b/a/e/a/fx;->f:Lc/d/b/a/e/a/f8;

    .line 6
    iget-object v4, v1, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    new-instance v5, Lc/d/b/a/e/a/ic;

    invoke-direct {v5, v2, v0}, Lc/d/b/a/e/a/ic;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-static {v4, v5, v3}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    iput-object v0, v1, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    return-void
.end method

.method public final f3(I)V
    .locals 0

    return-void
.end method

.method public final h0()V
    .locals 0

    return-void
.end method

.method public final declared-synchronized i()V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/kx;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/kx;->b:Lc/d/b/a/e/a/fx;

    invoke-virtual {v0, p0}, Lc/d/b/a/e/a/fx;->a(Lc/d/b/a/e/a/kx;)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/kx;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized k(Landroid/content/Context;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/kx;->i:Lc/d/b/a/e/a/jx;

    const/4 v0, 0x0

    iput-boolean v0, p1, Lc/d/b/a/e/a/jx;->b:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/kx;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized n(Landroid/content/Context;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/kx;->i:Lc/d/b/a/e/a/jx;

    const-string v0, "u"

    iput-object v0, p1, Lc/d/b/a/e/a/jx;->d:Ljava/lang/String;

    invoke-virtual {p0}, Lc/d/b/a/e/a/kx;->a()V

    invoke-virtual {p0}, Lc/d/b/a/e/a/kx;->b()V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/kx;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized n3()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/kx;->i:Lc/d/b/a/e/a/jx;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lc/d/b/a/e/a/jx;->b:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/kx;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final p2()V
    .locals 0

    return-void
.end method

.method public final declared-synchronized s(Landroid/content/Context;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/kx;->i:Lc/d/b/a/e/a/jx;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lc/d/b/a/e/a/jx;->b:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/kx;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
