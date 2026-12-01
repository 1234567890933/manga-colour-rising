.class public final synthetic Lc/d/b/a/e/a/ax0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/cx0;

.field public final c:Lc/d/b/a/e/a/hg1;

.field public final d:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cx0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ax0;->b:Lc/d/b/a/e/a/cx0;

    iput-object p2, p0, Lc/d/b/a/e/a/ax0;->c:Lc/d/b/a/e/a/hg1;

    iput-object p3, p0, Lc/d/b/a/e/a/ax0;->d:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/ax0;->b:Lc/d/b/a/e/a/cx0;

    iget-object v1, p0, Lc/d/b/a/e/a/ax0;->c:Lc/d/b/a/e/a/hg1;

    iget-object v2, p0, Lc/d/b/a/e/a/ax0;->d:Lc/d/b/a/e/a/wf1;

    .line 1
    iget-object v3, v0, Lc/d/b/a/e/a/cx0;->b:Lc/d/b/a/e/a/jw0;

    invoke-virtual {v3, v1, v2}, Lc/d/b/a/e/a/jw0;->b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    iget v2, v2, Lc/d/b/a/e/a/wf1;->M:I

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v4, v0, Lc/d/b/a/e/a/cx0;->e:Ljava/util/concurrent/ScheduledExecutorService;

    int-to-long v5, v2

    invoke-static {v1, v5, v6, v3, v4}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/bx0;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/bx0;-><init>(Lc/d/b/a/e/a/cx0;)V

    iget-object v0, v0, Lc/d/b/a/e/a/cx0;->c:Lc/d/b/a/e/a/dt1;

    .line 2
    new-instance v3, Lc/d/b/a/e/a/vs1;

    invoke-direct {v3, v1, v2}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v1, v3, v0}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method
