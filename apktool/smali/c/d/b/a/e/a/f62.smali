.class public final Lc/d/b/a/e/a/f62;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/r62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/r62<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/b62;

.field public final b:Lc/d/b/a/e/a/f72;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/f72<",
            "**>;"
        }
    .end annotation
.end field

.field public final c:Z

.field public final d:Lc/d/b/a/e/a/l42;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/l42<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/f72;Lc/d/b/a/e/a/l42;Lc/d/b/a/e/a/b62;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/f72<",
            "**>;",
            "Lc/d/b/a/e/a/l42<",
            "*>;",
            "Lc/d/b/a/e/a/b62;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/f62;->b:Lc/d/b/a/e/a/f72;

    invoke-virtual {p2, p3}, Lc/d/b/a/e/a/l42;->a(Lc/d/b/a/e/a/b62;)Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/f62;->c:Z

    iput-object p2, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    iput-object p3, p0, Lc/d/b/a/e/a/f62;->a:Lc/d/b/a/e/a/b62;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f62;->b:Lc/d/b/a/e/a/f72;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/f72;->j(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    iget-boolean v1, p0, Lc/d/b/a/e/a/f62;->c:Z

    if-nez v1, :cond_0

    return v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/l42;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/p42;

    const/4 p1, 0x0

    throw p1
.end method

.method public final e(Ljava/lang/Object;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)I"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f62;->b:Lc/d/b/a/e/a/f72;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/f72;->j(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/f72;->p(Ljava/lang/Object;)I

    move-result v0

    iget-boolean v1, p0, Lc/d/b/a/e/a/f62;->c:Z

    if-nez v1, :cond_0

    return v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/l42;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/p42;

    const/4 p1, 0x0

    throw p1
.end method

.method public final g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)Z"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f62;->b:Lc/d/b/a/e/a/f72;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/f72;->j(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/f62;->b:Lc/d/b/a/e/a/f72;

    invoke-virtual {v1, p2}, Lc/d/b/a/e/a/f72;->j(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/f62;->c:Z

    if-nez v0, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/l42;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/p42;

    iget-object p1, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/l42;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/p42;

    const/4 p1, 0x0

    throw p1
.end method

.method public final h(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f62;->b:Lc/d/b/a/e/a/f72;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/f72;->m(Ljava/lang/Object;)V

    iget-object v0, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/l42;->d(Ljava/lang/Object;)V

    return-void
.end method

.method public final i(Ljava/lang/Object;Lc/d/b/a/e/a/b42;Lc/d/b/a/e/a/k42;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lc/d/b/a/e/a/b42;",
            "Lc/d/b/a/e/a/k42;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f62;->b:Lc/d/b/a/e/a/f72;

    iget-object v1, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/f72;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/l42;->c(Ljava/lang/Object;)Lc/d/b/a/e/a/p42;

    move-result-object v3

    :cond_0
    :goto_0
    :try_start_0
    invoke-virtual {p2}, Lc/d/b/a/e/a/b42;->v()I

    move-result v4

    const v5, 0x7fffffff

    if-eq v4, v5, :cond_b

    .line 1
    iget v4, p2, Lc/d/b/a/e/a/b42;->b:I

    const/16 v6, 0xb

    if-eq v4, v6, :cond_3

    and-int/lit8 v5, v4, 0x7

    const/4 v6, 0x2

    if-ne v5, v6, :cond_2

    .line 2
    iget-object v5, p0, Lc/d/b/a/e/a/f62;->a:Lc/d/b/a/e/a/b62;

    ushr-int/lit8 v4, v4, 0x3

    invoke-virtual {v1, p3, v5, v4}, Lc/d/b/a/e/a/l42;->f(Lc/d/b/a/e/a/k42;Lc/d/b/a/e/a/b62;I)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-virtual {v1, p2, v4, p3, v3}, Lc/d/b/a/e/a/l42;->g(Lc/d/b/a/e/a/b42;Ljava/lang/Object;Lc/d/b/a/e/a/k42;Lc/d/b/a/e/a/p42;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v2, p2}, Lc/d/b/a/e/a/f72;->n(Ljava/lang/Object;Lc/d/b/a/e/a/b42;)Z

    move-result v4

    goto :goto_1

    :cond_2
    invoke-virtual {p2}, Lc/d/b/a/e/a/b42;->w()Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    if-nez v4, :cond_0

    invoke-virtual {v0, p1, v2}, Lc/d/b/a/e/a/f72;->l(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :cond_3
    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object v7, v6

    :cond_4
    :goto_2
    :try_start_1
    invoke-virtual {p2}, Lc/d/b/a/e/a/b42;->v()I

    move-result v8

    if-ne v8, v5, :cond_5

    goto :goto_3

    .line 3
    :cond_5
    iget v8, p2, Lc/d/b/a/e/a/b42;->b:I

    const/16 v9, 0x10

    if-ne v8, v9, :cond_6

    .line 4
    invoke-virtual {p2}, Lc/d/b/a/e/a/b42;->B()I

    move-result v4

    iget-object v6, p0, Lc/d/b/a/e/a/f62;->a:Lc/d/b/a/e/a/b62;

    invoke-virtual {v1, p3, v6, v4}, Lc/d/b/a/e/a/l42;->f(Lc/d/b/a/e/a/k42;Lc/d/b/a/e/a/b62;I)Ljava/lang/Object;

    move-result-object v6

    goto :goto_2

    :cond_6
    const/16 v9, 0x1a

    if-ne v8, v9, :cond_8

    if-eqz v6, :cond_7

    invoke-virtual {v1, p2, v6, p3, v3}, Lc/d/b/a/e/a/l42;->g(Lc/d/b/a/e/a/b42;Ljava/lang/Object;Lc/d/b/a/e/a/k42;Lc/d/b/a/e/a/p42;)V

    goto :goto_2

    :cond_7
    invoke-virtual {p2}, Lc/d/b/a/e/a/b42;->A()Lc/d/b/a/e/a/x32;

    move-result-object v7

    goto :goto_2

    :cond_8
    invoke-virtual {p2}, Lc/d/b/a/e/a/b42;->w()Z

    move-result v8

    if-nez v8, :cond_4

    .line 5
    :goto_3
    iget v5, p2, Lc/d/b/a/e/a/b42;->b:I

    const/16 v8, 0xc

    if-ne v5, v8, :cond_a

    if-eqz v7, :cond_0

    if-eqz v6, :cond_9

    .line 6
    invoke-virtual {v1, v7, v6, p3, v3}, Lc/d/b/a/e/a/l42;->h(Lc/d/b/a/e/a/x32;Ljava/lang/Object;Lc/d/b/a/e/a/k42;Lc/d/b/a/e/a/p42;)V

    goto :goto_0

    :cond_9
    invoke-virtual {v0, v2, v4, v7}, Lc/d/b/a/e/a/f72;->e(Ljava/lang/Object;ILc/d/b/a/e/a/x32;)V

    goto :goto_0

    :cond_a
    invoke-static {}, Lc/d/b/a/e/a/j52;->e()Lc/d/b/a/e/a/j52;

    move-result-object p2

    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_b
    invoke-virtual {v0, p1, v2}, Lc/d/b/a/e/a/f72;->l(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p2

    invoke-virtual {v0, p1, v2}, Lc/d/b/a/e/a/f72;->l(Ljava/lang/Object;Ljava/lang/Object;)V

    throw p2
.end method

.method public final j(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f62;->b:Lc/d/b/a/e/a/f72;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/t62;->a:Ljava/lang/Class;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/f72;->j(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/f72;->j(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/f72;->o(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lc/d/b/a/e/a/f72;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    iget-boolean p1, p0, Lc/d/b/a/e/a/f62;->c:Z

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    .line 3
    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/l42;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/p42;

    const/4 p1, 0x0

    throw p1
.end method

.method public final k(Ljava/lang/Object;Lc/d/b/a/e/a/g42;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lc/d/b/a/e/a/g42;",
            ")V"
        }
    .end annotation

    iget-object p2, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/l42;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/p42;

    const/4 p1, 0x0

    throw p1
.end method

.method public final l(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f62;->d:Lc/d/b/a/e/a/l42;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/l42;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/p42;

    const/4 p1, 0x0

    throw p1
.end method

.method public final m(Ljava/lang/Object;[BIILc/d/b/a/e/a/k32;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Lc/d/b/a/e/a/k32;",
            ")V"
        }
    .end annotation

    move-object p2, p1

    check-cast p2, Lc/d/b/a/e/a/x42;

    iget-object p3, p2, Lc/d/b/a/e/a/x42;->zzc:Lc/d/b/a/e/a/g72;

    sget-object p4, Lc/d/b/a/e/a/g72;->f:Lc/d/b/a/e/a/g72;

    if-eq p3, p4, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lc/d/b/a/e/a/g72;->a()Lc/d/b/a/e/a/g72;

    move-result-object p3

    iput-object p3, p2, Lc/d/b/a/e/a/x42;->zzc:Lc/d/b/a/e/a/g72;

    :goto_0
    check-cast p1, Lc/d/b/a/e/a/v42;

    const/4 p1, 0x0

    throw p1
.end method

.method public final zza()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f62;->a:Lc/d/b/a/e/a/b62;

    invoke-interface {v0}, Lc/d/b/a/e/a/b62;->d()Lc/d/b/a/e/a/g32;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/u42;

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->h()Lc/d/b/a/e/a/x42;

    move-result-object v0

    return-object v0
.end method
