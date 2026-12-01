.class public final Lc/d/b/a/a/v/k;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;
.implements Lc/d/b/a/e/a/b82;


# instance fields
.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lc/d/b/a/e/a/b82;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lc/d/b/a/e/a/b82;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Z

.field public final f:Z

.field public final g:Ljava/util/concurrent/Executor;

.field public final h:Lc/d/b/a/e/a/pn1;

.field public i:Landroid/content/Context;

.field public final j:Landroid/content/Context;

.field public k:Lc/d/b/a/e/a/tm;

.field public final l:Lc/d/b/a/e/a/tm;

.field public final m:Ljava/util/concurrent/CountDownLatch;

.field public n:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;)V
    .locals 8

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/Vector;

    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    iput-object v0, p0, Lc/d/b/a/a/v/k;->b:Ljava/util/List;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lc/d/b/a/a/v/k;->c:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lc/d/b/a/a/v/k;->d:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    iput-object v0, p0, Lc/d/b/a/a/v/k;->m:Ljava/util/concurrent/CountDownLatch;

    iput-object p1, p0, Lc/d/b/a/a/v/k;->i:Landroid/content/Context;

    iput-object p1, p0, Lc/d/b/a/a/v/k;->j:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/a/v/k;->k:Lc/d/b/a/e/a/tm;

    iput-object p2, p0, Lc/d/b/a/a/v/k;->l:Lc/d/b/a/e/a/tm;

    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    move-result-object p2

    iput-object p2, p0, Lc/d/b/a/a/v/k;->g:Ljava/util/concurrent/Executor;

    invoke-static {p1, p2}, Lc/d/b/a/e/a/pn1;->a(Landroid/content/Context;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/pn1;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/a/v/k;->h:Lc/d/b/a/e/a/pn1;

    sget-object p2, Lc/d/b/a/e/a/w2;->j1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    iput-boolean p2, p0, Lc/d/b/a/a/v/k;->f:Z

    sget-object p2, Lc/d/b/a/e/a/w2;->l1:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v2, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v2, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p2, 0x2

    iput p2, p0, Lc/d/b/a/a/v/k;->n:I

    goto :goto_0

    :cond_0
    iput v1, p0, Lc/d/b/a/a/v/k;->n:I

    :goto_0
    iget-object p2, p0, Lc/d/b/a/a/v/k;->i:Landroid/content/Context;

    new-instance v2, Lc/d/b/a/a/v/i;

    invoke-direct {v2, p0}, Lc/d/b/a/a/v/i;-><init>(Lc/d/b/a/a/v/k;)V

    new-instance v3, Lc/d/b/a/e/a/gp1;

    iget-object v4, p0, Lc/d/b/a/a/v/k;->i:Landroid/content/Context;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/wh1;->q0(Landroid/content/Context;Lc/d/b/a/e/a/pn1;)Lc/d/b/a/e/a/nc2;

    move-result-object p1

    sget-object p2, Lc/d/b/a/e/a/w2;->k1:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v5, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v5, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-direct {v3, v4, p1, v2, p2}, Lc/d/b/a/e/a/gp1;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/nc2;Lc/d/b/a/e/a/oo1;Z)V

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    sget-object v2, Lc/d/b/a/e/a/gp1;->f:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/gp1;->h(I)Lc/d/b/a/e/a/sc2;

    move-result-object v4

    const/4 v5, 0x0

    if-nez v4, :cond_1

    const/16 v1, 0xfb9

    invoke-virtual {v3, v1, p1, p2}, Lc/d/b/a/e/a/gp1;->g(IJ)V

    :goto_1
    monitor-exit v2

    move v1, v5

    goto :goto_2

    :cond_1
    invoke-virtual {v4}, Lc/d/b/a/e/a/sc2;->v()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/gp1;->c(Ljava/lang/String;)Ljava/io/File;

    move-result-object v4

    new-instance v6, Ljava/io/File;

    const-string v7, "pcam.jar"

    invoke-direct {v6, v4, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    move-result v6

    if-nez v6, :cond_2

    const/16 v1, 0xfba

    invoke-virtual {v3, v1, p1, p2}, Lc/d/b/a/e/a/gp1;->g(IJ)V

    goto :goto_1

    :cond_2
    new-instance v6, Ljava/io/File;

    const-string v7, "pcbc"

    invoke-direct {v6, v4, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    move-result v4

    if-nez v4, :cond_3

    const/16 v1, 0xfbb

    invoke-virtual {v3, v1, p1, p2}, Lc/d/b/a/e/a/gp1;->g(IJ)V

    goto :goto_1

    :cond_3
    const/16 v4, 0x139b

    invoke-virtual {v3, v4, p1, p2}, Lc/d/b/a/e/a/gp1;->g(IJ)V

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    :goto_2
    iput-boolean v1, p0, Lc/d/b/a/a/v/k;->e:Z

    sget-object p1, Lc/d/b/a/e/a/w2;->z1:Lc/d/b/a/e/a/o2;

    .line 9
    iget-object p2, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 10
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    :goto_3
    sget-object p1, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    invoke-interface {p1, p0}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void

    .line 11
    :cond_4
    iget-object p1, v0, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 12
    invoke-static {}, Lc/d/b/a/e/a/im;->h()Z

    move-result p1

    if-eqz p1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->run()V

    return-void

    :catchall_0
    move-exception p1

    .line 13
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public static final j(Landroid/content/Context;)Landroid/content/Context;
    .locals 1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    return-object v0
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, p3, v0}, Lc/d/b/a/a/v/k;->b(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final b(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/a/v/k;->m:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x1

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "Interrupted during GADSignals creation."

    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->i()Lc/d/b/a/e/a/b82;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->h()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    move-object p1, v1

    .line 4
    :goto_1
    invoke-interface {v0, p1, p2, p3, p4}, Lc/d/b/a/e/a/b82;->b(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    const-string p1, ""

    return-object p1
.end method

.method public final c(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/a/v/k;->m:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x1

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "Interrupted during GADSignals creation."

    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->i()Lc/d/b/a/e/a/b82;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->h()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    move-object p1, v1

    .line 4
    :goto_1
    invoke-interface {v0, p1}, Lc/d/b/a/e/a/b82;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_1
    const-string p1, ""

    :goto_2
    return-object p1
.end method

.method public final d(III)V
    .locals 3

    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->i()Lc/d/b/a/e/a/b82;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->h()V

    invoke-interface {v0, p1, p2, p3}, Lc/d/b/a/e/a/b82;->d(III)V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/a/v/k;->b:Ljava/util/List;

    const/4 v1, 0x3

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    aput-object p1, v1, v2

    const/4 p1, 0x1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v1, p1

    const/4 p1, 0x2

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v1, p1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final e(Landroid/view/View;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->i()Lc/d/b/a/e/a/b82;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/b82;->e(Landroid/view/View;)V

    :cond_0
    return-void
.end method

.method public final f(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->i()Lc/d/b/a/e/a/b82;

    move-result-object p3

    if-eqz p3, :cond_0

    const/4 v0, 0x0

    invoke-interface {p3, p1, p2, v0}, Lc/d/b/a/e/a/b82;->f(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const-string p1, ""

    return-object p1
.end method

.method public final g(Landroid/view/MotionEvent;)V
    .locals 3

    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->i()Lc/d/b/a/e/a/b82;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->h()V

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/b82;->g(Landroid/view/MotionEvent;)V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/a/v/k;->b:Ljava/util/List;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final h()V
    .locals 7

    invoke-virtual {p0}, Lc/d/b/a/a/v/k;->i()Lc/d/b/a/e/a/b82;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/a/v/k;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, Lc/d/b/a/a/v/k;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/lang/Object;

    array-length v3, v2

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ne v3, v5, :cond_2

    aget-object v2, v2, v4

    check-cast v2, Landroid/view/MotionEvent;

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/b82;->g(Landroid/view/MotionEvent;)V

    goto :goto_0

    :cond_2
    const/4 v6, 0x3

    if-ne v3, v6, :cond_1

    aget-object v3, v2, v4

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    aget-object v4, v2, v5

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    const/4 v5, 0x2

    aget-object v2, v2, v5

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v0, v3, v4, v2}, Lc/d/b/a/e/a/b82;->d(III)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lc/d/b/a/a/v/k;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_4
    :goto_1
    return-void
.end method

.method public final i()Lc/d/b/a/e/a/b82;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lc/d/b/a/a/v/k;->f:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lc/d/b/a/a/v/k;->e:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    iget v0, p0, Lc/d/b/a/a/v/k;->n:I

    :goto_0
    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    .line 2
    iget-object v0, p0, Lc/d/b/a/a/v/k;->d:Ljava/util/concurrent/atomic/AtomicReference;

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lc/d/b/a/a/v/k;->c:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_1
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/b82;

    return-object v0
.end method

.method public final run()V
    .locals 8

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/a/v/k;->k:Lc/d/b/a/e/a/tm;

    iget-boolean v1, v1, Lc/d/b/a/e/a/tm;->e:Z

    sget-object v2, Lc/d/b/a/e/a/w2;->C0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-nez v2, :cond_0

    if-eqz v1, :cond_0

    move v3, v4

    .line 3
    :cond_0
    iget-boolean v1, p0, Lc/d/b/a/a/v/k;->f:Z

    if-eqz v1, :cond_1

    iget-boolean v1, p0, Lc/d/b/a/a/v/k;->e:Z

    if-nez v1, :cond_1

    move v1, v4

    goto :goto_0

    :cond_1
    iget v1, p0, Lc/d/b/a/a/v/k;->n:I

    :goto_0
    if-ne v1, v4, :cond_2

    .line 4
    iget-object v1, p0, Lc/d/b/a/a/v/k;->k:Lc/d/b/a/e/a/tm;

    iget-object v1, v1, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/a/v/k;->i:Landroid/content/Context;

    invoke-static {v2}, Lc/d/b/a/a/v/k;->j(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v2

    iget v4, p0, Lc/d/b/a/a/v/k;->n:I

    invoke-static {v1, v2, v3, v4}, Lc/d/b/a/e/a/fa2;->r(Ljava/lang/String;Landroid/content/Context;ZI)Lc/d/b/a/e/a/fa2;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/a/v/k;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget v1, p0, Lc/d/b/a/a/v/k;->n:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_3

    iget-object v1, p0, Lc/d/b/a/a/v/k;->g:Ljava/util/concurrent/Executor;

    new-instance v2, Lc/d/b/a/a/v/j;

    invoke-direct {v2, p0, v3}, Lc/d/b/a/a/v/j;-><init>(Lc/d/b/a/a/v/k;Z)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v5, p0, Lc/d/b/a/a/v/k;->k:Lc/d/b/a/e/a/tm;

    iget-object v5, v5, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    iget-object v6, p0, Lc/d/b/a/a/v/k;->i:Landroid/content/Context;

    invoke-static {v6}, Lc/d/b/a/a/v/k;->j(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v6

    invoke-static {v5, v6, v3}, Lc/d/b/a/e/a/g52;->h(Ljava/lang/String;Landroid/content/Context;Z)Lc/d/b/a/e/a/g52;

    move-result-object v5

    iget-object v6, p0, Lc/d/b/a/a/v/k;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v6, v5}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    move-exception v5

    :try_start_2
    iput v4, p0, Lc/d/b/a/a/v/k;->n:I

    iget-object v4, p0, Lc/d/b/a/a/v/k;->k:Lc/d/b/a/e/a/tm;

    iget-object v4, v4, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    iget-object v6, p0, Lc/d/b/a/a/v/k;->i:Landroid/content/Context;

    invoke-static {v6}, Lc/d/b/a/a/v/k;->j(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v6

    iget v7, p0, Lc/d/b/a/a/v/k;->n:I

    invoke-static {v4, v6, v3, v7}, Lc/d/b/a/e/a/fa2;->r(Ljava/lang/String;Landroid/content/Context;ZI)Lc/d/b/a/e/a/fa2;

    move-result-object v3

    iget-object v4, p0, Lc/d/b/a/a/v/k;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v4, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object v3, p0, Lc/d/b/a/a/v/k;->h:Lc/d/b/a/e/a/pn1;

    const/16 v4, 0x7ef

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sub-long/2addr v6, v1

    invoke-virtual {v3, v4, v6, v7, v5}, Lc/d/b/a/e/a/pn1;->c(IJLjava/lang/Exception;)Lc/d/b/a/g/f;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_3
    :goto_1
    iget-object v1, p0, Lc/d/b/a/a/v/k;->m:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    iput-object v0, p0, Lc/d/b/a/a/v/k;->i:Landroid/content/Context;

    iput-object v0, p0, Lc/d/b/a/a/v/k;->k:Lc/d/b/a/e/a/tm;

    return-void

    :catchall_0
    move-exception v1

    iget-object v2, p0, Lc/d/b/a/a/v/k;->m:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    iput-object v0, p0, Lc/d/b/a/a/v/k;->i:Landroid/content/Context;

    iput-object v0, p0, Lc/d/b/a/a/v/k;->k:Lc/d/b/a/e/a/tm;

    throw v1
.end method
