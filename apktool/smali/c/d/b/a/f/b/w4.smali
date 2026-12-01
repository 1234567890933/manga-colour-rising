.class public Lc/d/b/a/f/b/w4;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/f/b/v5;


# static fields
.field public static volatile H:Lc/d/b/a/f/b/w4;


# instance fields
.field public volatile A:Ljava/lang/Boolean;

.field public B:Ljava/lang/Boolean;

.field public C:Ljava/lang/Boolean;

.field public volatile D:Z

.field public E:I

.field public F:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final G:J

.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Z

.field public final f:Lc/d/b/a/f/b/ka;

.field public final g:Lc/d/b/a/f/b/c;

.field public final h:Lc/d/b/a/f/b/f4;

.field public final i:Lc/d/b/a/f/b/s3;

.field public final j:Lc/d/b/a/f/b/t4;

.field public final k:Lc/d/b/a/f/b/y8;

.field public final l:Lc/d/b/a/f/b/w9;

.field public final m:Lc/d/b/a/f/b/q3;

.field public final n:Lc/d/b/a/b/k/b;

.field public final o:Lc/d/b/a/f/b/j7;

.field public final p:Lc/d/b/a/f/b/e6;

.field public final q:Lc/d/b/a/f/b/a;

.field public final r:Lc/d/b/a/f/b/f7;

.field public s:Lc/d/b/a/f/b/o3;

.field public t:Lc/d/b/a/f/b/s7;

.field public u:Lc/d/b/a/f/b/j;

.field public v:Lc/d/b/a/f/b/p3;

.field public w:Lc/d/b/a/f/b/o4;

.field public x:Z

.field public y:Ljava/lang/Boolean;

.field public z:J


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/a6;)V
    .locals 9

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/f/b/w4;->x:Z

    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v1, p0, Lc/d/b/a/f/b/w4;->F:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1
    iget-object v1, p1, Lc/d/b/a/f/b/a6;->a:Landroid/content/Context;

    new-instance v2, Lc/d/b/a/f/b/ka;

    invoke-direct {v2}, Lc/d/b/a/f/b/ka;-><init>()V

    iput-object v2, p0, Lc/d/b/a/f/b/w4;->f:Lc/d/b/a/f/b/ka;

    sput-object v2, Lc/d/b/a/e/a/wh1;->b:Lc/d/b/a/f/b/ka;

    iput-object v1, p0, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    iget-object v2, p1, Lc/d/b/a/f/b/a6;->b:Ljava/lang/String;

    iput-object v2, p0, Lc/d/b/a/f/b/w4;->b:Ljava/lang/String;

    iget-object v2, p1, Lc/d/b/a/f/b/a6;->c:Ljava/lang/String;

    iput-object v2, p0, Lc/d/b/a/f/b/w4;->c:Ljava/lang/String;

    iget-object v2, p1, Lc/d/b/a/f/b/a6;->d:Ljava/lang/String;

    iput-object v2, p0, Lc/d/b/a/f/b/w4;->d:Ljava/lang/String;

    iget-boolean v2, p1, Lc/d/b/a/f/b/a6;->h:Z

    iput-boolean v2, p0, Lc/d/b/a/f/b/w4;->e:Z

    iget-object v2, p1, Lc/d/b/a/f/b/a6;->e:Ljava/lang/Boolean;

    iput-object v2, p0, Lc/d/b/a/f/b/w4;->A:Ljava/lang/Boolean;

    const/4 v2, 0x1

    iput-boolean v2, p0, Lc/d/b/a/f/b/w4;->D:Z

    iget-object v3, p1, Lc/d/b/a/f/b/a6;->g:Lc/d/b/a/e/d/e;

    if-eqz v3, :cond_1

    iget-object v4, v3, Lc/d/b/a/e/d/e;->h:Landroid/os/Bundle;

    if-eqz v4, :cond_1

    const-string v5, "measurementEnabled"

    invoke-virtual {v4, v5}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/Boolean;

    if-eqz v5, :cond_0

    check-cast v4, Ljava/lang/Boolean;

    iput-object v4, p0, Lc/d/b/a/f/b/w4;->B:Ljava/lang/Boolean;

    :cond_0
    iget-object v3, v3, Lc/d/b/a/e/d/e;->h:Landroid/os/Bundle;

    const-string v4, "measurementDeactivated"

    invoke-virtual {v3, v4}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/Boolean;

    if-eqz v4, :cond_1

    check-cast v3, Ljava/lang/Boolean;

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->C:Ljava/lang/Boolean;

    .line 2
    :cond_1
    sget-object v3, Lc/d/b/a/e/d/l2;->g:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    sget-object v4, Lc/d/b/a/e/d/l2;->h:Lc/d/b/a/e/d/t2;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    if-nez v5, :cond_2

    move-object v5, v1

    :cond_2
    const/4 v6, 0x0

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Lc/d/b/a/e/d/t2;->a()Landroid/content/Context;

    move-result-object v4

    if-eq v4, v5, :cond_5

    :cond_3
    invoke-static {}, Lc/d/b/a/e/d/y1;->c()V

    invoke-static {}, Lc/d/b/a/e/d/s2;->b()V

    .line 3
    const-class v4, Lc/d/b/a/e/d/c2;

    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    sget-object v7, Lc/d/b/a/e/d/c2;->c:Lc/d/b/a/e/d/c2;

    if-eqz v7, :cond_4

    iget-object v8, v7, Lc/d/b/a/e/d/c2;->a:Landroid/content/Context;

    if-eqz v8, :cond_4

    iget-object v7, v7, Lc/d/b/a/e/d/c2;->b:Landroid/database/ContentObserver;

    if-eqz v7, :cond_4

    invoke-virtual {v8}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v7

    sget-object v8, Lc/d/b/a/e/d/c2;->c:Lc/d/b/a/e/d/c2;

    iget-object v8, v8, Lc/d/b/a/e/d/c2;->b:Landroid/database/ContentObserver;

    invoke-virtual {v7, v8}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    :cond_4
    sput-object v6, Lc/d/b/a/e/d/c2;->c:Lc/d/b/a/e/d/c2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v4

    .line 4
    new-instance v4, Lc/d/b/a/e/d/k2;

    invoke-direct {v4, v5}, Lc/d/b/a/e/d/k2;-><init>(Landroid/content/Context;)V

    invoke-static {v4}, Lc/d/b/a/e/a/wh1;->v(Lc/d/b/a/e/d/z2;)Lc/d/b/a/e/d/z2;

    move-result-object v4

    new-instance v7, Lc/d/b/a/e/d/v1;

    invoke-direct {v7, v5, v4}, Lc/d/b/a/e/d/v1;-><init>(Landroid/content/Context;Lc/d/b/a/e/d/z2;)V

    sput-object v7, Lc/d/b/a/e/d/l2;->h:Lc/d/b/a/e/d/t2;

    sget-object v4, Lc/d/b/a/e/d/l2;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    :cond_5
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 5
    sget-object v3, Lc/d/b/a/b/k/d;->a:Lc/d/b/a/b/k/d;

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    iget-object v3, p1, Lc/d/b/a/f/b/a6;->i:Ljava/lang/Long;

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    goto :goto_0

    .line 6
    :cond_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 7
    :goto_0
    iput-wide v3, p0, Lc/d/b/a/f/b/w4;->G:J

    new-instance v3, Lc/d/b/a/f/b/c;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/c;-><init>(Lc/d/b/a/f/b/w4;)V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    new-instance v3, Lc/d/b/a/f/b/f4;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/f4;-><init>(Lc/d/b/a/f/b/w4;)V

    invoke-virtual {v3}, Lc/d/b/a/f/b/t5;->p()V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->h:Lc/d/b/a/f/b/f4;

    new-instance v3, Lc/d/b/a/f/b/s3;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/s3;-><init>(Lc/d/b/a/f/b/w4;)V

    invoke-virtual {v3}, Lc/d/b/a/f/b/t5;->p()V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->i:Lc/d/b/a/f/b/s3;

    new-instance v3, Lc/d/b/a/f/b/w9;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/w9;-><init>(Lc/d/b/a/f/b/w4;)V

    invoke-virtual {v3}, Lc/d/b/a/f/b/t5;->p()V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->l:Lc/d/b/a/f/b/w9;

    new-instance v3, Lc/d/b/a/f/b/q3;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/q3;-><init>(Lc/d/b/a/f/b/w4;)V

    invoke-virtual {v3}, Lc/d/b/a/f/b/t5;->p()V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->m:Lc/d/b/a/f/b/q3;

    new-instance v3, Lc/d/b/a/f/b/a;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/a;-><init>(Lc/d/b/a/f/b/w4;)V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->q:Lc/d/b/a/f/b/a;

    new-instance v3, Lc/d/b/a/f/b/j7;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/j7;-><init>(Lc/d/b/a/f/b/w4;)V

    invoke-virtual {v3}, Lc/d/b/a/f/b/c5;->u()V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->o:Lc/d/b/a/f/b/j7;

    new-instance v3, Lc/d/b/a/f/b/e6;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/e6;-><init>(Lc/d/b/a/f/b/w4;)V

    invoke-virtual {v3}, Lc/d/b/a/f/b/c5;->u()V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->p:Lc/d/b/a/f/b/e6;

    new-instance v3, Lc/d/b/a/f/b/y8;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/y8;-><init>(Lc/d/b/a/f/b/w4;)V

    invoke-virtual {v3}, Lc/d/b/a/f/b/c5;->u()V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->k:Lc/d/b/a/f/b/y8;

    new-instance v3, Lc/d/b/a/f/b/f7;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/f7;-><init>(Lc/d/b/a/f/b/w4;)V

    invoke-virtual {v3}, Lc/d/b/a/f/b/t5;->p()V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->r:Lc/d/b/a/f/b/f7;

    new-instance v3, Lc/d/b/a/f/b/t4;

    invoke-direct {v3, p0}, Lc/d/b/a/f/b/t4;-><init>(Lc/d/b/a/f/b/w4;)V

    invoke-virtual {v3}, Lc/d/b/a/f/b/t5;->p()V

    iput-object v3, p0, Lc/d/b/a/f/b/w4;->j:Lc/d/b/a/f/b/t4;

    iget-object v4, p1, Lc/d/b/a/f/b/a6;->g:Lc/d/b/a/e/d/e;

    if-eqz v4, :cond_7

    iget-wide v4, v4, Lc/d/b/a/e/d/e;->c:J

    const-wide/16 v7, 0x0

    cmp-long v4, v4, v7

    if-eqz v4, :cond_7

    move v0, v2

    :cond_7
    xor-int/2addr v0, v2

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    instance-of v1, v1, Landroid/app/Application;

    if-eqz v1, :cond_9

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->s()Lc/d/b/a/f/b/e6;

    move-result-object v1

    .line 8
    iget-object v2, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 9
    iget-object v2, v2, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    .line 10
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    instance-of v2, v2, Landroid/app/Application;

    if-eqz v2, :cond_a

    .line 11
    iget-object v2, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 12
    iget-object v2, v2, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    .line 13
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    check-cast v2, Landroid/app/Application;

    iget-object v4, v1, Lc/d/b/a/f/b/e6;->c:Lc/d/b/a/f/b/a7;

    if-nez v4, :cond_8

    new-instance v4, Lc/d/b/a/f/b/a7;

    invoke-direct {v4, v1, v6}, Lc/d/b/a/f/b/a7;-><init>(Lc/d/b/a/f/b/e6;Lc/d/b/a/f/b/f6;)V

    iput-object v4, v1, Lc/d/b/a/f/b/e6;->c:Lc/d/b/a/f/b/a7;

    :cond_8
    if-eqz v0, :cond_a

    iget-object v0, v1, Lc/d/b/a/f/b/e6;->c:Lc/d/b/a/f/b/a7;

    invoke-virtual {v2, v0}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    iget-object v0, v1, Lc/d/b/a/f/b/e6;->c:Lc/d/b/a/f/b/a7;

    invoke-virtual {v2, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 14
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v1, "Registered activity lifecycle callback"

    goto :goto_1

    .line 15
    :cond_9
    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 16
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    const-string v1, "Application context is not an Application"

    .line 17
    :goto_1
    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    :cond_a
    new-instance v0, Lc/d/b/a/f/b/y4;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/f/b/y4;-><init>(Lc/d/b/a/f/b/w4;Lc/d/b/a/f/b/a6;)V

    invoke-virtual {v3, v0}, Lc/d/b/a/f/b/t4;->v(Ljava/lang/Runnable;)V

    return-void

    :catchall_0
    move-exception p1

    .line 18
    :try_start_3
    monitor-exit v4

    throw p1

    :catchall_1
    move-exception p1

    .line 19
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1
.end method

.method public static b(Landroid/content/Context;Lc/d/b/a/e/d/e;Ljava/lang/Long;)Lc/d/b/a/f/b/w4;
    .locals 11

    if-eqz p1, :cond_1

    iget-object v0, p1, Lc/d/b/a/e/d/e;->f:Ljava/lang/String;

    if-eqz v0, :cond_0

    iget-object v0, p1, Lc/d/b/a/e/d/e;->g:Ljava/lang/String;

    if-nez v0, :cond_1

    :cond_0
    new-instance v0, Lc/d/b/a/e/d/e;

    iget-wide v2, p1, Lc/d/b/a/e/d/e;->b:J

    iget-wide v4, p1, Lc/d/b/a/e/d/e;->c:J

    iget-boolean v6, p1, Lc/d/b/a/e/d/e;->d:Z

    iget-object v7, p1, Lc/d/b/a/e/d/e;->e:Ljava/lang/String;

    const/4 v8, 0x0

    const/4 v9, 0x0

    iget-object v10, p1, Lc/d/b/a/e/d/e;->h:Landroid/os/Bundle;

    move-object v1, v0

    invoke-direct/range {v1 .. v10}, Lc/d/b/a/e/d/e;-><init>(JJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    move-object p1, v0

    :cond_1
    const-string v0, "null reference"

    .line 1
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null reference"

    .line 3
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    sget-object v0, Lc/d/b/a/f/b/w4;->H:Lc/d/b/a/f/b/w4;

    if-nez v0, :cond_3

    const-class v0, Lc/d/b/a/f/b/w4;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/b/a/f/b/w4;->H:Lc/d/b/a/f/b/w4;

    if-nez v1, :cond_2

    new-instance v1, Lc/d/b/a/f/b/a6;

    invoke-direct {v1, p0, p1, p2}, Lc/d/b/a/f/b/a6;-><init>(Landroid/content/Context;Lc/d/b/a/e/d/e;Ljava/lang/Long;)V

    new-instance p0, Lc/d/b/a/f/b/w4;

    invoke-direct {p0, v1}, Lc/d/b/a/f/b/w4;-><init>(Lc/d/b/a/f/b/a6;)V

    sput-object p0, Lc/d/b/a/f/b/w4;->H:Lc/d/b/a/f/b/w4;

    :cond_2
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_3
    if-eqz p1, :cond_4

    iget-object p0, p1, Lc/d/b/a/e/d/e;->h:Landroid/os/Bundle;

    if-eqz p0, :cond_4

    const-string p2, "dataCollectionDefaultEnabled"

    invoke-virtual {p0, p2}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_4

    sget-object p0, Lc/d/b/a/f/b/w4;->H:Lc/d/b/a/f/b/w4;

    iget-object p1, p1, Lc/d/b/a/e/d/e;->h:Landroid/os/Bundle;

    const-string p2, "dataCollectionDefaultEnabled"

    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/f/b/w4;->A:Ljava/lang/Boolean;

    .line 6
    :cond_4
    :goto_0
    sget-object p0, Lc/d/b/a/f/b/w4;->H:Lc/d/b/a/f/b/w4;

    return-object p0
.end method

.method public static c(Lc/d/b/a/f/b/u5;)V
    .locals 1

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Component not created"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static p(Lc/d/b/a/f/b/c5;)V
    .locals 3

    if-eqz p0, :cond_1

    .line 1
    iget-boolean v0, p0, Lc/d/b/a/f/b/c5;->b:Z

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x1b

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "Component not initialized: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Component not created"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static q(Lc/d/b/a/f/b/t5;)V
    .locals 3

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/f/b/t5;->i()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x1b

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "Component not initialized: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Component not created"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final A()Lc/d/b/a/f/b/a;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->q:Lc/d/b/a/f/b/a;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Component not created"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final B()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->A:Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->A:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final a()Lc/d/b/a/f/b/c;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    return-object v0
.end method

.method public final d()Z
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->e()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final e()I
    .locals 3

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/t4;->b()V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    invoke-virtual {v0}, Lc/d/b/a/f/b/c;->w()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/f/b/w4;->C:Ljava/lang/Boolean;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x2

    return v0

    :cond_1
    invoke-static {}, Lc/d/b/a/e/d/v8;->a()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    sget-object v1, Lc/d/b/a/f/b/r;->H0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->f()Z

    move-result v0

    if-nez v0, :cond_2

    const/16 v0, 0x8

    return v0

    :cond_2
    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->j()Lc/d/b/a/f/b/f4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/f4;->x()Ljava/lang/Boolean;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    return v1

    :cond_3
    const/4 v0, 0x3

    return v0

    :cond_4
    iget-object v0, p0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    const-string v2, "firebase_analytics_collection_enabled"

    invoke-virtual {v0, v2}, Lc/d/b/a/f/b/c;->v(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    return v1

    :cond_5
    const/4 v0, 0x4

    return v0

    :cond_6
    iget-object v0, p0, Lc/d/b/a/f/b/w4;->B:Ljava/lang/Boolean;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    return v1

    :cond_7
    const/4 v0, 0x5

    return v0

    :cond_8
    const-string v0, "isMeasurementExplicitlyDisabled"

    .line 1
    invoke-static {v0}, Lc/d/b/a/b/h/a/b;->a(Ljava/lang/String;)Lc/d/b/a/b/h/a/b;

    move-result-object v0

    iget-boolean v0, v0, Lc/d/b/a/b/h/a/b;->c:Z

    if-eqz v0, :cond_9

    const/4 v0, 0x6

    return v0

    .line 2
    :cond_9
    iget-object v0, p0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    sget-object v2, Lc/d/b/a/f/b/r;->S:Lc/d/b/a/f/b/l3;

    invoke-virtual {v0, v2}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v0

    if-eqz v0, :cond_b

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->A:Ljava/lang/Boolean;

    if-eqz v0, :cond_b

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->A:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_a

    return v1

    :cond_a
    const/4 v0, 0x7

    return v0

    :cond_b
    return v1
.end method

.method public final f()Z
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/t4;->b()V

    iget-boolean v0, p0, Lc/d/b/a/f/b/w4;->D:Z

    return v0
.end method

.method public final g()V
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unexpected call on client side"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final h()Z
    .locals 6

    iget-boolean v0, p0, Lc/d/b/a/f/b/w4;->x:Z

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/t4;->b()V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->y:Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    iget-wide v1, p0, Lc/d/b/a/f/b/w4;->z:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    invoke-interface {v0}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v0

    iget-wide v2, p0, Lc/d/b/a/f/b/w4;->z:J

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    cmp-long v0, v0, v2

    if-lez v0, :cond_5

    :cond_0
    iget-object v0, p0, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    invoke-interface {v0}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/f/b/w4;->z:J

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->t()Lc/d/b/a/f/b/w9;

    move-result-object v0

    const-string v1, "android.permission.INTERNET"

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/w9;->p0(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->t()Lc/d/b/a/f/b/w9;

    move-result-object v0

    const-string v3, "android.permission.ACCESS_NETWORK_STATE"

    invoke-virtual {v0, v3}, Lc/d/b/a/f/b/w9;->p0(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/b/l/b;->a(Landroid/content/Context;)Lc/d/b/a/b/l/a;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/b/l/a;->c()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    invoke-virtual {v0}, Lc/d/b/a/f/b/c;->B()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/f/b/p4;->a(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/f/b/w9;->U(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    move v0, v1

    goto :goto_0

    :cond_2
    move v0, v2

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/f/b/w4;->y:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->t()Lc/d/b/a/f/b/w9;

    move-result-object v0

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->z()Lc/d/b/a/f/b/p3;

    move-result-object v3

    .line 1
    invoke-virtual {v3}, Lc/d/b/a/f/b/c5;->t()V

    iget-object v3, v3, Lc/d/b/a/f/b/p3;->k:Ljava/lang/String;

    .line 2
    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->z()Lc/d/b/a/f/b/p3;

    move-result-object v4

    .line 3
    invoke-virtual {v4}, Lc/d/b/a/f/b/c5;->t()V

    iget-object v4, v4, Lc/d/b/a/f/b/p3;->l:Ljava/lang/String;

    .line 4
    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->z()Lc/d/b/a/f/b/p3;

    move-result-object v5

    .line 5
    invoke-virtual {v5}, Lc/d/b/a/f/b/c5;->t()V

    iget-object v5, v5, Lc/d/b/a/f/b/p3;->m:Ljava/lang/String;

    .line 6
    invoke-virtual {v0, v3, v4, v5}, Lc/d/b/a/f/b/w9;->c0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {p0}, Lc/d/b/a/f/b/w4;->z()Lc/d/b/a/f/b/p3;

    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lc/d/b/a/f/b/c5;->t()V

    iget-object v0, v0, Lc/d/b/a/f/b/p3;->l:Ljava/lang/String;

    .line 8
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    move v1, v2

    :cond_4
    :goto_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/f/b/w4;->y:Ljava/lang/Boolean;

    :cond_5
    iget-object v0, p0, Lc/d/b/a/f/b/w4;->y:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "AppMeasurement is not initialized"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final i()Lc/d/b/a/f/b/f7;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->r:Lc/d/b/a/f/b/f7;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->q(Lc/d/b/a/f/b/t5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->r:Lc/d/b/a/f/b/f7;

    return-object v0
.end method

.method public final j()Lc/d/b/a/f/b/f4;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->h:Lc/d/b/a/f/b/f4;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->c(Lc/d/b/a/f/b/u5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->h:Lc/d/b/a/f/b/f4;

    return-object v0
.end method

.method public final k()Lc/d/b/a/b/k/b;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->n:Lc/d/b/a/b/k/b;

    return-object v0
.end method

.method public final l()Lc/d/b/a/f/b/s3;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->i:Lc/d/b/a/f/b/s3;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->q(Lc/d/b/a/f/b/t5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->i:Lc/d/b/a/f/b/s3;

    return-object v0
.end method

.method public final m()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->a:Landroid/content/Context;

    return-object v0
.end method

.method public final n()Lc/d/b/a/f/b/t4;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->j:Lc/d/b/a/f/b/t4;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->q(Lc/d/b/a/f/b/t5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->j:Lc/d/b/a/f/b/t4;

    return-object v0
.end method

.method public final o()Lc/d/b/a/f/b/ka;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->f:Lc/d/b/a/f/b/ka;

    return-object v0
.end method

.method public final r()Lc/d/b/a/f/b/y8;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->k:Lc/d/b/a/f/b/y8;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->p(Lc/d/b/a/f/b/c5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->k:Lc/d/b/a/f/b/y8;

    return-object v0
.end method

.method public final s()Lc/d/b/a/f/b/e6;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->p:Lc/d/b/a/f/b/e6;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->p(Lc/d/b/a/f/b/c5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->p:Lc/d/b/a/f/b/e6;

    return-object v0
.end method

.method public final t()Lc/d/b/a/f/b/w9;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->l:Lc/d/b/a/f/b/w9;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->c(Lc/d/b/a/f/b/u5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->l:Lc/d/b/a/f/b/w9;

    return-object v0
.end method

.method public final u()Lc/d/b/a/f/b/q3;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->m:Lc/d/b/a/f/b/q3;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->c(Lc/d/b/a/f/b/u5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->m:Lc/d/b/a/f/b/q3;

    return-object v0
.end method

.method public final v()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->b:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    return v0
.end method

.method public final w()Lc/d/b/a/f/b/j7;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->o:Lc/d/b/a/f/b/j7;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->p(Lc/d/b/a/f/b/c5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->o:Lc/d/b/a/f/b/j7;

    return-object v0
.end method

.method public final x()Lc/d/b/a/f/b/s7;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->t:Lc/d/b/a/f/b/s7;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->p(Lc/d/b/a/f/b/c5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->t:Lc/d/b/a/f/b/s7;

    return-object v0
.end method

.method public final y()Lc/d/b/a/f/b/j;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->u:Lc/d/b/a/f/b/j;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->q(Lc/d/b/a/f/b/t5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->u:Lc/d/b/a/f/b/j;

    return-object v0
.end method

.method public final z()Lc/d/b/a/f/b/p3;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->v:Lc/d/b/a/f/b/p3;

    invoke-static {v0}, Lc/d/b/a/f/b/w4;->p(Lc/d/b/a/f/b/c5;)V

    iget-object v0, p0, Lc/d/b/a/f/b/w4;->v:Lc/d/b/a/f/b/p3;

    return-object v0
.end method
