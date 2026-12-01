.class public final Lc/d/b/a/e/a/m21;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/j70;
.implements Lc/d/b/a/e/a/e60;
.implements Lc/d/b/a/e/a/u40;
.implements Lc/d/b/a/e/a/k50;
.implements Lc/d/b/a/e/a/tr2;
.implements Lc/d/b/a/e/a/r40;
.implements Lc/d/b/a/e/a/b70;
.implements Lc/d/b/a/e/a/zc2;
.implements Lc/d/b/a/e/a/g50;


# instance fields
.field public final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lc/d/b/a/e/a/g;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lc/d/b/a/e/a/y;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lc/d/b/a/e/a/v0;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lc/d/b/a/e/a/j;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lc/d/b/a/e/a/f0;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final j:Lc/d/b/a/e/a/mk1;

.field public final k:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mk1;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/m21;->c:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/m21;->d:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/m21;->e:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/m21;->f:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lc/d/b/a/e/a/m21;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lc/d/b/a/e/a/m21;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lc/d/b/a/e/a/m21;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ljava/util/concurrent/ArrayBlockingQueue;

    sget-object v1, Lc/d/b/a/e/a/w2;->d5:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    iput-object v0, p0, Lc/d/b/a/e/a/m21;->k:Ljava/util/concurrent/BlockingQueue;

    iput-object p1, p0, Lc/d/b/a/e/a/m21;->j:Lc/d/b/a/e/a/mk1;

    return-void
.end method


# virtual methods
.method public final Q(Lc/d/b/a/e/a/xr2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v1, Lc/d/b/a/e/a/e21;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/e21;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v1, Lc/d/b/a/e/a/f21;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/f21;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->e:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v1, Lc/d/b/a/e/a/g21;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/g21;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    iget-object p1, p0, Lc/d/b/a/e/a/m21;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object p1, p0, Lc/d/b/a/e/a/m21;->k:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {p1}, Ljava/util/concurrent/BlockingQueue;->clear()V

    return-void
.end method

.method public final R(Lc/d/b/a/e/a/hg1;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/m21;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object p1, p0, Lc/d/b/a/e/a/m21;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void
.end method

.method public final declared-synchronized a()Lc/d/b/a/e/a/g;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/g;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/k21;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->f:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/l21;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->f:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/v11;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    return-void
.end method

.method public final b0(Lc/d/b/a/e/a/xr2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->f:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v1, Lc/d/b/a/e/a/b21;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/b21;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    return-void
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/h21;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    return-void
.end method

.method public final declared-synchronized d(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4
    .annotation build Landroid/annotation/TargetApi;
        value = 0x5
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/m21;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->k:Ljava/util/concurrent/BlockingQueue;

    new-instance v1, Landroid/util/Pair;

    invoke-direct {v1, p1, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/BlockingQueue;->offer(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "The queue for app events is full, dropping the new event."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->j:Lc/d/b/a/e/a/mk1;

    if-eqz v0, :cond_0

    const-string v1, "dae_action"

    invoke-static {v1}, Lc/d/b/a/e/a/lk1;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    const-string v2, "dae_name"

    .line 1
    iget-object v3, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    invoke-virtual {v3, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "dae_data"

    iget-object v2, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    invoke-virtual {v2, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :cond_1
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/m21;->c:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v1, Lc/d/b/a/e/a/a21;

    invoke-direct {v1, p1, p2}, Lc/d/b/a/e/a/a21;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/u11;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->f:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/d21;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    return-void
.end method

.method public final f()V
    .locals 0

    return-void
.end method

.method public final g()V
    .locals 0

    return-void
.end method

.method public final i()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/y11;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    return-void
.end method

.method public final k(Lc/d/b/a/e/a/js2;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->d:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v1, Lc/d/b/a/e/a/z11;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/z11;-><init>(Lc/d/b/a/e/a/js2;)V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    return-void
.end method

.method public final declared-synchronized m()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/i21;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->e:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/j21;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/m21;->n()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final n()V
    .locals 4
    .annotation build Landroid/annotation/TargetApi;
        value = 0x5
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/m21;->k:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/util/Pair;

    iget-object v2, p0, Lc/d/b/a/e/a/m21;->c:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v3, Lc/d/b/a/e/a/c21;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/c21;-><init>(Landroid/util/Pair;)V

    invoke-static {v2, v3}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/m21;->k:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->clear()V

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_2
    :goto_1
    return-void
.end method

.method public final y(Lc/d/b/a/e/a/mi;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final z()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lc/d/b/a/e/a/w11;->a:Lc/d/b/a/e/a/ed1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->d(Ljava/util/concurrent/atomic/AtomicReference;Lc/d/b/a/e/a/ed1;)V

    return-void
.end method

.method public final z0(Lc/d/b/a/e/a/xh;)V
    .locals 0

    return-void
.end method
