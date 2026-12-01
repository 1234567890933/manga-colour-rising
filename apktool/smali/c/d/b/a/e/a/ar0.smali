.class public final Lc/d/b/a/e/a/ar0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/wr0;


# static fields
.field public static final f:Ljava/util/regex/Pattern;


# instance fields
.field public final a:Lc/d/b/a/e/a/aq0;

.field public final b:Lc/d/b/a/e/a/dt1;

.field public final c:Lc/d/b/a/e/a/mg1;

.field public final d:Ljava/util/concurrent/ScheduledExecutorService;

.field public final e:Lc/d/b/a/e/a/yt0;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "Received error HTTP response code: (.*)"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/ar0;->f:Ljava/util/regex/Pattern;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/aq0;Lc/d/b/a/e/a/dt1;Ljava/util/concurrent/ScheduledExecutorService;Lc/d/b/a/e/a/yt0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ar0;->c:Lc/d/b/a/e/a/mg1;

    iput-object p2, p0, Lc/d/b/a/e/a/ar0;->a:Lc/d/b/a/e/a/aq0;

    iput-object p3, p0, Lc/d/b/a/e/a/ar0;->b:Lc/d/b/a/e/a/dt1;

    iput-object p4, p0, Lc/d/b/a/e/a/ar0;->d:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p5, p0, Lc/d/b/a/e/a/ar0;->e:Lc/d/b/a/e/a/yt0;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/xh;)Lc/d/b/a/e/a/ct1;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/xh;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/hg1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/ar0;->a:Lc/d/b/a/e/a/aq0;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p1, Lc/d/b/a/e/a/xh;->e:Ljava/lang/String;

    .line 2
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 3
    invoke-static {v1}, Lc/d/b/a/a/v/b/g1;->d(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/xr0;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/xr0;-><init>(I)V

    .line 4
    new-instance v2, Lc/d/b/a/e/a/xs1;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    goto :goto_0

    .line 5
    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/aq0;->a:Lc/d/b/a/e/a/dt1;

    new-instance v2, Lc/d/b/a/e/a/xp0;

    invoke-direct {v2, v0, p1}, Lc/d/b/a/e/a/xp0;-><init>(Lc/d/b/a/e/a/aq0;Lc/d/b/a/e/a/xh;)V

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    const-class v2, Ljava/util/concurrent/ExecutionException;

    sget-object v3, Lc/d/b/a/e/a/yp0;->a:Lc/d/b/a/e/a/is1;

    iget-object v4, v0, Lc/d/b/a/e/a/aq0;->b:Lc/d/b/a/e/a/dt1;

    invoke-static {v1, v2, v3, v4}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    :goto_0
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v1

    new-instance v3, Lc/d/b/a/e/a/zp0;

    invoke-direct {v3, v0, p1, v1}, Lc/d/b/a/e/a/zp0;-><init>(Lc/d/b/a/e/a/aq0;Lc/d/b/a/e/a/xh;I)V

    const-class p1, Lc/d/b/a/e/a/xr0;

    iget-object v0, v0, Lc/d/b/a/e/a/aq0;->b:Lc/d/b/a/e/a/dt1;

    invoke-static {v2, p1, v3, v0}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    .line 6
    new-instance v0, Lc/d/b/a/e/a/xq0;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/xq0;-><init>(Lc/d/b/a/e/a/ar0;)V

    iget-object v1, p0, Lc/d/b/a/e/a/ar0;->b:Lc/d/b/a/e/a/dt1;

    invoke-static {p1, v0, v1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    sget-object v0, Lc/d/b/a/e/a/w2;->d3:Lc/d/b/a/e/a/o2;

    .line 7
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lc/d/b/a/e/a/w2;->e3:Lc/d/b/a/e/a/o2;

    .line 9
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 10
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-long v0, v0

    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v3, p0, Lc/d/b/a/e/a/ar0;->d:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {p1, v0, v1, v2, v3}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    const-class v0, Ljava/util/concurrent/TimeoutException;

    sget-object v1, Lc/d/b/a/e/a/yq0;->a:Lc/d/b/a/e/a/is1;

    sget-object v2, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {p1, v0, v1, v2}, Lc/d/b/a/e/a/hu0;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/zq0;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/zq0;-><init>(Lc/d/b/a/e/a/ar0;)V

    sget-object v1, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 11
    new-instance v2, Lc/d/b/a/e/a/vs1;

    invoke-direct {v2, p1, v0}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/ur1;

    invoke-virtual {v0, v2, v1}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-object p1
.end method
