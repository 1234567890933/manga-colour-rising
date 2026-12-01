.class public final Lc/d/b/a/e/a/gv1;
.super Lc/d/b/a/e/a/bu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bu1<",
        "Lc/d/b/a/e/a/fy1;",
        "Lc/d/b/a/e/a/dy1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hv1;Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/bu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Lc/d/b/a/e/a/b62;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/fy1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/fy1;->w()I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/v22;->a(I)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/fy1;->v()Lc/d/b/a/e/a/hy1;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/hy1;->v()I

    move-result v0

    const/16 v1, 0xc

    if-eq v0, v1, :cond_1

    invoke-virtual {p1}, Lc/d/b/a/e/a/fy1;->v()Lc/d/b/a/e/a/hy1;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/hy1;->v()I

    move-result p1

    const/16 v0, 0x10

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "invalid IV size; acceptable values have 12 or 16 bytes"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    return-void
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/fy1;->x(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/fy1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Lc/d/b/a/e/a/fy1;

    invoke-static {}, Lc/d/b/a/e/a/dy1;->z()Lc/d/b/a/e/a/cy1;

    move-result-object v0

    invoke-virtual {p1}, Lc/d/b/a/e/a/fy1;->w()I

    move-result v1

    invoke-static {v1}, Lc/d/b/a/e/a/u22;->a(I)[B

    move-result-object v1

    .line 1
    array-length v2, v1

    const/4 v3, 0x0

    invoke-static {v1, v3, v2}, Lc/d/b/a/e/a/x32;->B([BII)Lc/d/b/a/e/a/x32;

    move-result-object v1

    .line 2
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v2, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/dy1;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/dy1;->D(Lc/d/b/a/e/a/dy1;Lc/d/b/a/e/a/x32;)V

    .line 3
    invoke-virtual {p1}, Lc/d/b/a/e/a/fy1;->v()Lc/d/b/a/e/a/hy1;

    move-result-object p1

    .line 4
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/dy1;

    invoke-static {v1, p1}, Lc/d/b/a/e/a/dy1;->C(Lc/d/b/a/e/a/dy1;Lc/d/b/a/e/a/hy1;)V

    .line 5
    iget-boolean p1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p1, :cond_2

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object p1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/dy1;

    invoke-static {p1}, Lc/d/b/a/e/a/dy1;->B(Lc/d/b/a/e/a/dy1;)V

    .line 6
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/dy1;

    return-object p1
.end method
