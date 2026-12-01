.class public final Lc/d/b/a/e/a/pv1;
.super Lc/d/b/a/e/a/bu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bu1<",
        "Lc/d/b/a/e/a/cz1;",
        "Lc/d/b/a/e/a/az1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/qv1;Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/bu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Lc/d/b/a/e/a/b62;)V
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/cz1;

    return-void
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/cz1;->v(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/cz1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/cz1;

    invoke-static {}, Lc/d/b/a/e/a/az1;->y()Lc/d/b/a/e/a/zy1;

    move-result-object p1

    .line 1
    iget-boolean v0, p1, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v0, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/az1;

    invoke-static {v0}, Lc/d/b/a/e/a/az1;->A(Lc/d/b/a/e/a/az1;)V

    const/16 v0, 0x20

    .line 2
    invoke-static {v0}, Lc/d/b/a/e/a/u22;->a(I)[B

    move-result-object v0

    .line 3
    array-length v2, v0

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/x32;->B([BII)Lc/d/b/a/e/a/x32;

    move-result-object v0

    .line 4
    iget-boolean v2, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_1

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v1, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/az1;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/az1;->B(Lc/d/b/a/e/a/az1;Lc/d/b/a/e/a/x32;)V

    .line 5
    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/az1;

    return-object p1
.end method
