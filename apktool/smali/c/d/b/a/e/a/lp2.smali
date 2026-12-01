.class public final Lc/d/b/a/e/a/lp2;
.super Lc/d/b/a/e/a/u42;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c62;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/u42<",
        "Lc/d/b/a/e/a/np2;",
        "Lc/d/b/a/e/a/lp2;",
        ">;",
        "Lc/d/b/a/e/a/c62;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Lc/d/b/a/e/a/np2;->z()Lc/d/b/a/e/a/np2;

    move-result-object v0

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/u42;-><init>(Lc/d/b/a/e/a/x42;)V

    return-void
.end method

.method public synthetic constructor <init>(Lc/d/b/a/e/a/do2;)V
    .locals 0

    invoke-static {}, Lc/d/b/a/e/a/np2;->z()Lc/d/b/a/e/a/np2;

    move-result-object p1

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/u42;-><init>(Lc/d/b/a/e/a/x42;)V

    return-void
.end method


# virtual methods
.method public final l(Lc/d/b/a/e/a/dp2;)Lc/d/b/a/e/a/lp2;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/np2;

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ep2;

    invoke-static {v0, p1}, Lc/d/b/a/e/a/np2;->D(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/ep2;)V

    return-object p0
.end method

.method public final m()Lc/d/b/a/e/a/ho2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/np2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/np2;->x()Lc/d/b/a/e/a/ho2;

    move-result-object v0

    return-object v0
.end method

.method public final n(Lc/d/b/a/e/a/go2;)Lc/d/b/a/e/a/lp2;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/np2;

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ho2;

    invoke-static {v0, p1}, Lc/d/b/a/e/a/np2;->F(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/ho2;)V

    return-object p0
.end method

.method public final o(Lc/d/b/a/e/a/so2;)Lc/d/b/a/e/a/lp2;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/np2;

    invoke-static {v0, p1}, Lc/d/b/a/e/a/np2;->I(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/so2;)V

    return-object p0
.end method
