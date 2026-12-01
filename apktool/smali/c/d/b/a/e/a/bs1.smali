.class public abstract Lc/d/b/a/e/a/bs1;
.super Lc/d/b/a/e/a/gs1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<InputT:",
        "Ljava/lang/Object;",
        "OutputT:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/gs1<",
        "TOutputT;>;"
    }
.end annotation


# static fields
.field public static final p:Ljava/util/logging/Logger;


# instance fields
.field public m:Lc/d/b/a/e/a/hq1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/hq1<",
            "+",
            "Lc/d/b/a/e/a/ct1<",
            "+TInputT;>;>;"
        }
    .end annotation

    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation
.end field

.field public final n:Z

.field public final o:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-class v0, Lc/d/b/a/e/a/bs1;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/bs1;->p:Ljava/util/logging/Logger;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/hq1;ZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hq1<",
            "+",
            "Lc/d/b/a/e/a/ct1<",
            "+TInputT;>;>;ZZ)V"
        }
    .end annotation

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/gs1;-><init>(I)V

    iput-object p1, p0, Lc/d/b/a/e/a/bs1;->m:Lc/d/b/a/e/a/hq1;

    iput-boolean p2, p0, Lc/d/b/a/e/a/bs1;->n:Z

    iput-boolean p3, p0, Lc/d/b/a/e/a/bs1;->o:Z

    return-void
.end method

.method public static D(Lc/d/b/a/e/a/bs1;Lc/d/b/a/e/a/hq1;)V
    .locals 3

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lc/d/b/a/e/a/gs1;->k:Lc/d/b/a/e/a/cs1;

    invoke-virtual {v0, p0}, Lc/d/b/a/e/a/cs1;->b(Lc/d/b/a/e/a/gs1;)I

    move-result v0

    if-ltz v0, :cond_3

    if-nez v0, :cond_2

    if-eqz p1, :cond_1

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/hq1;->d()Lc/d/b/a/e/a/cr1;

    move-result-object p1

    const/4 v0, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/concurrent/Future;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->isCancelled()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/bs1;->H(ILjava/util/concurrent/Future;)V

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lc/d/b/a/e/a/gs1;->y()V

    invoke-virtual {p0}, Lc/d/b/a/e/a/bs1;->L()V

    const/4 p1, 0x2

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/bs1;->E(I)V

    :cond_2
    return-void

    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Less than 0 remaining futures"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static G(Ljava/lang/Throwable;)V
    .locals 7

    instance-of v0, p0, Ljava/lang/Error;

    const/4 v1, 0x1

    if-eq v1, v0, :cond_0

    const-string v0, "Got more than one input Future failure. Logging failures after the first"

    goto :goto_0

    :cond_0
    const-string v0, "Input Future failed with Error"

    :goto_0
    move-object v5, v0

    sget-object v1, Lc/d/b/a/e/a/bs1;->p:Ljava/util/logging/Logger;

    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    const-string v3, "com.google.common.util.concurrent.AggregateFuture"

    const-string v4, "log"

    move-object v6, p0

    invoke-virtual/range {v1 .. v6}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static I(Ljava/util/Set;Ljava/lang/Throwable;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Throwable;",
            ">;",
            "Ljava/lang/Throwable;",
            ")Z"
        }
    .end annotation

    :goto_0
    if-eqz p1, :cond_1

    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    goto :goto_0

    :cond_1
    const/4 p0, 0x1

    return p0
.end method


# virtual methods
.method public final C(Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->isCancelled()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->a()Ljava/lang/Throwable;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/bs1;->I(Ljava/util/Set;Ljava/lang/Throwable;)Z

    :cond_0
    return-void
.end method

.method public E(I)V
    .locals 0

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/e/a/bs1;->m:Lc/d/b/a/e/a/hq1;

    return-void
.end method

.method public final F(Ljava/lang/Throwable;)V
    .locals 1

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v0, p0, Lc/d/b/a/e/a/bs1;->n:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/ur1;->l(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/gs1;->x()Ljava/util/Set;

    move-result-object v0

    invoke-static {v0, p1}, Lc/d/b/a/e/a/bs1;->I(Ljava/util/Set;Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lc/d/b/a/e/a/bs1;->G(Ljava/lang/Throwable;)V

    return-void

    :cond_1
    :goto_0
    instance-of v0, p1, Ljava/lang/Error;

    if-eqz v0, :cond_2

    invoke-static {p1}, Lc/d/b/a/e/a/bs1;->G(Ljava/lang/Throwable;)V

    :cond_2
    return-void
.end method

.method public final H(ILjava/util/concurrent/Future;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/concurrent/Future<",
            "+TInputT;>;)V"
        }
    .end annotation

    :try_start_0
    invoke-static {p2}, Lc/d/b/a/e/a/hu0;->x(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/bs1;->K(ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/bs1;->F(Ljava/lang/Throwable;)V

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/util/concurrent/ExecutionException;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/bs1;->F(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final J()V
    .locals 6

    sget-object v0, Lc/d/b/a/e/a/ns1;->b:Lc/d/b/a/e/a/ns1;

    iget-object v1, p0, Lc/d/b/a/e/a/bs1;->m:Lc/d/b/a/e/a/hq1;

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/bs1;->L()V

    return-void

    :cond_0
    iget-boolean v1, p0, Lc/d/b/a/e/a/bs1;->n:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/bs1;->m:Lc/d/b/a/e/a/hq1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/hq1;->d()Lc/d/b/a/e/a/cr1;

    move-result-object v1

    const/4 v2, 0x0

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/ct1;

    add-int/lit8 v4, v2, 0x1

    new-instance v5, Lc/d/b/a/e/a/zr1;

    invoke-direct {v5, p0, v3, v2}, Lc/d/b/a/e/a/zr1;-><init>(Lc/d/b/a/e/a/bs1;Lc/d/b/a/e/a/ct1;I)V

    invoke-interface {v3, v5, v0}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    move v2, v4

    goto :goto_0

    :cond_1
    iget-boolean v1, p0, Lc/d/b/a/e/a/bs1;->o:Z

    if-eqz v1, :cond_2

    iget-object v1, p0, Lc/d/b/a/e/a/bs1;->m:Lc/d/b/a/e/a/hq1;

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    new-instance v2, Lc/d/b/a/e/a/as1;

    invoke-direct {v2, p0, v1}, Lc/d/b/a/e/a/as1;-><init>(Lc/d/b/a/e/a/bs1;Lc/d/b/a/e/a/hq1;)V

    iget-object v1, p0, Lc/d/b/a/e/a/bs1;->m:Lc/d/b/a/e/a/hq1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/hq1;->d()Lc/d/b/a/e/a/cr1;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/ct1;

    invoke-interface {v3, v2, v0}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_2

    :cond_3
    return-void
.end method

.method public abstract K(ILjava/lang/Object;)V
    .param p2    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITInputT;)V"
        }
    .end annotation
.end method

.method public abstract L()V
.end method

.method public final g()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/bs1;->m:Lc/d/b/a/e/a/hq1;

    if-eqz v0, :cond_0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x8

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "futures="

    invoke-static {v2, v1, v0}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-super {p0}, Lc/d/b/a/e/a/ur1;->g()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final h()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/bs1;->m:Lc/d/b/a/e/a/hq1;

    const/4 v1, 0x1

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/bs1;->E(I)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->isCancelled()Z

    move-result v2

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    and-int/2addr v1, v2

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->j()Z

    move-result v1

    invoke-virtual {v0}, Lc/d/b/a/e/a/hq1;->d()Lc/d/b/a/e/a/cr1;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/concurrent/Future;

    invoke-interface {v2, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    goto :goto_1

    :cond_1
    return-void
.end method
