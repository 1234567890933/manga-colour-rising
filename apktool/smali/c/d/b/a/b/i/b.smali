.class public abstract Lc/d/b/a/b/i/b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/b/a/b/i/b$d;,
        Lc/d/b/a/b/i/b$c;,
        Lc/d/b/a/b/i/b$b;,
        Lc/d/b/a/b/i/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Landroid/os/IInterface;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final v:[Lc/d/b/a/b/c;


# instance fields
.field public a:Lc/d/b/a/b/i/h0;

.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/b/i/e;

.field public final d:Lc/d/b/a/b/d;

.field public final e:Landroid/os/Handler;

.field public final f:Ljava/lang/Object;

.field public final g:Ljava/lang/Object;

.field public h:Lc/d/b/a/b/i/h;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "mServiceBrokerLock"
    .end annotation
.end field

.field public i:Lc/d/b/a/b/i/b$c;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public j:Landroid/os/IInterface;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "mLock"
    .end annotation
.end field

.field public final k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/d/b/a/b/i/u<",
            "*>;>;"
        }
    .end annotation
.end field

.field public l:Lc/d/b/a/b/i/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/b/i/w;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "mLock"
    .end annotation
.end field

.field public m:I
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "mLock"
    .end annotation
.end field

.field public final n:Lc/d/b/a/b/i/b$a;

.field public final o:Lc/d/b/a/b/i/b$b;

.field public final p:I

.field public final q:Ljava/lang/String;

.field public r:Lc/d/b/a/b/b;

.field public s:Z

.field public volatile t:Lc/d/b/a/b/i/z;

.field public u:Ljava/util/concurrent/atomic/AtomicInteger;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [Lc/d/b/a/b/c;

    sput-object v0, Lc/d/b/a/b/i/b;->v:[Lc/d/b/a/b/c;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;ILc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;Ljava/lang/String;)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Landroid/os/Looper;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .line 1
    sget-object p6, Lc/d/b/a/b/i/e;->a:Ljava/lang/Object;

    monitor-enter p6

    :try_start_0
    sget-object v0, Lc/d/b/a/b/i/e;->b:Lc/d/b/a/b/i/e;

    if-nez v0, :cond_0

    new-instance v0, Lc/d/b/a/b/i/g0;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/d/b/a/b/i/g0;-><init>(Landroid/content/Context;)V

    sput-object v0, Lc/d/b/a/b/i/e;->b:Lc/d/b/a/b/i/e;

    :cond_0
    monitor-exit p6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object p6, Lc/d/b/a/b/i/e;->b:Lc/d/b/a/b/i/e;

    .line 2
    sget-object v0, Lc/d/b/a/b/d;->b:Lc/d/b/a/b/d;

    const-string v1, "null reference"

    .line 3
    invoke-static {p4, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const-string v1, "null reference"

    invoke-static {p5, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lc/d/b/a/b/i/b;->f:Ljava/lang/Object;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lc/d/b/a/b/i/b;->g:Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lc/d/b/a/b/i/b;->k:Ljava/util/ArrayList;

    const/4 v1, 0x1

    iput v1, p0, Lc/d/b/a/b/i/b;->m:I

    const/4 v1, 0x0

    iput-object v1, p0, Lc/d/b/a/b/i/b;->r:Lc/d/b/a/b/b;

    const/4 v2, 0x0

    iput-boolean v2, p0, Lc/d/b/a/b/i/b;->s:Z

    iput-object v1, p0, Lc/d/b/a/b/i/b;->t:Lc/d/b/a/b/i/z;

    new-instance v3, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v3, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v3, p0, Lc/d/b/a/b/i/b;->u:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v2, "Context must not be null"

    invoke-static {p1, v2}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/b/i/b;->b:Landroid/content/Context;

    const-string p1, "Looper must not be null"

    invoke-static {p2, p1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "Supervisor must not be null"

    invoke-static {p6, p1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p6, p0, Lc/d/b/a/b/i/b;->c:Lc/d/b/a/b/i/e;

    const-string p1, "API availability must not be null"

    invoke-static {v0, p1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v0, p0, Lc/d/b/a/b/i/b;->d:Lc/d/b/a/b/d;

    new-instance p1, Lc/d/b/a/b/i/t;

    invoke-direct {p1, p0, p2}, Lc/d/b/a/b/i/t;-><init>(Lc/d/b/a/b/i/b;Landroid/os/Looper;)V

    iput-object p1, p0, Lc/d/b/a/b/i/b;->e:Landroid/os/Handler;

    iput p3, p0, Lc/d/b/a/b/i/b;->p:I

    iput-object p4, p0, Lc/d/b/a/b/i/b;->n:Lc/d/b/a/b/i/b$a;

    iput-object p5, p0, Lc/d/b/a/b/i/b;->o:Lc/d/b/a/b/i/b$b;

    iput-object v1, p0, Lc/d/b/a/b/i/b;->q:Ljava/lang/String;

    return-void

    :catchall_0
    move-exception p1

    .line 5
    :try_start_1
    monitor-exit p6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public static synthetic l(Lc/d/b/a/b/i/b;I)V
    .locals 2

    iget-object p1, p0, Lc/d/b/a/b/i/b;->f:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget v0, p0, Lc/d/b/a/b/i/b;->m:I

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p1, 0x3

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/b/i/b;->s:Z

    const/4 p1, 0x5

    goto :goto_0

    :cond_0
    const/4 p1, 0x4

    :goto_0
    iget-object v0, p0, Lc/d/b/a/b/i/b;->e:Landroid/os/Handler;

    iget-object p0, p0, Lc/d/b/a/b/i/b;->u:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p0

    const/16 v1, 0x10

    invoke-virtual {v0, p1, p0, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    return-void

    :catchall_0
    move-exception p0

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static synthetic m(Lc/d/b/a/b/i/b;)Z
    .locals 2

    iget-boolean v0, p0, Lc/d/b/a/b/i/b;->s:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/b/i/b;->g()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    :try_start_0
    invoke-virtual {p0}, Lc/d/b/a/b/i/b;->g()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v1, 0x1

    :catch_0
    :goto_0
    return v1
.end method

.method public static synthetic n(Lc/d/b/a/b/i/b;IILandroid/os/IInterface;)Z
    .locals 2

    iget-object v0, p0, Lc/d/b/a/b/i/b;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/b/i/b;->m:I

    if-eq v1, p1, :cond_0

    monitor-exit v0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p2, p3}, Lc/d/b/a/b/i/b;->o(ILandroid/os/IInterface;)V

    monitor-exit v0

    const/4 p0, 0x1

    :goto_0
    return p0

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method


# virtual methods
.method public a()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/b/i/b;->d:Lc/d/b/a/b/d;

    iget-object v1, p0, Lc/d/b/a/b/i/b;->b:Landroid/content/Context;

    invoke-virtual {p0}, Lc/d/b/a/b/i/b;->e()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/b/d;->b(Landroid/content/Context;I)I

    move-result v0

    const-string v1, "Connection progress callbacks cannot be null."

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const/4 v3, 0x1

    invoke-virtual {p0, v3, v2}, Lc/d/b/a/b/i/b;->o(ILandroid/os/IInterface;)V

    new-instance v3, Lc/d/b/a/b/i/b$d;

    invoke-direct {v3, p0}, Lc/d/b/a/b/i/b$d;-><init>(Lc/d/b/a/b/i/b;)V

    .line 1
    invoke-static {v3, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v3, p0, Lc/d/b/a/b/i/b;->i:Lc/d/b/a/b/i/b$c;

    iget-object v1, p0, Lc/d/b/a/b/i/b;->e:Landroid/os/Handler;

    iget-object v3, p0, Lc/d/b/a/b/i/b;->u:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v3

    const/4 v4, 0x3

    invoke-virtual {v1, v4, v3, v0, v2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    return-void

    .line 2
    :cond_0
    new-instance v0, Lc/d/b/a/b/i/b$d;

    invoke-direct {v0, p0}, Lc/d/b/a/b/i/b$d;-><init>(Lc/d/b/a/b/i/b;)V

    .line 3
    invoke-static {v0, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v0, p0, Lc/d/b/a/b/i/b;->i:Lc/d/b/a/b/i/b$c;

    const/4 v0, 0x2

    invoke-virtual {p0, v0, v2}, Lc/d/b/a/b/i/b;->o(ILandroid/os/IInterface;)V

    return-void
.end method

.method public abstract b(Landroid/os/IBinder;)Landroid/os/IInterface;
    .param p1    # Landroid/os/IBinder;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/IBinder;",
            ")TT;"
        }
    .end annotation
.end method

.method public c()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/b/i/b;->u:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    iget-object v0, p0, Lc/d/b/a/b/i/b;->k:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/b/i/b;->k:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    const/4 v3, 0x0

    if-ge v2, v1, :cond_0

    iget-object v4, p0, Lc/d/b/a/b/i/b;->k:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/b/i/u;

    .line 1
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    iput-object v3, v4, Lc/d/b/a/b/i/u;->a:Ljava/lang/Object;

    monitor-exit v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    throw v1

    .line 2
    :cond_0
    iget-object v1, p0, Lc/d/b/a/b/i/b;->k:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    iget-object v1, p0, Lc/d/b/a/b/i/b;->g:Ljava/lang/Object;

    monitor-enter v1

    :try_start_3
    iput-object v3, p0, Lc/d/b/a/b/i/b;->h:Lc/d/b/a/b/i/h;

    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    const/4 v0, 0x1

    invoke-virtual {p0, v0, v3}, Lc/d/b/a/b/i/b;->o(ILandroid/os/IInterface;)V

    return-void

    :catchall_1
    move-exception v0

    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw v0

    :catchall_2
    move-exception v1

    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw v1
.end method

.method public d()[Lc/d/b/a/b/c;
    .locals 1
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    sget-object v0, Lc/d/b/a/b/i/b;->v:[Lc/d/b/a/b/c;

    return-object v0
.end method

.method public e()I
    .locals 1

    sget v0, Lc/d/b/a/b/d;->a:I

    return v0
.end method

.method public final f()Landroid/os/IInterface;
    .locals 3
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/b/i/b;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/b/i/b;->m:I

    const/4 v2, 0x5

    if-eq v1, v2, :cond_1

    .line 1
    invoke-virtual {p0}, Lc/d/b/a/b/i/b;->i()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 2
    iget-object v1, p0, Lc/d/b/a/b/i/b;->j:Landroid/os/IInterface;

    const-string v2, "Client is connected but service is null"

    invoke-static {v1, v2}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit v0

    return-object v1

    .line 3
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Not connected. Call connect() and wait for onConnected() to be called."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :catchall_0
    move-exception v1

    goto :goto_0

    .line 4
    :cond_1
    new-instance v1, Landroid/os/DeadObjectException;

    invoke-direct {v1}, Landroid/os/DeadObjectException;-><init>()V

    throw v1

    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public abstract g()Ljava/lang/String;
.end method

.method public abstract h()Ljava/lang/String;
.end method

.method public i()Z
    .locals 3

    iget-object v0, p0, Lc/d/b/a/b/i/b;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/b/i/b;->m:I

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public j()Z
    .locals 4

    iget-object v0, p0, Lc/d/b/a/b/i/b;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/b/i/b;->m:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :cond_1
    :goto_0
    monitor-exit v0

    return v3

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final k()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/b/i/b;->q:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/b/i/b;->b:Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final o(ILandroid/os/IInterface;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITT;)V"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x4

    const/4 v2, 0x1

    if-eq p1, v1, :cond_0

    move v3, v0

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    if-nez p2, :cond_1

    move v4, v0

    goto :goto_1

    :cond_1
    move v4, v2

    :goto_1
    if-ne v3, v4, :cond_2

    move v3, v2

    goto :goto_2

    :cond_2
    move v3, v0

    :goto_2
    invoke-static {v3}, Lb/v/c;->b(Z)V

    iget-object v3, p0, Lc/d/b/a/b/i/b;->f:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iput p1, p0, Lc/d/b/a/b/i/b;->m:I

    iput-object p2, p0, Lc/d/b/a/b/i/b;->j:Landroid/os/IInterface;

    if-eq p1, v2, :cond_6

    const/4 v2, 0x2

    const/4 v4, 0x3

    if-eq p1, v2, :cond_4

    if-eq p1, v4, :cond_4

    if-eq p1, v1, :cond_3

    goto/16 :goto_3

    :cond_3
    const-string p1, "null reference"

    .line 1
    invoke-static {p2, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    goto/16 :goto_3

    .line 3
    :cond_4
    iget-object v8, p0, Lc/d/b/a/b/i/b;->l:Lc/d/b/a/b/i/w;

    if-eqz v8, :cond_5

    iget-object p1, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    if-eqz p1, :cond_5

    const-string p2, "GmsClient"

    .line 4
    iget-object p1, p1, Lc/d/b/a/b/i/h0;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v1, "com.google.android.gms"

    .line 5
    :try_start_1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    add-int/lit8 v2, v2, 0x46

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    add-int/2addr v2, v4

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "Calling connect() while still connected, missing disconnect() for "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " on "

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v4, p0, Lc/d/b/a/b/i/b;->c:Lc/d/b/a/b/i/e;

    iget-object p1, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    .line 6
    iget-object v5, p1, Lc/d/b/a/b/i/h0;->a:Ljava/lang/String;

    const-string p1, "null reference"

    .line 7
    invoke-static {v5, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    iget-object p1, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    .line 9
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-string v6, "com.google.android.gms"

    const/16 v7, 0x1081

    .line 10
    :try_start_2
    invoke-virtual {p0}, Lc/d/b/a/b/i/b;->k()Ljava/lang/String;

    move-result-object v9

    iget-object p1, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    .line 11
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v10, 0x0

    .line 12
    invoke-virtual/range {v4 .. v10}, Lc/d/b/a/b/i/e;->a(Ljava/lang/String;Ljava/lang/String;ILandroid/content/ServiceConnection;Ljava/lang/String;Z)V

    iget-object p1, p0, Lc/d/b/a/b/i/b;->u:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    :cond_5
    new-instance p1, Lc/d/b/a/b/i/w;

    iget-object p2, p0, Lc/d/b/a/b/i/b;->u:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p2

    invoke-direct {p1, p0, p2}, Lc/d/b/a/b/i/w;-><init>(Lc/d/b/a/b/i/b;I)V

    iput-object p1, p0, Lc/d/b/a/b/i/b;->l:Lc/d/b/a/b/i/w;

    new-instance p2, Lc/d/b/a/b/i/h0;

    const-string v1, "com.google.android.gms"

    invoke-virtual {p0}, Lc/d/b/a/b/i/b;->h()Ljava/lang/String;

    move-result-object v2

    sget-object v4, Lc/d/b/a/b/i/e;->a:Ljava/lang/Object;

    const/16 v4, 0x1081

    invoke-direct {p2, v1, v2, v4, v0}, Lc/d/b/a/b/i/h0;-><init>(Ljava/lang/String;Ljava/lang/String;IZ)V

    iput-object p2, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    iget-object p2, p0, Lc/d/b/a/b/i/b;->c:Lc/d/b/a/b/i/e;

    const-string v1, "null reference"

    .line 13
    invoke-static {v2, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    iget-object v1, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    .line 15
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v1, "com.google.android.gms"

    .line 16
    :try_start_3
    invoke-virtual {p0}, Lc/d/b/a/b/i/b;->k()Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    .line 17
    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    new-instance v6, Lc/d/b/a/b/i/d0;

    invoke-direct {v6, v2, v1, v4, v0}, Lc/d/b/a/b/i/d0;-><init>(Ljava/lang/String;Ljava/lang/String;IZ)V

    invoke-virtual {p2, v6, p1, v5}, Lc/d/b/a/b/i/e;->b(Lc/d/b/a/b/i/d0;Landroid/content/ServiceConnection;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_7

    const-string p1, "GmsClient"

    iget-object p2, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    .line 19
    iget-object p2, p2, Lc/d/b/a/b/i/h0;->a:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const-string v0, "com.google.android.gms"

    .line 20
    :try_start_4
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x22

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    add-int/2addr v1, v2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "unable to connect to service: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " on "

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/16 p1, 0x10

    iget-object p2, p0, Lc/d/b/a/b/i/b;->u:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p2

    .line 21
    iget-object v0, p0, Lc/d/b/a/b/i/b;->e:Landroid/os/Handler;

    new-instance v1, Lc/d/b/a/b/i/y;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/b/i/y;-><init>(Lc/d/b/a/b/i/b;I)V

    const/4 p1, 0x7

    const/4 v2, -0x1

    invoke-virtual {v0, p1, p2, v2, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    goto :goto_3

    .line 22
    :cond_6
    iget-object v8, p0, Lc/d/b/a/b/i/b;->l:Lc/d/b/a/b/i/w;

    if-eqz v8, :cond_7

    iget-object v4, p0, Lc/d/b/a/b/i/b;->c:Lc/d/b/a/b/i/e;

    iget-object p1, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    .line 23
    iget-object v5, p1, Lc/d/b/a/b/i/h0;->a:Ljava/lang/String;

    const-string p1, "null reference"

    .line 24
    invoke-static {v5, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    iget-object p1, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    .line 26
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    const-string v6, "com.google.android.gms"

    const/16 v7, 0x1081

    .line 27
    :try_start_5
    invoke-virtual {p0}, Lc/d/b/a/b/i/b;->k()Ljava/lang/String;

    move-result-object v9

    iget-object p1, p0, Lc/d/b/a/b/i/b;->a:Lc/d/b/a/b/i/h0;

    .line 28
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v10, 0x0

    .line 29
    invoke-virtual/range {v4 .. v10}, Lc/d/b/a/b/i/e;->a(Ljava/lang/String;Ljava/lang/String;ILandroid/content/ServiceConnection;Ljava/lang/String;Z)V

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/b/i/b;->l:Lc/d/b/a/b/i/w;

    :cond_7
    :goto_3
    monitor-exit v3

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method
