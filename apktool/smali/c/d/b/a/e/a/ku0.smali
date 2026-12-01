.class public final synthetic Lc/d/b/a/e/a/ku0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/xn2;


# instance fields
.field public final a:Lc/d/b/a/e/a/vq2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/vq2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ku0;->a:Lc/d/b/a/e/a/vq2;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/lp2;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ku0;->a:Lc/d/b/a/e/a/vq2;

    .line 1
    iget-object v1, p1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/np2;

    invoke-virtual {v1}, Lc/d/b/a/e/a/np2;->w()Lc/d/b/a/e/a/ep2;

    move-result-object v1

    .line 2
    invoke-virtual {v1}, Lc/d/b/a/e/a/x42;->q()Lc/d/b/a/e/a/u42;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/dp2;

    .line 3
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v2, 0x0

    iput-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v2, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/ep2;

    invoke-static {v2, v0}, Lc/d/b/a/e/a/ep2;->y(Lc/d/b/a/e/a/ep2;Lc/d/b/a/e/a/vq2;)V

    .line 4
    invoke-virtual {p1, v1}, Lc/d/b/a/e/a/lp2;->l(Lc/d/b/a/e/a/dp2;)Lc/d/b/a/e/a/lp2;

    return-void
.end method
