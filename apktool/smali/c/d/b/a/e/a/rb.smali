.class public final Lc/d/b/a/e/a/rb;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public c:Lc/d/b/a/e/a/zb;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lockClient"
    .end annotation
.end field

.field public d:Lc/d/b/a/e/a/zb;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "lockService"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/rb;->a:Ljava/lang/Object;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/rb;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/zb;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/rb;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/rb;->d:Lc/d/b/a/e/a/zb;

    if-nez v1, :cond_1

    new-instance v1, Lc/d/b/a/e/a/zb;

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v2

    .line 2
    :goto_0
    sget-object v2, Lc/d/b/a/e/a/o4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v2}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-direct {v1, p1, p2, v2}, Lc/d/b/a/e/a/zb;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Ljava/lang/String;)V

    iput-object v1, p0, Lc/d/b/a/e/a/rb;->d:Lc/d/b/a/e/a/zb;

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/rb;->d:Lc/d/b/a/e/a/zb;

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/zb;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/rb;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/rb;->c:Lc/d/b/a/e/a/zb;

    if-nez v1, :cond_1

    new-instance v1, Lc/d/b/a/e/a/zb;

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v2

    .line 2
    :goto_0
    sget-object v2, Lc/d/b/a/e/a/w2;->a:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-direct {v1, p1, p2, v2}, Lc/d/b/a/e/a/zb;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Ljava/lang/String;)V

    iput-object v1, p0, Lc/d/b/a/e/a/rb;->c:Lc/d/b/a/e/a/zb;

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/rb;->c:Lc/d/b/a/e/a/zb;

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
