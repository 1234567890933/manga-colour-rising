.class public final Lc/d/b/a/e/a/pv;
.super Lc/d/b/a/e/a/g0;
.source ""


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/tm;

.field public final d:Lc/d/b/a/e/a/uk0;

.field public final e:Lc/d/b/a/e/a/jv0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/jv0<",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/fx0;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lc/d/b/a/e/a/k11;

.field public final g:Lc/d/b/a/e/a/uo0;

.field public final h:Lc/d/b/a/e/a/yk;

.field public final i:Lc/d/b/a/e/a/al0;

.field public final j:Lc/d/b/a/e/a/kp0;

.field public k:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/uk0;Lc/d/b/a/e/a/jv0;Lc/d/b/a/e/a/k11;Lc/d/b/a/e/a/uo0;Lc/d/b/a/e/a/yk;Lc/d/b/a/e/a/al0;Lc/d/b/a/e/a/kp0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lc/d/b/a/e/a/tm;",
            "Lc/d/b/a/e/a/uk0;",
            "Lc/d/b/a/e/a/jv0<",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/fx0;",
            ">;",
            "Lc/d/b/a/e/a/k11;",
            "Lc/d/b/a/e/a/uo0;",
            "Lc/d/b/a/e/a/yk;",
            "Lc/d/b/a/e/a/al0;",
            "Lc/d/b/a/e/a/kp0;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/g0;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pv;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/pv;->c:Lc/d/b/a/e/a/tm;

    iput-object p3, p0, Lc/d/b/a/e/a/pv;->d:Lc/d/b/a/e/a/uk0;

    iput-object p4, p0, Lc/d/b/a/e/a/pv;->e:Lc/d/b/a/e/a/jv0;

    iput-object p5, p0, Lc/d/b/a/e/a/pv;->f:Lc/d/b/a/e/a/k11;

    iput-object p6, p0, Lc/d/b/a/e/a/pv;->g:Lc/d/b/a/e/a/uo0;

    iput-object p7, p0, Lc/d/b/a/e/a/pv;->h:Lc/d/b/a/e/a/yk;

    iput-object p8, p0, Lc/d/b/a/e/a/pv;->i:Lc/d/b/a/e/a/al0;

    iput-object p9, p0, Lc/d/b/a/e/a/pv;->j:Lc/d/b/a/e/a/kp0;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/pv;->k:Z

    return-void
.end method


# virtual methods
.method public final declared-synchronized D3()Z
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->h:Lc/d/b/a/a/v/b/e;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/a/v/b/e;->b()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final E3(Lc/d/b/a/e/a/y1;)V
    .locals 5

    iget-object p1, p0, Lc/d/b/a/e/a/pv;->h:Lc/d/b/a/e/a/yk;

    iget-object v0, p0, Lc/d/b/a/e/a/pv;->b:Landroid/content/Context;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Lc/d/b/a/e/a/fk;->b(Landroid/content/Context;)Lc/d/b/a/e/a/fk;

    move-result-object v1

    invoke-virtual {v1}, Lc/d/b/a/e/a/fk;->a()Lc/d/b/a/e/a/dk;

    move-result-object v1

    .line 2
    iget-object v2, v1, Lc/d/b/a/e/a/dk;->b:Lc/d/b/a/e/a/bk;

    iget-object v1, v1, Lc/d/b/a/e/a/dk;->a:Lc/d/b/a/b/k/b;

    invoke-interface {v1}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v3

    const/4 v1, -0x1

    invoke-virtual {v2, v1, v3, v4}, Lc/d/b/a/e/a/bk;->a(IJ)V

    .line 3
    sget-object v1, Lc/d/b/a/e/a/w2;->e0:Lc/d/b/a/e/a/o2;

    .line 4
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/yk;->f(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lc/d/b/a/e/a/yk;->m(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lc/d/b/a/e/a/yk;->l:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    monitor-exit p1

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    :goto_0
    return-void
.end method

.method public final declared-synchronized F0(Z)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->h:Lc/d/b/a/a/v/b/e;

    .line 2
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iput-boolean p1, v0, Lc/d/b/a/a/v/b/e;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    .line 4
    :try_start_3
    monitor-exit v0

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized j()F
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->h:Lc/d/b/a/a/v/b/e;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/a/v/b/e;->a()F

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
