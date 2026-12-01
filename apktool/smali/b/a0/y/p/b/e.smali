.class public Lb/a0/y/p/b/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/y/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a0/y/p/b/e$c;,
        Lb/a0/y/p/b/e$b;,
        Lb/a0/y/p/b/e$d;
    }
.end annotation


# static fields
.field public static final l:Ljava/lang/String;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lb/a0/y/t/t/a;

.field public final d:Lb/a0/y/t/r;

.field public final e:Lb/a0/y/d;

.field public final f:Lb/a0/y/l;

.field public final g:Lb/a0/y/p/b/b;

.field public final h:Landroid/os/Handler;

.field public final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field

.field public j:Landroid/content/Intent;

.field public k:Lb/a0/y/p/b/e$c;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "SystemAlarmDispatcher"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/p/b/e;->l:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iput-object v0, p0, Lb/a0/y/p/b/e;->b:Landroid/content/Context;

    new-instance v1, Lb/a0/y/p/b/b;

    invoke-direct {v1, v0}, Lb/a0/y/p/b/b;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Lb/a0/y/p/b/e;->g:Lb/a0/y/p/b/b;

    new-instance v0, Lb/a0/y/t/r;

    invoke-direct {v0}, Lb/a0/y/t/r;-><init>()V

    iput-object v0, p0, Lb/a0/y/p/b/e;->d:Lb/a0/y/t/r;

    invoke-static {p1}, Lb/a0/y/l;->b(Landroid/content/Context;)Lb/a0/y/l;

    move-result-object p1

    iput-object p1, p0, Lb/a0/y/p/b/e;->f:Lb/a0/y/l;

    .line 2
    iget-object v0, p1, Lb/a0/y/l;->f:Lb/a0/y/d;

    .line 3
    iput-object v0, p0, Lb/a0/y/p/b/e;->e:Lb/a0/y/d;

    .line 4
    iget-object p1, p1, Lb/a0/y/l;->d:Lb/a0/y/t/t/a;

    .line 5
    iput-object p1, p0, Lb/a0/y/p/b/e;->c:Lb/a0/y/t/t/a;

    invoke-virtual {v0, p0}, Lb/a0/y/d;->b(Lb/a0/y/b;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lb/a0/y/p/b/e;->i:Ljava/util/List;

    const/4 p1, 0x0

    iput-object p1, p0, Lb/a0/y/p/b/e;->j:Landroid/content/Intent;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Lb/a0/y/p/b/e;->h:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Z)V
    .locals 4

    new-instance v0, Lb/a0/y/p/b/e$b;

    iget-object v1, p0, Lb/a0/y/p/b/e;->b:Landroid/content/Context;

    .line 1
    sget-object v2, Lb/a0/y/p/b/b;->e:Ljava/lang/String;

    new-instance v2, Landroid/content/Intent;

    const-class v3, Landroidx/work/impl/background/systemalarm/SystemAlarmService;

    invoke-direct {v2, v1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "ACTION_EXECUTION_COMPLETED"

    invoke-virtual {v2, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "KEY_WORKSPEC_ID"

    invoke-virtual {v2, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "KEY_NEEDS_RESCHEDULE"

    invoke-virtual {v2, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const/4 p1, 0x0

    .line 2
    invoke-direct {v0, p0, v2, p1}, Lb/a0/y/p/b/e$b;-><init>(Lb/a0/y/p/b/e;Landroid/content/Intent;I)V

    .line 3
    iget-object p1, p0, Lb/a0/y/p/b/e;->h:Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public b(Landroid/content/Intent;I)Z
    .locals 7

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/p/b/e;->l:Ljava/lang/String;

    const-string v2, "Adding command %s (%s)"

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object p1, v3, v4

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v6, 0x1

    aput-object v5, v3, v6

    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v3, v4, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v2, v3}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    invoke-virtual {p0}, Lb/a0/y/p/b/e;->c()V

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object p1

    const-string p2, "Unknown command. Ignoring"

    new-array v0, v4, [Ljava/lang/Throwable;

    invoke-virtual {p1, v1, p2, v0}, Lb/a0/m;->f(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    return v4

    :cond_0
    const-string v1, "ACTION_CONSTRAINTS_CHANGED"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "ACTION_CONSTRAINTS_CHANGED"

    .line 1
    invoke-virtual {p0}, Lb/a0/y/p/b/e;->c()V

    iget-object v1, p0, Lb/a0/y/p/b/e;->i:Ljava/util/List;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lb/a0/y/p/b/e;->i:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/Intent;

    invoke-virtual {v3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    monitor-exit v1

    move v0, v6

    goto :goto_0

    :cond_2
    monitor-exit v1

    move v0, v4

    :goto_0
    if-eqz v0, :cond_3

    return v4

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_3
    const-string v0, "KEY_START_ID"

    .line 2
    invoke-virtual {p1, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    iget-object p2, p0, Lb/a0/y/p/b/e;->i:Ljava/util/List;

    monitor-enter p2

    :try_start_1
    iget-object v0, p0, Lb/a0/y/p/b/e;->i:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    move v4, v6

    :cond_4
    iget-object v0, p0, Lb/a0/y/p/b/e;->i:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-nez v4, :cond_5

    invoke-virtual {p0}, Lb/a0/y/p/b/e;->e()V

    :cond_5
    monitor-exit p2

    return v6

    :catchall_1
    move-exception p1

    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw p1
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, Lb/a0/y/p/b/e;->h:Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Needs to be invoked on the main thread."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public d()V
    .locals 4

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/p/b/e;->l:Ljava/lang/String;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Throwable;

    const-string v3, "Destroying SystemAlarmDispatcher"

    invoke-virtual {v0, v1, v3, v2}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v0, p0, Lb/a0/y/p/b/e;->e:Lb/a0/y/d;

    invoke-virtual {v0, p0}, Lb/a0/y/d;->e(Lb/a0/y/b;)V

    iget-object v0, p0, Lb/a0/y/p/b/e;->d:Lb/a0/y/t/r;

    .line 1
    iget-object v1, v0, Lb/a0/y/t/r;->b:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v1}, Ljava/util/concurrent/ScheduledExecutorService;->isShutdown()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v0, v0, Lb/a0/y/t/r;->b:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ScheduledExecutorService;->shutdownNow()Ljava/util/List;

    :cond_0
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lb/a0/y/p/b/e;->k:Lb/a0/y/p/b/e$c;

    return-void
.end method

.method public final e()V
    .locals 3

    invoke-virtual {p0}, Lb/a0/y/p/b/e;->c()V

    iget-object v0, p0, Lb/a0/y/p/b/e;->b:Landroid/content/Context;

    const-string v1, "ProcessCommand"

    invoke-static {v0, v1}, Lb/a0/y/t/m;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object v0

    :try_start_0
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->acquire()V

    iget-object v1, p0, Lb/a0/y/p/b/e;->f:Lb/a0/y/l;

    .line 1
    iget-object v1, v1, Lb/a0/y/l;->d:Lb/a0/y/t/t/a;

    .line 2
    new-instance v2, Lb/a0/y/p/b/e$a;

    invoke-direct {v2, p0}, Lb/a0/y/p/b/e$a;-><init>(Lb/a0/y/p/b/e;)V

    check-cast v1, Lb/a0/y/t/t/b;

    .line 3
    iget-object v1, v1, Lb/a0/y/t/t/b;->a:Lb/a0/y/t/j;

    invoke-virtual {v1, v2}, Lb/a0/y/t/j;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    throw v1
.end method
