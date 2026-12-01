.class public final Lc/d/b/a/e/a/o01;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/v/h;


# instance fields
.field public final a:Lc/d/b/a/e/a/p40;

.field public final b:Lc/d/b/a/e/a/i50;

.field public final c:Lc/d/b/a/e/a/qa0;

.field public final d:Lc/d/b/a/e/a/na0;

.field public final e:Lc/d/b/a/e/a/kx;

.field public final f:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/p40;Lc/d/b/a/e/a/i50;Lc/d/b/a/e/a/qa0;Lc/d/b/a/e/a/na0;Lc/d/b/a/e/a/kx;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lc/d/b/a/e/a/o01;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p1, p0, Lc/d/b/a/e/a/o01;->a:Lc/d/b/a/e/a/p40;

    iput-object p2, p0, Lc/d/b/a/e/a/o01;->b:Lc/d/b/a/e/a/i50;

    iput-object p3, p0, Lc/d/b/a/e/a/o01;->c:Lc/d/b/a/e/a/qa0;

    iput-object p4, p0, Lc/d/b/a/e/a/o01;->d:Lc/d/b/a/e/a/na0;

    iput-object p5, p0, Lc/d/b/a/e/a/o01;->e:Lc/d/b/a/e/a/kx;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/o01;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/o01;->a:Lc/d/b/a/e/a/p40;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/o40;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    :cond_0
    return-void
.end method

.method public final b()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o01;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/o01;->b:Lc/d/b/a/e/a/i50;

    invoke-virtual {v0}, Lc/d/b/a/e/a/i50;->zza()V

    iget-object v0, p0, Lc/d/b/a/e/a/o01;->c:Lc/d/b/a/e/a/qa0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/qa0;->zza()V

    :cond_0
    return-void
.end method

.method public final declared-synchronized c(Landroid/view/View;)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/o01;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/o01;->e:Lc/d/b/a/e/a/kx;

    invoke-virtual {v0}, Lc/d/b/a/e/a/kx;->i()V

    iget-object v0, p0, Lc/d/b/a/e/a/o01;->d:Lc/d/b/a/e/a/na0;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/na0;->M0(Landroid/view/View;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
