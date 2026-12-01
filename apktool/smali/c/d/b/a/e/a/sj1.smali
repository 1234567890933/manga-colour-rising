.class public final Lc/d/b/a/e/a/sj1;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<O:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/String;

.field public final c:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/ct1<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "TO;>;"
        }
    .end annotation
.end field

.field public final synthetic f:Lc/d/b/a/e/a/tj1;


# direct methods
.method public synthetic constructor <init>(Lc/d/b/a/e/a/tj1;Ljava/lang/Object;Lc/d/b/a/e/a/ct1;Ljava/util/List;Lc/d/b/a/e/a/ct1;)V
    .locals 7

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/sj1;-><init>(Lc/d/b/a/e/a/tj1;Ljava/lang/Object;Ljava/lang/String;Lc/d/b/a/e/a/ct1;Ljava/util/List;Lc/d/b/a/e/a/ct1;)V

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/tj1;Ljava/lang/Object;Ljava/lang/String;Lc/d/b/a/e/a/ct1;Ljava/util/List;Lc/d/b/a/e/a/ct1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/tj1;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/ct1;",
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/ct1;",
            ">;",
            "Lc/d/b/a/e/a/ct1<",
            "TO;>;)V"
        }
    .end annotation

    iput-object p1, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/sj1;->a:Ljava/lang/Object;

    iput-object p3, p0, Lc/d/b/a/e/a/sj1;->b:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/sj1;->c:Lc/d/b/a/e/a/ct1;

    iput-object p5, p0, Lc/d/b/a/e/a/sj1;->d:Ljava/util/List;

    iput-object p6, p0, Lc/d/b/a/e/a/sj1;->e:Lc/d/b/a/e/a/ct1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/is1;)Lc/d/b/a/e/a/sj1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<O2:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/b/a/e/a/is1<",
            "TO;TO2;>;)",
            "Lc/d/b/a/e/a/sj1<",
            "TO2;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 2
    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    return-object p1
.end method

.method public final b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<O2:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/b/a/e/a/is1<",
            "TO;TO2;>;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lc/d/b/a/e/a/sj1<",
            "TO2;>;"
        }
    .end annotation

    new-instance v7, Lc/d/b/a/e/a/sj1;

    iget-object v1, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    iget-object v2, p0, Lc/d/b/a/e/a/sj1;->a:Ljava/lang/Object;

    iget-object v3, p0, Lc/d/b/a/e/a/sj1;->b:Ljava/lang/String;

    iget-object v4, p0, Lc/d/b/a/e/a/sj1;->c:Lc/d/b/a/e/a/ct1;

    iget-object v5, p0, Lc/d/b/a/e/a/sj1;->d:Ljava/util/List;

    iget-object v0, p0, Lc/d/b/a/e/a/sj1;->e:Lc/d/b/a/e/a/ct1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v6

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/sj1;-><init>(Lc/d/b/a/e/a/tj1;Ljava/lang/Object;Ljava/lang/String;Lc/d/b/a/e/a/ct1;Ljava/util/List;Lc/d/b/a/e/a/ct1;)V

    return-object v7
.end method

.method public final c(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<O2:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/b/a/e/a/ct1<",
            "TO2;>;)",
            "Lc/d/b/a/e/a/sj1<",
            "TO2;>;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/oj1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/oj1;-><init>(Lc/d/b/a/e/a/ct1;)V

    sget-object p1, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-virtual {p0, v0, p1}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    return-object p1
.end method

.method public final d(Ljava/lang/Class;Lc/d/b/a/e/a/is1;)Lc/d/b/a/e/a/sj1;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Throwable;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lc/d/b/a/e/a/is1<",
            "TT;TO;>;)",
            "Lc/d/b/a/e/a/sj1<",
            "TO;>;"
        }
    .end annotation

    new-instance v7, Lc/d/b/a/e/a/sj1;

    iget-object v1, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    iget-object v2, p0, Lc/d/b/a/e/a/sj1;->a:Ljava/lang/Object;

    iget-object v3, p0, Lc/d/b/a/e/a/sj1;->b:Ljava/lang/String;

    iget-object v4, p0, Lc/d/b/a/e/a/sj1;->c:Lc/d/b/a/e/a/ct1;

    iget-object v5, p0, Lc/d/b/a/e/a/sj1;->d:Ljava/util/List;

    iget-object v0, p0, Lc/d/b/a/e/a/sj1;->e:Lc/d/b/a/e/a/ct1;

    .line 1
    iget-object v6, v1, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 2
    invoke-static {v0, p1, p2, v6}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v6

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/sj1;-><init>(Lc/d/b/a/e/a/tj1;Ljava/lang/Object;Ljava/lang/String;Lc/d/b/a/e/a/ct1;Ljava/util/List;Lc/d/b/a/e/a/ct1;)V

    return-object v7
.end method

.method public final e(JLjava/util/concurrent/TimeUnit;)Lc/d/b/a/e/a/sj1;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lc/d/b/a/e/a/sj1<",
            "TO;>;"
        }
    .end annotation

    new-instance v7, Lc/d/b/a/e/a/sj1;

    iget-object v1, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    iget-object v2, p0, Lc/d/b/a/e/a/sj1;->a:Ljava/lang/Object;

    iget-object v3, p0, Lc/d/b/a/e/a/sj1;->b:Ljava/lang/String;

    iget-object v4, p0, Lc/d/b/a/e/a/sj1;->c:Lc/d/b/a/e/a/ct1;

    iget-object v5, p0, Lc/d/b/a/e/a/sj1;->d:Ljava/util/List;

    iget-object v0, p0, Lc/d/b/a/e/a/sj1;->e:Lc/d/b/a/e/a/ct1;

    .line 1
    iget-object v6, v1, Lc/d/b/a/e/a/tj1;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 2
    invoke-static {v0, p1, p2, p3, v6}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v6

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/sj1;-><init>(Lc/d/b/a/e/a/tj1;Ljava/lang/Object;Ljava/lang/String;Lc/d/b/a/e/a/ct1;Ljava/util/List;Lc/d/b/a/e/a/ct1;)V

    return-object v7
.end method

.method public final f()Lc/d/b/a/e/a/ij1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ij1;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/ij1;

    iget-object v1, p0, Lc/d/b/a/e/a/sj1;->a:Ljava/lang/Object;

    iget-object v2, p0, Lc/d/b/a/e/a/sj1;->b:Ljava/lang/String;

    if-nez v2, :cond_0

    iget-object v2, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    check-cast v2, Lc/d/b/a/e/a/bk1;

    .line 1
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Lc/d/b/a/e/a/vj1;

    .line 2
    iget-object v2, v2, Lc/d/b/a/e/a/vj1;->b:Ljava/lang/String;

    .line 3
    :cond_0
    iget-object v3, p0, Lc/d/b/a/e/a/sj1;->e:Lc/d/b/a/e/a/ct1;

    invoke-direct {v0, v1, v2, v3}, Lc/d/b/a/e/a/ij1;-><init>(Ljava/lang/Object;Ljava/lang/String;Lc/d/b/a/e/a/ct1;)V

    iget-object v1, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 4
    iget-object v1, v1, Lc/d/b/a/e/a/tj1;->c:Lc/d/b/a/e/a/uj1;

    .line 5
    invoke-interface {v1, v0}, Lc/d/b/a/e/a/uj1;->s(Lc/d/b/a/e/a/ij1;)V

    iget-object v1, p0, Lc/d/b/a/e/a/sj1;->c:Lc/d/b/a/e/a/ct1;

    new-instance v2, Lc/d/b/a/e/a/qj1;

    invoke-direct {v2, p0, v0}, Lc/d/b/a/e/a/qj1;-><init>(Lc/d/b/a/e/a/sj1;Lc/d/b/a/e/a/ij1;)V

    sget-object v3, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    new-instance v1, Lc/d/b/a/e/a/rj1;

    invoke-direct {v1, p0, v0}, Lc/d/b/a/e/a/rj1;-><init>(Lc/d/b/a/e/a/sj1;Lc/d/b/a/e/a/ij1;)V

    .line 6
    new-instance v2, Lc/d/b/a/e/a/vs1;

    invoke-direct {v2, v0, v1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-virtual {v0, v2, v3}, Lc/d/b/a/e/a/ij1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-object v0
.end method
