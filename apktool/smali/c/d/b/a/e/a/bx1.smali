.class public final Lc/d/b/a/e/a/bx1;
.super Lc/d/b/a/e/a/bu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bu1<",
        "Lc/d/b/a/e/a/zz1;",
        "Lc/d/b/a/e/a/xz1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cx1;Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/bu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Lc/d/b/a/e/a/b62;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/zz1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/zz1;->w()I

    move-result v0

    const/16 v1, 0x10

    if-lt v0, v1, :cond_0

    invoke-virtual {p1}, Lc/d/b/a/e/a/zz1;->v()Lc/d/b/a/e/a/c02;

    move-result-object p1

    .line 1
    invoke-static {p1}, Lc/d/b/a/e/a/cx1;->i(Lc/d/b/a/e/a/c02;)V

    return-void

    .line 2
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "key too short"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/zz1;->x(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/zz1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Lc/d/b/a/e/a/zz1;

    invoke-static {}, Lc/d/b/a/e/a/xz1;->z()Lc/d/b/a/e/a/wz1;

    move-result-object v0

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/xz1;

    invoke-static {v1}, Lc/d/b/a/e/a/xz1;->C(Lc/d/b/a/e/a/xz1;)V

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/zz1;->v()Lc/d/b/a/e/a/c02;

    move-result-object v1

    .line 3
    iget-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v3, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/xz1;

    invoke-static {v3, v1}, Lc/d/b/a/e/a/xz1;->D(Lc/d/b/a/e/a/xz1;Lc/d/b/a/e/a/c02;)V

    .line 4
    invoke-virtual {p1}, Lc/d/b/a/e/a/zz1;->w()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/u22;->a(I)[B

    move-result-object p1

    .line 5
    array-length v1, p1

    invoke-static {p1, v2, v1}, Lc/d/b/a/e/a/x32;->B([BII)Lc/d/b/a/e/a/x32;

    move-result-object p1

    .line 6
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/xz1;

    invoke-static {v1, p1}, Lc/d/b/a/e/a/xz1;->F(Lc/d/b/a/e/a/xz1;Lc/d/b/a/e/a/x32;)V

    .line 7
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xz1;

    return-object p1
.end method
