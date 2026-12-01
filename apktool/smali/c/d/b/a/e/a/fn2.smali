.class public final Lc/d/b/a/e/a/fn2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/lang/Runnable;

.field public final b:Ljava/lang/Object;

.field public c:Lc/d/b/a/e/a/in2;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public d:Landroid/content/Context;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field

.field public e:Lc/d/b/a/e/a/ln2;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lock"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/bn2;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/bn2;-><init>(Lc/d/b/a/e/a/fn2;)V

    iput-object v0, p0, Lc/d/b/a/e/a/fn2;->a:Ljava/lang/Runnable;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    return-void
.end method

.method public static synthetic c(Lc/d/b/a/e/a/fn2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->c:Lc/d/b/a/e/a/in2;

    if-nez v1, :cond_0

    monitor-exit v0

    return-void

    :cond_0
    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->i()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->c:Lc/d/b/a/e/a/in2;

    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->j()Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->c:Lc/d/b/a/e/a/in2;

    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->c()V

    :cond_2
    const/4 v1, 0x0

    iput-object v1, p0, Lc/d/b/a/e/a/fn2;->c:Lc/d/b/a/e/a/in2;

    iput-object v1, p0, Lc/d/b/a/e/a/fn2;->e:Lc/d/b/a/e/a/ln2;

    invoke-static {}, Landroid/os/Binder;->flushPendingCommands()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method


# virtual methods
.method public final a(Landroid/content/Context;)V
    .locals 3

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->d:Landroid/content/Context;

    if-eqz v1, :cond_1

    monitor-exit v0

    return-void

    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/fn2;->d:Landroid/content/Context;

    sget-object p1, Lc/d/b/a/e/a/w2;->b2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lc/d/b/a/e/a/fn2;->d()V

    goto :goto_0

    :cond_2
    sget-object p1, Lc/d/b/a/e/a/w2;->a2:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, Lc/d/b/a/e/a/cn2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/cn2;-><init>(Lc/d/b/a/e/a/fn2;)V

    .line 5
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->f:Lc/d/b/a/e/a/bm2;

    .line 6
    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/bm2;->b(Lc/d/b/a/e/a/am2;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_3
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(Lc/d/b/a/e/a/jn2;)Lc/d/b/a/e/a/gn2;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->e:Lc/d/b/a/e/a/ln2;

    if-nez v1, :cond_0

    new-instance p1, Lc/d/b/a/e/a/gn2;

    invoke-direct {p1}, Lc/d/b/a/e/a/gn2;-><init>()V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p1

    :cond_0
    :try_start_1
    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->c:Lc/d/b/a/e/a/in2;

    invoke-virtual {v1}, Lc/d/b/a/e/a/in2;->p()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->e:Lc/d/b/a/e/a/ln2;

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/ln2;->T1(Lc/d/b/a/e/a/jn2;)Lc/d/b/a/e/a/gn2;

    move-result-object p1
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-object p1

    :cond_1
    :try_start_3
    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->e:Lc/d/b/a/e/a/ln2;

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/ln2;->P1(Lc/d/b/a/e/a/jn2;)Lc/d/b/a/e/a/gn2;

    move-result-object p1
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    monitor-exit v0

    return-object p1

    :catch_0
    move-exception p1

    const-string v1, "Unable to call into cache service."

    invoke-static {v1, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, Lc/d/b/a/e/a/gn2;

    invoke-direct {p1}, Lc/d/b/a/e/a/gn2;-><init>()V

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public final d()V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->d:Landroid/content/Context;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/fn2;->c:Lc/d/b/a/e/a/in2;

    if-nez v1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/dn2;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/dn2;-><init>(Lc/d/b/a/e/a/fn2;)V

    new-instance v2, Lc/d/b/a/e/a/en2;

    invoke-direct {v2, p0}, Lc/d/b/a/e/a/en2;-><init>(Lc/d/b/a/e/a/fn2;)V

    .line 1
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v3, Lc/d/b/a/e/a/in2;

    iget-object v4, p0, Lc/d/b/a/e/a/fn2;->d:Landroid/content/Context;

    .line 2
    sget-object v5, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v5, v5, Lc/d/b/a/a/v/u;->q:Lc/d/b/a/a/v/b/i0;

    .line 3
    invoke-virtual {v5}, Lc/d/b/a/a/v/b/i0;->a()Landroid/os/Looper;

    move-result-object v5

    invoke-direct {v3, v4, v5, v1, v2}, Lc/d/b/a/e/a/in2;-><init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit p0

    .line 4
    iput-object v3, p0, Lc/d/b/a/e/a/fn2;->c:Lc/d/b/a/e/a/in2;

    invoke-virtual {v3}, Lc/d/b/a/b/i/b;->a()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_0

    :catchall_1
    move-exception v1

    .line 5
    monitor-exit p0

    throw v1

    .line 6
    :cond_0
    monitor-exit v0

    return-void

    :goto_0
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method
