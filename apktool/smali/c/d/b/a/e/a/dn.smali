.class public Lc/d/b/a/e/a/dn;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ct1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/ct1<",
        "TT;>;"
    }
.end annotation

.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public final b:Lc/d/b/a/e/a/jt1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/jt1<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Lc/d/b/a/e/a/jt1;

    invoke-direct {v0}, Lc/d/b/a/e/a/jt1;-><init>()V

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/jt1;->k(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Provided SettableFuture with multiple values."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    const-string v2, "SettableFuture"

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/am;->d(Ljava/lang/Throwable;Ljava/lang/String;)V

    :cond_0
    return p1
.end method

.method public final b(Ljava/lang/Throwable;)Z
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/jt1;->l(Ljava/lang/Throwable;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Provided SettableFuture with multiple values."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    const-string v2, "SettableFuture"

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/am;->d(Ljava/lang/Throwable;Ljava/lang/String;)V

    :cond_0
    return p1
.end method

.method public cancel(Z)Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/ur1;->cancel(Z)Z

    move-result p1

    return p1
.end method

.method public final d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public final get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ur1;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0, p1, p2, p3}, Lc/d/b/a/e/a/ur1;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final isCancelled()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ur1;->isCancelled()Z

    move-result v0

    return v0
.end method

.method public final isDone()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v0

    return v0
.end method
