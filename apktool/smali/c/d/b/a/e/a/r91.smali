.class public final Lc/d/b/a/e/a/r91;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/s91;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/am;

.field public final b:Ljava/util/concurrent/ScheduledExecutorService;

.field public final c:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/tl;Landroid/content/Context;Lc/d/b/a/e/a/am;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/Executor;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lc/d/b/a/e/a/r91;->a:Lc/d/b/a/e/a/am;

    iput-object p4, p0, Lc/d/b/a/e/a/r91;->b:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p5, p0, Lc/d/b/a/e/a/r91;->c:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/s91;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/o91;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/o91;-><init>(Lc/d/b/a/e/a/r91;)V

    iget-object v1, p0, Lc/d/b/a/e/a/r91;->c:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/hu0;->n(Lc/d/b/a/e/a/hs1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object v0

    sget-object v1, Lc/d/b/a/e/a/p91;->a:Lc/d/b/a/e/a/tp1;

    iget-object v2, p0, Lc/d/b/a/e/a/r91;->c:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    sget-object v1, Lc/d/b/a/e/a/w2;->B0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v4, p0, Lc/d/b/a/e/a/r91;->b:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/qs1;

    new-instance v1, Lc/d/b/a/e/a/q91;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/q91;-><init>(Lc/d/b/a/e/a/r91;)V

    const-class v2, Ljava/lang/Exception;

    sget-object v3, Lc/d/b/a/e/a/ns1;->b:Lc/d/b/a/e/a/ns1;

    invoke-static {v0, v2, v1, v3}, Lc/d/b/a/e/a/hu0;->p(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
