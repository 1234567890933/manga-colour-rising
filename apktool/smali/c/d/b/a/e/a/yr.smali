.class public final synthetic Lc/d/b/a/e/a/yr;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/xn2;


# instance fields
.field public final a:Z

.field public final b:I


# direct methods
.method public constructor <init>(ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lc/d/b/a/e/a/yr;->a:Z

    iput p2, p0, Lc/d/b/a/e/a/yr;->b:I

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/lp2;)V
    .locals 5

    iget-boolean v0, p0, Lc/d/b/a/e/a/yr;->a:Z

    iget v1, p0, Lc/d/b/a/e/a/yr;->b:I

    sget v2, Lc/d/b/a/e/a/bs;->b0:I

    invoke-static {}, Lc/d/b/a/e/a/sr2;->w()Lc/d/b/a/e/a/rr2;

    move-result-object v2

    .line 1
    iget-object v3, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/sr2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/sr2;->v()Z

    move-result v3

    const/4 v4, 0x0

    if-eq v3, v0, :cond_1

    .line 2
    iget-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_0

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v3, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/sr2;

    invoke-static {v3, v0}, Lc/d/b/a/e/a/sr2;->y(Lc/d/b/a/e/a/sr2;Z)V

    .line 3
    :cond_1
    iget-boolean v0, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_2

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v0, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/sr2;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/sr2;->z(Lc/d/b/a/e/a/sr2;I)V

    .line 4
    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/sr2;

    .line 5
    iget-boolean v1, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_3

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object p1, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/np2;

    invoke-static {p1, v0}, Lc/d/b/a/e/a/np2;->H(Lc/d/b/a/e/a/np2;Lc/d/b/a/e/a/sr2;)V

    return-void
.end method
