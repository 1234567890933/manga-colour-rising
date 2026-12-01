.class public final Lc/d/b/a/e/a/nb;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Landroid/content/Context;

.field public final c:Ljava/lang/String;

.field public final d:Lc/d/b/a/e/a/tm;

.field public final e:Lc/d/b/a/a/v/b/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/a/v/b/t<",
            "Lc/d/b/a/e/a/ha;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lc/d/b/a/e/a/mb;

.field public g:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Ljava/lang/String;Lc/d/b/a/a/v/b/t;Lc/d/b/a/a/v/b/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lc/d/b/a/e/a/tm;",
            "Ljava/lang/String;",
            "Lc/d/b/a/a/v/b/t<",
            "Lc/d/b/a/e/a/ha;",
            ">;",
            "Lc/d/b/a/a/v/b/t<",
            "Lc/d/b/a/e/a/ha;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p4, Ljava/lang/Object;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Lc/d/b/a/e/a/nb;->a:Ljava/lang/Object;

    const/4 p4, 0x1

    iput p4, p0, Lc/d/b/a/e/a/nb;->g:I

    iput-object p3, p0, Lc/d/b/a/e/a/nb;->c:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/nb;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/nb;->d:Lc/d/b/a/e/a/tm;

    iput-object p5, p0, Lc/d/b/a/e/a/nb;->e:Lc/d/b/a/a/v/b/t;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/ga2;)Lc/d/b/a/e/a/mb;
    .locals 2

    new-instance p1, Lc/d/b/a/e/a/mb;

    iget-object v0, p0, Lc/d/b/a/e/a/nb;->e:Lc/d/b/a/a/v/b/t;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/mb;-><init>(Lc/d/b/a/a/v/b/t;)V

    sget-object v0, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/ra;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/a/ra;-><init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    new-instance v0, Lc/d/b/a/e/a/cb;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/cb;-><init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;)V

    new-instance v1, Lc/d/b/a/e/a/db;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/a/db;-><init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;)V

    invoke-virtual {p1, v0, v1}, Lc/d/b/a/e/a/kn;->a(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V

    return-object p1
.end method

.method public final b(Lc/d/b/a/e/a/ga2;)Lc/d/b/a/e/a/hb;
    .locals 4

    iget-object p1, p0, Lc/d/b/a/e/a/nb;->a:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/nb;->a:Ljava/lang/Object;

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v1, p0, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    if-eqz v1, :cond_0

    iget v2, p0, Lc/d/b/a/e/a/nb;->g:I

    if-nez v2, :cond_0

    new-instance v2, Lc/d/b/a/e/a/sa;

    invoke-direct {v2, p0}, Lc/d/b/a/e/a/sa;-><init>(Lc/d/b/a/e/a/nb;)V

    sget-object v3, Lc/d/b/a/e/a/ta;->a:Lc/d/b/a/e/a/fn;

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/e/a/kn;->a(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V

    :cond_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-object v0, p0, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lc/d/b/a/e/a/kn;->c()I

    move-result v0

    const/4 v3, -0x1

    if-ne v0, v3, :cond_1

    goto :goto_0

    :cond_1
    iget v0, p0, Lc/d/b/a/e/a/nb;->g:I

    if-nez v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    invoke-virtual {v0}, Lc/d/b/a/e/a/mb;->d()Lc/d/b/a/e/a/hb;

    move-result-object v0

    monitor-exit p1

    return-object v0

    :cond_2
    const/4 v3, 0x1

    if-ne v0, v3, :cond_3

    iput v2, p0, Lc/d/b/a/e/a/nb;->g:I

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/nb;->a(Lc/d/b/a/e/a/ga2;)Lc/d/b/a/e/a/mb;

    iget-object v0, p0, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    invoke-virtual {v0}, Lc/d/b/a/e/a/mb;->d()Lc/d/b/a/e/a/hb;

    move-result-object v0

    monitor-exit p1

    return-object v0

    :cond_3
    iget-object v0, p0, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    invoke-virtual {v0}, Lc/d/b/a/e/a/mb;->d()Lc/d/b/a/e/a/hb;

    move-result-object v0

    monitor-exit p1

    return-object v0

    :cond_4
    :goto_0
    iput v2, p0, Lc/d/b/a/e/a/nb;->g:I

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/nb;->a(Lc/d/b/a/e/a/ga2;)Lc/d/b/a/e/a/mb;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    invoke-virtual {v0}, Lc/d/b/a/e/a/mb;->d()Lc/d/b/a/e/a/hb;

    move-result-object v0

    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    return-object v0

    :catchall_0
    move-exception v1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw v1

    :catchall_1
    move-exception v0

    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw v0
.end method
