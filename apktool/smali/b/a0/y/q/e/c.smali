.class public abstract Lb/a0/y/q/e/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/y/q/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a0/y/q/e/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lb/a0/y/q/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public c:Lb/a0/y/q/f/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/a0/y/q/f/d<",
            "TT;>;"
        }
    .end annotation
.end field

.field public d:Lb/a0/y/q/e/c$a;


# direct methods
.method public constructor <init>(Lb/a0/y/q/f/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/a0/y/q/f/d<",
            "TT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lb/a0/y/q/e/c;->a:Ljava/util/List;

    iput-object p1, p0, Lb/a0/y/q/e/c;->c:Lb/a0/y/q/f/d;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    iput-object p1, p0, Lb/a0/y/q/e/c;->b:Ljava/lang/Object;

    iget-object v0, p0, Lb/a0/y/q/e/c;->d:Lb/a0/y/q/e/c$a;

    invoke-virtual {p0, v0, p1}, Lb/a0/y/q/e/c;->e(Lb/a0/y/q/e/c$a;Ljava/lang/Object;)V

    return-void
.end method

.method public abstract b(Lb/a0/y/s/p;)Z
.end method

.method public abstract c(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation
.end method

.method public d(Ljava/lang/Iterable;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Lb/a0/y/s/p;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lb/a0/y/q/e/c;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/a0/y/s/p;

    invoke-virtual {p0, v0}, Lb/a0/y/q/e/c;->b(Lb/a0/y/s/p;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lb/a0/y/q/e/c;->a:Ljava/util/List;

    iget-object v0, v0, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lb/a0/y/q/e/c;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lb/a0/y/q/e/c;->c:Lb/a0/y/q/f/d;

    invoke-virtual {p1, p0}, Lb/a0/y/q/f/d;->b(Lb/a0/y/q/a;)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, Lb/a0/y/q/e/c;->c:Lb/a0/y/q/f/d;

    .line 1
    iget-object v0, p1, Lb/a0/y/q/f/d;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p1, Lb/a0/y/q/f/d;->d:Ljava/util/Set;

    invoke-interface {v1, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, p1, Lb/a0/y/q/f/d;->d:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_3

    invoke-virtual {p1}, Lb/a0/y/q/f/d;->a()Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p1, Lb/a0/y/q/f/d;->e:Ljava/lang/Object;

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v1

    sget-object v3, Lb/a0/y/q/f/d;->f:Ljava/lang/String;

    const-string v4, "%s: initial state = %s"

    const/4 v5, 0x2

    new-array v5, v5, [Ljava/lang/Object;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    aput-object v6, v5, v7

    iget-object v6, p1, Lb/a0/y/q/f/d;->e:Ljava/lang/Object;

    aput-object v6, v5, v2

    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v4, v7, [Ljava/lang/Throwable;

    invoke-virtual {v1, v3, v2, v4}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    invoke-virtual {p1}, Lb/a0/y/q/f/d;->d()V

    :cond_3
    iget-object p1, p1, Lb/a0/y/q/f/d;->e:Ljava/lang/Object;

    invoke-virtual {p0, p1}, Lb/a0/y/q/e/c;->a(Ljava/lang/Object;)V

    :cond_4
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    :goto_1
    iget-object p1, p0, Lb/a0/y/q/e/c;->d:Lb/a0/y/q/e/c$a;

    iget-object v0, p0, Lb/a0/y/q/e/c;->b:Ljava/lang/Object;

    invoke-virtual {p0, p1, v0}, Lb/a0/y/q/e/c;->e(Lb/a0/y/q/e/c$a;Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    .line 3
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final e(Lb/a0/y/q/e/c$a;Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/a0/y/q/e/c$a;",
            "TT;)V"
        }
    .end annotation

    iget-object v0, p0, Lb/a0/y/q/e/c;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    if-nez p1, :cond_0

    goto :goto_3

    :cond_0
    if-eqz p2, :cond_5

    invoke-virtual {p0, p2}, Lb/a0/y/q/e/c;->c(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    iget-object p2, p0, Lb/a0/y/q/e/c;->a:Ljava/util/List;

    check-cast p1, Lb/a0/y/q/d;

    .line 1
    iget-object v0, p1, Lb/a0/y/q/d;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_2
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {p1, v2}, Lb/a0/y/q/d;->a(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v3

    sget-object v4, Lb/a0/y/q/d;->d:Ljava/lang/String;

    const-string v5, "Constraints met for %s"

    const/4 v6, 0x1

    new-array v6, v6, [Ljava/lang/Object;

    const/4 v7, 0x0

    aput-object v2, v6, v7

    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    new-array v6, v7, [Ljava/lang/Throwable;

    invoke-virtual {v3, v4, v5, v6}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    iget-object p1, p1, Lb/a0/y/q/d;->a:Lb/a0/y/q/c;

    if-eqz p1, :cond_4

    invoke-interface {p1, v1}, Lb/a0/y/q/c;->e(Ljava/util/List;)V

    :cond_4
    monitor-exit v0

    goto :goto_2

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 2
    :cond_5
    :goto_1
    iget-object p2, p0, Lb/a0/y/q/e/c;->a:Ljava/util/List;

    check-cast p1, Lb/a0/y/q/d;

    .line 3
    iget-object v0, p1, Lb/a0/y/q/d;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_1
    iget-object p1, p1, Lb/a0/y/q/d;->a:Lb/a0/y/q/c;

    if-eqz p1, :cond_6

    invoke-interface {p1, p2}, Lb/a0/y/q/c;->d(Ljava/util/List;)V

    :cond_6
    monitor-exit v0

    :goto_2
    return-void

    :catchall_1
    move-exception p1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw p1

    :cond_7
    :goto_3
    return-void
.end method
