.class public final Lc/d/b/a/e/a/ic2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# instance fields
.field public final h:Landroid/view/View;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;ILandroid/view/View;)V
    .locals 7

    const-string v2, "aEuDRglPx7LSdp6k/3JXxxn1/3MYff/tV8SgkQMoGR3frSx/m+sUUCft422qLNsR"

    const-string v3, "MrccU4540rAa+pVONM0wRbj04+6sIY87FG+DhugCBxE="

    const/16 v6, 0x39

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    iput-object p4, p0, Lc/d/b/a/e/a/ic2;->h:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/ic2;->h:Landroid/view/View;

    if-eqz v0, :cond_6

    sget-object v0, Lc/d/b/a/e/a/w2;->C1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    .line 4
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v3, 0x3

    new-array v3, v3, [Ljava/lang/Object;

    iget-object v4, p0, Lc/d/b/a/e/a/ic2;->h:Landroid/view/View;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    const/4 v4, 0x1

    aput-object v1, v3, v4

    const/4 v1, 0x2

    aput-object v0, v3, v1

    const/4 v1, 0x0

    invoke-virtual {v2, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    new-instance v2, Lc/d/b/a/e/a/hb2;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/hb2;-><init>(Ljava/lang/String;)V

    invoke-static {}, Lc/d/b/a/e/a/wz0;->v()Lc/d/b/a/e/a/wy0;

    move-result-object v1

    iget-object v3, v2, Lc/d/b/a/e/a/hb2;->b:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    .line 5
    iget-boolean v6, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v6, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wz0;

    invoke-static {v6, v3, v4}, Lc/d/b/a/e/a/wz0;->x(Lc/d/b/a/e/a/wz0;J)V

    .line 6
    iget-object v3, v2, Lc/d/b/a/e/a/hb2;->c:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    .line 7
    iget-boolean v6, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_1

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v6, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wz0;

    invoke-static {v6, v3, v4}, Lc/d/b/a/e/a/wz0;->y(Lc/d/b/a/e/a/wz0;J)V

    .line 8
    iget-object v3, v2, Lc/d/b/a/e/a/hb2;->d:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    .line 9
    iget-boolean v6, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_2

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v6, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wz0;

    invoke-static {v6, v3, v4}, Lc/d/b/a/e/a/wz0;->z(Lc/d/b/a/e/a/wz0;J)V

    .line 10
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, v2, Lc/d/b/a/e/a/hb2;->e:Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    .line 11
    iget-boolean v0, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v0, :cond_3

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object v0, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/wz0;

    invoke-static {v0, v2, v3}, Lc/d/b/a/e/a/wz0;->A(Lc/d/b/a/e/a/wz0;J)V

    .line 12
    :cond_4
    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/wz0;

    .line 13
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_5

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_5
    iget-object v0, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/w01;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/w01;->X(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/wz0;)V

    :cond_6
    return-void
.end method
