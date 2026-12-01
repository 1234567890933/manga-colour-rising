.class public final Lc/d/b/a/e/a/ls1;
.super Lc/d/b/a/e/a/bt1;
.source ""


# instance fields
.field public final e:Ljava/util/concurrent/Executor;

.field public final synthetic f:Lc/d/b/a/e/a/ms1;

.field public final g:Ljava/util/concurrent/Callable;

.field public final synthetic h:Lc/d/b/a/e/a/ms1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ms1;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ls1;->h:Lc/d/b/a/e/a/ms1;

    .line 1
    iput-object p1, p0, Lc/d/b/a/e/a/ls1;->f:Lc/d/b/a/e/a/ms1;

    invoke-direct {p0}, Lc/d/b/a/e/a/bt1;-><init>()V

    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p3, p0, Lc/d/b/a/e/a/ls1;->e:Ljava/util/concurrent/Executor;

    .line 2
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p2, p0, Lc/d/b/a/e/a/ls1;->g:Ljava/util/concurrent/Callable;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ls1;->g:Ljava/util/concurrent/Callable;

    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ls1;->g:Ljava/util/concurrent/Callable;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/ls1;->f:Lc/d/b/a/e/a/ms1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v0

    return v0
.end method

.method public final d(Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/ls1;->f:Lc/d/b/a/e/a/ms1;

    const/4 v1, 0x0

    .line 2
    iput-object v1, v0, Lc/d/b/a/e/a/ms1;->q:Lc/d/b/a/e/a/ls1;

    if-eqz p2, :cond_2

    .line 3
    instance-of p1, p2, Ljava/util/concurrent/ExecutionException;

    if-eqz p1, :cond_0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/ur1;->l(Ljava/lang/Throwable;)Z

    goto :goto_0

    :cond_0
    instance-of p1, p2, Ljava/util/concurrent/CancellationException;

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/ur1;->cancel(Z)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/ur1;->l(Ljava/lang/Throwable;)Z

    goto :goto_0

    .line 4
    :cond_2
    iget-object p2, p0, Lc/d/b/a/e/a/ls1;->h:Lc/d/b/a/e/a/ms1;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/ur1;->k(Ljava/lang/Object;)Z

    :goto_0
    return-void
.end method
