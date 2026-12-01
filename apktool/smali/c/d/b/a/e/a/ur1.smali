.class public abstract Lc/d/b/a/e/a/ur1;
.super Lc/d/b/a/e/a/rt1;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ct1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/rt1;",
        "Lc/d/b/a/e/a/ct1<",
        "TV;>;"
    }
.end annotation


# static fields
.field public static final e:Z

.field public static final f:Ljava/util/logging/Logger;

.field public static final g:Lc/d/b/a/e/a/jr1;

.field public static final h:Ljava/lang/Object;


# instance fields
.field private volatile b:Ljava/lang/Object;
    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation
.end field

.field private volatile c:Lc/d/b/a/e/a/mr1;
    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation
.end field

.field private volatile d:Lc/d/b/a/e/a/tr1;
    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 10

    const-class v0, Lc/d/b/a/e/a/tr1;

    :try_start_0
    const-string v1, "guava.concurrent.generate_cancellation_cause"

    const-string v2, "false"

    invoke-static {v1, v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v1, 0x0

    :goto_0
    sput-boolean v1, Lc/d/b/a/e/a/ur1;->e:Z

    const-class v1, Lc/d/b/a/e/a/ur1;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v1

    sput-object v1, Lc/d/b/a/e/a/ur1;->f:Ljava/util/logging/Logger;

    const/4 v1, 0x0

    :try_start_1
    new-instance v2, Lc/d/b/a/e/a/sr1;

    invoke-direct {v2}, Lc/d/b/a/e/a/sr1;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v5, v1

    move-object v8, v5

    goto :goto_1

    :catchall_0
    move-exception v2

    :try_start_2
    new-instance v9, Lc/d/b/a/e/a/nr1;

    const-class v3, Ljava/lang/Thread;

    const-string v4, "a"

    invoke-static {v0, v3, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v4

    const-string v3, "b"

    invoke-static {v0, v0, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v5

    const-class v3, Lc/d/b/a/e/a/ur1;

    const-string v6, "d"

    invoke-static {v3, v0, v6}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v6

    const-class v0, Lc/d/b/a/e/a/ur1;

    const-class v3, Lc/d/b/a/e/a/mr1;

    const-string v7, "c"

    invoke-static {v0, v3, v7}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v7

    const-class v0, Lc/d/b/a/e/a/ur1;

    const-class v3, Ljava/lang/Object;

    const-string v8, "b"

    invoke-static {v0, v3, v8}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v8

    move-object v3, v9

    invoke-direct/range {v3 .. v8}, Lc/d/b/a/e/a/nr1;-><init>(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move-object v8, v1

    move-object v5, v2

    move-object v2, v9

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v1, v0

    new-instance v0, Lc/d/b/a/e/a/pr1;

    invoke-direct {v0}, Lc/d/b/a/e/a/pr1;-><init>()V

    move-object v8, v1

    move-object v5, v2

    move-object v2, v0

    :goto_1
    sput-object v2, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    if-eqz v8, :cond_0

    sget-object v6, Lc/d/b/a/e/a/ur1;->f:Ljava/util/logging/Logger;

    sget-object v7, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    const-string v2, "com.google.common.util.concurrent.AbstractFuture"

    const-string v3, "<clinit>"

    const-string v4, "UnsafeAtomicHelper is broken!"

    move-object v0, v6

    move-object v1, v7

    invoke-virtual/range {v0 .. v5}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string v5, "com.google.common.util.concurrent.AbstractFuture"

    const-string v0, "<clinit>"

    const-string v1, "SafeAtomicHelper is broken!"

    move-object v3, v6

    move-object v4, v7

    move-object v6, v0

    move-object v7, v1

    invoke-virtual/range {v3 .. v8}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ur1;->h:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/rt1;-><init>()V

    return-void
.end method

.method public static b(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 6

    :try_start_0
    invoke-interface {p1, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v5

    sget-object v0, Lc/d/b/a/e/a/ur1;->f:Ljava/util/logging/Logger;

    sget-object v1, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x39

    add-int/2addr v2, v3

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "RuntimeException while executing runnable "

    const-string v3, " with executor "

    invoke-static {v4, v2, p0, v3, p1}, Lc/a/a/a/a;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v2, "com.google.common.util.concurrent.AbstractFuture"

    const-string v3, "executeListener"

    invoke-virtual/range {v0 .. v5}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    instance-of v0, p0, Lc/d/b/a/e/a/kr1;

    if-nez v0, :cond_2

    instance-of v0, p0, Lc/d/b/a/e/a/lr1;

    if-nez v0, :cond_1

    sget-object v0, Lc/d/b/a/e/a/ur1;->h:Ljava/lang/Object;

    if-ne p0, v0, :cond_0

    const/4 p0, 0x0

    :cond_0
    return-object p0

    :cond_1
    new-instance v0, Ljava/util/concurrent/ExecutionException;

    check-cast p0, Lc/d/b/a/e/a/lr1;

    iget-object p0, p0, Lc/d/b/a/e/a/lr1;->a:Ljava/lang/Throwable;

    invoke-direct {v0, p0}, Ljava/util/concurrent/ExecutionException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_2
    check-cast p0, Lc/d/b/a/e/a/kr1;

    iget-object p0, p0, Lc/d/b/a/e/a/kr1;->b:Ljava/lang/Throwable;

    new-instance v0, Ljava/util/concurrent/CancellationException;

    const-string v1, "Task was cancelled."

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CancellationException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v0
.end method

.method public static f(Lc/d/b/a/e/a/ct1;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "get() did not throw CancellationException, despite reporting isCancelled() == true: "

    instance-of v1, p0, Lc/d/b/a/e/a/qr1;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    check-cast p0, Lc/d/b/a/e/a/ur1;

    iget-object p0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    instance-of v0, p0, Lc/d/b/a/e/a/kr1;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Lc/d/b/a/e/a/kr1;

    iget-boolean v1, v0, Lc/d/b/a/e/a/kr1;->a:Z

    if-eqz v1, :cond_1

    iget-object p0, v0, Lc/d/b/a/e/a/kr1;->b:Ljava/lang/Throwable;

    if-eqz p0, :cond_0

    new-instance v0, Lc/d/b/a/e/a/kr1;

    invoke-direct {v0, v2, p0}, Lc/d/b/a/e/a/kr1;-><init>(ZLjava/lang/Throwable;)V

    move-object p0, v0

    goto :goto_0

    :cond_0
    sget-object p0, Lc/d/b/a/e/a/kr1;->d:Lc/d/b/a/e/a/kr1;

    :cond_1
    :goto_0
    return-object p0

    :cond_2
    instance-of v1, p0, Lc/d/b/a/e/a/rt1;

    if-eqz v1, :cond_4

    move-object v1, p0

    check-cast v1, Lc/d/b/a/e/a/rt1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/rt1;->a()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_1

    :cond_3
    new-instance p0, Lc/d/b/a/e/a/lr1;

    invoke-direct {p0, v1}, Lc/d/b/a/e/a/lr1;-><init>(Ljava/lang/Throwable;)V

    return-object p0

    :cond_4
    :goto_1
    invoke-interface {p0}, Ljava/util/concurrent/Future;->isCancelled()Z

    move-result v1

    sget-boolean v3, Lc/d/b/a/e/a/ur1;->e:Z

    xor-int/lit8 v3, v3, 0x1

    and-int/2addr v3, v1

    if-eqz v3, :cond_5

    sget-object p0, Lc/d/b/a/e/a/kr1;->d:Lc/d/b/a/e/a/kr1;

    return-object p0

    :cond_5
    :try_start_0
    invoke-static {p0}, Lc/d/b/a/e/a/ur1;->u(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v1, :cond_6

    new-instance v3, Lc/d/b/a/e/a/kr1;

    new-instance v4, Ljava/lang/IllegalArgumentException;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v6

    add-int/lit8 v6, v6, 0x54

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, v2, v4}, Lc/d/b/a/e/a/kr1;-><init>(ZLjava/lang/Throwable;)V

    return-object v3

    :cond_6
    if-nez v3, :cond_7

    sget-object v3, Lc/d/b/a/e/a/ur1;->h:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_7
    return-object v3

    :catchall_0
    move-exception p0

    new-instance v0, Lc/d/b/a/e/a/lr1;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/lr1;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :catch_0
    move-exception v0

    if-nez v1, :cond_8

    new-instance v1, Lc/d/b/a/e/a/lr1;

    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x4d

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v3, "get() threw CancellationException, despite reporting isCancelled() == false: "

    invoke-static {v4, v3, p0}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/lr1;-><init>(Ljava/lang/Throwable;)V

    return-object v1

    :cond_8
    new-instance p0, Lc/d/b/a/e/a/kr1;

    invoke-direct {p0, v2, v0}, Lc/d/b/a/e/a/kr1;-><init>(ZLjava/lang/Throwable;)V

    return-object p0

    :catch_1
    move-exception v3

    if-eqz v1, :cond_9

    new-instance v1, Lc/d/b/a/e/a/kr1;

    new-instance v4, Ljava/lang/IllegalArgumentException;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    new-instance v6, Ljava/lang/StringBuilder;

    add-int/lit8 v5, v5, 0x54

    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-static {v6, v0, p0}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v4, p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-direct {v1, v2, v4}, Lc/d/b/a/e/a/kr1;-><init>(ZLjava/lang/Throwable;)V

    return-object v1

    :cond_9
    new-instance p0, Lc/d/b/a/e/a/lr1;

    invoke-virtual {v3}, Ljava/util/concurrent/ExecutionException;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/lr1;-><init>(Ljava/lang/Throwable;)V

    return-object p0
.end method

.method public static synthetic o(Lc/d/b/a/e/a/ur1;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    return-object p0
.end method

.method public static synthetic p(Lc/d/b/a/e/a/ur1;)Lc/d/b/a/e/a/tr1;
    .locals 0

    iget-object p0, p0, Lc/d/b/a/e/a/ur1;->d:Lc/d/b/a/e/a/tr1;

    return-object p0
.end method

.method public static synthetic q(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/tr1;)Lc/d/b/a/e/a/tr1;
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ur1;->d:Lc/d/b/a/e/a/tr1;

    return-object p1
.end method

.method public static synthetic r(Lc/d/b/a/e/a/ur1;)Lc/d/b/a/e/a/mr1;
    .locals 0

    iget-object p0, p0, Lc/d/b/a/e/a/ur1;->c:Lc/d/b/a/e/a/mr1;

    return-object p0
.end method

.method public static synthetic s(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/mr1;)Lc/d/b/a/e/a/mr1;
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ur1;->c:Lc/d/b/a/e/a/mr1;

    return-object p1
.end method

.method public static synthetic t(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    return-object p1
.end method

.method public static u(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "TV;>;)TV;"
        }
    .end annotation

    const/4 v0, 0x0

    :goto_0
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_0
    return-object p0

    :catchall_0
    move-exception p0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :goto_1
    throw p0

    :catch_0
    const/4 v0, 0x1

    goto :goto_0
.end method

.method public static v(Lc/d/b/a/e/a/ur1;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ur1<",
            "*>;)V"
        }
    .end annotation

    const/4 v0, 0x0

    move-object v1, v0

    :cond_0
    :goto_0
    iget-object v2, p0, Lc/d/b/a/e/a/ur1;->d:Lc/d/b/a/e/a/tr1;

    sget-object v3, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    sget-object v4, Lc/d/b/a/e/a/tr1;->c:Lc/d/b/a/e/a/tr1;

    invoke-virtual {v3, p0, v2, v4}, Lc/d/b/a/e/a/jr1;->c(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/tr1;Lc/d/b/a/e/a/tr1;)Z

    move-result v3

    if-eqz v3, :cond_0

    :goto_1
    if-eqz v2, :cond_2

    iget-object v3, v2, Lc/d/b/a/e/a/tr1;->a:Ljava/lang/Thread;

    if-eqz v3, :cond_1

    iput-object v0, v2, Lc/d/b/a/e/a/tr1;->a:Ljava/lang/Thread;

    invoke-static {v3}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    :cond_1
    iget-object v2, v2, Lc/d/b/a/e/a/tr1;->b:Lc/d/b/a/e/a/tr1;

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->h()V

    :cond_3
    iget-object v2, p0, Lc/d/b/a/e/a/ur1;->c:Lc/d/b/a/e/a/mr1;

    sget-object v3, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    sget-object v4, Lc/d/b/a/e/a/mr1;->d:Lc/d/b/a/e/a/mr1;

    invoke-virtual {v3, p0, v2, v4}, Lc/d/b/a/e/a/jr1;->d(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/mr1;Lc/d/b/a/e/a/mr1;)Z

    move-result v3

    if-eqz v3, :cond_3

    :goto_2
    move-object p0, v1

    move-object v1, v2

    if-eqz v1, :cond_4

    iget-object v2, v1, Lc/d/b/a/e/a/mr1;->c:Lc/d/b/a/e/a/mr1;

    iput-object p0, v1, Lc/d/b/a/e/a/mr1;->c:Lc/d/b/a/e/a/mr1;

    goto :goto_2

    :cond_4
    :goto_3
    if-eqz p0, :cond_7

    iget-object v1, p0, Lc/d/b/a/e/a/mr1;->c:Lc/d/b/a/e/a/mr1;

    iget-object v2, p0, Lc/d/b/a/e/a/mr1;->a:Ljava/lang/Runnable;

    instance-of v3, v2, Lc/d/b/a/e/a/or1;

    if-eqz v3, :cond_5

    check-cast v2, Lc/d/b/a/e/a/or1;

    iget-object p0, v2, Lc/d/b/a/e/a/or1;->b:Lc/d/b/a/e/a/ur1;

    iget-object v3, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    if-ne v3, v2, :cond_6

    iget-object v3, v2, Lc/d/b/a/e/a/or1;->c:Lc/d/b/a/e/a/ct1;

    invoke-static {v3}, Lc/d/b/a/e/a/ur1;->f(Lc/d/b/a/e/a/ct1;)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    invoke-virtual {v4, p0, v2, v3}, Lc/d/b/a/e/a/jr1;->e(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    goto :goto_0

    :cond_5
    iget-object p0, p0, Lc/d/b/a/e/a/mr1;->b:Ljava/util/concurrent/Executor;

    invoke-static {v2, p0}, Lc/d/b/a/e/a/ur1;->b(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    :cond_6
    move-object p0, v1

    goto :goto_3

    :cond_7
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Throwable;
    .locals 2
    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation

    instance-of v0, p0, Lc/d/b/a/e/a/qr1;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    instance-of v1, v0, Lc/d/b/a/e/a/lr1;

    if-eqz v1, :cond_0

    check-cast v0, Lc/d/b/a/e/a/lr1;

    iget-object v0, v0, Lc/d/b/a/e/a/lr1;->a:Ljava/lang/Throwable;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public cancel(Z)Z
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    move v3, v1

    :goto_0
    instance-of v4, v0, Lc/d/b/a/e/a/or1;

    or-int/2addr v3, v4

    if-eqz v3, :cond_9

    sget-boolean v3, Lc/d/b/a/e/a/ur1;->e:Z

    if-eqz v3, :cond_1

    new-instance v3, Lc/d/b/a/e/a/kr1;

    new-instance v4, Ljava/util/concurrent/CancellationException;

    const-string v5, "Future.cancel() was called."

    invoke-direct {v4, v5}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, p1, v4}, Lc/d/b/a/e/a/kr1;-><init>(ZLjava/lang/Throwable;)V

    goto :goto_1

    :cond_1
    if-eqz p1, :cond_2

    sget-object v3, Lc/d/b/a/e/a/kr1;->c:Lc/d/b/a/e/a/kr1;

    goto :goto_1

    :cond_2
    sget-object v3, Lc/d/b/a/e/a/kr1;->d:Lc/d/b/a/e/a/kr1;

    :goto_1
    move-object v4, p0

    move v5, v1

    :cond_3
    :goto_2
    sget-object v6, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    invoke-virtual {v6, v4, v0, v3}, Lc/d/b/a/e/a/jr1;->e(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    if-eqz p1, :cond_4

    invoke-virtual {v4}, Lc/d/b/a/e/a/ur1;->i()V

    :cond_4
    invoke-static {v4}, Lc/d/b/a/e/a/ur1;->v(Lc/d/b/a/e/a/ur1;)V

    instance-of v4, v0, Lc/d/b/a/e/a/or1;

    if-eqz v4, :cond_7

    check-cast v0, Lc/d/b/a/e/a/or1;

    iget-object v0, v0, Lc/d/b/a/e/a/or1;->c:Lc/d/b/a/e/a/ct1;

    instance-of v4, v0, Lc/d/b/a/e/a/qr1;

    if-eqz v4, :cond_6

    move-object v4, v0

    check-cast v4, Lc/d/b/a/e/a/ur1;

    iget-object v0, v4, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    if-nez v0, :cond_5

    move v5, v2

    goto :goto_3

    :cond_5
    move v5, v1

    :goto_3
    instance-of v6, v0, Lc/d/b/a/e/a/or1;

    or-int/2addr v5, v6

    if-eqz v5, :cond_7

    move v5, v2

    goto :goto_2

    :cond_6
    invoke-interface {v0, p1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    :cond_7
    move v1, v2

    goto :goto_4

    :cond_8
    iget-object v0, v4, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    instance-of v6, v0, Lc/d/b/a/e/a/or1;

    if-nez v6, :cond_3

    move v1, v5

    :cond_9
    :goto_4
    return v1
.end method

.method public d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/mr1;->d:Lc/d/b/a/e/a/mr1;

    const-string v1, "Runnable was null."

    invoke-static {p1, v1}, Lc/d/b/a/e/a/wh1;->s0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "Executor was null."

    invoke-static {p2, v1}, Lc/d/b/a/e/a/wh1;->s0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, Lc/d/b/a/e/a/ur1;->c:Lc/d/b/a/e/a/mr1;

    if-eq v1, v0, :cond_2

    new-instance v2, Lc/d/b/a/e/a/mr1;

    invoke-direct {v2, p1, p2}, Lc/d/b/a/e/a/mr1;-><init>(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    :cond_0
    iput-object v1, v2, Lc/d/b/a/e/a/mr1;->c:Lc/d/b/a/e/a/mr1;

    sget-object v3, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    invoke-virtual {v3, p0, v1, v2}, Lc/d/b/a/e/a/jr1;->d(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/mr1;Lc/d/b/a/e/a/mr1;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/ur1;->c:Lc/d/b/a/e/a/mr1;

    if-ne v1, v0, :cond_0

    :cond_2
    invoke-static {p1, p2}, Lc/d/b/a/e/a/ur1;->b(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public final e(Lc/d/b/a/e/a/tr1;)V
    .locals 4

    const/4 v0, 0x0

    iput-object v0, p1, Lc/d/b/a/e/a/tr1;->a:Ljava/lang/Thread;

    :goto_0
    iget-object p1, p0, Lc/d/b/a/e/a/ur1;->d:Lc/d/b/a/e/a/tr1;

    sget-object v1, Lc/d/b/a/e/a/tr1;->c:Lc/d/b/a/e/a/tr1;

    if-eq p1, v1, :cond_3

    move-object v1, v0

    :goto_1
    if-eqz p1, :cond_3

    iget-object v2, p1, Lc/d/b/a/e/a/tr1;->b:Lc/d/b/a/e/a/tr1;

    iget-object v3, p1, Lc/d/b/a/e/a/tr1;->a:Ljava/lang/Thread;

    if-eqz v3, :cond_0

    move-object v1, p1

    goto :goto_2

    :cond_0
    if-eqz v1, :cond_1

    iput-object v2, v1, Lc/d/b/a/e/a/tr1;->b:Lc/d/b/a/e/a/tr1;

    iget-object p1, v1, Lc/d/b/a/e/a/tr1;->a:Ljava/lang/Thread;

    if-nez p1, :cond_2

    goto :goto_0

    :cond_1
    sget-object v3, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    invoke-virtual {v3, p0, p1, v2}, Lc/d/b/a/e/a/jr1;->c(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/tr1;Lc/d/b/a/e/a/tr1;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    :goto_2
    move-object p1, v2

    goto :goto_1

    :cond_3
    return-void
.end method

.method public g()Ljava/lang/String;
    .locals 4
    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation

    instance-of v0, p0, Ljava/util/concurrent/ScheduledFuture;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Ljava/util/concurrent/ScheduledFuture;

    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-interface {v0, v1}, Ljava/util/concurrent/ScheduledFuture;->getDelay(Ljava/util/concurrent/TimeUnit;)J

    move-result-wide v0

    new-instance v2, Ljava/lang/StringBuilder;

    const/16 v3, 0x29

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v3, "remaining delay=["

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " ms]"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public get()Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/tr1;->c:Lc/d/b/a/e/a/tr1;

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v1

    if-nez v1, :cond_8

    iget-object v1, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    move v4, v3

    goto :goto_0

    :cond_0
    move v4, v2

    :goto_0
    instance-of v5, v1, Lc/d/b/a/e/a/or1;

    xor-int/2addr v5, v3

    and-int/2addr v4, v5

    if-eqz v4, :cond_1

    invoke-static {v1}, Lc/d/b/a/e/a/ur1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/ur1;->d:Lc/d/b/a/e/a/tr1;

    if-eq v1, v0, :cond_7

    new-instance v4, Lc/d/b/a/e/a/tr1;

    invoke-direct {v4}, Lc/d/b/a/e/a/tr1;-><init>()V

    :cond_2
    sget-object v5, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    invoke-virtual {v5, v4, v1}, Lc/d/b/a/e/a/jr1;->b(Lc/d/b/a/e/a/tr1;Lc/d/b/a/e/a/tr1;)V

    invoke-virtual {v5, p0, v1, v4}, Lc/d/b/a/e/a/jr1;->c(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/tr1;Lc/d/b/a/e/a/tr1;)Z

    move-result v1

    if-eqz v1, :cond_6

    :cond_3
    invoke-static {p0}, Ljava/util/concurrent/locks/LockSupport;->park(Ljava/lang/Object;)V

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    if-eqz v0, :cond_4

    move v1, v3

    goto :goto_1

    :cond_4
    move v1, v2

    :goto_1
    instance-of v5, v0, Lc/d/b/a/e/a/or1;

    xor-int/2addr v5, v3

    and-int/2addr v1, v5

    if-eqz v1, :cond_3

    invoke-static {v0}, Lc/d/b/a/e/a/ur1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_5
    invoke-virtual {p0, v4}, Lc/d/b/a/e/a/ur1;->e(Lc/d/b/a/e/a/tr1;)V

    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    throw v0

    :cond_6
    iget-object v1, p0, Lc/d/b/a/e/a/ur1;->d:Lc/d/b/a/e/a/tr1;

    if-ne v1, v0, :cond_2

    :cond_7
    iget-object v0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    invoke-static {v0}, Lc/d/b/a/e/a/ur1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_8
    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    throw v0
.end method

.method public get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TV;"
        }
    .end annotation

    move-object/from16 v0, p0

    sget-object v1, Lc/d/b/a/e/a/tr1;->c:Lc/d/b/a/e/a/tr1;

    move-wide/from16 v2, p1

    move-object/from16 v4, p3

    invoke-virtual {v4, v2, v3}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v5

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v7

    if-nez v7, :cond_16

    iget-object v7, v0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    const/4 v8, 0x1

    if-eqz v7, :cond_0

    move v9, v8

    goto :goto_0

    :cond_0
    const/4 v9, 0x0

    :goto_0
    instance-of v10, v7, Lc/d/b/a/e/a/or1;

    xor-int/2addr v10, v8

    and-int/2addr v9, v10

    if-eqz v9, :cond_1

    invoke-static {v7}, Lc/d/b/a/e/a/ur1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_1
    const-wide/16 v9, 0x0

    cmp-long v7, v5, v9

    if-lez v7, :cond_2

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v11

    add-long/2addr v11, v5

    goto :goto_1

    :cond_2
    move-wide v11, v9

    :goto_1
    const-wide/16 v13, 0x3e8

    cmp-long v7, v5, v13

    if-ltz v7, :cond_a

    iget-object v7, v0, Lc/d/b/a/e/a/ur1;->d:Lc/d/b/a/e/a/tr1;

    if-eq v7, v1, :cond_9

    new-instance v9, Lc/d/b/a/e/a/tr1;

    invoke-direct {v9}, Lc/d/b/a/e/a/tr1;-><init>()V

    :cond_3
    sget-object v10, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    invoke-virtual {v10, v9, v7}, Lc/d/b/a/e/a/jr1;->b(Lc/d/b/a/e/a/tr1;Lc/d/b/a/e/a/tr1;)V

    invoke-virtual {v10, v0, v7, v9}, Lc/d/b/a/e/a/jr1;->c(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/tr1;Lc/d/b/a/e/a/tr1;)Z

    move-result v7

    if-eqz v7, :cond_8

    :cond_4
    const-wide v13, 0x1dcd64ffffffffffL    # 3.98785104510193E-165

    invoke-static {v5, v6, v13, v14}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v5

    invoke-static {v0, v5, v6}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(Ljava/lang/Object;J)V

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v1

    if-nez v1, :cond_7

    iget-object v1, v0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    if-eqz v1, :cond_5

    move v5, v8

    goto :goto_2

    :cond_5
    const/4 v5, 0x0

    :goto_2
    instance-of v6, v1, Lc/d/b/a/e/a/or1;

    xor-int/2addr v6, v8

    and-int/2addr v5, v6

    if-eqz v5, :cond_6

    invoke-static {v1}, Lc/d/b/a/e/a/ur1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_6
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v5

    sub-long v5, v11, v5

    const-wide/16 v13, 0x3e8

    cmp-long v1, v5, v13

    if-gez v1, :cond_4

    invoke-virtual {v0, v9}, Lc/d/b/a/e/a/ur1;->e(Lc/d/b/a/e/a/tr1;)V

    move-object v7, v0

    move-object v15, v7

    move-object v1, v4

    goto :goto_5

    :cond_7
    invoke-virtual {v0, v9}, Lc/d/b/a/e/a/ur1;->e(Lc/d/b/a/e/a/tr1;)V

    new-instance v1, Ljava/lang/InterruptedException;

    invoke-direct {v1}, Ljava/lang/InterruptedException;-><init>()V

    throw v1

    :cond_8
    iget-object v7, v0, Lc/d/b/a/e/a/ur1;->d:Lc/d/b/a/e/a/tr1;

    if-ne v7, v1, :cond_3

    :cond_9
    iget-object v1, v0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    invoke-static {v1}, Lc/d/b/a/e/a/ur1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_a
    move-object v7, v0

    move-object v15, v7

    move-object v1, v4

    :goto_3
    cmp-long v9, v5, v9

    if-lez v9, :cond_e

    iget-object v5, v15, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    if-eqz v5, :cond_b

    move v6, v8

    goto :goto_4

    :cond_b
    const/4 v6, 0x0

    :goto_4
    instance-of v9, v5, Lc/d/b/a/e/a/or1;

    xor-int/2addr v9, v8

    and-int/2addr v6, v9

    if-eqz v6, :cond_c

    invoke-static {v5}, Lc/d/b/a/e/a/ur1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_c
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v5

    if-nez v5, :cond_d

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v5

    sub-long v5, v11, v5

    :goto_5
    const-wide/16 v9, 0x0

    goto :goto_3

    :cond_d
    new-instance v1, Ljava/lang/InterruptedException;

    invoke-direct {v1}, Ljava/lang/InterruptedException;-><init>()V

    throw v1

    :cond_e
    invoke-virtual {v7}, Lc/d/b/a/e/a/ur1;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4}, Ljava/util/concurrent/TimeUnit;->toString()Ljava/lang/String;

    move-result-object v10

    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v10, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4}, Ljava/util/concurrent/TimeUnit;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v11

    new-instance v12, Ljava/lang/StringBuilder;

    add-int/lit8 v11, v11, 0x1c

    invoke-direct {v12, v11}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v11, "Waited "

    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    add-long v11, v5, v13

    const-wide/16 v15, 0x0

    cmp-long v4, v11, v15

    if-gez v4, :cond_14

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, " (plus "

    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    neg-long v4, v5

    sget-object v6, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v1, v4, v5, v6}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v11

    invoke-virtual {v1, v11, v12}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v17

    sub-long v4, v4, v17

    cmp-long v1, v11, v15

    if-eqz v1, :cond_10

    cmp-long v6, v4, v13

    if-lez v6, :cond_f

    goto :goto_6

    :cond_f
    const/4 v8, 0x0

    :cond_10
    :goto_6
    if-lez v1, :cond_12

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    new-instance v13, Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x15

    add-int/2addr v3, v6

    invoke-direct {v13, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    if-eqz v8, :cond_11

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v3, ","

    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_11
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_12
    if-eqz v8, :cond_13

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x21

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, " nanoseconds "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_13
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "delay)"

    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_14
    invoke-virtual {v7}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v1

    if-eqz v1, :cond_15

    new-instance v1, Ljava/util/concurrent/TimeoutException;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v3, " but future completed as timeout expired"

    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_15
    new-instance v1, Ljava/util/concurrent/TimeoutException;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x5

    add-int/2addr v2, v4

    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, " for "

    invoke-static {v5, v3, v2, v9}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_16
    new-instance v1, Ljava/lang/InterruptedException;

    invoke-direct {v1}, Ljava/lang/InterruptedException;-><init>()V

    throw v1
.end method

.method public h()V
    .locals 0

    return-void
.end method

.method public i()V
    .locals 0

    return-void
.end method

.method public isCancelled()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    instance-of v0, v0, Lc/d/b/a/e/a/kr1;

    return v0
.end method

.method public isDone()Z
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    instance-of v0, v0, Lc/d/b/a/e/a/or1;

    xor-int/2addr v0, v1

    and-int/2addr v0, v2

    return v0
.end method

.method public final j()Z
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    instance-of v1, v0, Lc/d/b/a/e/a/kr1;

    if-eqz v1, :cond_0

    check-cast v0, Lc/d/b/a/e/a/kr1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/kr1;->a:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public k(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)Z"
        }
    .end annotation

    if-nez p1, :cond_0

    sget-object p1, Lc/d/b/a/e/a/ur1;->h:Ljava/lang/Object;

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1, p1}, Lc/d/b/a/e/a/jr1;->e(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {p0}, Lc/d/b/a/e/a/ur1;->v(Lc/d/b/a/e/a/ur1;)V

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public l(Ljava/lang/Throwable;)Z
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/lr1;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/lr1;-><init>(Ljava/lang/Throwable;)V

    sget-object p1, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    const/4 v1, 0x0

    invoke-virtual {p1, p0, v1, v0}, Lc/d/b/a/e/a/jr1;->e(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {p0}, Lc/d/b/a/e/a/ur1;->v(Lc/d/b/a/e/a/ur1;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final m(Lc/d/b/a/e/a/ct1;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "+TV;>;)Z"
        }
    .end annotation

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    const/4 v1, 0x0

    if-nez v0, :cond_3

    invoke-interface {p1}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-static {p1}, Lc/d/b/a/e/a/ur1;->f(Lc/d/b/a/e/a/ct1;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    invoke-virtual {v0, p0, v3, p1}, Lc/d/b/a/e/a/jr1;->e(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {p0}, Lc/d/b/a/e/a/ur1;->v(Lc/d/b/a/e/a/ur1;)V

    return v2

    :cond_0
    return v1

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/or1;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/or1;-><init>(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/ct1;)V

    sget-object v4, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    invoke-virtual {v4, p0, v3, v0}, Lc/d/b/a/e/a/jr1;->e(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    :try_start_0
    sget-object v1, Lc/d/b/a/e/a/ns1;->b:Lc/d/b/a/e/a/ns1;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    :try_start_1
    new-instance v1, Lc/d/b/a/e/a/lr1;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/lr1;-><init>(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    sget-object v1, Lc/d/b/a/e/a/lr1;->b:Lc/d/b/a/e/a/lr1;

    :goto_0
    sget-object p1, Lc/d/b/a/e/a/ur1;->g:Lc/d/b/a/e/a/jr1;

    invoke-virtual {p1, p0, v0, v1}, Lc/d/b/a/e/a/jr1;->e(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;Ljava/lang/Object;)Z

    :goto_1
    return v2

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    :cond_3
    instance-of v2, v0, Lc/d/b/a/e/a/kr1;

    if-eqz v2, :cond_4

    check-cast v0, Lc/d/b/a/e/a/kr1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/kr1;->a:Z

    invoke-interface {p1, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    :cond_4
    return v1
.end method

.method public final n(Ljava/util/concurrent/Future;)V
    .locals 2
    .param p1    # Ljava/util/concurrent/Future;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Future<",
            "*>;)V"
        }
    .end annotation

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 1
    :goto_0
    iget-object v1, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    instance-of v1, v1, Lc/d/b/a/e/a/kr1;

    and-int/2addr v0, v1

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->j()Z

    move-result v0

    invoke-interface {p1, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    :cond_1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "com.google.common.util.concurrent."

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "[status="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->isCancelled()Z

    move-result v1

    const-string v2, "]"

    if-eqz v1, :cond_1

    const-string v1, "CANCELLED"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_7

    :cond_1
    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ur1;->w(Ljava/lang/StringBuilder;)V

    goto/16 :goto_7

    .line 1
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    const-string v3, "PENDING"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lc/d/b/a/e/a/ur1;->b:Ljava/lang/Object;

    instance-of v4, v3, Lc/d/b/a/e/a/or1;

    const-string v5, "Exception thrown from implementation: "

    if-eqz v4, :cond_4

    const-string v4, ", setFuture=["

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    check-cast v3, Lc/d/b/a/e/a/or1;

    iget-object v3, v3, Lc/d/b/a/e/a/or1;->c:Lc/d/b/a/e/a/ct1;

    if-ne v3, p0, :cond_3

    :try_start_0
    const-string v3, "this future"

    .line 2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_6

    :cond_3
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_6

    :catch_0
    move-exception v3

    goto :goto_1

    :catch_1
    move-exception v3

    :goto_1
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto :goto_6

    .line 3
    :cond_4
    :try_start_1
    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->g()Ljava/lang/String;

    move-result-object v3

    .line 4
    sget v4, Lc/d/b/a/e/a/wp1;->a:I

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v4
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/StackOverflowError; {:try_start_1 .. :try_end_1} :catch_2

    if-eqz v4, :cond_5

    goto :goto_2

    :cond_5
    const/4 v4, 0x0

    goto :goto_3

    :cond_6
    :goto_2
    const/4 v4, 0x1

    :goto_3
    if-eqz v4, :cond_7

    const/4 v3, 0x0

    goto :goto_5

    :catch_2
    move-exception v3

    goto :goto_4

    :catch_3
    move-exception v3

    .line 5
    :goto_4
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    new-instance v6, Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x26

    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-static {v6, v5, v3}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_7
    :goto_5
    if-eqz v3, :cond_8

    const-string v4, ", info=["

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_6
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_8
    invoke-virtual {p0}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    invoke-virtual {v0, v1, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ur1;->w(Ljava/lang/StringBuilder;)V

    .line 6
    :cond_9
    :goto_7
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final w(Ljava/lang/StringBuilder;)V
    .locals 3

    const-string v0, "]"

    :try_start_0
    invoke-static {p0}, Lc/d/b/a/e/a/ur1;->u(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "SUCCESS, result=["

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez v1, :cond_0

    const-string v1, "null"

    goto :goto_0

    :cond_0
    if-ne v1, p0, :cond_1

    const-string v1, "this future"

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "@"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    :goto_0
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v1, "UNKNOWN, cause=["

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " thrown from get()]"

    goto :goto_1

    :catch_1
    const-string v0, "CANCELLED"

    goto :goto_1

    :catch_2
    move-exception v1

    const-string v2, "FAILURE, cause=["

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/util/concurrent/ExecutionException;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :goto_1
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method
