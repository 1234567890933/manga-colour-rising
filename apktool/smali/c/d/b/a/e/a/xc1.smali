.class public final Lc/d/b/a/e/a/xc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/pd1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R::",
        "Lc/d/b/a/e/a/b40<",
        "TAdT;>;AdT:",
        "Lc/d/b/a/e/a/x00;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/pd1<",
        "TR;TAdT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/pd1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/pd1<",
            "TR;TAdT;>;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/pd1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/pd1<",
            "TR;",
            "Lc/d/b/a/e/a/cd1<",
            "TAdT;>;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/ni1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ni1<",
            "TAdT;>;"
        }
    .end annotation
.end field

.field public d:Lc/d/b/a/e/a/b40;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TR;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public final e:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pd1;Lc/d/b/a/e/a/pd1;Lc/d/b/a/e/a/ni1;Ljava/util/concurrent/Executor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/pd1<",
            "TR;TAdT;>;",
            "Lc/d/b/a/e/a/pd1<",
            "TR;",
            "Lc/d/b/a/e/a/cd1<",
            "TAdT;>;>;",
            "Lc/d/b/a/e/a/ni1<",
            "TAdT;>;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/xc1;->a:Lc/d/b/a/e/a/pd1;

    iput-object p2, p0, Lc/d/b/a/e/a/xc1;->b:Lc/d/b/a/e/a/pd1;

    iput-object p3, p0, Lc/d/b/a/e/a/xc1;->c:Lc/d/b/a/e/a/ni1;

    iput-object p4, p0, Lc/d/b/a/e/a/xc1;->e:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/qd1;",
            "Lc/d/b/a/e/a/od1<",
            "TR;>;)",
            "Lc/d/b/a/e/a/ct1<",
            "TAdT;>;"
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-object v0, p1, Lc/d/b/a/e/a/qd1;->b:Lc/d/b/a/e/a/nd1;

    invoke-interface {p2, v0}, Lc/d/b/a/e/a/od1;->a(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;

    move-result-object v0

    invoke-interface {v0}, Lc/d/b/a/e/a/a40;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/b40;

    invoke-interface {v0}, Lc/d/b/a/e/a/b40;->zza()Lc/d/b/a/e/a/mg1;

    move-result-object v0

    iget-object v4, v0, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object v5, v0, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    iget-object v7, v0, Lc/d/b/a/e/a/mg1;->j:Lc/d/b/a/e/a/os2;

    new-instance v0, Lc/d/b/a/e/a/vc1;

    iget-object v6, p0, Lc/d/b/a/e/a/xc1;->e:Ljava/util/concurrent/Executor;

    const/4 v8, 0x0

    move-object v1, v0

    move-object v2, p2

    move-object v3, p1

    invoke-direct/range {v1 .. v8}, Lc/d/b/a/e/a/vc1;-><init>(Lc/d/b/a/e/a/od1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/os2;Lc/d/b/a/e/a/ai1;)V

    iget-object v1, p0, Lc/d/b/a/e/a/xc1;->b:Lc/d/b/a/e/a/pd1;

    invoke-interface {v1, p1, p2}, Lc/d/b/a/e/a/pd1;->a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    invoke-static {v1}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/rc1;

    invoke-direct {v2, p0, p1, v0, p2}, Lc/d/b/a/e/a/rc1;-><init>(Lc/d/b/a/e/a/xc1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/vc1;Lc/d/b/a/e/a/od1;)V

    iget-object p1, p0, Lc/d/b/a/e/a/xc1;->e:Ljava/util/concurrent/Executor;

    invoke-static {v1, v2, p1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final b()Ljava/lang/Object;
    .locals 1

    .line 1
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/xc1;->d:Lc/d/b/a/e/a/b40;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final c(Lc/d/b/a/e/a/zh1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/zh1<",
            "TAdT;>;",
            "Lc/d/b/a/e/a/qd1;",
            "Lc/d/b/a/e/a/od1<",
            "TR;>;)",
            "Lc/d/b/a/e/a/ct1<",
            "TAdT;>;"
        }
    .end annotation

    iget-object v0, p2, Lc/d/b/a/e/a/qd1;->b:Lc/d/b/a/e/a/nd1;

    invoke-interface {p3, v0}, Lc/d/b/a/e/a/od1;->a(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;

    move-result-object p3

    iget-object v0, p1, Lc/d/b/a/e/a/zh1;->c:Lc/d/b/a/e/a/x00;

    if-eqz v0, :cond_1

    invoke-interface {p3}, Lc/d/b/a/e/a/a40;->d()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/b40;

    invoke-interface {p2}, Lc/d/b/a/e/a/b40;->e()Lc/d/b/a/e/a/md1;

    move-result-object p3

    if-eqz p3, :cond_0

    iget-object p3, p1, Lc/d/b/a/e/a/zh1;->c:Lc/d/b/a/e/a/x00;

    .line 1
    iget-object p3, p3, Lc/d/b/a/e/a/x00;->e:Lc/d/b/a/e/a/md1;

    .line 2
    invoke-interface {p2}, Lc/d/b/a/e/a/b40;->e()Lc/d/b/a/e/a/md1;

    move-result-object p2

    invoke-interface {p3, p2}, Lc/d/b/a/e/a/md1;->a(Lc/d/b/a/e/a/md1;)V

    :cond_0
    iget-object p1, p1, Lc/d/b/a/e/a/zh1;->c:Lc/d/b/a/e/a/x00;

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1

    :cond_1
    iget-object p1, p1, Lc/d/b/a/e/a/zh1;->b:Lc/d/b/a/e/a/hg1;

    invoke-interface {p3, p1}, Lc/d/b/a/e/a/a40;->a(Lc/d/b/a/e/a/hg1;)Lc/d/b/a/e/a/a40;

    iget-object p1, p0, Lc/d/b/a/e/a/xc1;->a:Lc/d/b/a/e/a/pd1;

    new-instance v0, Lc/d/b/a/e/a/sc1;

    invoke-direct {v0, p3}, Lc/d/b/a/e/a/sc1;-><init>(Lc/d/b/a/e/a/a40;)V

    invoke-interface {p1, p2, v0}, Lc/d/b/a/e/a/pd1;->a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    iget-object p2, p0, Lc/d/b/a/e/a/xc1;->a:Lc/d/b/a/e/a/pd1;

    check-cast p2, Lc/d/b/a/e/a/gd1;

    invoke-virtual {p2}, Lc/d/b/a/e/a/gd1;->c()Lc/d/b/a/e/a/b40;

    move-result-object p2

    iput-object p2, p0, Lc/d/b/a/e/a/xc1;->d:Lc/d/b/a/e/a/b40;

    return-object p1
.end method
