.class public Lb/a0/y/t/p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Ljava/util/UUID;

.field public final synthetic c:Lb/a0/f;

.field public final synthetic d:Lb/a0/y/t/s/c;

.field public final synthetic e:Lb/a0/y/t/q;


# direct methods
.method public constructor <init>(Lb/a0/y/t/q;Ljava/util/UUID;Lb/a0/f;Lb/a0/y/t/s/c;)V
    .locals 0

    iput-object p1, p0, Lb/a0/y/t/p;->e:Lb/a0/y/t/q;

    iput-object p2, p0, Lb/a0/y/t/p;->b:Ljava/util/UUID;

    iput-object p3, p0, Lb/a0/y/t/p;->c:Lb/a0/f;

    iput-object p4, p0, Lb/a0/y/t/p;->d:Lb/a0/y/t/s/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    iget-object v0, p0, Lb/a0/y/t/p;->b:Ljava/util/UUID;

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v1

    sget-object v2, Lb/a0/y/t/q;->c:Ljava/lang/String;

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    iget-object v4, p0, Lb/a0/y/t/p;->b:Ljava/util/UUID;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    iget-object v4, p0, Lb/a0/y/t/p;->c:Lb/a0/f;

    const/4 v6, 0x1

    aput-object v4, v3, v6

    const-string v4, "Updating progress for %s (%s)"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v4, v5, [Ljava/lang/Throwable;

    invoke-virtual {v1, v2, v3, v4}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v1, p0, Lb/a0/y/t/p;->e:Lb/a0/y/t/q;

    iget-object v1, v1, Lb/a0/y/t/q;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->c()V

    :try_start_0
    iget-object v1, p0, Lb/a0/y/t/p;->e:Lb/a0/y/t/q;

    iget-object v1, v1, Lb/a0/y/t/q;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    check-cast v1, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v1, v0}, Lb/a0/y/s/r;->i(Ljava/lang/String;)Lb/a0/y/s/p;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v1, v1, Lb/a0/y/s/p;->b:Lb/a0/t;

    sget-object v3, Lb/a0/t;->c:Lb/a0/t;

    if-ne v1, v3, :cond_0

    new-instance v1, Lb/a0/y/s/m;

    iget-object v2, p0, Lb/a0/y/t/p;->c:Lb/a0/f;

    invoke-direct {v1, v0, v2}, Lb/a0/y/s/m;-><init>(Ljava/lang/String;Lb/a0/f;)V

    iget-object v0, p0, Lb/a0/y/t/p;->e:Lb/a0/y/t/q;

    iget-object v0, v0, Lb/a0/y/t/q;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->p()Lb/a0/y/s/n;

    move-result-object v0

    check-cast v0, Lb/a0/y/s/o;

    .line 1
    iget-object v2, v0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v2}, Lb/s/f;->b()V

    iget-object v2, v0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v2}, Lb/s/f;->c()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v2, v0, Lb/a0/y/s/o;->b:Lb/s/b;

    invoke-virtual {v2, v1}, Lb/s/b;->e(Ljava/lang/Object;)V

    iget-object v1, v0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->k()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v0, v0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->g()V

    goto :goto_0

    :catchall_0
    move-exception v1

    iget-object v0, v0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->g()V

    throw v1

    .line 2
    :cond_0
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v1

    const-string v3, "Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state."

    new-array v4, v6, [Ljava/lang/Object;

    aput-object v0, v4, v5

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    new-array v3, v5, [Ljava/lang/Throwable;

    invoke-virtual {v1, v2, v0, v3}, Lb/a0/m;->f(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    :goto_0
    iget-object v0, p0, Lb/a0/y/t/p;->d:Lb/a0/y/t/s/c;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lb/a0/y/t/s/c;->k(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb/a0/y/t/p;->e:Lb/a0/y/t/q;

    iget-object v0, v0, Lb/a0/y/t/q;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->k()V

    goto :goto_1

    :cond_1
    const-string v0, "Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    :try_start_4
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v1

    sget-object v2, Lb/a0/y/t/q;->c:Ljava/lang/String;

    const-string v3, "Error updating Worker progress"

    new-array v4, v6, [Ljava/lang/Throwable;

    aput-object v0, v4, v5

    invoke-virtual {v1, v2, v3, v4}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v1, p0, Lb/a0/y/t/p;->d:Lb/a0/y/t/s/c;

    invoke-virtual {v1, v0}, Lb/a0/y/t/s/c;->l(Ljava/lang/Throwable;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :goto_1
    iget-object v0, p0, Lb/a0/y/t/p;->e:Lb/a0/y/t/q;

    iget-object v0, v0, Lb/a0/y/t/q;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->g()V

    return-void

    :catchall_2
    move-exception v0

    iget-object v1, p0, Lb/a0/y/t/p;->e:Lb/a0/y/t/q;

    iget-object v1, v1, Lb/a0/y/t/q;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->g()V

    throw v0
.end method
