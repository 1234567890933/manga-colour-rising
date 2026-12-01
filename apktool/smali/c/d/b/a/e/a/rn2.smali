.class public final Lc/d/b/a/e/a/rn2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/b$a;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/jn2;

.field public final synthetic b:Lc/d/b/a/e/a/dn;

.field public final synthetic c:Lc/d/b/a/e/a/un2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/un2;Lc/d/b/a/e/a/jn2;Lc/d/b/a/e/a/dn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/rn2;->c:Lc/d/b/a/e/a/un2;

    iput-object p2, p0, Lc/d/b/a/e/a/rn2;->a:Lc/d/b/a/e/a/jn2;

    iput-object p3, p0, Lc/d/b/a/e/a/rn2;->b:Lc/d/b/a/e/a/dn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 0

    return-void
.end method

.method public final c(Landroid/os/Bundle;)V
    .locals 5

    iget-object p1, p0, Lc/d/b/a/e/a/rn2;->c:Lc/d/b/a/e/a/un2;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/un2;->d:Ljava/lang/Object;

    .line 2
    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/rn2;->c:Lc/d/b/a/e/a/un2;

    .line 3
    iget-boolean v1, v0, Lc/d/b/a/e/a/un2;->b:Z

    if-eqz v1, :cond_0

    .line 4
    monitor-exit p1

    return-void

    :cond_0
    const/4 v1, 0x1

    .line 5
    iput-boolean v1, v0, Lc/d/b/a/e/a/un2;->b:Z

    .line 6
    iget-object v0, v0, Lc/d/b/a/e/a/un2;->a:Lc/d/b/a/e/a/in2;

    if-eqz v0, :cond_1

    .line 7
    sget-object v1, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    new-instance v2, Lc/d/b/a/e/a/on2;

    iget-object v3, p0, Lc/d/b/a/e/a/rn2;->a:Lc/d/b/a/e/a/jn2;

    iget-object v4, p0, Lc/d/b/a/e/a/rn2;->b:Lc/d/b/a/e/a/dn;

    invoke-direct {v2, p0, v0, v3, v4}, Lc/d/b/a/e/a/on2;-><init>(Lc/d/b/a/e/a/rn2;Lc/d/b/a/e/a/in2;Lc/d/b/a/e/a/jn2;Lc/d/b/a/e/a/dn;)V

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/dt1;->f(Ljava/lang/Runnable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/rn2;->b:Lc/d/b/a/e/a/dn;

    new-instance v2, Lc/d/b/a/e/a/pn2;

    invoke-direct {v2, v1, v0}, Lc/d/b/a/e/a/pn2;-><init>(Lc/d/b/a/e/a/dn;Ljava/util/concurrent/Future;)V

    sget-object v0, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 8
    iget-object v1, v1, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v1, v2, v0}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 9
    monitor-exit p1

    return-void

    :cond_1
    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
