.class public final Lc/d/b/a/e/a/zm;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lc/d/b/a/e/a/dt1;

.field public static final b:Lc/d/b/a/e/a/dt1;

.field public static final c:Lc/d/b/a/e/a/dt1;

.field public static final d:Ljava/util/concurrent/ScheduledExecutorService;

.field public static final e:Lc/d/b/a/e/a/dt1;

.field public static final f:Lc/d/b/a/e/a/dt1;


# direct methods
.method public static constructor <clinit>()V
    .locals 11

    new-instance v8, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v9, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v6, Ljava/util/concurrent/SynchronousQueue;

    invoke-direct {v6}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    new-instance v7, Lc/d/b/a/e/a/wm;

    const-string v0, "Default"

    invoke-direct {v7, v0}, Lc/d/b/a/e/a/wm;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x2

    const v2, 0x7fffffff

    const-wide/16 v3, 0xa

    move-object v0, v8

    move-object v5, v9

    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    new-instance v0, Lc/d/b/a/e/a/ym;

    invoke-direct {v0, v8}, Lc/d/b/a/e/a/ym;-><init>(Ljava/util/concurrent/Executor;)V

    sput-object v0, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    new-instance v8, Ljava/util/concurrent/ThreadPoolExecutor;

    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    new-instance v7, Lc/d/b/a/e/a/wm;

    const-string v0, "Loader"

    invoke-direct {v7, v0}, Lc/d/b/a/e/a/wm;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x5

    const/4 v2, 0x5

    const-wide/16 v3, 0xa

    move-object v0, v8

    move-object v5, v9

    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    const/4 v10, 0x1

    invoke-virtual {v8, v10}, Ljava/util/concurrent/ThreadPoolExecutor;->allowCoreThreadTimeOut(Z)V

    new-instance v0, Lc/d/b/a/e/a/ym;

    invoke-direct {v0, v8}, Lc/d/b/a/e/a/ym;-><init>(Ljava/util/concurrent/Executor;)V

    sput-object v0, Lc/d/b/a/e/a/zm;->b:Lc/d/b/a/e/a/dt1;

    new-instance v8, Ljava/util/concurrent/ThreadPoolExecutor;

    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    new-instance v7, Lc/d/b/a/e/a/wm;

    const-string v0, "Activeview"

    invoke-direct {v7, v0}, Lc/d/b/a/e/a/wm;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x1

    const/4 v2, 0x1

    const-wide/16 v3, 0xa

    move-object v0, v8

    move-object v5, v9

    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    invoke-virtual {v8, v10}, Ljava/util/concurrent/ThreadPoolExecutor;->allowCoreThreadTimeOut(Z)V

    new-instance v0, Lc/d/b/a/e/a/ym;

    invoke-direct {v0, v8}, Lc/d/b/a/e/a/ym;-><init>(Ljava/util/concurrent/Executor;)V

    sput-object v0, Lc/d/b/a/e/a/zm;->c:Lc/d/b/a/e/a/dt1;

    new-instance v0, Lc/d/b/a/e/a/vm;

    new-instance v1, Lc/d/b/a/e/a/wm;

    const-string v2, "Schedule"

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/wm;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/vm;-><init>(Ljava/util/concurrent/ThreadFactory;)V

    sput-object v0, Lc/d/b/a/e/a/zm;->d:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v0, Lc/d/b/a/e/a/xm;

    invoke-direct {v0}, Lc/d/b/a/e/a/xm;-><init>()V

    new-instance v1, Lc/d/b/a/e/a/ym;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/ym;-><init>(Ljava/util/concurrent/Executor;)V

    sput-object v1, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    sget-object v0, Lc/d/b/a/e/a/ns1;->b:Lc/d/b/a/e/a/ns1;

    new-instance v1, Lc/d/b/a/e/a/ym;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/ym;-><init>(Ljava/util/concurrent/Executor;)V

    sput-object v1, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    return-void
.end method
