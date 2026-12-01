.class public Lb/a0/y/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/p;


# instance fields
.field public final c:Lb/p/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/p/m<",
            "Lb/a0/p$b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lb/a0/y/t/s/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/a0/y/t/s/c<",
            "Lb/a0/p$b$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lb/p/m;

    invoke-direct {v0}, Lb/p/m;-><init>()V

    iput-object v0, p0, Lb/a0/y/c;->c:Lb/p/m;

    .line 1
    new-instance v0, Lb/a0/y/t/s/c;

    invoke-direct {v0}, Lb/a0/y/t/s/c;-><init>()V

    .line 2
    iput-object v0, p0, Lb/a0/y/c;->d:Lb/a0/y/t/s/c;

    sget-object v0, Lb/a0/p;->b:Lb/a0/p$b$b;

    invoke-virtual {p0, v0}, Lb/a0/y/c;->a(Lb/a0/p$b;)V

    return-void
.end method


# virtual methods
.method public a(Lb/a0/p$b;)V
    .locals 4

    iget-object v0, p0, Lb/a0/y/c;->c:Lb/p/m;

    .line 1
    iget-object v1, v0, Landroidx/lifecycle/LiveData;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Landroidx/lifecycle/LiveData;->f:Ljava/lang/Object;

    sget-object v3, Landroidx/lifecycle/LiveData;->k:Ljava/lang/Object;

    if-ne v2, v3, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iput-object p1, v0, Landroidx/lifecycle/LiveData;->f:Ljava/lang/Object;

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {}, Lb/c/a/a/a;->d()Lb/c/a/a/a;

    move-result-object v1

    iget-object v0, v0, Landroidx/lifecycle/LiveData;->j:Ljava/lang/Runnable;

    .line 2
    iget-object v1, v1, Lb/c/a/a/a;->a:Lb/c/a/a/c;

    invoke-virtual {v1, v0}, Lb/c/a/a/c;->c(Ljava/lang/Runnable;)V

    .line 3
    :goto_1
    instance-of v0, p1, Lb/a0/p$b$c;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lb/a0/y/c;->d:Lb/a0/y/t/s/c;

    check-cast p1, Lb/a0/p$b$c;

    invoke-virtual {v0, p1}, Lb/a0/y/t/s/c;->k(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    instance-of v0, p1, Lb/a0/p$b$a;

    if-eqz v0, :cond_3

    check-cast p1, Lb/a0/p$b$a;

    iget-object v0, p0, Lb/a0/y/c;->d:Lb/a0/y/t/s/c;

    .line 4
    iget-object p1, p1, Lb/a0/p$b$a;->a:Ljava/lang/Throwable;

    .line 5
    invoke-virtual {v0, p1}, Lb/a0/y/t/s/c;->l(Ljava/lang/Throwable;)Z

    :cond_3
    :goto_2
    return-void

    :catchall_0
    move-exception p1

    .line 6
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
