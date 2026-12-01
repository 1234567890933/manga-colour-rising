.class public final Landroidx/work/impl/WorkDatabase_Impl;
.super Landroidx/work/impl/WorkDatabase;
.source ""


# static fields
.field public static final synthetic s:I


# instance fields
.field public volatile l:Lb/a0/y/s/q;

.field public volatile m:Lb/a0/y/s/b;

.field public volatile n:Lb/a0/y/s/t;

.field public volatile o:Lb/a0/y/s/h;

.field public volatile p:Lb/a0/y/s/k;

.field public volatile q:Lb/a0/y/s/n;

.field public volatile r:Lb/a0/y/s/e;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroidx/work/impl/WorkDatabase;-><init>()V

    return-void
.end method


# virtual methods
.method public e()Lb/s/e;
    .locals 10

    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, v1}, Ljava/util/HashMap;-><init>(I)V

    new-instance v1, Lb/s/e;

    const-string v3, "Dependency"

    const-string v4, "WorkSpec"

    const-string v5, "WorkTag"

    const-string v6, "SystemIdInfo"

    const-string v7, "WorkName"

    const-string v8, "WorkProgress"

    const-string v9, "Preference"

    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, p0, v0, v2, v3}, Lb/s/e;-><init>(Lb/s/f;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V

    return-object v1
.end method

.method public f(Lb/s/a;)Lb/u/a/c;
    .locals 5

    new-instance v0, Lb/s/g;

    new-instance v1, Landroidx/work/impl/WorkDatabase_Impl$a;

    const/16 v2, 0xc

    invoke-direct {v1, p0, v2}, Landroidx/work/impl/WorkDatabase_Impl$a;-><init>(Landroidx/work/impl/WorkDatabase_Impl;I)V

    const-string v2, "c103703e120ae8cc73c9248622f3cd1e"

    const-string v3, "49f946663a8deb7054212b8adda248c6"

    invoke-direct {v0, p1, v1, v2, v3}, Lb/s/g;-><init>(Lb/s/a;Lb/s/g$a;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p1, Lb/s/a;->b:Landroid/content/Context;

    iget-object v2, p1, Lb/s/a;->c:Ljava/lang/String;

    if-eqz v1, :cond_0

    .line 1
    new-instance v3, Lb/u/a/c$b;

    const/4 v4, 0x0

    invoke-direct {v3, v1, v2, v0, v4}, Lb/u/a/c$b;-><init>(Landroid/content/Context;Ljava/lang/String;Lb/u/a/c$a;Z)V

    .line 2
    iget-object p1, p1, Lb/s/a;->a:Lb/u/a/c$c;

    invoke-interface {p1, v3}, Lb/u/a/c$c;->a(Lb/u/a/c$b;)Lb/u/a/c;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Must set a non-null context to create the configuration."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public l()Lb/a0/y/s/b;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->m:Lb/a0/y/s/b;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->m:Lb/a0/y/s/b;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->m:Lb/a0/y/s/b;

    if-nez v0, :cond_1

    new-instance v0, Lb/a0/y/s/c;

    invoke-direct {v0, p0}, Lb/a0/y/s/c;-><init>(Lb/s/f;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->m:Lb/a0/y/s/b;

    :cond_1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->m:Lb/a0/y/s/b;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public m()Lb/a0/y/s/e;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->r:Lb/a0/y/s/e;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->r:Lb/a0/y/s/e;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->r:Lb/a0/y/s/e;

    if-nez v0, :cond_1

    new-instance v0, Lb/a0/y/s/f;

    invoke-direct {v0, p0}, Lb/a0/y/s/f;-><init>(Lb/s/f;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->r:Lb/a0/y/s/e;

    :cond_1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->r:Lb/a0/y/s/e;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public n()Lb/a0/y/s/h;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->o:Lb/a0/y/s/h;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->o:Lb/a0/y/s/h;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->o:Lb/a0/y/s/h;

    if-nez v0, :cond_1

    new-instance v0, Lb/a0/y/s/i;

    invoke-direct {v0, p0}, Lb/a0/y/s/i;-><init>(Lb/s/f;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->o:Lb/a0/y/s/h;

    :cond_1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->o:Lb/a0/y/s/h;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public o()Lb/a0/y/s/k;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->p:Lb/a0/y/s/k;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->p:Lb/a0/y/s/k;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->p:Lb/a0/y/s/k;

    if-nez v0, :cond_1

    new-instance v0, Lb/a0/y/s/l;

    invoke-direct {v0, p0}, Lb/a0/y/s/l;-><init>(Lb/s/f;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->p:Lb/a0/y/s/k;

    :cond_1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->p:Lb/a0/y/s/k;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public p()Lb/a0/y/s/n;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->q:Lb/a0/y/s/n;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->q:Lb/a0/y/s/n;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->q:Lb/a0/y/s/n;

    if-nez v0, :cond_1

    new-instance v0, Lb/a0/y/s/o;

    invoke-direct {v0, p0}, Lb/a0/y/s/o;-><init>(Lb/s/f;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->q:Lb/a0/y/s/n;

    :cond_1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->q:Lb/a0/y/s/n;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public q()Lb/a0/y/s/q;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->l:Lb/a0/y/s/q;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->l:Lb/a0/y/s/q;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->l:Lb/a0/y/s/q;

    if-nez v0, :cond_1

    new-instance v0, Lb/a0/y/s/r;

    invoke-direct {v0, p0}, Lb/a0/y/s/r;-><init>(Lb/s/f;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->l:Lb/a0/y/s/q;

    :cond_1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->l:Lb/a0/y/s/q;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public r()Lb/a0/y/s/t;
    .locals 1

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->n:Lb/a0/y/s/t;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->n:Lb/a0/y/s/t;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->n:Lb/a0/y/s/t;

    if-nez v0, :cond_1

    new-instance v0, Lb/a0/y/s/u;

    invoke-direct {v0, p0}, Lb/a0/y/s/u;-><init>(Lb/s/f;)V

    iput-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->n:Lb/a0/y/s/t;

    :cond_1
    iget-object v0, p0, Landroidx/work/impl/WorkDatabase_Impl;->n:Lb/a0/y/s/t;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
