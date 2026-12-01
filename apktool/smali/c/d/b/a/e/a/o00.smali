.class public final Lc/d/b/a/e/a/o00;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/e60;
.implements Lc/d/b/a/e/a/gl2;


# instance fields
.field public final b:Lc/d/b/a/e/a/wf1;

.field public final c:Lc/d/b/a/e/a/i50;

.field public final d:Lc/d/b/a/e/a/n60;

.field public final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final f:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/i50;Lc/d/b/a/e/a/n60;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/o00;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/o00;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p1, p0, Lc/d/b/a/e/a/o00;->b:Lc/d/b/a/e/a/wf1;

    iput-object p2, p0, Lc/d/b/a/e/a/o00;->c:Lc/d/b/a/e/a/i50;

    iput-object p3, p0, Lc/d/b/a/e/a/o00;->d:Lc/d/b/a/e/a/n60;

    return-void
.end method


# virtual methods
.method public final Y(Lc/d/b/a/e/a/fl2;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/o00;->b:Lc/d/b/a/e/a/wf1;

    iget v0, v0, Lc/d/b/a/e/a/wf1;->e:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    iget-boolean v0, p1, Lc/d/b/a/e/a/fl2;->j:Z

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/o00;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/o00;->c:Lc/d/b/a/e/a/i50;

    invoke-virtual {v0}, Lc/d/b/a/e/a/i50;->zza()V

    .line 2
    :cond_0
    iget-boolean p1, p1, Lc/d/b/a/e/a/fl2;->j:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/o00;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/o00;->d:Lc/d/b/a/e/a/n60;

    .line 3
    monitor-enter p1

    :try_start_0
    sget-object v0, Lc/d/b/a/e/a/m60;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0

    :cond_1
    return-void
.end method

.method public final declared-synchronized m()V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/o00;->b:Lc/d/b/a/e/a/wf1;

    iget v0, v0, Lc/d/b/a/e/a/wf1;->e:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/o00;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/o00;->c:Lc/d/b/a/e/a/i50;

    invoke-virtual {v0}, Lc/d/b/a/e/a/i50;->zza()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    :cond_0
    monitor-exit p0

    return-void

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
