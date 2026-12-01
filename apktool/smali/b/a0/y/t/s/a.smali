.class public abstract Lb/a0/y/t/s/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/c/a/a/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a0/y/t/s/a$h;,
        Lb/a0/y/t/s/a$f;,
        Lb/a0/y/t/s/a$b;,
        Lb/a0/y/t/s/a$g;,
        Lb/a0/y/t/s/a$c;,
        Lb/a0/y/t/s/a$d;,
        Lb/a0/y/t/s/a$e;,
        Lb/a0/y/t/s/a$i;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/c/a/a/a<",
        "TV;>;"
    }
.end annotation


# static fields
.field public static final e:Z

.field public static final f:Ljava/util/logging/Logger;

.field public static final g:Lb/a0/y/t/s/a$b;

.field public static final h:Ljava/lang/Object;


# instance fields
.field public volatile b:Ljava/lang/Object;

.field public volatile c:Lb/a0/y/t/s/a$e;

.field public volatile d:Lb/a0/y/t/s/a$i;


# direct methods
.method public static constructor <clinit>()V
    .locals 8

    const-class v0, Lb/a0/y/t/s/a$i;

    const-string v1, "guava.concurrent.generate_cancellation_cause"

    const-string v2, "false"

    invoke-static {v1, v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v1

    sput-boolean v1, Lb/a0/y/t/s/a;->e:Z

    const-class v1, Lb/a0/y/t/s/a;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v1

    sput-object v1, Lb/a0/y/t/s/a;->f:Ljava/util/logging/Logger;

    :try_start_0
    new-instance v1, Lb/a0/y/t/s/a$f;

    const-class v2, Ljava/lang/Thread;

    const-string v3, "a"

    invoke-static {v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v3

    const-string v2, "b"

    invoke-static {v0, v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v4

    const-class v2, Lb/a0/y/t/s/a;

    const-string v5, "d"

    invoke-static {v2, v0, v5}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v5

    const-class v0, Lb/a0/y/t/s/a;

    const-class v2, Lb/a0/y/t/s/a$e;

    const-string v6, "c"

    invoke-static {v0, v2, v6}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v6

    const-class v0, Lb/a0/y/t/s/a;

    const-class v2, Ljava/lang/Object;

    const-string v7, "b"

    invoke-static {v0, v2, v7}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v7

    move-object v2, v1

    invoke-direct/range {v2 .. v7}, Lb/a0/y/t/s/a$f;-><init>(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v1, Lb/a0/y/t/s/a$h;

    invoke-direct {v1}, Lb/a0/y/t/s/a$h;-><init>()V

    :goto_0
    sput-object v1, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    const-class v1, Ljava/util/concurrent/locks/LockSupport;

    if-eqz v0, :cond_0

    sget-object v1, Lb/a0/y/t/s/a;->f:Ljava/util/logging/Logger;

    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    const-string v3, "SafeAtomicHelper is broken!"

    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lb/a0/y/t/s/a;->h:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static c(Lb/a0/y/t/s/a;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/a0/y/t/s/a<",
            "*>;)V"
        }
    .end annotation

    const/4 v0, 0x0

    move-object v1, v0

    .line 1
    :cond_0
    :goto_0
    iget-object v2, p0, Lb/a0/y/t/s/a;->d:Lb/a0/y/t/s/a$i;

    sget-object v3, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    sget-object v4, Lb/a0/y/t/s/a$i;->c:Lb/a0/y/t/s/a$i;

    invoke-virtual {v3, p0, v2, v4}, Lb/a0/y/t/s/a$b;->c(Lb/a0/y/t/s/a;Lb/a0/y/t/s/a$i;Lb/a0/y/t/s/a$i;)Z

    move-result v3

    if-eqz v3, :cond_0

    :goto_1
    if-eqz v2, :cond_2

    .line 2
    iget-object v3, v2, Lb/a0/y/t/s/a$i;->a:Ljava/lang/Thread;

    if-eqz v3, :cond_1

    iput-object v0, v2, Lb/a0/y/t/s/a$i;->a:Ljava/lang/Thread;

    invoke-static {v3}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    .line 3
    :cond_1
    iget-object v2, v2, Lb/a0/y/t/s/a$i;->b:Lb/a0/y/t/s/a$i;

    goto :goto_1

    .line 4
    :cond_2
    iget-object v2, p0, Lb/a0/y/t/s/a;->c:Lb/a0/y/t/s/a$e;

    sget-object v3, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    sget-object v4, Lb/a0/y/t/s/a$e;->d:Lb/a0/y/t/s/a$e;

    invoke-virtual {v3, p0, v2, v4}, Lb/a0/y/t/s/a$b;->a(Lb/a0/y/t/s/a;Lb/a0/y/t/s/a$e;Lb/a0/y/t/s/a$e;)Z

    move-result v3

    if-eqz v3, :cond_2

    :goto_2
    move-object p0, v1

    move-object v1, v2

    if-eqz v1, :cond_3

    iget-object v2, v1, Lb/a0/y/t/s/a$e;->c:Lb/a0/y/t/s/a$e;

    iput-object p0, v1, Lb/a0/y/t/s/a$e;->c:Lb/a0/y/t/s/a$e;

    goto :goto_2

    :cond_3
    :goto_3
    if-eqz p0, :cond_6

    .line 5
    iget-object v1, p0, Lb/a0/y/t/s/a$e;->c:Lb/a0/y/t/s/a$e;

    iget-object v2, p0, Lb/a0/y/t/s/a$e;->a:Ljava/lang/Runnable;

    instance-of v3, v2, Lb/a0/y/t/s/a$g;

    if-eqz v3, :cond_4

    check-cast v2, Lb/a0/y/t/s/a$g;

    iget-object p0, v2, Lb/a0/y/t/s/a$g;->b:Lb/a0/y/t/s/a;

    iget-object v3, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    if-ne v3, v2, :cond_5

    iget-object v3, v2, Lb/a0/y/t/s/a$g;->c:Lc/d/c/a/a/a;

    invoke-static {v3}, Lb/a0/y/t/s/a;->g(Lc/d/c/a/a/a;)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-virtual {v4, p0, v2, v3}, Lb/a0/y/t/s/a$b;->b(Lb/a0/y/t/s/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_0

    :cond_4
    iget-object p0, p0, Lb/a0/y/t/s/a$e;->b:Ljava/util/concurrent/Executor;

    invoke-static {v2, p0}, Lb/a0/y/t/s/a;->e(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    :cond_5
    move-object p0, v1

    goto :goto_3

    :cond_6
    return-void
.end method

.method public static e(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 5

    :try_start_0
    invoke-interface {p1, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    sget-object v1, Lb/a0/y/t/s/a;->f:Ljava/util/logging/Logger;

    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "RuntimeException while executing runnable "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " with executor "

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, v2, p0, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public static g(Lc/d/c/a/a/a;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/c/a/a/a<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p0, Lb/a0/y/t/s/a;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    check-cast p0, Lb/a0/y/t/s/a;

    iget-object p0, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    instance-of v0, p0, Lb/a0/y/t/s/a$c;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Lb/a0/y/t/s/a$c;

    iget-boolean v2, v0, Lb/a0/y/t/s/a$c;->a:Z

    if-eqz v2, :cond_1

    iget-object p0, v0, Lb/a0/y/t/s/a$c;->b:Ljava/lang/Throwable;

    if-eqz p0, :cond_0

    new-instance p0, Lb/a0/y/t/s/a$c;

    iget-object v0, v0, Lb/a0/y/t/s/a$c;->b:Ljava/lang/Throwable;

    invoke-direct {p0, v1, v0}, Lb/a0/y/t/s/a$c;-><init>(ZLjava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    sget-object p0, Lb/a0/y/t/s/a$c;->d:Lb/a0/y/t/s/a$c;

    :cond_1
    :goto_0
    return-object p0

    :cond_2
    move-object v0, p0

    check-cast v0, Lb/a0/y/t/s/a;

    .line 1
    iget-object v0, v0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    instance-of v0, v0, Lb/a0/y/t/s/a$c;

    .line 2
    sget-boolean v2, Lb/a0/y/t/s/a;->e:Z

    xor-int/lit8 v2, v2, 0x1

    and-int/2addr v2, v0

    if-eqz v2, :cond_3

    sget-object p0, Lb/a0/y/t/s/a$c;->d:Lb/a0/y/t/s/a$c;

    return-object p0

    :cond_3
    :try_start_0
    invoke-static {p0}, Lb/a0/y/t/s/a;->h(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_4

    sget-object v2, Lb/a0/y/t/s/a;->h:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    return-object v2

    :catchall_0
    move-exception p0

    new-instance v0, Lb/a0/y/t/s/a$d;

    invoke-direct {v0, p0}, Lb/a0/y/t/s/a$d;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :catch_0
    move-exception v2

    if-nez v0, :cond_5

    new-instance v0, Lb/a0/y/t/s/a$d;

    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "get() threw CancellationException, despite reporting isCancelled() == false: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-direct {v0, v1}, Lb/a0/y/t/s/a$d;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_5
    new-instance p0, Lb/a0/y/t/s/a$c;

    invoke-direct {p0, v1, v2}, Lb/a0/y/t/s/a$c;-><init>(ZLjava/lang/Throwable;)V

    return-object p0

    :catch_1
    move-exception p0

    new-instance v0, Lb/a0/y/t/s/a$d;

    invoke-virtual {p0}, Ljava/util/concurrent/ExecutionException;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    invoke-direct {v0, p0}, Lb/a0/y/t/s/a$d;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static h(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    .locals 2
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
    move-object v1, p0

    check-cast v1, Lb/a0/y/t/s/a;

    :try_start_0
    invoke-virtual {v1}, Lb/a0/y/t/s/a;->get()Ljava/lang/Object;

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

    if-eqz v0, :cond_1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_1
    throw p0

    :catch_0
    const/4 v0, 0x1

    goto :goto_0
.end method


# virtual methods
.method public final a(Ljava/lang/StringBuilder;)V
    .locals 3

    const-string v0, "]"

    :try_start_0
    invoke-static {p0}, Lb/a0/y/t/s/a;->h(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "SUCCESS, result=["

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-ne v1, p0, :cond_0

    const-string v1, "this future"

    goto :goto_0

    .line 1
    :cond_0
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 2
    :goto_0
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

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

    :goto_2
    return-void
.end method

.method public final b(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 4

    .line 1
    sget-object v0, Lb/a0/y/t/s/a$e;->d:Lb/a0/y/t/s/a$e;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v1, p0, Lb/a0/y/t/s/a;->c:Lb/a0/y/t/s/a$e;

    if-eq v1, v0, :cond_2

    new-instance v2, Lb/a0/y/t/s/a$e;

    invoke-direct {v2, p1, p2}, Lb/a0/y/t/s/a$e;-><init>(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    :cond_0
    iput-object v1, v2, Lb/a0/y/t/s/a$e;->c:Lb/a0/y/t/s/a$e;

    sget-object v3, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-virtual {v3, p0, v1, v2}, Lb/a0/y/t/s/a$b;->a(Lb/a0/y/t/s/a;Lb/a0/y/t/s/a$e;Lb/a0/y/t/s/a$e;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    iget-object v1, p0, Lb/a0/y/t/s/a;->c:Lb/a0/y/t/s/a$e;

    if-ne v1, v0, :cond_0

    :cond_2
    invoke-static {p1, p2}, Lb/a0/y/t/s/a;->e(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public final cancel(Z)Z
    .locals 7

    iget-object v0, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    move v3, v1

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    instance-of v4, v0, Lb/a0/y/t/s/a$g;

    or-int/2addr v3, v4

    if-eqz v3, :cond_7

    sget-boolean v3, Lb/a0/y/t/s/a;->e:Z

    if-eqz v3, :cond_1

    new-instance v3, Lb/a0/y/t/s/a$c;

    new-instance v4, Ljava/util/concurrent/CancellationException;

    const-string v5, "Future.cancel() was called."

    invoke-direct {v4, v5}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, p1, v4}, Lb/a0/y/t/s/a$c;-><init>(ZLjava/lang/Throwable;)V

    goto :goto_1

    :cond_1
    if-eqz p1, :cond_2

    sget-object v3, Lb/a0/y/t/s/a$c;->c:Lb/a0/y/t/s/a$c;

    goto :goto_1

    :cond_2
    sget-object v3, Lb/a0/y/t/s/a$c;->d:Lb/a0/y/t/s/a$c;

    :goto_1
    move-object v4, p0

    move v5, v2

    :cond_3
    :goto_2
    sget-object v6, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-virtual {v6, v4, v0, v3}, Lb/a0/y/t/s/a$b;->b(Lb/a0/y/t/s/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-static {v4}, Lb/a0/y/t/s/a;->c(Lb/a0/y/t/s/a;)V

    instance-of v4, v0, Lb/a0/y/t/s/a$g;

    if-eqz v4, :cond_8

    check-cast v0, Lb/a0/y/t/s/a$g;

    iget-object v0, v0, Lb/a0/y/t/s/a$g;->c:Lc/d/c/a/a/a;

    instance-of v4, v0, Lb/a0/y/t/s/a;

    if-eqz v4, :cond_5

    move-object v4, v0

    check-cast v4, Lb/a0/y/t/s/a;

    iget-object v0, v4, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    if-nez v0, :cond_4

    move v5, v1

    goto :goto_3

    :cond_4
    move v5, v2

    :goto_3
    instance-of v6, v0, Lb/a0/y/t/s/a$g;

    or-int/2addr v5, v6

    if-eqz v5, :cond_8

    move v5, v1

    goto :goto_2

    :cond_5
    check-cast v0, Lb/a0/y/t/s/a;

    invoke-virtual {v0, p1}, Lb/a0/y/t/s/a;->cancel(Z)Z

    goto :goto_4

    :cond_6
    iget-object v0, v4, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    instance-of v6, v0, Lb/a0/y/t/s/a$g;

    if-nez v6, :cond_3

    move v1, v5

    goto :goto_4

    :cond_7
    move v1, v2

    :cond_8
    :goto_4
    return v1
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    instance-of v0, p1, Lb/a0/y/t/s/a$c;

    if-nez v0, :cond_2

    instance-of v0, p1, Lb/a0/y/t/s/a$d;

    if-nez v0, :cond_1

    sget-object v0, Lb/a0/y/t/s/a;->h:Ljava/lang/Object;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    return-object p1

    :cond_1
    new-instance v0, Ljava/util/concurrent/ExecutionException;

    check-cast p1, Lb/a0/y/t/s/a$d;

    iget-object p1, p1, Lb/a0/y/t/s/a$d;->a:Ljava/lang/Throwable;

    invoke-direct {v0, p1}, Ljava/util/concurrent/ExecutionException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_2
    check-cast p1, Lb/a0/y/t/s/a$c;

    iget-object p1, p1, Lb/a0/y/t/s/a$c;->b:Ljava/lang/Throwable;

    .line 1
    new-instance v0, Ljava/util/concurrent/CancellationException;

    const-string v1, "Task was cancelled."

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CancellationException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 2
    throw v0
.end method

.method public final get()Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    sget-object v0, Lb/a0/y/t/s/a$i;->c:Lb/a0/y/t/s/a$i;

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v1

    if-nez v1, :cond_8

    iget-object v1, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    move v4, v3

    goto :goto_0

    :cond_0
    move v4, v2

    :goto_0
    instance-of v5, v1, Lb/a0/y/t/s/a$g;

    xor-int/2addr v5, v3

    and-int/2addr v4, v5

    if-eqz v4, :cond_1

    invoke-virtual {p0, v1}, Lb/a0/y/t/s/a;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_1
    iget-object v1, p0, Lb/a0/y/t/s/a;->d:Lb/a0/y/t/s/a$i;

    if-eq v1, v0, :cond_7

    new-instance v4, Lb/a0/y/t/s/a$i;

    invoke-direct {v4}, Lb/a0/y/t/s/a$i;-><init>()V

    .line 1
    :cond_2
    sget-object v5, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-virtual {v5, v4, v1}, Lb/a0/y/t/s/a$b;->d(Lb/a0/y/t/s/a$i;Lb/a0/y/t/s/a$i;)V

    .line 2
    invoke-virtual {v5, p0, v1, v4}, Lb/a0/y/t/s/a$b;->c(Lb/a0/y/t/s/a;Lb/a0/y/t/s/a$i;Lb/a0/y/t/s/a$i;)Z

    move-result v1

    if-eqz v1, :cond_6

    :cond_3
    invoke-static {p0}, Ljava/util/concurrent/locks/LockSupport;->park(Ljava/lang/Object;)V

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    if-eqz v0, :cond_4

    move v1, v3

    goto :goto_1

    :cond_4
    move v1, v2

    :goto_1
    instance-of v5, v0, Lb/a0/y/t/s/a$g;

    xor-int/2addr v5, v3

    and-int/2addr v1, v5

    if-eqz v1, :cond_3

    invoke-virtual {p0, v0}, Lb/a0/y/t/s/a;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_5
    invoke-virtual {p0, v4}, Lb/a0/y/t/s/a;->j(Lb/a0/y/t/s/a$i;)V

    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    throw v0

    :cond_6
    iget-object v1, p0, Lb/a0/y/t/s/a;->d:Lb/a0/y/t/s/a$i;

    if-ne v1, v0, :cond_2

    :cond_7
    iget-object v0, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    invoke-virtual {p0, v0}, Lb/a0/y/t/s/a;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_8
    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    throw v0
.end method

.method public final get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TV;"
        }
    .end annotation

    move-object/from16 v0, p0

    sget-object v1, Lb/a0/y/t/s/a$i;->c:Lb/a0/y/t/s/a$i;

    move-wide/from16 v2, p1

    move-object/from16 v4, p3

    invoke-virtual {v4, v2, v3}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v5

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v7

    if-nez v7, :cond_16

    iget-object v7, v0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    const/4 v8, 0x1

    if-eqz v7, :cond_0

    move v9, v8

    goto :goto_0

    :cond_0
    const/4 v9, 0x0

    :goto_0
    instance-of v10, v7, Lb/a0/y/t/s/a$g;

    xor-int/2addr v10, v8

    and-int/2addr v9, v10

    if-eqz v9, :cond_1

    invoke-virtual {v0, v7}, Lb/a0/y/t/s/a;->f(Ljava/lang/Object;)Ljava/lang/Object;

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

    iget-object v7, v0, Lb/a0/y/t/s/a;->d:Lb/a0/y/t/s/a$i;

    if-eq v7, v1, :cond_9

    new-instance v9, Lb/a0/y/t/s/a$i;

    invoke-direct {v9}, Lb/a0/y/t/s/a$i;-><init>()V

    .line 3
    :cond_3
    sget-object v10, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-virtual {v10, v9, v7}, Lb/a0/y/t/s/a$b;->d(Lb/a0/y/t/s/a$i;Lb/a0/y/t/s/a$i;)V

    .line 4
    invoke-virtual {v10, v0, v7, v9}, Lb/a0/y/t/s/a$b;->c(Lb/a0/y/t/s/a;Lb/a0/y/t/s/a$i;Lb/a0/y/t/s/a$i;)Z

    move-result v7

    if-eqz v7, :cond_8

    :cond_4
    invoke-static {v0, v5, v6}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(Ljava/lang/Object;J)V

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v1

    if-nez v1, :cond_7

    iget-object v1, v0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    if-eqz v1, :cond_5

    move v5, v8

    goto :goto_2

    :cond_5
    const/4 v5, 0x0

    :goto_2
    instance-of v6, v1, Lb/a0/y/t/s/a$g;

    xor-int/2addr v6, v8

    and-int/2addr v5, v6

    if-eqz v5, :cond_6

    invoke-virtual {v0, v1}, Lb/a0/y/t/s/a;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_6
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v5

    sub-long v5, v11, v5

    cmp-long v1, v5, v13

    if-gez v1, :cond_4

    invoke-virtual {v0, v9}, Lb/a0/y/t/s/a;->j(Lb/a0/y/t/s/a$i;)V

    move-object v7, v0

    move-object v15, v7

    move-object v1, v4

    goto :goto_5

    :cond_7
    invoke-virtual {v0, v9}, Lb/a0/y/t/s/a;->j(Lb/a0/y/t/s/a$i;)V

    new-instance v1, Ljava/lang/InterruptedException;

    invoke-direct {v1}, Ljava/lang/InterruptedException;-><init>()V

    throw v1

    :cond_8
    iget-object v7, v0, Lb/a0/y/t/s/a;->d:Lb/a0/y/t/s/a$i;

    if-ne v7, v1, :cond_3

    :cond_9
    iget-object v1, v0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lb/a0/y/t/s/a;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_a
    move-object v7, v0

    move-object v15, v7

    move-object v1, v4

    :goto_3
    cmp-long v9, v5, v9

    if-lez v9, :cond_e

    iget-object v5, v15, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    if-eqz v5, :cond_b

    move v6, v8

    goto :goto_4

    :cond_b
    const/4 v6, 0x0

    :goto_4
    instance-of v9, v5, Lb/a0/y/t/s/a$g;

    xor-int/2addr v9, v8

    and-int/2addr v6, v9

    if-eqz v6, :cond_c

    invoke-virtual {v15, v5}, Lb/a0/y/t/s/a;->f(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {v7}, Lb/a0/y/t/s/a;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4}, Ljava/util/concurrent/TimeUnit;->toString()Ljava/lang/String;

    move-result-object v10

    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v10, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v10

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "Waited "

    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/util/concurrent/TimeUnit;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    add-long v11, v5, v13

    const-wide/16 v15, 0x0

    cmp-long v4, v11, v15

    if-gez v4, :cond_14

    const-string v4, " (plus "

    invoke-static {v3, v4}, Lc/a/a/a/a;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    neg-long v4, v5

    sget-object v6, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v1, v4, v5, v6}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v11

    invoke-virtual {v1, v11, v12}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v15

    sub-long/2addr v4, v15

    const-wide/16 v15, 0x0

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

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    if-eqz v8, :cond_11

    const-string v3, ","

    invoke-static {v1, v3}, Lc/a/a/a/a;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_11
    invoke-static {v1, v2}, Lc/a/a/a/a;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_12
    if-eqz v8, :cond_13

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, " nanoseconds "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_13
    const-string v1, "delay)"

    invoke-static {v3, v1}, Lc/a/a/a/a;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_14
    invoke-virtual {v7}, Lb/a0/y/t/s/a;->isDone()Z

    move-result v1

    if-eqz v1, :cond_15

    new-instance v1, Ljava/util/concurrent/TimeoutException;

    const-string v2, " but future completed as timeout expired"

    invoke-static {v3, v2}, Lc/a/a/a/a;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_15
    new-instance v1, Ljava/util/concurrent/TimeoutException;

    const-string v2, " for "

    invoke-static {v3, v2, v9}, Lc/a/a/a/a;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_16
    new-instance v1, Ljava/lang/InterruptedException;

    invoke-direct {v1}, Ljava/lang/InterruptedException;-><init>()V

    throw v1
.end method

.method public i()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    instance-of v1, v0, Lb/a0/y/t/s/a$g;

    if-eqz v1, :cond_1

    const-string v1, "setFuture=["

    invoke-static {v1}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    check-cast v0, Lb/a0/y/t/s/a$g;

    iget-object v0, v0, Lb/a0/y/t/s/a$g;->c:Lc/d/c/a/a/a;

    if-ne v0, p0, :cond_0

    const-string v0, "this future"

    goto :goto_0

    .line 1
    :cond_0
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :goto_0
    const-string v2, "]"

    .line 2
    invoke-static {v1, v0, v2}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    instance-of v0, p0, Ljava/util/concurrent/ScheduledFuture;

    if-eqz v0, :cond_2

    const-string v0, "remaining delay=["

    invoke-static {v0}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object v1, p0

    check-cast v1, Ljava/util/concurrent/ScheduledFuture;

    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-interface {v1, v2}, Ljava/util/concurrent/ScheduledFuture;->getDelay(Ljava/util/concurrent/TimeUnit;)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, " ms]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public final isCancelled()Z
    .locals 1

    iget-object v0, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    instance-of v0, v0, Lb/a0/y/t/s/a$c;

    return v0
.end method

.method public final isDone()Z
    .locals 3

    iget-object v0, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    instance-of v0, v0, Lb/a0/y/t/s/a$g;

    xor-int/2addr v0, v1

    and-int/2addr v0, v2

    return v0
.end method

.method public final j(Lb/a0/y/t/s/a$i;)V
    .locals 4

    const/4 v0, 0x0

    iput-object v0, p1, Lb/a0/y/t/s/a$i;->a:Ljava/lang/Thread;

    :goto_0
    iget-object p1, p0, Lb/a0/y/t/s/a;->d:Lb/a0/y/t/s/a$i;

    sget-object v1, Lb/a0/y/t/s/a$i;->c:Lb/a0/y/t/s/a$i;

    if-ne p1, v1, :cond_0

    return-void

    :cond_0
    move-object v1, v0

    :goto_1
    if-eqz p1, :cond_4

    iget-object v2, p1, Lb/a0/y/t/s/a$i;->b:Lb/a0/y/t/s/a$i;

    iget-object v3, p1, Lb/a0/y/t/s/a$i;->a:Ljava/lang/Thread;

    if-eqz v3, :cond_1

    move-object v1, p1

    goto :goto_2

    :cond_1
    if-eqz v1, :cond_2

    iput-object v2, v1, Lb/a0/y/t/s/a$i;->b:Lb/a0/y/t/s/a$i;

    iget-object p1, v1, Lb/a0/y/t/s/a$i;->a:Ljava/lang/Thread;

    if-nez p1, :cond_3

    goto :goto_0

    :cond_2
    sget-object v3, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-virtual {v3, p0, p1, v2}, Lb/a0/y/t/s/a$b;->c(Lb/a0/y/t/s/a;Lb/a0/y/t/s/a$i;Lb/a0/y/t/s/a$i;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    :goto_2
    move-object p1, v2

    goto :goto_1

    :cond_4
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "[status="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1
    iget-object v1, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    instance-of v1, v1, Lb/a0/y/t/s/a$c;

    const-string v2, "]"

    if-eqz v1, :cond_0

    const-string v1, "CANCELLED"

    goto :goto_2

    .line 2
    :cond_0
    invoke-virtual {p0}, Lb/a0/y/t/s/a;->isDone()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    :try_start_0
    invoke-virtual {p0}, Lb/a0/y/t/s/a;->i()Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    const-string v3, "Exception thrown from implementation: "

    invoke-static {v3}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2

    const-string v3, "PENDING, info=["

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_3

    :cond_2
    invoke-virtual {p0}, Lb/a0/y/t/s/a;->isDone()Z

    move-result v1

    if-eqz v1, :cond_3

    :goto_1
    invoke-virtual {p0, v0}, Lb/a0/y/t/s/a;->a(Ljava/lang/StringBuilder;)V

    goto :goto_3

    :cond_3
    const-string v1, "PENDING"

    :goto_2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_3
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
