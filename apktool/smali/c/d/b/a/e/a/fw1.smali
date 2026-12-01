.class public final Lc/d/b/a/e/a/fw1;
.super Lc/d/b/a/e/a/bu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bu1<",
        "Lc/d/b/a/e/a/xy1;",
        "Lc/d/b/a/e/a/vy1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/gw1;Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/bu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Lc/d/b/a/e/a/b62;)V
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/xy1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/xy1;->v()I

    move-result v0

    const/16 v1, 0x40

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/security/InvalidAlgorithmParameterException;

    invoke-virtual {p1}, Lc/d/b/a/e/a/xy1;->v()I

    move-result p1

    new-instance v1, Ljava/lang/StringBuilder;

    const/16 v2, 0x3d

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "invalid key size: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ". Valid keys must have 64 bytes."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/xy1;->w(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/xy1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/xy1;

    invoke-static {}, Lc/d/b/a/e/a/vy1;->y()Lc/d/b/a/e/a/uy1;

    move-result-object v0

    invoke-virtual {p1}, Lc/d/b/a/e/a/xy1;->v()I

    move-result p1

    invoke-static {p1}, Lc/d/b/a/e/a/u22;->a(I)[B

    move-result-object p1

    .line 1
    array-length v1, p1

    const/4 v2, 0x0

    invoke-static {p1, v2, v1}, Lc/d/b/a/e/a/x32;->B([BII)Lc/d/b/a/e/a/x32;

    move-result-object p1

    .line 2
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/vy1;

    invoke-static {v1, p1}, Lc/d/b/a/e/a/vy1;->B(Lc/d/b/a/e/a/vy1;Lc/d/b/a/e/a/x32;)V

    .line 3
    iget-boolean p1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p1, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object p1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/vy1;

    invoke-static {p1}, Lc/d/b/a/e/a/vy1;->A(Lc/d/b/a/e/a/vy1;)V

    .line 4
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/vy1;

    return-object p1
.end method
