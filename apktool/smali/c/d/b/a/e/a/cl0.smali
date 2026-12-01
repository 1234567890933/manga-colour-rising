.class public final synthetic Lc/d/b/a/e/a/cl0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/xn2;


# instance fields
.field public final a:Lc/d/b/a/e/a/fo2;

.field public final b:Ljava/lang/String;

.field public final c:Lc/d/b/a/e/a/vq2;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fo2;Ljava/lang/String;Lc/d/b/a/e/a/vq2;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/cl0;->a:Lc/d/b/a/e/a/fo2;

    iput-object p2, p0, Lc/d/b/a/e/a/cl0;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/cl0;->c:Lc/d/b/a/e/a/vq2;

    iput-object p4, p0, Lc/d/b/a/e/a/cl0;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/lp2;)V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/cl0;->a:Lc/d/b/a/e/a/fo2;

    iget-object v1, p0, Lc/d/b/a/e/a/cl0;->b:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/cl0;->c:Lc/d/b/a/e/a/vq2;

    iget-object v3, p0, Lc/d/b/a/e/a/cl0;->d:Ljava/lang/String;

    invoke-virtual {p1}, Lc/d/b/a/e/a/lp2;->m()Lc/d/b/a/e/a/ho2;

    move-result-object v4

    invoke-virtual {v4}, Lc/d/b/a/e/a/x42;->q()Lc/d/b/a/e/a/u42;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/go2;

    .line 1
    iget-boolean v5, v4, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v6, 0x0

    if-eqz v5, :cond_0

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v6, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v5, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v5, Lc/d/b/a/e/a/ho2;

    invoke-static {v5, v0}, Lc/d/b/a/e/a/ho2;->y(Lc/d/b/a/e/a/ho2;Lc/d/b/a/e/a/fo2;)V

    .line 2
    invoke-virtual {p1, v4}, Lc/d/b/a/e/a/lp2;->n(Lc/d/b/a/e/a/go2;)Lc/d/b/a/e/a/lp2;

    .line 3
    iget-object v0, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/np2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/np2;->w()Lc/d/b/a/e/a/ep2;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Lc/d/b/a/e/a/x42;->q()Lc/d/b/a/e/a/u42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/dp2;

    .line 5
    iget-boolean v4, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v6, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v4, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/ep2;

    invoke-static {v4, v1}, Lc/d/b/a/e/a/ep2;->x(Lc/d/b/a/e/a/ep2;Ljava/lang/String;)V

    .line 6
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v6, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/ep2;

    invoke-static {v1, v2}, Lc/d/b/a/e/a/ep2;->y(Lc/d/b/a/e/a/ep2;Lc/d/b/a/e/a/vq2;)V

    .line 7
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/lp2;->l(Lc/d/b/a/e/a/dp2;)Lc/d/b/a/e/a/lp2;

    .line 8
    iget-boolean v0, p1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v6, p1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object p1, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/np2;

    invoke-static {p1, v3}, Lc/d/b/a/e/a/np2;->A(Lc/d/b/a/e/a/np2;Ljava/lang/String;)V

    return-void
.end method
