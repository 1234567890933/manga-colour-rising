.class public final Lc/d/b/a/e/a/av1;
.super Lc/d/b/a/e/a/bu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bu1<",
        "Lc/d/b/a/e/a/tx1;",
        "Lc/d/b/a/e/a/rx1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/bv1;Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/bu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/b62;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/tx1;

    new-instance v0, Lc/d/b/a/e/a/ev1;

    invoke-direct {v0}, Lc/d/b/a/e/a/ev1;-><init>()V

    invoke-virtual {p1}, Lc/d/b/a/e/a/tx1;->v()Lc/d/b/a/e/a/yx1;

    move-result-object v0

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/e/a/yx1;->w()I

    move-result v1

    invoke-static {v1}, Lc/d/b/a/e/a/v22;->a(I)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/yx1;->v()Lc/d/b/a/e/a/ay1;

    move-result-object v0

    .line 2
    invoke-static {v0}, Lc/d/b/a/e/a/ev1;->i(Lc/d/b/a/e/a/ay1;)V

    .line 3
    new-instance v0, Lc/d/b/a/e/a/cx1;

    invoke-direct {v0}, Lc/d/b/a/e/a/cx1;-><init>()V

    invoke-virtual {v0}, Lc/d/b/a/e/a/cx1;->g()Lc/d/b/a/e/a/bu1;

    move-result-object v0

    invoke-virtual {p1}, Lc/d/b/a/e/a/tx1;->w()Lc/d/b/a/e/a/zz1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/bu1;->a(Lc/d/b/a/e/a/b62;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/tx1;->v()Lc/d/b/a/e/a/yx1;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/yx1;->w()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/v22;->a(I)V

    return-void
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/tx1;->x(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/tx1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Lc/d/b/a/e/a/tx1;

    new-instance v0, Lc/d/b/a/e/a/ev1;

    invoke-direct {v0}, Lc/d/b/a/e/a/ev1;-><init>()V

    invoke-virtual {p1}, Lc/d/b/a/e/a/tx1;->v()Lc/d/b/a/e/a/yx1;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/dv1;->d(Lc/d/b/a/e/a/yx1;)Lc/d/b/a/e/a/wx1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/cx1;

    invoke-direct {v1}, Lc/d/b/a/e/a/cx1;-><init>()V

    invoke-virtual {v1}, Lc/d/b/a/e/a/cx1;->g()Lc/d/b/a/e/a/bu1;

    move-result-object v1

    invoke-virtual {p1}, Lc/d/b/a/e/a/tx1;->w()Lc/d/b/a/e/a/zz1;

    move-result-object p1

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/bu1;->c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lc/d/b/a/e/a/rx1;->z()Lc/d/b/a/e/a/px1;

    move-result-object v1

    .line 1
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v2, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/rx1;

    invoke-static {v2, v0}, Lc/d/b/a/e/a/rx1;->C(Lc/d/b/a/e/a/rx1;Lc/d/b/a/e/a/wx1;)V

    .line 2
    check-cast p1, Lc/d/b/a/e/a/xz1;

    .line 3
    iget-boolean v0, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_1

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v0, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/rx1;

    invoke-static {v0, p1}, Lc/d/b/a/e/a/rx1;->D(Lc/d/b/a/e/a/rx1;Lc/d/b/a/e/a/xz1;)V

    .line 4
    iget-boolean p1, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p1, :cond_2

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object p1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/rx1;

    invoke-static {p1, v3}, Lc/d/b/a/e/a/rx1;->B(Lc/d/b/a/e/a/rx1;I)V

    .line 5
    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/rx1;

    return-object p1
.end method
