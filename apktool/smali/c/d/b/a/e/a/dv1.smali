.class public final Lc/d/b/a/e/a/dv1;
.super Lc/d/b/a/e/a/bu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bu1<",
        "Lc/d/b/a/e/a/yx1;",
        "Lc/d/b/a/e/a/wx1;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/ev1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ev1;Ljava/lang/Class;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/dv1;->b:Lc/d/b/a/e/a/ev1;

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/bu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public static final d(Lc/d/b/a/e/a/yx1;)Lc/d/b/a/e/a/wx1;
    .locals 4

    invoke-static {}, Lc/d/b/a/e/a/wx1;->z()Lc/d/b/a/e/a/vx1;

    move-result-object v0

    invoke-virtual {p0}, Lc/d/b/a/e/a/yx1;->v()Lc/d/b/a/e/a/ay1;

    move-result-object v1

    .line 1
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v2, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/wx1;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/wx1;->D(Lc/d/b/a/e/a/wx1;Lc/d/b/a/e/a/ay1;)V

    .line 2
    invoke-virtual {p0}, Lc/d/b/a/e/a/yx1;->w()I

    move-result p0

    invoke-static {p0}, Lc/d/b/a/e/a/u22;->a(I)[B

    move-result-object p0

    .line 3
    array-length v1, p0

    invoke-static {p0, v3, v1}, Lc/d/b/a/e/a/x32;->B([BII)Lc/d/b/a/e/a/x32;

    move-result-object p0

    .line 4
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/wx1;

    invoke-static {v1, p0}, Lc/d/b/a/e/a/wx1;->F(Lc/d/b/a/e/a/wx1;Lc/d/b/a/e/a/x32;)V

    .line 5
    iget-boolean p0, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p0, :cond_2

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object p0, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p0, Lc/d/b/a/e/a/wx1;

    invoke-static {p0}, Lc/d/b/a/e/a/wx1;->C(Lc/d/b/a/e/a/wx1;)V

    .line 6
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p0

    check-cast p0, Lc/d/b/a/e/a/wx1;

    return-object p0
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/b62;)V
    .locals 1

    check-cast p1, Lc/d/b/a/e/a/yx1;

    .line 1
    invoke-virtual {p1}, Lc/d/b/a/e/a/yx1;->w()I

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/v22;->a(I)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/yx1;->v()Lc/d/b/a/e/a/ay1;

    move-result-object p1

    .line 2
    invoke-static {p1}, Lc/d/b/a/e/a/ev1;->i(Lc/d/b/a/e/a/ay1;)V

    return-void
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/yx1;->x(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/yx1;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/yx1;

    invoke-static {p1}, Lc/d/b/a/e/a/dv1;->d(Lc/d/b/a/e/a/yx1;)Lc/d/b/a/e/a/wx1;

    move-result-object p1

    return-object p1
.end method
