.class public final synthetic Lc/d/b/a/e/a/zy0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/az0;

.field public final b:Lc/d/b/a/e/a/hg1;

.field public final c:Lc/d/b/a/e/a/wf1;

.field public final d:Lc/d/b/a/e/a/hv0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/az0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/hv0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zy0;->a:Lc/d/b/a/e/a/az0;

    iput-object p2, p0, Lc/d/b/a/e/a/zy0;->b:Lc/d/b/a/e/a/hg1;

    iput-object p3, p0, Lc/d/b/a/e/a/zy0;->c:Lc/d/b/a/e/a/wf1;

    iput-object p4, p0, Lc/d/b/a/e/a/zy0;->d:Lc/d/b/a/e/a/hv0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 9

    iget-object v0, p0, Lc/d/b/a/e/a/zy0;->a:Lc/d/b/a/e/a/az0;

    iget-object v1, p0, Lc/d/b/a/e/a/zy0;->b:Lc/d/b/a/e/a/hg1;

    iget-object v7, p0, Lc/d/b/a/e/a/zy0;->c:Lc/d/b/a/e/a/wf1;

    iget-object v2, p0, Lc/d/b/a/e/a/zy0;->d:Lc/d/b/a/e/a/hv0;

    check-cast p1, Ljava/lang/Throwable;

    .line 1
    iget-object v3, v0, Lc/d/b/a/e/a/az0;->h:Lc/d/b/a/e/a/uy0;

    iget-object p1, v1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v8, p1, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    invoke-interface {v2, v1, v7}, Lc/d/b/a/e/a/hv0;->b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    iget v1, v7, Lc/d/b/a/e/a/wf1;->M:I

    int-to-long v1, v1

    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v0, v0, Lc/d/b/a/e/a/az0;->f:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {p1, v1, v2, v4, v0}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    .line 2
    iget-object v0, v3, Lc/d/b/a/e/a/uy0;->a:Lc/d/b/a/b/k/b;

    invoke-interface {v0}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v4

    iget-object v6, v7, Lc/d/b/a/e/a/wf1;->v:Ljava/lang/String;

    if-eqz v6, :cond_0

    new-instance v0, Lc/d/b/a/e/a/ty0;

    move-object v2, v0

    invoke-direct/range {v2 .. v8}, Lc/d/b/a/e/a/ty0;-><init>(Lc/d/b/a/e/a/uy0;JLjava/lang/String;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V

    sget-object v1, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 3
    new-instance v2, Lc/d/b/a/e/a/vs1;

    invoke-direct {v2, p1, v0}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {p1, v2, v1}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    :cond_0
    return-object p1
.end method
