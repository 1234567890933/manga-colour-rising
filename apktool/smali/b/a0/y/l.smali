.class public Lb/a0/y/l;
.super Lb/a0/u;
.source ""


# static fields
.field public static j:Lb/a0/y/l;

.field public static k:Lb/a0/y/l;

.field public static final l:Ljava/lang/Object;


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lb/a0/c;

.field public c:Landroidx/work/impl/WorkDatabase;

.field public d:Lb/a0/y/t/t/a;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb/a0/y/e;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lb/a0/y/d;

.field public g:Lb/a0/y/t/h;

.field public h:Z

.field public i:Landroid/content/BroadcastReceiver$PendingResult;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkManagerImpl"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    const/4 v0, 0x0

    sput-object v0, Lb/a0/y/l;->j:Lb/a0/y/l;

    sput-object v0, Lb/a0/y/l;->k:Lb/a0/y/l;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lb/a0/y/l;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb/a0/c;Lb/a0/y/t/t/a;)V
    .locals 25

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v8, p3

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f050006

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v2

    .line 1
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    move-object v4, v8

    check-cast v4, Lb/a0/y/t/t/b;

    .line 2
    iget-object v4, v4, Lb/a0/y/t/t/b;->a:Lb/a0/y/t/j;

    .line 3
    sget v5, Landroidx/work/impl/WorkDatabase;->k:I

    const-class v5, Landroidx/work/impl/WorkDatabase;

    const/4 v6, 0x1

    if-eqz v2, :cond_0

    .line 4
    new-instance v2, Lb/s/f$a;

    const/4 v7, 0x0

    invoke-direct {v2, v3, v5, v7}, Lb/s/f$a;-><init>(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V

    .line 5
    iput-boolean v6, v2, Lb/s/f$a;->h:Z

    goto :goto_0

    .line 6
    :cond_0
    sget-object v2, Lb/a0/y/k;->a:Ljava/lang/String;

    .line 7
    new-instance v2, Lb/s/f$a;

    const-string v7, "androidx.work.workdb"

    invoke-direct {v2, v3, v5, v7}, Lb/s/f$a;-><init>(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V

    .line 8
    new-instance v5, Lb/a0/y/h;

    invoke-direct {v5, v3}, Lb/a0/y/h;-><init>(Landroid/content/Context;)V

    .line 9
    iput-object v5, v2, Lb/s/f$a;->g:Lb/u/a/c$c;

    .line 10
    :goto_0
    iput-object v4, v2, Lb/s/f$a;->e:Ljava/util/concurrent/Executor;

    .line 11
    new-instance v4, Lb/a0/y/i;

    invoke-direct {v4}, Lb/a0/y/i;-><init>()V

    .line 12
    iget-object v5, v2, Lb/s/f$a;->d:Ljava/util/ArrayList;

    if-nez v5, :cond_1

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iput-object v5, v2, Lb/s/f$a;->d:Ljava/util/ArrayList;

    :cond_1
    iget-object v5, v2, Lb/s/f$a;->d:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-array v4, v6, [Lb/s/k/a;

    .line 13
    sget-object v5, Lb/a0/y/j;->a:Lb/s/k/a;

    const/4 v7, 0x0

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v4, v6, [Lb/s/k/a;

    new-instance v5, Lb/a0/y/j$h;

    const/4 v9, 0x3

    const/4 v10, 0x2

    invoke-direct {v5, v3, v10, v9}, Lb/a0/y/j$h;-><init>(Landroid/content/Context;II)V

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v4, v6, [Lb/s/k/a;

    sget-object v5, Lb/a0/y/j;->b:Lb/s/k/a;

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v4, v6, [Lb/s/k/a;

    sget-object v5, Lb/a0/y/j;->c:Lb/s/k/a;

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v4, v6, [Lb/s/k/a;

    new-instance v5, Lb/a0/y/j$h;

    const/4 v9, 0x5

    const/4 v10, 0x6

    invoke-direct {v5, v3, v9, v10}, Lb/a0/y/j$h;-><init>(Landroid/content/Context;II)V

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v4, v6, [Lb/s/k/a;

    sget-object v5, Lb/a0/y/j;->d:Lb/s/k/a;

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v4, v6, [Lb/s/k/a;

    sget-object v5, Lb/a0/y/j;->e:Lb/s/k/a;

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v4, v6, [Lb/s/k/a;

    sget-object v5, Lb/a0/y/j;->f:Lb/s/k/a;

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v4, v6, [Lb/s/k/a;

    new-instance v5, Lb/a0/y/j$i;

    invoke-direct {v5, v3}, Lb/a0/y/j$i;-><init>(Landroid/content/Context;)V

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v4, v6, [Lb/s/k/a;

    new-instance v5, Lb/a0/y/j$h;

    const/16 v9, 0xa

    const/16 v10, 0xb

    invoke-direct {v5, v3, v9, v10}, Lb/a0/y/j$h;-><init>(Landroid/content/Context;II)V

    aput-object v5, v4, v7

    invoke-virtual {v2, v4}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    new-array v3, v6, [Lb/s/k/a;

    sget-object v4, Lb/a0/y/j;->g:Lb/s/k/a;

    aput-object v4, v3, v7

    invoke-virtual {v2, v3}, Lb/s/f$a;->a([Lb/s/k/a;)Lb/s/f$a;

    .line 14
    iput-boolean v7, v2, Lb/s/f$a;->i:Z

    iput-boolean v6, v2, Lb/s/f$a;->j:Z

    .line 15
    sget-object v3, Lb/s/f$c;->d:Lb/s/f$c;

    iget-object v10, v2, Lb/s/f$a;->c:Landroid/content/Context;

    if-eqz v10, :cond_e

    iget-object v4, v2, Lb/s/f$a;->a:Ljava/lang/Class;

    if-eqz v4, :cond_d

    iget-object v4, v2, Lb/s/f$a;->e:Ljava/util/concurrent/Executor;

    if-nez v4, :cond_2

    iget-object v5, v2, Lb/s/f$a;->f:Ljava/util/concurrent/Executor;

    if-nez v5, :cond_2

    sget-object v4, Lb/c/a/a/a;->d:Ljava/util/concurrent/Executor;

    iput-object v4, v2, Lb/s/f$a;->f:Ljava/util/concurrent/Executor;

    goto :goto_1

    :cond_2
    if-eqz v4, :cond_3

    iget-object v5, v2, Lb/s/f$a;->f:Ljava/util/concurrent/Executor;

    if-nez v5, :cond_3

    iput-object v4, v2, Lb/s/f$a;->f:Ljava/util/concurrent/Executor;

    goto :goto_2

    :cond_3
    if-nez v4, :cond_4

    iget-object v4, v2, Lb/s/f$a;->f:Ljava/util/concurrent/Executor;

    if-eqz v4, :cond_4

    :goto_1
    iput-object v4, v2, Lb/s/f$a;->e:Ljava/util/concurrent/Executor;

    :cond_4
    :goto_2
    iget-object v4, v2, Lb/s/f$a;->g:Lb/u/a/c$c;

    if-nez v4, :cond_5

    new-instance v4, Lb/u/a/f/d;

    invoke-direct {v4}, Lb/u/a/f/d;-><init>()V

    iput-object v4, v2, Lb/s/f$a;->g:Lb/u/a/c$c;

    :cond_5
    new-instance v4, Lb/s/a;

    iget-object v11, v2, Lb/s/f$a;->b:Ljava/lang/String;

    iget-object v12, v2, Lb/s/f$a;->g:Lb/u/a/c$c;

    iget-object v13, v2, Lb/s/f$a;->k:Lb/s/f$d;

    iget-object v14, v2, Lb/s/f$a;->d:Ljava/util/ArrayList;

    iget-boolean v15, v2, Lb/s/f$a;->h:Z

    const-string v5, "activity"

    .line 16
    invoke-virtual {v10, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/app/ActivityManager;

    if-eqz v5, :cond_6

    .line 17
    invoke-virtual {v5}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    move-result v5

    if-nez v5, :cond_6

    move-object/from16 v16, v3

    goto :goto_3

    .line 18
    :cond_6
    sget-object v5, Lb/s/f$c;->c:Lb/s/f$c;

    move-object/from16 v16, v5

    .line 19
    :goto_3
    iget-object v5, v2, Lb/s/f$a;->e:Ljava/util/concurrent/Executor;

    iget-object v6, v2, Lb/s/f$a;->f:Ljava/util/concurrent/Executor;

    const/16 v19, 0x0

    iget-boolean v7, v2, Lb/s/f$a;->i:Z

    iget-boolean v9, v2, Lb/s/f$a;->j:Z

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    move/from16 v21, v9

    move-object v9, v4

    move-object/from16 v17, v5

    move-object/from16 v18, v6

    move/from16 v20, v7

    invoke-direct/range {v9 .. v24}, Lb/s/a;-><init>(Landroid/content/Context;Ljava/lang/String;Lb/u/a/c$c;Lb/s/f$d;Ljava/util/List;ZLb/s/f$c;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;)V

    iget-object v2, v2, Lb/s/f$a;->a:Ljava/lang/Class;

    .line 20
    invoke-virtual {v2}, Ljava/lang/Class;->getPackage()Ljava/lang/Package;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Package;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v7

    add-int/lit8 v7, v7, 0x1

    invoke-virtual {v6, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v6

    :goto_4
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v9, 0x2e

    const/16 v10, 0x5f

    invoke-virtual {v6, v9, v10}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "_Impl"

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    :try_start_0
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_8

    move-object v5, v6

    goto :goto_5

    :cond_8
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "."

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    :goto_5
    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    check-cast v2, Lb/s/f;

    .line 22
    invoke-virtual {v2, v4}, Lb/s/f;->f(Lb/s/a;)Lb/u/a/c;

    move-result-object v5

    iput-object v5, v2, Lb/s/f;->c:Lb/u/a/c;

    instance-of v6, v5, Lb/s/i;

    if-eqz v6, :cond_9

    move-object v6, v5

    check-cast v6, Lb/s/i;

    .line 23
    iput-object v4, v6, Lb/s/i;->g:Lb/s/a;

    .line 24
    :cond_9
    iget-object v6, v4, Lb/s/a;->g:Lb/s/f$c;

    if-ne v6, v3, :cond_a

    const/4 v3, 0x1

    goto :goto_6

    :cond_a
    const/4 v3, 0x0

    :goto_6
    invoke-interface {v5, v3}, Lb/u/a/c;->setWriteAheadLoggingEnabled(Z)V

    iget-object v5, v4, Lb/s/a;->e:Ljava/util/List;

    iput-object v5, v2, Lb/s/f;->g:Ljava/util/List;

    iget-object v5, v4, Lb/s/a;->h:Ljava/util/concurrent/Executor;

    iput-object v5, v2, Lb/s/f;->b:Ljava/util/concurrent/Executor;

    .line 25
    new-instance v5, Ljava/util/ArrayDeque;

    invoke-direct {v5}, Ljava/util/ArrayDeque;-><init>()V

    .line 26
    iget-boolean v4, v4, Lb/s/a;->f:Z

    iput-boolean v4, v2, Lb/s/f;->e:Z

    iput-boolean v3, v2, Lb/s/f;->f:Z

    .line 27
    move-object v9, v2

    check-cast v9, Landroidx/work/impl/WorkDatabase;

    .line 28
    invoke-direct/range {p0 .. p0}, Lb/a0/u;-><init>()V

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    new-instance v3, Lb/a0/m$a;

    .line 29
    iget v4, v0, Lb/a0/c;->f:I

    .line 30
    invoke-direct {v3, v4}, Lb/a0/m$a;-><init>(I)V

    .line 31
    const-class v4, Lb/a0/m;

    monitor-enter v4

    :try_start_1
    sput-object v3, Lb/a0/m;->a:Lb/a0/m;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v4

    const/4 v3, 0x2

    new-array v3, v3, [Lb/a0/y/e;

    .line 32
    sget-object v4, Lb/a0/y/f;->a:Ljava/lang/String;

    new-instance v4, Lb/a0/y/p/c/b;

    invoke-direct {v4, v2, v1}, Lb/a0/y/p/c/b;-><init>(Landroid/content/Context;Lb/a0/y/l;)V

    const-class v5, Landroidx/work/impl/background/systemjob/SystemJobService;

    const/4 v6, 0x1

    invoke-static {v2, v5, v6}, Lb/a0/y/t/g;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v5

    sget-object v7, Lb/a0/y/f;->a:Ljava/lang/String;

    const/4 v10, 0x0

    new-array v11, v10, [Ljava/lang/Throwable;

    const-string v12, "Created SystemJobScheduler and enabled SystemJobService"

    invoke-virtual {v5, v7, v12, v11}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    aput-object v4, v3, v10

    .line 33
    new-instance v4, Lb/a0/y/p/a/c;

    invoke-direct {v4, v2, v0, v8, v1}, Lb/a0/y/p/a/c;-><init>(Landroid/content/Context;Lb/a0/c;Lb/a0/y/t/t/a;Lb/a0/y/l;)V

    aput-object v4, v3, v6

    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    .line 34
    new-instance v11, Lb/a0/y/d;

    move-object v2, v11

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object v6, v9

    move-object v7, v10

    invoke-direct/range {v2 .. v7}, Lb/a0/y/d;-><init>(Landroid/content/Context;Lb/a0/c;Lb/a0/y/t/t/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 35
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iput-object v2, v1, Lb/a0/y/l;->a:Landroid/content/Context;

    iput-object v0, v1, Lb/a0/y/l;->b:Lb/a0/c;

    iput-object v8, v1, Lb/a0/y/l;->d:Lb/a0/y/t/t/a;

    iput-object v9, v1, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    iput-object v10, v1, Lb/a0/y/l;->e:Ljava/util/List;

    iput-object v11, v1, Lb/a0/y/l;->f:Lb/a0/y/d;

    new-instance v0, Lb/a0/y/t/h;

    invoke-direct {v0, v9}, Lb/a0/y/t/h;-><init>(Landroidx/work/impl/WorkDatabase;)V

    iput-object v0, v1, Lb/a0/y/l;->g:Lb/a0/y/t/h;

    const/4 v0, 0x0

    iput-boolean v0, v1, Lb/a0/y/l;->h:Z

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x18

    if-lt v0, v3, :cond_c

    invoke-virtual {v2}, Landroid/content/Context;->isDeviceProtectedStorage()Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_7

    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Cannot initialize WorkManager in direct boot mode"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_c
    :goto_7
    iget-object v0, v1, Lb/a0/y/l;->d:Lb/a0/y/t/t/a;

    new-instance v3, Landroidx/work/impl/utils/ForceStopRunnable;

    invoke-direct {v3, v2, v1}, Landroidx/work/impl/utils/ForceStopRunnable;-><init>(Landroid/content/Context;Lb/a0/y/l;)V

    check-cast v0, Lb/a0/y/t/t/b;

    .line 36
    iget-object v0, v0, Lb/a0/y/t/t/b;->a:Lb/a0/y/t/j;

    invoke-virtual {v0, v3}, Lb/a0/y/t/j;->execute(Ljava/lang/Runnable;)V

    return-void

    :catchall_0
    move-exception v0

    move-object v2, v0

    .line 37
    monitor-exit v4

    throw v2

    .line 38
    :catch_0
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v3, "Failed to create an instance of "

    invoke-static {v3}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_1
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v3, "Cannot access the constructor"

    invoke-static {v3}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_2
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v3, "cannot find implementation for "

    invoke-static {v3}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ". "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " does not exist"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 39
    :cond_d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "Must provide an abstract class that extends RoomDatabase"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "Cannot provide null context for the database."

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static b(Landroid/content/Context;)Lb/a0/y/l;
    .locals 2

    sget-object v0, Lb/a0/y/l;->l:Ljava/lang/Object;

    monitor-enter v0

    .line 1
    :try_start_0
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    sget-object v1, Lb/a0/y/l;->j:Lb/a0/y/l;

    if-eqz v1, :cond_0

    :goto_0
    monitor-exit v0

    goto :goto_1

    :cond_0
    sget-object v1, Lb/a0/y/l;->k:Lb/a0/y/l;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :goto_1
    if-nez v1, :cond_2

    .line 2
    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    instance-of v1, p0, Lb/a0/c$b;

    if-eqz v1, :cond_1

    move-object v1, p0

    check-cast v1, Lb/a0/c$b;

    invoke-interface {v1}, Lb/a0/c$b;->a()Lb/a0/c;

    move-result-object v1

    invoke-static {p0, v1}, Lb/a0/y/l;->c(Landroid/content/Context;Lb/a0/c;)V

    invoke-static {p0}, Lb/a0/y/l;->b(Landroid/content/Context;)Lb/a0/y/l;

    move-result-object v1

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v1, "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider."

    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    return-object v1

    :catchall_0
    move-exception p0

    .line 3
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p0

    .line 4
    :goto_3
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p0

    :catchall_1
    move-exception p0

    goto :goto_3
.end method

.method public static c(Landroid/content/Context;Lb/a0/c;)V
    .locals 4

    sget-object v0, Lb/a0/y/l;->l:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lb/a0/y/l;->j:Lb/a0/y/l;

    if-eqz v1, :cond_1

    sget-object v2, Lb/a0/y/l;->k:Lb/a0/y/l;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    :goto_0
    if-nez v1, :cond_3

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sget-object v1, Lb/a0/y/l;->k:Lb/a0/y/l;

    if-nez v1, :cond_2

    new-instance v1, Lb/a0/y/l;

    new-instance v2, Lb/a0/y/t/t/b;

    .line 1
    iget-object v3, p1, Lb/a0/c;->b:Ljava/util/concurrent/Executor;

    .line 2
    invoke-direct {v2, v3}, Lb/a0/y/t/t/b;-><init>(Ljava/util/concurrent/Executor;)V

    invoke-direct {v1, p0, p1, v2}, Lb/a0/y/l;-><init>(Landroid/content/Context;Lb/a0/c;Lb/a0/y/t/t/a;)V

    sput-object v1, Lb/a0/y/l;->k:Lb/a0/y/l;

    :cond_2
    sget-object p0, Lb/a0/y/l;->k:Lb/a0/y/l;

    sput-object p0, Lb/a0/y/l;->j:Lb/a0/y/l;

    :cond_3
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method


# virtual methods
.method public d()V
    .locals 2

    sget-object v0, Lb/a0/y/l;->l:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, p0, Lb/a0/y/l;->h:Z

    iget-object v1, p0, Lb/a0/y/l;->i:Landroid/content/BroadcastReceiver$PendingResult;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    const/4 v1, 0x0

    iput-object v1, p0, Lb/a0/y/l;->i:Landroid/content/BroadcastReceiver$PendingResult;

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public e()V
    .locals 4

    .line 1
    iget-object v0, p0, Lb/a0/y/l;->a:Landroid/content/Context;

    .line 2
    sget-object v1, Lb/a0/y/p/c/b;->f:Ljava/lang/String;

    const-string v1, "jobscheduler"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/job/JobScheduler;

    if-eqz v1, :cond_0

    invoke-static {v0, v1}, Lb/a0/y/p/c/b;->e(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/job/JobInfo;

    invoke-virtual {v2}, Landroid/app/job/JobInfo;->getId()I

    move-result v2

    invoke-static {v1, v2}, Lb/a0/y/p/c/b;->a(Landroid/app/job/JobScheduler;I)V

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 4
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v0

    check-cast v0, Lb/a0/y/s/r;

    .line 5
    iget-object v1, v0, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->b()V

    iget-object v1, v0, Lb/a0/y/s/r;->i:Lb/s/j;

    invoke-virtual {v1}, Lb/s/j;->a()Lb/u/a/f/f;

    move-result-object v1

    iget-object v2, v0, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v2}, Lb/s/f;->c()V

    :try_start_0
    invoke-virtual {v1}, Lb/u/a/f/f;->a()I

    iget-object v2, v0, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v2}, Lb/s/f;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v2, v0, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v2}, Lb/s/f;->g()V

    iget-object v0, v0, Lb/a0/y/s/r;->i:Lb/s/j;

    .line 6
    iget-object v2, v0, Lb/s/j;->c:Lb/u/a/f/f;

    if-ne v1, v2, :cond_1

    iget-object v0, v0, Lb/s/j;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 7
    :cond_1
    iget-object v0, p0, Lb/a0/y/l;->b:Lb/a0/c;

    .line 8
    iget-object v1, p0, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 9
    iget-object v2, p0, Lb/a0/y/l;->e:Ljava/util/List;

    .line 10
    invoke-static {v0, v1, v2}, Lb/a0/y/f;->a(Lb/a0/c;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    return-void

    :catchall_0
    move-exception v2

    .line 11
    iget-object v3, v0, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v3}, Lb/s/f;->g()V

    iget-object v0, v0, Lb/a0/y/s/r;->i:Lb/s/j;

    invoke-virtual {v0, v1}, Lb/s/j;->c(Lb/u/a/f/f;)V

    throw v2
.end method

.method public f(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lb/a0/y/l;->d:Lb/a0/y/t/t/a;

    new-instance v1, Lb/a0/y/t/l;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lb/a0/y/t/l;-><init>(Lb/a0/y/l;Ljava/lang/String;Z)V

    check-cast v0, Lb/a0/y/t/t/b;

    .line 1
    iget-object p1, v0, Lb/a0/y/t/t/b;->a:Lb/a0/y/t/j;

    invoke-virtual {p1, v1}, Lb/a0/y/t/j;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
