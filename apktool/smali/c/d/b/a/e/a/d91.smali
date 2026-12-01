.class public final Lc/d/b/a/e/a/d91;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/e91;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/ScheduledExecutorService;

.field public final c:Ljava/util/concurrent/Executor;

.field public final d:I

.field public final e:Lc/d/b/a/e/a/tl;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/tl;Landroid/content/Context;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/Executor;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/d91;->e:Lc/d/b/a/e/a/tl;

    iput-object p2, p0, Lc/d/b/a/e/a/d91;->a:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/d91;->b:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p4, p0, Lc/d/b/a/e/a/d91;->c:Ljava/util/concurrent/Executor;

    iput p5, p0, Lc/d/b/a/e/a/d91;->d:I

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/e91;",
            ">;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/w2;->A0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/d91;->e:Lc/d/b/a/e/a/tl;

    iget-object v2, p0, Lc/d/b/a/e/a/d91;->a:Landroid/content/Context;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lc/d/b/a/e/a/dn;

    invoke-direct {v0}, Lc/d/b/a/e/a/dn;-><init>()V

    .line 4
    iget-object v3, v1, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 5
    invoke-static {v2}, Lc/d/b/a/e/a/im;->g(Landroid/content/Context;)Z

    move-result v3

    if-eqz v3, :cond_0

    sget-object v3, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    new-instance v4, Lc/d/b/a/e/a/sl;

    invoke-direct {v4, v2, v0}, Lc/d/b/a/e/a/sl;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/dn;)V

    invoke-interface {v3, v4}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    .line 6
    :cond_0
    invoke-static {v0}, Lc/d/b/a/e/a/qs1;->x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;

    move-result-object v0

    sget-object v2, Lc/d/b/a/e/a/b91;->a:Lc/d/b/a/e/a/tp1;

    iget-object v3, p0, Lc/d/b/a/e/a/d91;->c:Ljava/util/concurrent/Executor;

    invoke-static {v0, v2, v3}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    sget-object v2, Lc/d/b/a/e/a/w2;->B0:Lc/d/b/a/e/a/o2;

    .line 7
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v4, p0, Lc/d/b/a/e/a/d91;->b:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/qs1;

    new-instance v1, Lc/d/b/a/e/a/c91;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/c91;-><init>(Lc/d/b/a/e/a/d91;)V

    const-class v2, Ljava/lang/Throwable;

    iget-object v3, p0, Lc/d/b/a/e/a/d91;->c:Ljava/util/concurrent/Executor;

    invoke-static {v0, v2, v1, v3}, Lc/d/b/a/e/a/hu0;->p(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/Exception;

    const-string v1, "Did not ad Ad ID into query param."

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 9
    new-instance v1, Lc/d/b/a/e/a/xs1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    return-object v1
.end method
