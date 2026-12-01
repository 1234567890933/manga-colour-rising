.class public final Lc/d/b/a/e/a/f3;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/s0<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/PriorityBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/PriorityBlockingQueue<",
            "Lc/d/b/a/e/a/s0<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/concurrent/PriorityBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/PriorityBlockingQueue<",
            "Lc/d/b/a/e/a/s0<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/kg2;

.field public final f:Lc/d/b/a/e/a/oo2;

.field public final g:[Lc/d/b/a/e/a/mp2;

.field public h:Lc/d/b/a/e/a/ji2;

.field public final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/g2;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/n1;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Lc/d/b/a/e/a/um2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/kg2;Lc/d/b/a/e/a/oo2;I)V
    .locals 2

    new-instance p3, Lc/d/b/a/e/a/um2;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-direct {p3, v0}, Lc/d/b/a/e/a/um2;-><init>(Landroid/os/Handler;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/f3;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/f3;->b:Ljava/util/Set;

    new-instance v0, Ljava/util/concurrent/PriorityBlockingQueue;

    invoke-direct {v0}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/f3;->c:Ljava/util/concurrent/PriorityBlockingQueue;

    new-instance v0, Ljava/util/concurrent/PriorityBlockingQueue;

    invoke-direct {v0}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/f3;->d:Ljava/util/concurrent/PriorityBlockingQueue;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/f3;->i:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/f3;->j:Ljava/util/List;

    iput-object p1, p0, Lc/d/b/a/e/a/f3;->e:Lc/d/b/a/e/a/kg2;

    iput-object p2, p0, Lc/d/b/a/e/a/f3;->f:Lc/d/b/a/e/a/oo2;

    const/4 p1, 0x4

    new-array p1, p1, [Lc/d/b/a/e/a/mp2;

    iput-object p1, p0, Lc/d/b/a/e/a/f3;->g:[Lc/d/b/a/e/a/mp2;

    iput-object p3, p0, Lc/d/b/a/e/a/f3;->k:Lc/d/b/a/e/a/um2;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/f3;->h:Lc/d/b/a/e/a/ji2;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    .line 1
    iput-boolean v1, v0, Lc/d/b/a/e/a/ji2;->e:Z

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 2
    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/f3;->g:[Lc/d/b/a/e/a/mp2;

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x4

    if-ge v3, v4, :cond_2

    aget-object v4, v0, v3

    if-eqz v4, :cond_1

    .line 3
    iput-boolean v1, v4, Lc/d/b/a/e/a/mp2;->e:Z

    invoke-virtual {v4}, Ljava/lang/Thread;->interrupt()V

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 4
    :cond_2
    new-instance v0, Lc/d/b/a/e/a/ji2;

    iget-object v1, p0, Lc/d/b/a/e/a/f3;->c:Ljava/util/concurrent/PriorityBlockingQueue;

    iget-object v3, p0, Lc/d/b/a/e/a/f3;->d:Ljava/util/concurrent/PriorityBlockingQueue;

    iget-object v5, p0, Lc/d/b/a/e/a/f3;->e:Lc/d/b/a/e/a/kg2;

    iget-object v6, p0, Lc/d/b/a/e/a/f3;->k:Lc/d/b/a/e/a/um2;

    invoke-direct {v0, v1, v3, v5, v6}, Lc/d/b/a/e/a/ji2;-><init>(Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/BlockingQueue;Lc/d/b/a/e/a/kg2;Lc/d/b/a/e/a/um2;)V

    iput-object v0, p0, Lc/d/b/a/e/a/f3;->h:Lc/d/b/a/e/a/ji2;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :goto_1
    if-ge v2, v4, :cond_3

    new-instance v0, Lc/d/b/a/e/a/mp2;

    iget-object v1, p0, Lc/d/b/a/e/a/f3;->d:Ljava/util/concurrent/PriorityBlockingQueue;

    iget-object v3, p0, Lc/d/b/a/e/a/f3;->f:Lc/d/b/a/e/a/oo2;

    iget-object v5, p0, Lc/d/b/a/e/a/f3;->e:Lc/d/b/a/e/a/kg2;

    iget-object v6, p0, Lc/d/b/a/e/a/f3;->k:Lc/d/b/a/e/a/um2;

    invoke-direct {v0, v1, v3, v5, v6}, Lc/d/b/a/e/a/mp2;-><init>(Ljava/util/concurrent/BlockingQueue;Lc/d/b/a/e/a/oo2;Lc/d/b/a/e/a/kg2;Lc/d/b/a/e/a/um2;)V

    iget-object v1, p0, Lc/d/b/a/e/a/f3;->g:[Lc/d/b/a/e/a/mp2;

    aput-object v0, v1, v2

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    return-void
.end method

.method public final b(Lc/d/b/a/e/a/s0;)Lc/d/b/a/e/a/s0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/b/a/e/a/s0<",
            "TT;>;)",
            "Lc/d/b/a/e/a/s0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iput-object p0, p1, Lc/d/b/a/e/a/s0;->i:Lc/d/b/a/e/a/f3;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/f3;->b:Ljava/util/Set;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/f3;->b:Ljava/util/Set;

    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lc/d/b/a/e/a/f3;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result v0

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p1, Lc/d/b/a/e/a/s0;->h:Ljava/lang/Integer;

    const-string v0, "add-to-queue"

    .line 4
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/f3;->c(Lc/d/b/a/e/a/s0;I)V

    iget-object v0, p0, Lc/d/b/a/e/a/f3;->c:Ljava/util/concurrent/PriorityBlockingQueue;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/PriorityBlockingQueue;->add(Ljava/lang/Object;)Z

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final c(Lc/d/b/a/e/a/s0;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/s0<",
            "*>;I)V"
        }
    .end annotation

    iget-object p1, p0, Lc/d/b/a/e/a/f3;->j:Ljava/util/List;

    monitor-enter p1

    :try_start_0
    iget-object p2, p0, Lc/d/b/a/e/a/f3;->j:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/n1;

    invoke-interface {v0}, Lc/d/b/a/e/a/n1;->zza()V

    goto :goto_0

    :cond_0
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method
