.class public final Lc/d/b/a/e/a/ho0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/vn0;


# instance fields
.field public final a:J

.field public final b:Lc/d/b/a/e/a/yn0;

.field public final c:Lc/d/b/a/e/a/of1;


# direct methods
.method public constructor <init>(JLandroid/content/Context;Lc/d/b/a/e/a/yn0;Lc/d/b/a/e/a/ct;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lc/d/b/a/e/a/ho0;->a:J

    iput-object p4, p0, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    invoke-virtual {p5}, Lc/d/b/a/e/a/ct;->u()Lc/d/b/a/e/a/bv;

    move-result-object p1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p3, p1, Lc/d/b/a/e/a/bv;->a:Landroid/content/Context;

    .line 2
    iput-object p6, p1, Lc/d/b/a/e/a/bv;->b:Ljava/lang/String;

    .line 3
    invoke-virtual {p1}, Lc/d/b/a/e/a/bv;->a()Lc/d/b/a/e/a/cv;

    move-result-object p1

    .line 4
    iget-object p1, p1, Lc/d/b/a/e/a/cv;->h:Lc/d/b/a/e/a/w92;

    invoke-interface {p1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/of1;

    .line 5
    iput-object p1, p0, Lc/d/b/a/e/a/ho0;->c:Lc/d/b/a/e/a/of1;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ho0;->c:Lc/d/b/a/e/a/of1;

    new-instance v1, Lc/d/b/a/e/a/go0;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/go0;-><init>(Lc/d/b/a/e/a/ho0;)V

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "#008 Must be called on the main UI thread."

    invoke-static {v2}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, v0, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/bf1;->e:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lc/d/b/a/e/a/ho0;->c:Lc/d/b/a/e/a/of1;

    const/4 v1, 0x0

    .line 4
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 5
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-boolean v1, v0, Lc/d/b/a/e/a/of1;->h:Z

    invoke-virtual {v0, v2, v1}, Lc/d/b/a/e/a/of1;->F3(Lc/d/b/a/c/a;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    .line 6
    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final b()V
    .locals 0

    return-void
.end method

.method public final c(Lc/d/b/a/e/a/ds2;)V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ho0;->c:Lc/d/b/a/e/a/of1;

    new-instance v1, Lc/d/b/a/e/a/fo0;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/fo0;-><init>(Lc/d/b/a/e/a/ho0;)V

    .line 1
    monitor-enter v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v2, 0x2

    :try_start_1
    invoke-virtual {v0, p1, v1, v2}, Lc/d/b/a/e/a/of1;->H3(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/hj;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    .line 2
    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
