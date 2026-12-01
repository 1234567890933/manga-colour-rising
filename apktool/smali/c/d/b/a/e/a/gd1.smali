.class public final Lc/d/b/a/e/a/gd1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/pd1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<RequestComponentT::",
        "Lc/d/b/a/e/a/b40<",
        "TAdT;>;AdT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/pd1<",
        "TRequestComponentT;TAdT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/pd1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/pd1<",
            "TRequestComponentT;TAdT;>;"
        }
    .end annotation
.end field

.field public b:Lc/d/b/a/e/a/b40;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TRequestComponentT;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pd1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/pd1<",
            "TRequestComponentT;TAdT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/gd1;->a:Lc/d/b/a/e/a/pd1;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/qd1;",
            "Lc/d/b/a/e/a/od1<",
            "TRequestComponentT;>;)",
            "Lc/d/b/a/e/a/ct1<",
            "TAdT;>;"
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-object v0, p1, Lc/d/b/a/e/a/qd1;->a:Lc/d/b/a/e/a/xh;

    if-eqz v0, :cond_0

    iget-object v0, p1, Lc/d/b/a/e/a/qd1;->b:Lc/d/b/a/e/a/nd1;

    invoke-interface {p2, v0}, Lc/d/b/a/e/a/od1;->a(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;

    move-result-object p2

    invoke-interface {p2}, Lc/d/b/a/e/a/a40;->d()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/b40;

    iput-object p2, p0, Lc/d/b/a/e/a/gd1;->b:Lc/d/b/a/e/a/b40;

    invoke-interface {p2}, Lc/d/b/a/e/a/b40;->b()Lc/d/b/a/e/a/b20;

    move-result-object p2

    iget-object p1, p1, Lc/d/b/a/e/a/qd1;->a:Lc/d/b/a/e/a/xh;

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/b20;->a(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/b20;->c(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit p0

    return-object p1

    :cond_0
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/gd1;->a:Lc/d/b/a/e/a/pd1;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/pd1;->a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    iget-object p2, p0, Lc/d/b/a/e/a/gd1;->a:Lc/d/b/a/e/a/pd1;

    check-cast p2, Lc/d/b/a/e/a/fd1;

    .line 1
    monitor-enter p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v0, p2, Lc/d/b/a/e/a/fd1;->a:Lc/d/b/a/e/a/b40;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    monitor-exit p2

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/gd1;->b:Lc/d/b/a/e/a/b40;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    .line 3
    :try_start_4
    monitor-exit p2

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final bridge synthetic b()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/gd1;->c()Lc/d/b/a/e/a/b40;

    move-result-object v0

    return-object v0
.end method

.method public final declared-synchronized c()Lc/d/b/a/e/a/b40;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TRequestComponentT;"
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/gd1;->b:Lc/d/b/a/e/a/b40;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
