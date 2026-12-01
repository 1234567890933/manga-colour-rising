.class public final Lb/a0/y/t/s/c;
.super Lb/a0/y/t/s/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lb/a0/y/t/s/a<",
        "TV;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/a0/y/t/s/a;-><init>()V

    return-void
.end method


# virtual methods
.method public k(Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)Z"
        }
    .end annotation

    if-nez p1, :cond_0

    .line 1
    sget-object p1, Lb/a0/y/t/s/a;->h:Ljava/lang/Object;

    :cond_0
    sget-object v0, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1, p1}, Lb/a0/y/t/s/a$b;->b(Lb/a0/y/t/s/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {p0}, Lb/a0/y/t/s/a;->c(Lb/a0/y/t/s/a;)V

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public l(Ljava/lang/Throwable;)Z
    .locals 2

    .line 1
    new-instance v0, Lb/a0/y/t/s/a$d;

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-direct {v0, p1}, Lb/a0/y/t/s/a$d;-><init>(Ljava/lang/Throwable;)V

    sget-object p1, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    const/4 v1, 0x0

    invoke-virtual {p1, p0, v1, v0}, Lb/a0/y/t/s/a$b;->b(Lb/a0/y/t/s/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {p0}, Lb/a0/y/t/s/a;->c(Lb/a0/y/t/s/a;)V

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public m(Lc/d/c/a/a/a;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/c/a/a/a<",
            "+TV;>;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    move-object v0, p1

    check-cast v0, Lb/a0/y/t/s/a;

    invoke-virtual {v0}, Lb/a0/y/t/s/a;->isDone()Z

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    invoke-static {p1}, Lb/a0/y/t/s/a;->g(Lc/d/c/a/a/a;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-virtual {v0, p0, v4, p1}, Lb/a0/y/t/s/a$b;->b(Lb/a0/y/t/s/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-static {p0}, Lb/a0/y/t/s/a;->c(Lb/a0/y/t/s/a;)V

    :goto_0
    move v1, v3

    goto :goto_2

    :cond_0
    new-instance v2, Lb/a0/y/t/s/a$g;

    invoke-direct {v2, p0, p1}, Lb/a0/y/t/s/a$g;-><init>(Lb/a0/y/t/s/a;Lc/d/c/a/a/a;)V

    sget-object v5, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-virtual {v5, p0, v4, v2}, Lb/a0/y/t/s/a$b;->b(Lb/a0/y/t/s/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    :try_start_0
    sget-object p1, Lb/a0/y/t/s/b;->b:Lb/a0/y/t/s/b;

    invoke-virtual {v0, v2, p1}, Lb/a0/y/t/s/a;->b(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_1
    new-instance v0, Lb/a0/y/t/s/a$d;

    invoke-direct {v0, p1}, Lb/a0/y/t/s/a$d;-><init>(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    sget-object v0, Lb/a0/y/t/s/a$d;->b:Lb/a0/y/t/s/a$d;

    :goto_1
    sget-object p1, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    invoke-virtual {p1, p0, v2, v0}, Lb/a0/y/t/s/a$b;->b(Lb/a0/y/t/s/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    :cond_2
    instance-of v2, v0, Lb/a0/y/t/s/a$c;

    if-eqz v2, :cond_3

    check-cast v0, Lb/a0/y/t/s/a$c;

    iget-boolean v0, v0, Lb/a0/y/t/s/a$c;->a:Z

    check-cast p1, Lb/a0/y/t/s/a;

    invoke-virtual {p1, v0}, Lb/a0/y/t/s/a;->cancel(Z)Z

    :cond_3
    :goto_2
    return v1
.end method
