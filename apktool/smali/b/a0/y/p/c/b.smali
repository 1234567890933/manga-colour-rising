.class public Lb/a0/y/p/c/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/y/e;


# static fields
.field public static final f:Ljava/lang/String;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Landroid/app/job/JobScheduler;

.field public final d:Lb/a0/y/l;

.field public final e:Lb/a0/y/p/c/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "SystemJobScheduler"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/p/c/b;->f:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb/a0/y/l;)V
    .locals 2

    const-string v0, "jobscheduler"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/job/JobScheduler;

    new-instance v1, Lb/a0/y/p/c/a;

    invoke-direct {v1, p1}, Lb/a0/y/p/c/a;-><init>(Landroid/content/Context;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/p/c/b;->b:Landroid/content/Context;

    iput-object p2, p0, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    iput-object v0, p0, Lb/a0/y/p/c/b;->c:Landroid/app/job/JobScheduler;

    iput-object v1, p0, Lb/a0/y/p/c/b;->e:Lb/a0/y/p/c/a;

    return-void
.end method

.method public static a(Landroid/app/job/JobScheduler;I)V
    .locals 6

    :try_start_0
    invoke-virtual {p0, p1}, Landroid/app/job/JobScheduler;->cancel(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/p/c/b;->f:Ljava/lang/String;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Object;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const/4 v5, 0x0

    aput-object p1, v4, v5

    const-string p1, "Exception while trying to cancel job (%d)"

    invoke-static {v2, p1, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-array v2, v3, [Ljava/lang/Throwable;

    aput-object p0, v2, v5

    invoke-virtual {v0, v1, p1, v2}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public static d(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/app/job/JobScheduler;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    invoke-static {p0, p1}, Lb/a0/y/p/c/b;->e(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    move-result-object p0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x2

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/job/JobInfo;

    invoke-static {v0}, Lb/a0/y/p/c/b;->g(Landroid/app/job/JobInfo;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroid/app/job/JobInfo;->getId()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    return-object p1
.end method

.method public static e(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/app/job/JobScheduler;",
            ")",
            "Ljava/util/List<",
            "Landroid/app/job/JobInfo;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p1}, Landroid/app/job/JobScheduler;->getAllPendingJobs()Ljava/util/List;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v1

    sget-object v2, Lb/a0/y/p/c/b;->f:Ljava/lang/String;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Throwable;

    const/4 v4, 0x0

    aput-object p1, v3, v4

    const-string p1, "getAllPendingJobs() is not reliable on this device."

    invoke-virtual {v1, v2, p1, v3}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    move-object p1, v0

    :goto_0
    if-nez p1, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v1, Landroid/content/ComponentName;

    const-class v2, Landroidx/work/impl/background/systemjob/SystemJobService;

    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/job/JobInfo;

    invoke-virtual {p1}, Landroid/app/job/JobInfo;->getService()Landroid/content/ComponentName;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/ComponentName;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    return-object v0
.end method

.method public static g(Landroid/app/job/JobInfo;)Ljava/lang/String;
    .locals 2

    const-string v0, "EXTRA_WORK_SPEC_ID"

    invoke-virtual {p0}, Landroid/app/job/JobInfo;->getExtras()Landroid/os/PersistableBundle;

    move-result-object p0

    if-eqz p0, :cond_0

    :try_start_0
    invoke-virtual {p0, v0}, Landroid/os/PersistableBundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0, v0}, Landroid/os/PersistableBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public b(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lb/a0/y/p/c/b;->b:Landroid/content/Context;

    iget-object v1, p0, Lb/a0/y/p/c/b;->c:Landroid/app/job/JobScheduler;

    invoke-static {v0, v1, p1}, Lb/a0/y/p/c/b;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object v2, p0, Lb/a0/y/p/c/b;->c:Landroid/app/job/JobScheduler;

    invoke-static {v2, v1}, Lb/a0/y/p/c/b;->a(Landroid/app/job/JobScheduler;I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    .line 1
    iget-object v0, v0, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->n()Lb/a0/y/s/h;

    move-result-object v0

    check-cast v0, Lb/a0/y/s/i;

    invoke-virtual {v0, p1}, Lb/a0/y/s/i;->c(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public varargs c([Lb/a0/y/s/p;)V
    .locals 10

    iget-object v0, p0, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    .line 1
    iget-object v0, v0, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    new-instance v1, Lb/a0/y/t/f;

    invoke-direct {v1, v0}, Lb/a0/y/t/f;-><init>(Landroidx/work/impl/WorkDatabase;)V

    array-length v2, p1

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_7

    aget-object v5, p1, v4

    invoke-virtual {v0}, Lb/s/f;->c()V

    :try_start_0
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v6

    iget-object v7, v5, Lb/a0/y/s/p;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v6, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v6, v7}, Lb/a0/y/s/r;->i(Ljava/lang/String;)Lb/a0/y/s/p;

    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-string v7, "Skipping scheduling "

    if-nez v6, :cond_0

    :try_start_2
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v6

    sget-object v8, Lb/a0/y/p/c/b;->f:Ljava/lang/String;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v5, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " because it\'s no longer in the DB"

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-array v7, v3, [Ljava/lang/Throwable;

    invoke-virtual {v6, v8, v5, v7}, Lb/a0/m;->f(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto/16 :goto_3

    :cond_0
    iget-object v6, v6, Lb/a0/y/s/p;->b:Lb/a0/t;

    sget-object v8, Lb/a0/t;->b:Lb/a0/t;

    if-eq v6, v8, :cond_1

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v6

    sget-object v8, Lb/a0/y/p/c/b;->f:Ljava/lang/String;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v5, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " because it is no longer enqueued"

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-array v7, v3, [Ljava/lang/Throwable;

    invoke-virtual {v6, v8, v5, v7}, Lb/a0/m;->f(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto/16 :goto_3

    :cond_1
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->n()Lb/a0/y/s/h;

    move-result-object v6

    iget-object v7, v5, Lb/a0/y/s/p;->a:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    check-cast v6, Lb/a0/y/s/i;

    :try_start_3
    invoke-virtual {v6, v7}, Lb/a0/y/s/i;->a(Ljava/lang/String;)Lb/a0/y/s/g;

    move-result-object v6

    if-eqz v6, :cond_2

    iget v7, v6, Lb/a0/y/s/g;->b:I

    goto :goto_1

    :cond_2
    iget-object v7, p0, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    .line 3
    iget-object v7, v7, Lb/a0/y/l;->b:Lb/a0/c;

    .line 4
    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, p0, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    .line 5
    iget-object v7, v7, Lb/a0/y/l;->b:Lb/a0/c;

    .line 6
    iget v7, v7, Lb/a0/c;->g:I

    .line 7
    invoke-virtual {v1, v3, v7}, Lb/a0/y/t/f;->b(II)I

    move-result v7

    :goto_1
    if-nez v6, :cond_3

    new-instance v6, Lb/a0/y/s/g;

    iget-object v8, v5, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-direct {v6, v8, v7}, Lb/a0/y/s/g;-><init>(Ljava/lang/String;I)V

    iget-object v8, p0, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    .line 8
    iget-object v8, v8, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 9
    invoke-virtual {v8}, Landroidx/work/impl/WorkDatabase;->n()Lb/a0/y/s/h;

    move-result-object v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast v8, Lb/a0/y/s/i;

    :try_start_4
    invoke-virtual {v8, v6}, Lb/a0/y/s/i;->b(Lb/a0/y/s/g;)V

    :cond_3
    invoke-virtual {p0, v5, v7}, Lb/a0/y/p/c/b;->h(Lb/a0/y/s/p;I)V

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x17

    if-ne v6, v8, :cond_6

    iget-object v6, p0, Lb/a0/y/p/c/b;->b:Landroid/content/Context;

    iget-object v8, p0, Lb/a0/y/p/c/b;->c:Landroid/app/job/JobScheduler;

    iget-object v9, v5, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-static {v6, v8, v9}, Lb/a0/y/p/c/b;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/List;

    move-result-object v6

    if-eqz v6, :cond_6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v7

    if-ltz v7, :cond_4

    invoke-interface {v6, v7}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    :cond_4
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_5

    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    goto :goto_2

    :cond_5
    iget-object v6, p0, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    .line 10
    iget-object v6, v6, Lb/a0/y/l;->b:Lb/a0/c;

    .line 11
    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v6, p0, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    .line 12
    iget-object v6, v6, Lb/a0/y/l;->b:Lb/a0/c;

    .line 13
    iget v6, v6, Lb/a0/c;->g:I

    .line 14
    invoke-virtual {v1, v3, v6}, Lb/a0/y/t/f;->b(II)I

    move-result v6

    :goto_2
    invoke-virtual {p0, v5, v6}, Lb/a0/y/p/c/b;->h(Lb/a0/y/s/p;I)V

    :cond_6
    :goto_3
    invoke-virtual {v0}, Lb/s/f;->k()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-virtual {v0}, Lb/s/f;->g()V

    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_0

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, Lb/s/f;->g()V

    throw p1

    :cond_7
    return-void
.end method

.method public f()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public h(Lb/a0/y/s/p;I)V
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v0, v1, Lb/a0/y/p/c/b;->e:Lb/a0/y/p/c/a;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v4, v2, Lb/a0/y/s/p;->j:Lb/a0/d;

    new-instance v5, Landroid/os/PersistableBundle;

    invoke-direct {v5}, Landroid/os/PersistableBundle;-><init>()V

    iget-object v6, v2, Lb/a0/y/s/p;->a:Ljava/lang/String;

    const-string v7, "EXTRA_WORK_SPEC_ID"

    invoke-virtual {v5, v7, v6}, Landroid/os/PersistableBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lb/a0/y/s/p;->c()Z

    move-result v6

    const-string v7, "EXTRA_IS_PERIODIC"

    invoke-virtual {v5, v7, v6}, Landroid/os/PersistableBundle;->putBoolean(Ljava/lang/String;Z)V

    new-instance v6, Landroid/app/job/JobInfo$Builder;

    iget-object v0, v0, Lb/a0/y/p/c/a;->a:Landroid/content/ComponentName;

    move/from16 v7, p2

    invoke-direct {v6, v7, v0}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 2
    iget-boolean v0, v4, Lb/a0/d;->b:Z

    .line 3
    invoke-virtual {v6, v0}, Landroid/app/job/JobInfo$Builder;->setRequiresCharging(Z)Landroid/app/job/JobInfo$Builder;

    move-result-object v0

    .line 4
    iget-boolean v6, v4, Lb/a0/d;->c:Z

    .line 5
    invoke-virtual {v0, v6}, Landroid/app/job/JobInfo$Builder;->setRequiresDeviceIdle(Z)Landroid/app/job/JobInfo$Builder;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    move-result-object v0

    .line 6
    iget-object v5, v4, Lb/a0/d;->a:Lb/a0/n;

    const/4 v6, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/16 v10, 0x1e

    const/16 v11, 0x1a

    const/16 v12, 0x18

    const/4 v13, 0x0

    if-lt v3, v10, :cond_0

    .line 7
    sget-object v10, Lb/a0/n;->g:Lb/a0/n;

    if-ne v5, v10, :cond_0

    new-instance v5, Landroid/net/NetworkRequest$Builder;

    invoke-direct {v5}, Landroid/net/NetworkRequest$Builder;-><init>()V

    const/16 v10, 0x19

    invoke-virtual {v5, v10}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    move-result-object v5

    invoke-virtual {v0, v5}, Landroid/app/job/JobInfo$Builder;->setRequiredNetwork(Landroid/net/NetworkRequest;)Landroid/app/job/JobInfo$Builder;

    goto :goto_3

    .line 8
    :cond_0
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    if-eqz v10, :cond_6

    if-eq v10, v9, :cond_5

    if-eq v10, v8, :cond_4

    if-eq v10, v6, :cond_2

    const/4 v14, 0x4

    if-eq v10, v14, :cond_1

    goto :goto_0

    :cond_1
    if-lt v3, v11, :cond_3

    goto :goto_2

    :cond_2
    if-lt v3, v12, :cond_3

    move v14, v6

    goto :goto_2

    :cond_3
    :goto_0
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v10

    sget-object v14, Lb/a0/y/p/c/a;->b:Ljava/lang/String;

    new-array v15, v9, [Ljava/lang/Object;

    aput-object v5, v15, v13

    const-string v5, "API version too low. Cannot convert network type value %s"

    invoke-static {v5, v15}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    new-array v15, v13, [Ljava/lang/Throwable;

    invoke-virtual {v10, v14, v5, v15}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_4
    move v14, v8

    goto :goto_2

    :cond_5
    :goto_1
    move v14, v9

    goto :goto_2

    :cond_6
    move v14, v13

    .line 9
    :goto_2
    invoke-virtual {v0, v14}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 10
    :goto_3
    iget-boolean v5, v4, Lb/a0/d;->c:Z

    if-nez v5, :cond_8

    .line 11
    iget-object v5, v2, Lb/a0/y/s/p;->l:Lb/a0/a;

    sget-object v10, Lb/a0/a;->c:Lb/a0/a;

    if-ne v5, v10, :cond_7

    move v5, v13

    goto :goto_4

    :cond_7
    move v5, v9

    :goto_4
    iget-wide v14, v2, Lb/a0/y/s/p;->m:J

    invoke-virtual {v0, v14, v15, v5}, Landroid/app/job/JobInfo$Builder;->setBackoffCriteria(JI)Landroid/app/job/JobInfo$Builder;

    :cond_8
    invoke-virtual/range {p1 .. p1}, Lb/a0/y/s/p;->a()J

    move-result-wide v14

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v16

    sub-long v14, v14, v16

    const-wide/16 v6, 0x0

    invoke-static {v14, v15, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v14

    const/16 v10, 0x1c

    if-gt v3, v10, :cond_9

    goto :goto_5

    :cond_9
    cmp-long v10, v14, v6

    if-lez v10, :cond_a

    :goto_5
    invoke-virtual {v0, v14, v15}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    goto :goto_6

    :cond_a
    iget-boolean v10, v2, Lb/a0/y/s/p;->q:Z

    if-nez v10, :cond_b

    invoke-virtual {v0, v9}, Landroid/app/job/JobInfo$Builder;->setImportantWhileForeground(Z)Landroid/app/job/JobInfo$Builder;

    :cond_b
    :goto_6
    if-lt v3, v12, :cond_d

    invoke-virtual {v4}, Lb/a0/d;->a()Z

    move-result v10

    if-eqz v10, :cond_d

    .line 12
    iget-object v10, v4, Lb/a0/d;->h:Lb/a0/e;

    .line 13
    iget-object v10, v10, Lb/a0/e;->a:Ljava/util/Set;

    .line 14
    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_7
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_c

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lb/a0/e$a;

    .line 15
    iget-boolean v5, v12, Lb/a0/e$a;->b:Z

    .line 16
    new-instance v8, Landroid/app/job/JobInfo$TriggerContentUri;

    .line 17
    iget-object v12, v12, Lb/a0/e$a;->a:Landroid/net/Uri;

    .line 18
    invoke-direct {v8, v12, v5}, Landroid/app/job/JobInfo$TriggerContentUri;-><init>(Landroid/net/Uri;I)V

    .line 19
    invoke-virtual {v0, v8}, Landroid/app/job/JobInfo$Builder;->addTriggerContentUri(Landroid/app/job/JobInfo$TriggerContentUri;)Landroid/app/job/JobInfo$Builder;

    const/4 v8, 0x2

    goto :goto_7

    .line 20
    :cond_c
    iget-wide v9, v4, Lb/a0/d;->f:J

    .line 21
    invoke-virtual {v0, v9, v10}, Landroid/app/job/JobInfo$Builder;->setTriggerContentUpdateDelay(J)Landroid/app/job/JobInfo$Builder;

    .line 22
    iget-wide v8, v4, Lb/a0/d;->g:J

    .line 23
    invoke-virtual {v0, v8, v9}, Landroid/app/job/JobInfo$Builder;->setTriggerContentMaxDelay(J)Landroid/app/job/JobInfo$Builder;

    :cond_d
    invoke-virtual {v0, v13}, Landroid/app/job/JobInfo$Builder;->setPersisted(Z)Landroid/app/job/JobInfo$Builder;

    if-lt v3, v11, :cond_e

    .line 24
    iget-boolean v8, v4, Lb/a0/d;->d:Z

    .line 25
    invoke-virtual {v0, v8}, Landroid/app/job/JobInfo$Builder;->setRequiresBatteryNotLow(Z)Landroid/app/job/JobInfo$Builder;

    .line 26
    iget-boolean v4, v4, Lb/a0/d;->e:Z

    .line 27
    invoke-virtual {v0, v4}, Landroid/app/job/JobInfo$Builder;->setRequiresStorageNotLow(Z)Landroid/app/job/JobInfo$Builder;

    :cond_e
    iget v4, v2, Lb/a0/y/s/p;->k:I

    if-lez v4, :cond_f

    const/4 v4, 0x1

    goto :goto_8

    :cond_f
    move v4, v13

    :goto_8
    cmp-long v6, v14, v6

    if-lez v6, :cond_10

    const/4 v6, 0x1

    goto :goto_9

    :cond_10
    move v6, v13

    :goto_9
    invoke-static {}, Lb/i/b/e;->A()Z

    move-result v7

    if-eqz v7, :cond_11

    iget-boolean v7, v2, Lb/a0/y/s/p;->q:Z

    if-eqz v7, :cond_11

    if-nez v4, :cond_11

    if-nez v6, :cond_11

    const/4 v4, 0x1

    invoke-virtual {v0, v4}, Landroid/app/job/JobInfo$Builder;->setExpedited(Z)Landroid/app/job/JobInfo$Builder;

    :cond_11
    invoke-virtual {v0}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    move-result-object v0

    .line 28
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v4

    sget-object v6, Lb/a0/y/p/c/b;->f:Ljava/lang/String;

    const/4 v7, 0x2

    new-array v8, v7, [Ljava/lang/Object;

    iget-object v7, v2, Lb/a0/y/s/p;->a:Ljava/lang/String;

    aput-object v7, v8, v13

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 v5, 0x1

    aput-object v7, v8, v5

    const-string v7, "Scheduling work ID %s Job ID %s"

    invoke-static {v7, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    new-array v8, v13, [Ljava/lang/Throwable;

    invoke-virtual {v4, v6, v7, v8}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    :try_start_0
    iget-object v4, v1, Lb/a0/y/p/c/b;->c:Landroid/app/job/JobScheduler;

    invoke-virtual {v4, v0}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    move-result v0

    if-nez v0, :cond_12

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    const-string v4, "Unable to schedule work ID %s"

    const/4 v5, 0x1

    new-array v7, v5, [Ljava/lang/Object;

    iget-object v8, v2, Lb/a0/y/s/p;->a:Ljava/lang/String;

    aput-object v8, v7, v13

    invoke-static {v4, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    new-array v7, v13, [Ljava/lang/Throwable;

    invoke-virtual {v0, v6, v4, v7}, Lb/a0/m;->f(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-boolean v0, v2, Lb/a0/y/s/p;->q:Z

    if-eqz v0, :cond_12

    iget-object v0, v2, Lb/a0/y/s/p;->r:Lb/a0/q;

    sget-object v4, Lb/a0/q;->b:Lb/a0/q;

    if-ne v0, v4, :cond_12

    iput-boolean v13, v2, Lb/a0/y/s/p;->q:Z

    const-string v0, "Scheduling a non-expedited job (work ID %s)"

    const/4 v4, 0x1

    new-array v7, v4, [Ljava/lang/Object;

    iget-object v4, v2, Lb/a0/y/s/p;->a:Ljava/lang/String;

    aput-object v4, v7, v13

    invoke-static {v0, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v4

    new-array v7, v13, [Ljava/lang/Throwable;

    invoke-virtual {v4, v6, v0, v7}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    invoke-virtual/range {p0 .. p2}, Lb/a0/y/p/c/b;->h(Lb/a0/y/s/p;I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_a

    :catchall_0
    move-exception v0

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v3

    sget-object v4, Lb/a0/y/p/c/b;->f:Ljava/lang/String;

    const/4 v5, 0x1

    new-array v6, v5, [Ljava/lang/Object;

    aput-object v2, v6, v13

    const-string v2, "Unable to schedule %s"

    invoke-static {v2, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v5, v5, [Ljava/lang/Throwable;

    aput-object v0, v5, v13

    invoke-virtual {v3, v4, v2, v5}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    :cond_12
    :goto_a
    return-void

    :catch_0
    move-exception v0

    iget-object v2, v1, Lb/a0/y/p/c/b;->b:Landroid/content/Context;

    iget-object v4, v1, Lb/a0/y/p/c/b;->c:Landroid/app/job/JobScheduler;

    invoke-static {v2, v4}, Lb/a0/y/p/c/b;->e(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_13

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    goto :goto_b

    :cond_13
    move v2, v13

    :goto_b
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v4

    const/4 v6, 0x3

    new-array v6, v6, [Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v6, v13

    iget-object v2, v1, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    .line 29
    iget-object v2, v2, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 30
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v2

    check-cast v2, Lb/a0/y/s/r;

    invoke-virtual {v2}, Lb/a0/y/s/r;->e()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v5, 0x1

    aput-object v2, v6, v5

    iget-object v2, v1, Lb/a0/y/p/c/b;->d:Lb/a0/y/l;

    .line 31
    iget-object v2, v2, Lb/a0/y/l;->b:Lb/a0/c;

    const/16 v5, 0x17

    if-ne v3, v5, :cond_14

    .line 32
    iget v2, v2, Lb/a0/c;->h:I

    const/4 v3, 0x2

    div-int/2addr v2, v3

    goto :goto_c

    :cond_14
    const/4 v3, 0x2

    iget v2, v2, Lb/a0/c;->h:I

    .line 33
    :goto_c
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v6, v3

    const-string v2, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d."

    invoke-static {v4, v2, v6}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v3

    sget-object v4, Lb/a0/y/p/c/b;->f:Ljava/lang/String;

    new-array v5, v13, [Ljava/lang/Throwable;

    invoke-virtual {v3, v4, v2, v5}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    new-instance v3, Ljava/lang/IllegalStateException;

    invoke-direct {v3, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v3
.end method
