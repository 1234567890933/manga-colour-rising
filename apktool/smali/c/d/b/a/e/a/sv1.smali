.class public final Lc/d/b/a/e/a/sv1;
.super Lc/d/b/a/e/a/bu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bu1<",
        "Lc/d/b/a/e/a/a12;",
        "Lc/d/b/a/e/a/y02;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uv1;Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/bu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Lc/d/b/a/e/a/b62;)V
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/a12;

    return-void
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/x32;)Lc/d/b/a/e/a/b62;
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v0

    invoke-static {p1, v0}, Lc/d/b/a/e/a/a12;->w(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/a12;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/a/b62;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/a12;

    invoke-static {}, Lc/d/b/a/e/a/y02;->y()Lc/d/b/a/e/a/w02;

    move-result-object v0

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/y02;

    invoke-static {v1, p1}, Lc/d/b/a/e/a/y02;->B(Lc/d/b/a/e/a/y02;Lc/d/b/a/e/a/a12;)V

    .line 2
    iget-boolean p1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p1, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object p1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/y02;

    invoke-static {p1}, Lc/d/b/a/e/a/y02;->A(Lc/d/b/a/e/a/y02;)V

    .line 3
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/y02;

    return-object p1
.end method
