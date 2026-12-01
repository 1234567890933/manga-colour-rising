.class public final Lc/d/b/a/e/a/yw1;
.super Lc/d/b/a/e/a/bu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bu1<",
        "Lc/d/b/a/e/a/lx1;",
        "Lc/d/b/a/e/a/jx1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/bu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/b62;)V
    .locals 1

    check-cast p1, Lc/d/b/a/e/a/lx1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/lx1;->w()Lc/d/b/a/e/a/nx1;

    move-result-object v0

    .line 1
    invoke-static {v0}, Lc/d/b/a/e/a/zw1;->h(Lc/d/b/a/e/a/nx1;)V

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/lx1;->v()I

    move-result p1

    const/16 v0, 0x20

    if-ne p1, v0, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "AesCmacKey size wrong, must be 32 bytes"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/lx1;->x(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/lx1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Lc/d/b/a/e/a/lx1;

    invoke-static {}, Lc/d/b/a/e/a/jx1;->z()Lc/d/b/a/e/a/ix1;

    move-result-object v0

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/jx1;

    invoke-static {v1}, Lc/d/b/a/e/a/jx1;->B(Lc/d/b/a/e/a/jx1;)V

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/lx1;->v()I

    move-result v1

    invoke-static {v1}, Lc/d/b/a/e/a/u22;->a(I)[B

    move-result-object v1

    .line 3
    array-length v3, v1

    invoke-static {v1, v2, v3}, Lc/d/b/a/e/a/x32;->B([BII)Lc/d/b/a/e/a/x32;

    move-result-object v1

    .line 4
    iget-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v3, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/jx1;

    invoke-static {v3, v1}, Lc/d/b/a/e/a/jx1;->C(Lc/d/b/a/e/a/jx1;Lc/d/b/a/e/a/x32;)V

    .line 5
    invoke-virtual {p1}, Lc/d/b/a/e/a/lx1;->w()Lc/d/b/a/e/a/nx1;

    move-result-object p1

    .line 6
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/jx1;

    invoke-static {v1, p1}, Lc/d/b/a/e/a/jx1;->D(Lc/d/b/a/e/a/jx1;Lc/d/b/a/e/a/nx1;)V

    .line 7
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/jx1;

    return-object p1
.end method
