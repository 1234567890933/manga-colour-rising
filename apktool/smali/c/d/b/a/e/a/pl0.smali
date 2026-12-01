.class public final synthetic Lc/d/b/a/e/a/pl0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/xn2;


# instance fields
.field public final a:Lc/d/b/a/e/a/hg1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pl0;->a:Lc/d/b/a/e/a/hg1;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/lp2;)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/pl0;->a:Lc/d/b/a/e/a/hg1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/lp2;->m()Lc/d/b/a/e/a/ho2;

    move-result-object v1

    invoke-virtual {v1}, Lc/d/b/a/e/a/x42;->q()Lc/d/b/a/e/a/u42;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/go2;

    invoke-virtual {p1}, Lc/d/b/a/e/a/lp2;->m()Lc/d/b/a/e/a/ho2;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/e/a/ho2;->v()Lc/d/b/a/e/a/ap2;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/e/a/x42;->q()Lc/d/b/a/e/a/u42;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/zo2;

    iget-object v0, v0, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v0, v0, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-object v0, v0, Lc/d/b/a/e/a/zf1;->b:Ljava/lang/String;

    .line 1
    iget-boolean v3, v2, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v3, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/ap2;

    invoke-static {v3, v0}, Lc/d/b/a/e/a/ap2;->x(Lc/d/b/a/e/a/ap2;Ljava/lang/String;)V

    .line 2
    iget-boolean v0, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_1

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v4, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v0, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/ho2;

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ap2;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/ho2;->z(Lc/d/b/a/e/a/ho2;Lc/d/b/a/e/a/ap2;)V

    .line 3
    invoke-virtual {p1, v1}, Lc/d/b/a/e/a/lp2;->n(Lc/d/b/a/e/a/go2;)Lc/d/b/a/e/a/lp2;

    return-void
.end method
