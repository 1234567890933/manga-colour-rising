.class public final Lc/d/b/a/e/a/na0;
.super Lc/d/b/a/e/a/q80;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gl2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/q80<",
        "Lc/d/b/a/e/a/gl2;",
        ">;",
        "Lc/d/b/a/e/a/gl2;"
    }
.end annotation


# instance fields
.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/view/View;",
            "Lc/d/b/a/e/a/hl2;",
            ">;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public final d:Landroid/content/Context;

.field public final e:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/Set;Lc/d/b/a/e/a/wf1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/gl2;",
            ">;>;",
            "Lc/d/b/a/e/a/wf1;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/q80;-><init>(Ljava/util/Set;)V

    new-instance p2, Ljava/util/WeakHashMap;

    const/4 v0, 0x1

    invoke-direct {p2, v0}, Ljava/util/WeakHashMap;-><init>(I)V

    iput-object p2, p0, Lc/d/b/a/e/a/na0;->c:Ljava/util/Map;

    iput-object p1, p0, Lc/d/b/a/e/a/na0;->d:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/na0;->e:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final declared-synchronized M0(Landroid/view/View;)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/na0;->c:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/hl2;

    if-nez v0, :cond_0

    new-instance v0, Lc/d/b/a/e/a/hl2;

    iget-object v1, p0, Lc/d/b/a/e/a/na0;->d:Landroid/content/Context;

    invoke-direct {v0, v1, p1}, Lc/d/b/a/e/a/hl2;-><init>(Landroid/content/Context;Landroid/view/View;)V

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/hl2;->n:Ljava/util/HashSet;

    invoke-virtual {v1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/hl2;->e(I)V

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/na0;->c:Ljava/util/Map;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/na0;->e:Lc/d/b/a/e/a/wf1;

    iget-boolean p1, p1, Lc/d/b/a/e/a/wf1;->R:Z

    if-eqz p1, :cond_1

    sget-object p1, Lc/d/b/a/e/a/w2;->N0:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Lc/d/b/a/e/a/w2;->M0:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    .line 7
    iget-object p1, v0, Lc/d/b/a/e/a/hl2;->k:Lc/d/b/a/a/v/b/l0;

    .line 8
    iget-object v0, p1, Lc/d/b/a/a/v/b/l0;->c:Ljava/lang/Object;

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    iput-wide v1, p1, Lc/d/b/a/a/v/b/l0;->a:J

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    .line 10
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    throw p1

    .line 11
    :cond_1
    iget-object p1, v0, Lc/d/b/a/e/a/hl2;->k:Lc/d/b/a/a/v/b/l0;

    sget-wide v0, Lc/d/b/a/e/a/hl2;->q:J

    .line 12
    iget-object v2, p1, Lc/d/b/a/a/v/b/l0;->c:Ljava/lang/Object;

    monitor-enter v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    iput-wide v0, p1, Lc/d/b/a/a/v/b/l0;->a:J

    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 13
    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    .line 14
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :catchall_2
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized Y(Lc/d/b/a/e/a/fl2;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    new-instance v0, Lc/d/b/a/e/a/ma0;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/ma0;-><init>(Lc/d/b/a/e/a/fl2;)V

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
