.class public Lb/a0/y/o;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a0/y/o$a;
    }
.end annotation


# static fields
.field public static final u:Ljava/lang/String;


# instance fields
.field public b:Landroid/content/Context;

.field public c:Ljava/lang/String;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb/a0/y/e;",
            ">;"
        }
    .end annotation
.end field

.field public e:Landroidx/work/WorkerParameters$a;

.field public f:Lb/a0/y/s/p;

.field public g:Landroidx/work/ListenableWorker;

.field public h:Lb/a0/y/t/t/a;

.field public i:Landroidx/work/ListenableWorker$a;

.field public j:Lb/a0/c;

.field public k:Lb/a0/y/r/a;

.field public l:Landroidx/work/impl/WorkDatabase;

.field public m:Lb/a0/y/s/q;

.field public n:Lb/a0/y/s/b;

.field public o:Lb/a0/y/s/t;

.field public p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public q:Ljava/lang/String;

.field public r:Lb/a0/y/t/s/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/a0/y/t/s/c<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public s:Lc/d/c/a/a/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/c/a/a/a<",
            "Landroidx/work/ListenableWorker$a;",
            ">;"
        }
    .end annotation
.end field

.field public volatile t:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkerWrapper"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/o;->u:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lb/a0/y/o$a;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Landroidx/work/ListenableWorker$a$a;

    invoke-direct {v0}, Landroidx/work/ListenableWorker$a$a;-><init>()V

    .line 2
    iput-object v0, p0, Lb/a0/y/o;->i:Landroidx/work/ListenableWorker$a;

    .line 3
    new-instance v0, Lb/a0/y/t/s/c;

    invoke-direct {v0}, Lb/a0/y/t/s/c;-><init>()V

    .line 4
    iput-object v0, p0, Lb/a0/y/o;->r:Lb/a0/y/t/s/c;

    const/4 v0, 0x0

    iput-object v0, p0, Lb/a0/y/o;->s:Lc/d/c/a/a/a;

    iget-object v1, p1, Lb/a0/y/o$a;->a:Landroid/content/Context;

    iput-object v1, p0, Lb/a0/y/o;->b:Landroid/content/Context;

    iget-object v1, p1, Lb/a0/y/o$a;->c:Lb/a0/y/t/t/a;

    iput-object v1, p0, Lb/a0/y/o;->h:Lb/a0/y/t/t/a;

    iget-object v1, p1, Lb/a0/y/o$a;->b:Lb/a0/y/r/a;

    iput-object v1, p0, Lb/a0/y/o;->k:Lb/a0/y/r/a;

    iget-object v1, p1, Lb/a0/y/o$a;->f:Ljava/lang/String;

    iput-object v1, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    iget-object v1, p1, Lb/a0/y/o$a;->g:Ljava/util/List;

    iput-object v1, p0, Lb/a0/y/o;->d:Ljava/util/List;

    iget-object v1, p1, Lb/a0/y/o$a;->h:Landroidx/work/WorkerParameters$a;

    iput-object v1, p0, Lb/a0/y/o;->e:Landroidx/work/WorkerParameters$a;

    iput-object v0, p0, Lb/a0/y/o;->g:Landroidx/work/ListenableWorker;

    iget-object v0, p1, Lb/a0/y/o$a;->d:Lb/a0/c;

    iput-object v0, p0, Lb/a0/y/o;->j:Lb/a0/c;

    iget-object p1, p1, Lb/a0/y/o$a;->e:Landroidx/work/impl/WorkDatabase;

    iput-object p1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object p1

    iput-object p1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object p1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->l()Lb/a0/y/s/b;

    move-result-object p1

    iput-object p1, p0, Lb/a0/y/o;->n:Lb/a0/y/s/b;

    iget-object p1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->r()Lb/a0/y/s/t;

    move-result-object p1

    iput-object p1, p0, Lb/a0/y/o;->o:Lb/a0/y/s/t;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/work/ListenableWorker$a;)V
    .locals 9

    instance-of v0, p1, Landroidx/work/ListenableWorker$a$c;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object p1

    sget-object v0, Lb/a0/y/o;->u:Ljava/lang/String;

    new-array v3, v1, [Ljava/lang/Object;

    iget-object v4, p0, Lb/a0/y/o;->q:Ljava/lang/String;

    aput-object v4, v3, v2

    const-string v4, "Worker result SUCCESS for %s"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v4, v2, [Ljava/lang/Throwable;

    invoke-virtual {p1, v0, v3, v4}, Lb/a0/m;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object p1, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    invoke-virtual {p1}, Lb/a0/y/s/p;->c()Z

    move-result p1

    if-eqz p1, :cond_0

    :goto_0
    invoke-virtual {p0}, Lb/a0/y/o;->e()V

    goto/16 :goto_2

    .line 1
    :cond_0
    iget-object p1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {p1}, Lb/s/f;->c()V

    :try_start_0
    iget-object p1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    sget-object v0, Lb/a0/t;->d:Lb/a0/t;

    new-array v3, v1, [Ljava/lang/String;

    iget-object v4, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    aput-object v4, v3, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast p1, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {p1, v0, v3}, Lb/a0/y/s/r;->p(Lb/a0/t;[Ljava/lang/String;)I

    iget-object p1, p0, Lb/a0/y/o;->i:Landroidx/work/ListenableWorker$a;

    check-cast p1, Landroidx/work/ListenableWorker$a$c;

    .line 2
    iget-object p1, p1, Landroidx/work/ListenableWorker$a$c;->a:Lb/a0/f;

    .line 3
    iget-object v0, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v3, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v0, Lb/a0/y/s/r;

    :try_start_2
    invoke-virtual {v0, v3, p1}, Lb/a0/y/s/r;->n(Ljava/lang/String;Lb/a0/f;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-object p1, p0, Lb/a0/y/o;->n:Lb/a0/y/s/b;

    iget-object v0, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    check-cast p1, Lb/a0/y/s/c;

    :try_start_3
    invoke-virtual {p1, v0}, Lb/a0/y/s/c;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast p1, Ljava/util/ArrayList;

    :try_start_4
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v5, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    check-cast v5, Lb/a0/y/s/r;

    :try_start_5
    invoke-virtual {v5, v0}, Lb/a0/y/s/r;->f(Ljava/lang/String;)Lb/a0/t;

    move-result-object v5

    sget-object v6, Lb/a0/t;->f:Lb/a0/t;

    if-ne v5, v6, :cond_1

    iget-object v5, p0, Lb/a0/y/o;->n:Lb/a0/y/s/b;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    check-cast v5, Lb/a0/y/s/c;

    :try_start_6
    invoke-virtual {v5, v0}, Lb/a0/y/s/c;->b(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v5

    sget-object v6, Lb/a0/y/o;->u:Ljava/lang/String;

    const-string v7, "Setting status to enqueued for %s"

    new-array v8, v1, [Ljava/lang/Object;

    aput-object v0, v8, v2

    invoke-static {v7, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    new-array v8, v2, [Ljava/lang/Throwable;

    invoke-virtual {v5, v6, v7, v8}, Lb/a0/m;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v5, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    sget-object v6, Lb/a0/t;->b:Lb/a0/t;

    new-array v7, v1, [Ljava/lang/String;

    aput-object v0, v7, v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    check-cast v5, Lb/a0/y/s/r;

    :try_start_7
    invoke-virtual {v5, v6, v7}, Lb/a0/y/s/r;->p(Lb/a0/t;[Ljava/lang/String;)I

    iget-object v5, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    check-cast v5, Lb/a0/y/s/r;

    :try_start_8
    invoke-virtual {v5, v0, v3, v4}, Lb/a0/y/s/r;->o(Ljava/lang/String;J)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {p1}, Lb/s/f;->k()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    iget-object p1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {p1}, Lb/s/f;->g()V

    invoke-virtual {p0, v2}, Lb/a0/y/o;->f(Z)V

    goto :goto_2

    :catchall_0
    move-exception p1

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->g()V

    invoke-virtual {p0, v2}, Lb/a0/y/o;->f(Z)V

    throw p1

    .line 4
    :cond_3
    instance-of p1, p1, Landroidx/work/ListenableWorker$a$b;

    if-eqz p1, :cond_4

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object p1

    sget-object v0, Lb/a0/y/o;->u:Ljava/lang/String;

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v3, p0, Lb/a0/y/o;->q:Ljava/lang/String;

    aput-object v3, v1, v2

    const-string v3, "Worker result RETRY for %s"

    invoke-static {v3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    new-array v2, v2, [Ljava/lang/Throwable;

    invoke-virtual {p1, v0, v1, v2}, Lb/a0/m;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    invoke-virtual {p0}, Lb/a0/y/o;->d()V

    goto :goto_2

    :cond_4
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object p1

    sget-object v0, Lb/a0/y/o;->u:Ljava/lang/String;

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v3, p0, Lb/a0/y/o;->q:Ljava/lang/String;

    aput-object v3, v1, v2

    const-string v3, "Worker result FAILURE for %s"

    invoke-static {v3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    new-array v2, v2, [Ljava/lang/Throwable;

    invoke-virtual {p1, v0, v1, v2}, Lb/a0/m;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object p1, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    invoke-virtual {p1}, Lb/a0/y/s/p;->c()Z

    move-result p1

    if-eqz p1, :cond_5

    goto/16 :goto_0

    :cond_5
    invoke-virtual {p0}, Lb/a0/y/o;->h()V

    :goto_2
    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 5

    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-virtual {v0}, Ljava/util/LinkedList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {v0}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    check-cast v1, Lb/a0/y/s/r;

    invoke-virtual {v1, p1}, Lb/a0/y/s/r;->f(Ljava/lang/String;)Lb/a0/t;

    move-result-object v1

    sget-object v2, Lb/a0/t;->g:Lb/a0/t;

    if-eq v1, v2, :cond_0

    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    sget-object v2, Lb/a0/t;->e:Lb/a0/t;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/String;

    const/4 v4, 0x0

    aput-object p1, v3, v4

    check-cast v1, Lb/a0/y/s/r;

    invoke-virtual {v1, v2, v3}, Lb/a0/y/s/r;->p(Lb/a0/t;[Ljava/lang/String;)I

    :cond_0
    iget-object v1, p0, Lb/a0/y/o;->n:Lb/a0/y/s/b;

    check-cast v1, Lb/a0/y/s/c;

    invoke-virtual {v1, p1}, Lb/a0/y/s/c;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public c()V
    .locals 3

    invoke-virtual {p0}, Lb/a0/y/o;->i()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->c()V

    :try_start_0
    iget-object v0, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v1, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v0, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v0, v1}, Lb/a0/y/s/r;->f(Ljava/lang/String;)Lb/a0/t;

    move-result-object v0

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->p()Lb/a0/y/s/n;

    move-result-object v1

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v1, Lb/a0/y/s/o;

    :try_start_2
    invoke-virtual {v1, v2}, Lb/a0/y/s/o;->a(Ljava/lang/String;)V

    if-nez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lb/a0/y/o;->f(Z)V

    goto :goto_0

    :cond_0
    sget-object v1, Lb/a0/t;->c:Lb/a0/t;

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lb/a0/y/o;->i:Landroidx/work/ListenableWorker$a;

    invoke-virtual {p0, v0}, Lb/a0/y/o;->a(Landroidx/work/ListenableWorker$a;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lb/a0/t;->d()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lb/a0/y/o;->d()V

    :cond_2
    :goto_0
    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->k()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->g()V

    goto :goto_1

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->g()V

    throw v0

    :cond_3
    :goto_1
    iget-object v0, p0, Lb/a0/y/o;->d:Ljava/util/List;

    if-eqz v0, :cond_5

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/a0/y/e;

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    invoke-interface {v1, v2}, Lb/a0/y/e;->b(Ljava/lang/String;)V

    goto :goto_2

    :cond_4
    iget-object v0, p0, Lb/a0/y/o;->j:Lb/a0/c;

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    iget-object v2, p0, Lb/a0/y/o;->d:Ljava/util/List;

    invoke-static {v0, v1, v2}, Lb/a0/y/f;->a(Lb/a0/c;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    :cond_5
    return-void
.end method

.method public final d()V
    .locals 6

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->c()V

    const/4 v0, 0x1

    :try_start_0
    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    sget-object v2, Lb/a0/t;->b:Lb/a0/t;

    new-array v3, v0, [Ljava/lang/String;

    const/4 v4, 0x0

    iget-object v5, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    aput-object v5, v3, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v1, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v1, v2, v3}, Lb/a0/y/s/r;->p(Lb/a0/t;[Ljava/lang/String;)I

    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v1, Lb/a0/y/s/r;

    :try_start_2
    invoke-virtual {v1, v2, v3, v4}, Lb/a0/y/s/r;->o(Ljava/lang/String;J)V

    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-wide/16 v3, -0x1

    check-cast v1, Lb/a0/y/s/r;

    :try_start_3
    invoke-virtual {v1, v2, v3, v4}, Lb/a0/y/s/r;->l(Ljava/lang/String;J)I

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->k()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->g()V

    invoke-virtual {p0, v0}, Lb/a0/y/o;->f(Z)V

    return-void

    :catchall_0
    move-exception v1

    iget-object v2, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, Lb/s/f;->g()V

    invoke-virtual {p0, v0}, Lb/a0/y/o;->f(Z)V

    throw v1
.end method

.method public final e()V
    .locals 5

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->c()V

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v1, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v1, v2, v3, v4}, Lb/a0/y/s/r;->o(Ljava/lang/String;J)V

    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    sget-object v2, Lb/a0/t;->b:Lb/a0/t;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/String;

    iget-object v4, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    aput-object v4, v3, v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v1, Lb/a0/y/s/r;

    :try_start_2
    invoke-virtual {v1, v2, v3}, Lb/a0/y/s/r;->p(Lb/a0/t;[Ljava/lang/String;)I

    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    check-cast v1, Lb/a0/y/s/r;

    :try_start_3
    invoke-virtual {v1, v2}, Lb/a0/y/s/r;->m(Ljava/lang/String;)I

    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const-wide/16 v3, -0x1

    check-cast v1, Lb/a0/y/s/r;

    :try_start_4
    invoke-virtual {v1, v2, v3, v4}, Lb/a0/y/s/r;->l(Ljava/lang/String;J)I

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->k()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->g()V

    invoke-virtual {p0, v0}, Lb/a0/y/o;->f(Z)V

    return-void

    :catchall_0
    move-exception v1

    iget-object v2, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, Lb/s/f;->g()V

    invoke-virtual {p0, v0}, Lb/a0/y/o;->f(Z)V

    throw v1
.end method

.method public final f(Z)V
    .locals 5

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->c()V

    :try_start_0
    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v0

    check-cast v0, Lb/a0/y/s/r;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Lb/s/h;->d(Ljava/lang/String;I)Lb/s/h;

    move-result-object v1

    iget-object v3, v0, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v3}, Lb/s/f;->b()V

    iget-object v0, v0, Lb/a0/y/s/r;->a:Lb/s/f;

    const/4 v3, 0x0

    invoke-static {v0, v1, v2, v3}, Lb/s/l/b;->a(Lb/s/f;Lb/u/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_0

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v3, :cond_0

    move v3, v4

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    :try_start_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    invoke-virtual {v1}, Lb/s/h;->i()V

    if-nez v3, :cond_1

    .line 2
    iget-object v0, p0, Lb/a0/y/o;->b:Landroid/content/Context;

    const-class v1, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    invoke-static {v0, v1, v2}, Lb/a0/y/t/g;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    :cond_1
    if-eqz p1, :cond_2

    iget-object v0, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    sget-object v1, Lb/a0/t;->b:Lb/a0/t;

    new-array v3, v4, [Ljava/lang/String;

    iget-object v4, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    aput-object v4, v3, v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    check-cast v0, Lb/a0/y/s/r;

    :try_start_3
    invoke-virtual {v0, v1, v3}, Lb/a0/y/s/r;->p(Lb/a0/t;[Ljava/lang/String;)I

    iget-object v0, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v1, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    const-wide/16 v2, -0x1

    check-cast v0, Lb/a0/y/s/r;

    :try_start_4
    invoke-virtual {v0, v1, v2, v3}, Lb/a0/y/s/r;->l(Ljava/lang/String;J)I

    :cond_2
    iget-object v0, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    if-eqz v0, :cond_3

    iget-object v0, p0, Lb/a0/y/o;->g:Landroidx/work/ListenableWorker;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroidx/work/ListenableWorker;->isRunInForeground()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lb/a0/y/o;->k:Lb/a0/y/r/a;

    iget-object v1, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    check-cast v0, Lb/a0/y/d;

    .line 3
    iget-object v2, v0, Lb/a0/y/d;->l:Ljava/lang/Object;

    monitor-enter v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    iget-object v3, v0, Lb/a0/y/d;->g:Ljava/util/Map;

    invoke-interface {v3, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lb/a0/y/d;->h()V

    monitor-exit v2

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    throw p1

    .line 4
    :cond_3
    :goto_1
    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->k()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->g()V

    iget-object v0, p0, Lb/a0/y/o;->r:Lb/a0/y/t/s/c;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v0, p1}, Lb/a0/y/t/s/c;->k(Ljava/lang/Object;)Z

    return-void

    :catchall_1
    move-exception p1

    .line 5
    :try_start_7
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    invoke-virtual {v1}, Lb/s/h;->i()V

    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :catchall_2
    move-exception p1

    .line 6
    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->g()V

    throw p1
.end method

.method public final g()V
    .locals 7

    iget-object v0, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v1, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    check-cast v0, Lb/a0/y/s/r;

    invoke-virtual {v0, v1}, Lb/a0/y/s/r;->f(Ljava/lang/String;)Lb/a0/t;

    move-result-object v0

    sget-object v1, Lb/a0/t;->c:Lb/a0/t;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-ne v0, v1, :cond_0

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/o;->u:Ljava/lang/String;

    new-array v4, v2, [Ljava/lang/Object;

    iget-object v5, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    aput-object v5, v4, v3

    const-string v5, "Status for %s is RUNNING;not doing any work and rescheduling for later execution"

    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    new-array v3, v3, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v4, v3}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    invoke-virtual {p0, v2}, Lb/a0/y/o;->f(Z)V

    goto :goto_0

    :cond_0
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v1

    sget-object v4, Lb/a0/y/o;->u:Ljava/lang/String;

    const/4 v5, 0x2

    new-array v5, v5, [Ljava/lang/Object;

    iget-object v6, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    aput-object v6, v5, v3

    aput-object v0, v5, v2

    const-string v0, "Status for %s is %s; not doing any work"

    invoke-static {v0, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    new-array v2, v3, [Ljava/lang/Throwable;

    invoke-virtual {v1, v4, v0, v2}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    invoke-virtual {p0, v3}, Lb/a0/y/o;->f(Z)V

    :goto_0
    return-void
.end method

.method public h()V
    .locals 4

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->c()V

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    invoke-virtual {p0, v1}, Lb/a0/y/o;->b(Ljava/lang/String;)V

    iget-object v1, p0, Lb/a0/y/o;->i:Landroidx/work/ListenableWorker$a;

    check-cast v1, Landroidx/work/ListenableWorker$a$a;

    .line 1
    iget-object v1, v1, Landroidx/work/ListenableWorker$a$a;->a:Lb/a0/f;

    .line 2
    iget-object v2, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v3, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v2, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v2, v3, v1}, Lb/a0/y/s/r;->n(Ljava/lang/String;Lb/a0/f;)V

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->g()V

    invoke-virtual {p0, v0}, Lb/a0/y/o;->f(Z)V

    return-void

    :catchall_0
    move-exception v1

    iget-object v2, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, Lb/s/f;->g()V

    invoke-virtual {p0, v0}, Lb/a0/y/o;->f(Z)V

    throw v1
.end method

.method public final i()Z
    .locals 6

    iget-boolean v0, p0, Lb/a0/y/o;->t:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v2, Lb/a0/y/o;->u:Ljava/lang/String;

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Object;

    iget-object v5, p0, Lb/a0/y/o;->q:Ljava/lang/String;

    aput-object v5, v4, v1

    const-string v5, "Work interrupted for %s"

    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    new-array v5, v1, [Ljava/lang/Throwable;

    invoke-virtual {v0, v2, v4, v5}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v0, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    check-cast v0, Lb/a0/y/s/r;

    invoke-virtual {v0, v2}, Lb/a0/y/s/r;->f(Ljava/lang/String;)Lb/a0/t;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0, v1}, Lb/a0/y/o;->f(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lb/a0/t;->d()Z

    move-result v0

    xor-int/2addr v0, v3

    invoke-virtual {p0, v0}, Lb/a0/y/o;->f(Z)V

    :goto_0
    return v3

    :cond_1
    return v1
.end method

.method public run()V
    .locals 15

    iget-object v0, p0, Lb/a0/y/o;->o:Lb/a0/y/s/t;

    iget-object v1, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    check-cast v0, Lb/a0/y/s/u;

    invoke-virtual {v0, v1}, Lb/a0/y/s/u;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lb/a0/y/o;->p:Ljava/util/List;

    .line 1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Work [ id="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", tags={ "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x1

    move v3, v2

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v3, :cond_0

    move v3, v5

    goto :goto_1

    :cond_0
    const-string v5, ", "

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_1
    const-string v0, " } ]"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 2
    iput-object v0, p0, Lb/a0/y/o;->q:Ljava/lang/String;

    .line 3
    sget-object v0, Lb/a0/t;->b:Lb/a0/t;

    invoke-virtual {p0}, Lb/a0/y/o;->i()Z

    move-result v1

    if-eqz v1, :cond_2

    goto/16 :goto_e

    :cond_2
    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->c()V

    :try_start_0
    iget-object v1, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v3, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    check-cast v1, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v1, v3}, Lb/a0/y/s/r;->i(Ljava/lang/String;)Lb/a0/y/s/p;

    move-result-object v1

    iput-object v1, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    if-nez v1, :cond_3

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/o;->u:Ljava/lang/String;

    const-string v3, "Didn\'t find WorkSpec for id %s"

    new-array v2, v2, [Ljava/lang/Object;

    iget-object v4, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    aput-object v4, v2, v5

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v3, v5, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v2, v3}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    invoke-virtual {p0, v5}, Lb/a0/y/o;->f(Z)V

    :goto_2
    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    goto/16 :goto_5

    :cond_3
    iget-object v3, v1, Lb/a0/y/s/p;->b:Lb/a0/t;

    if-eq v3, v0, :cond_4

    invoke-virtual {p0}, Lb/a0/y/o;->g()V

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->k()V

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/o;->u:Ljava/lang/String;

    const-string v3, "%s is not in ENQUEUED state. Nothing more to do."

    new-array v2, v2, [Ljava/lang/Object;

    iget-object v4, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v4, v4, Lb/a0/y/s/p;->c:Ljava/lang/String;

    aput-object v4, v2, v5

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v3, v5, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v2, v3}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto :goto_6

    :cond_4
    invoke-virtual {v1}, Lb/a0/y/s/p;->c()Z

    move-result v1

    if-nez v1, :cond_6

    iget-object v1, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    .line 4
    iget-object v3, v1, Lb/a0/y/s/p;->b:Lb/a0/t;

    if-ne v3, v0, :cond_5

    iget v1, v1, Lb/a0/y/s/p;->k:I

    if-lez v1, :cond_5

    move v1, v2

    goto :goto_3

    :cond_5
    move v1, v5

    :goto_3
    if-eqz v1, :cond_8

    .line 5
    :cond_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-object v1, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-wide v6, v1, Lb/a0/y/s/p;->n:J

    const-wide/16 v8, 0x0

    cmp-long v6, v6, v8

    if-nez v6, :cond_7

    move v6, v2

    goto :goto_4

    :cond_7
    move v6, v5

    :goto_4
    if-nez v6, :cond_8

    invoke-virtual {v1}, Lb/a0/y/s/p;->a()J

    move-result-wide v6

    cmp-long v1, v3, v6

    if-gez v1, :cond_8

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/o;->u:Ljava/lang/String;

    const-string v3, "Delaying execution for %s because it is being executed before schedule."

    new-array v4, v2, [Ljava/lang/Object;

    iget-object v6, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v6, v6, Lb/a0/y/s/p;->c:Ljava/lang/String;

    aput-object v6, v4, v5

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v4, v5, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v3, v4}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    invoke-virtual {p0, v2}, Lb/a0/y/o;->f(Z)V

    goto :goto_2

    :goto_5
    invoke-virtual {v0}, Lb/s/f;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :goto_6
    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->g()V

    goto/16 :goto_e

    :cond_8
    :try_start_2
    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->k()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->g()V

    iget-object v1, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    invoke-virtual {v1}, Lb/a0/y/s/p;->c()Z

    move-result v1

    if-eqz v1, :cond_9

    iget-object v1, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v1, v1, Lb/a0/y/s/p;->e:Lb/a0/f;

    :goto_7
    move-object v4, v1

    goto/16 :goto_b

    :cond_9
    iget-object v1, p0, Lb/a0/y/o;->j:Lb/a0/c;

    .line 6
    iget-object v1, v1, Lb/a0/c;->d:Lb/a0/l;

    .line 7
    iget-object v3, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v3, v3, Lb/a0/y/s/p;->d:Ljava/lang/String;

    .line 8
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    sget-object v1, Lb/a0/j;->a:Ljava/lang/String;

    const/4 v1, 0x0

    :try_start_3
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/a0/j;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_8

    :catch_0
    move-exception v4

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v6

    sget-object v7, Lb/a0/j;->a:Ljava/lang/String;

    const-string v8, "Trouble instantiating + "

    invoke-static {v8, v3}, Lc/a/a/a/a;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-array v8, v2, [Ljava/lang/Throwable;

    aput-object v4, v8, v5

    invoke-virtual {v6, v7, v3, v8}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    move-object v4, v1

    :goto_8
    if-nez v4, :cond_a

    .line 10
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/o;->u:Ljava/lang/String;

    new-array v2, v2, [Ljava/lang/Object;

    iget-object v3, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v3, v3, Lb/a0/y/s/p;->d:Ljava/lang/String;

    aput-object v3, v2, v5

    const-string v3, "Could not create Input Merger %s"

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v3, v5, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v2, v3}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto/16 :goto_c

    :cond_a
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iget-object v6, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v6, v6, Lb/a0/y/s/p;->e:Lb/a0/f;

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v6, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v7, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    check-cast v6, Lb/a0/y/s/r;

    .line 11
    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v8, "SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)"

    invoke-static {v8, v2}, Lb/s/h;->d(Ljava/lang/String;I)Lb/s/h;

    move-result-object v8

    if-nez v7, :cond_b

    invoke-virtual {v8, v2}, Lb/s/h;->g(I)V

    goto :goto_9

    :cond_b
    invoke-virtual {v8, v2, v7}, Lb/s/h;->h(ILjava/lang/String;)V

    :goto_9
    iget-object v2, v6, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v2}, Lb/s/f;->b()V

    iget-object v2, v6, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-static {v2, v8, v5, v1}, Lb/s/l/b;->a(Lb/s/f;Lb/u/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v1

    :try_start_4
    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    move-result v6

    invoke-direct {v2, v6}, Ljava/util/ArrayList;-><init>(I)V

    :goto_a
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-interface {v1, v5}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v6

    invoke-static {v6}, Lb/a0/f;->a([B)Lb/a0/f;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_a

    :cond_c
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v8}, Lb/s/h;->i()V

    .line 12
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v4, v3}, Lb/a0/j;->a(Ljava/util/List;)Lb/a0/f;

    move-result-object v1

    goto/16 :goto_7

    :goto_b
    new-instance v1, Landroidx/work/WorkerParameters;

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    invoke-static {v2}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    move-result-object v3

    iget-object v5, p0, Lb/a0/y/o;->p:Ljava/util/List;

    iget-object v6, p0, Lb/a0/y/o;->e:Landroidx/work/WorkerParameters$a;

    iget-object v2, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget v7, v2, Lb/a0/y/s/p;->k:I

    iget-object v2, p0, Lb/a0/y/o;->j:Lb/a0/c;

    .line 13
    iget-object v8, v2, Lb/a0/c;->a:Ljava/util/concurrent/Executor;

    .line 14
    iget-object v9, p0, Lb/a0/y/o;->h:Lb/a0/y/t/t/a;

    .line 15
    iget-object v10, v2, Lb/a0/c;->c:Lb/a0/x;

    .line 16
    new-instance v11, Lb/a0/y/t/q;

    iget-object v2, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    iget-object v12, p0, Lb/a0/y/o;->h:Lb/a0/y/t/t/a;

    invoke-direct {v11, v2, v12}, Lb/a0/y/t/q;-><init>(Landroidx/work/impl/WorkDatabase;Lb/a0/y/t/t/a;)V

    new-instance v12, Lb/a0/y/t/o;

    iget-object v2, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    iget-object v13, p0, Lb/a0/y/o;->k:Lb/a0/y/r/a;

    iget-object v14, p0, Lb/a0/y/o;->h:Lb/a0/y/t/t/a;

    invoke-direct {v12, v2, v13, v14}, Lb/a0/y/t/o;-><init>(Landroidx/work/impl/WorkDatabase;Lb/a0/y/r/a;Lb/a0/y/t/t/a;)V

    move-object v2, v1

    invoke-direct/range {v2 .. v12}, Landroidx/work/WorkerParameters;-><init>(Ljava/util/UUID;Lb/a0/f;Ljava/util/Collection;Landroidx/work/WorkerParameters$a;ILjava/util/concurrent/Executor;Lb/a0/y/t/t/a;Lb/a0/x;Lb/a0/r;Lb/a0/i;)V

    iget-object v2, p0, Lb/a0/y/o;->g:Landroidx/work/ListenableWorker;

    if-nez v2, :cond_d

    iget-object v2, p0, Lb/a0/y/o;->j:Lb/a0/c;

    .line 17
    iget-object v2, v2, Lb/a0/c;->c:Lb/a0/x;

    .line 18
    iget-object v3, p0, Lb/a0/y/o;->b:Landroid/content/Context;

    iget-object v4, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v4, v4, Lb/a0/y/s/p;->c:Ljava/lang/String;

    invoke-virtual {v2, v3, v4, v1}, Lb/a0/x;->a(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/ListenableWorker;

    move-result-object v2

    iput-object v2, p0, Lb/a0/y/o;->g:Landroidx/work/ListenableWorker;

    :cond_d
    iget-object v2, p0, Lb/a0/y/o;->g:Landroidx/work/ListenableWorker;

    if-nez v2, :cond_e

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/o;->u:Ljava/lang/String;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    iget-object v3, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v3, v3, Lb/a0/y/s/p;->c:Ljava/lang/String;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const-string v3, "Could not create Worker %s"

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v3, v4, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v2, v3}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto :goto_c

    :cond_e
    const/4 v3, 0x0

    invoke-virtual {v2}, Landroidx/work/ListenableWorker;->isUsed()Z

    move-result v2

    if-eqz v2, :cond_f

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/o;->u:Ljava/lang/String;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    iget-object v4, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v4, v4, Lb/a0/y/s/p;->c:Ljava/lang/String;

    aput-object v4, v2, v3

    const-string v4, "Received an already-used Worker %s; WorkerFactory should return new instances"

    invoke-static {v4, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v3, v3, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v2, v3}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    :goto_c
    invoke-virtual {p0}, Lb/a0/y/o;->h()V

    goto/16 :goto_e

    :cond_f
    iget-object v2, p0, Lb/a0/y/o;->g:Landroidx/work/ListenableWorker;

    invoke-virtual {v2}, Landroidx/work/ListenableWorker;->setUsed()V

    .line 19
    iget-object v2, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, Lb/s/f;->c()V

    :try_start_5
    iget-object v2, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v3, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    check-cast v2, Lb/a0/y/s/r;

    :try_start_6
    invoke-virtual {v2, v3}, Lb/a0/y/s/r;->f(Ljava/lang/String;)Lb/a0/t;

    move-result-object v2

    if-ne v2, v0, :cond_10

    iget-object v0, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    sget-object v2, Lb/a0/t;->c:Lb/a0/t;

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/String;

    iget-object v5, p0, Lb/a0/y/o;->c:Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    check-cast v0, Lb/a0/y/s/r;

    :try_start_7
    invoke-virtual {v0, v2, v4}, Lb/a0/y/s/r;->p(Lb/a0/t;[Ljava/lang/String;)I

    iget-object v0, p0, Lb/a0/y/o;->m:Lb/a0/y/s/q;

    iget-object v2, p0, Lb/a0/y/o;->c:Ljava/lang/String;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    check-cast v0, Lb/a0/y/s/r;

    :try_start_8
    invoke-virtual {v0, v2}, Lb/a0/y/s/r;->k(Ljava/lang/String;)I

    goto :goto_d

    :cond_10
    const/4 v3, 0x0

    :goto_d
    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->k()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    iget-object v0, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Lb/s/f;->g()V

    if-eqz v3, :cond_12

    .line 20
    invoke-virtual {p0}, Lb/a0/y/o;->i()Z

    move-result v0

    if-eqz v0, :cond_11

    goto :goto_e

    .line 21
    :cond_11
    new-instance v0, Lb/a0/y/t/s/c;

    invoke-direct {v0}, Lb/a0/y/t/s/c;-><init>()V

    .line 22
    new-instance v8, Lb/a0/y/t/n;

    iget-object v3, p0, Lb/a0/y/o;->b:Landroid/content/Context;

    iget-object v4, p0, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v5, p0, Lb/a0/y/o;->g:Landroidx/work/ListenableWorker;

    .line 23
    iget-object v6, v1, Landroidx/work/WorkerParameters;->j:Lb/a0/i;

    .line 24
    iget-object v7, p0, Lb/a0/y/o;->h:Lb/a0/y/t/t/a;

    move-object v2, v8

    invoke-direct/range {v2 .. v7}, Lb/a0/y/t/n;-><init>(Landroid/content/Context;Lb/a0/y/s/p;Landroidx/work/ListenableWorker;Lb/a0/i;Lb/a0/y/t/t/a;)V

    iget-object v1, p0, Lb/a0/y/o;->h:Lb/a0/y/t/t/a;

    check-cast v1, Lb/a0/y/t/t/b;

    .line 25
    iget-object v1, v1, Lb/a0/y/t/t/b;->c:Ljava/util/concurrent/Executor;

    .line 26
    invoke-interface {v1, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 27
    iget-object v1, v8, Lb/a0/y/t/n;->b:Lb/a0/y/t/s/c;

    .line 28
    new-instance v2, Lb/a0/y/m;

    invoke-direct {v2, p0, v1, v0}, Lb/a0/y/m;-><init>(Lb/a0/y/o;Lc/d/c/a/a/a;Lb/a0/y/t/s/c;)V

    iget-object v3, p0, Lb/a0/y/o;->h:Lb/a0/y/t/t/a;

    check-cast v3, Lb/a0/y/t/t/b;

    .line 29
    iget-object v3, v3, Lb/a0/y/t/t/b;->c:Ljava/util/concurrent/Executor;

    .line 30
    invoke-virtual {v1, v2, v3}, Lb/a0/y/t/s/a;->b(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    iget-object v1, p0, Lb/a0/y/o;->q:Ljava/lang/String;

    new-instance v2, Lb/a0/y/n;

    invoke-direct {v2, p0, v0, v1}, Lb/a0/y/n;-><init>(Lb/a0/y/o;Lb/a0/y/t/s/c;Ljava/lang/String;)V

    iget-object v1, p0, Lb/a0/y/o;->h:Lb/a0/y/t/t/a;

    check-cast v1, Lb/a0/y/t/t/b;

    .line 31
    iget-object v1, v1, Lb/a0/y/t/t/b;->a:Lb/a0/y/t/j;

    .line 32
    invoke-virtual {v0, v2, v1}, Lb/a0/y/t/s/a;->b(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_e

    :cond_12
    invoke-virtual {p0}, Lb/a0/y/o;->g()V

    :goto_e
    return-void

    :catchall_0
    move-exception v0

    .line 33
    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->g()V

    throw v0

    :catchall_1
    move-exception v0

    .line 34
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v8}, Lb/s/h;->i()V

    throw v0

    :catchall_2
    move-exception v0

    .line 35
    iget-object v1, p0, Lb/a0/y/o;->l:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Lb/s/f;->g()V

    throw v0
.end method
