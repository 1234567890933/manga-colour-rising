.class public final synthetic Lc/d/b/a/e/a/aw0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# instance fields
.field public final a:Lc/d/b/a/e/a/xx;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xx;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/aw0;->a:Lc/d/b/a/e/a/xx;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget-object p1, p0, Lc/d/b/a/e/a/aw0;->a:Lc/d/b/a/e/a/xx;

    check-cast p1, Lc/d/b/a/e/a/ju;

    .line 1
    new-instance v9, Lc/d/b/a/e/a/w00;

    iget-object v0, p1, Lc/d/b/a/e/a/ju;->b:Lc/d/b/a/e/a/m10;

    .line 2
    iget-object v1, v0, Lc/d/b/a/e/a/m10;->a:Lc/d/b/a/e/a/hg1;

    const-string v10, "Cannot return null from a non-@Nullable @Provides method"

    .line 3
    invoke-static {v1, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    iget-object v0, p1, Lc/d/b/a/e/a/ju;->b:Lc/d/b/a/e/a/m10;

    .line 5
    iget-object v2, v0, Lc/d/b/a/e/a/m10;->b:Lc/d/b/a/e/a/wf1;

    .line 6
    invoke-static {v2, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    iget-object v0, p1, Lc/d/b/a/e/a/ju;->q:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lc/d/b/a/e/a/p50;

    iget-object v0, p1, Lc/d/b/a/e/a/ju;->f0:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Lc/d/b/a/e/a/c60;

    iget-object v0, p1, Lc/d/b/a/e/a/ju;->G0:Lc/d/b/a/e/a/ku;

    .line 8
    iget-object v0, v0, Lc/d/b/a/e/a/ku;->e:Lc/d/b/a/e/a/s80;

    .line 9
    iget-object v5, v0, Lc/d/b/a/e/a/s80;->n:Lc/d/b/a/e/a/md1;

    .line 10
    new-instance v6, Lc/d/b/a/e/a/k40;

    iget-object v0, p1, Lc/d/b/a/e/a/ju;->b:Lc/d/b/a/e/a/m10;

    .line 11
    iget-object v0, v0, Lc/d/b/a/e/a/m10;->b:Lc/d/b/a/e/a/wf1;

    .line 12
    invoke-static {v0, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    iget-object v7, p1, Lc/d/b/a/e/a/ju;->b:Lc/d/b/a/e/a/m10;

    .line 14
    iget-object v7, v7, Lc/d/b/a/e/a/m10;->c:Ljava/lang/String;

    .line 15
    iget-object v8, p1, Lc/d/b/a/e/a/ju;->G0:Lc/d/b/a/e/a/ku;

    .line 16
    iget-object v8, v8, Lc/d/b/a/e/a/ku;->S0:Lc/d/b/a/e/a/w92;

    .line 17
    invoke-interface {v8}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lc/d/b/a/e/a/mv0;

    invoke-direct {v6, v0, v7, v8}, Lc/d/b/a/e/a/k40;-><init>(Lc/d/b/a/e/a/wf1;Ljava/lang/String;Lc/d/b/a/e/a/mv0;)V

    iget-object v0, p1, Lc/d/b/a/e/a/ju;->r:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lc/d/b/a/e/a/p70;

    const/4 v0, 0x2

    .line 18
    sget v8, Lc/d/b/a/e/a/oq1;->d:I

    new-instance v8, Lc/d/b/a/e/a/nq1;

    invoke-direct {v8, v0}, Lc/d/b/a/e/a/nq1;-><init>(I)V

    .line 19
    iget-object v0, p1, Lc/d/b/a/e/a/ju;->G0:Lc/d/b/a/e/a/ku;

    .line 20
    iget-object v0, v0, Lc/d/b/a/e/a/ku;->e:Lc/d/b/a/e/a/s80;

    .line 21
    iget-object v0, v0, Lc/d/b/a/e/a/s80;->f:Ljava/util/Set;

    .line 22
    invoke-virtual {v8, v0}, Lc/d/b/a/e/a/nq1;->f(Ljava/lang/Iterable;)Lc/d/b/a/e/a/nq1;

    iget-object v0, p1, Lc/d/b/a/e/a/ju;->G0:Lc/d/b/a/e/a/ku;

    .line 23
    iget-object v0, v0, Lc/d/b/a/e/a/ku;->y:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ap0;

    sget-object v11, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    .line 24
    invoke-static {v11, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    new-instance v12, Lc/d/b/a/e/a/la0;

    invoke-direct {v12, v0, v11}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    .line 26
    invoke-virtual {v8, v12}, Lc/d/b/a/e/a/nq1;->d(Ljava/lang/Object;)Lc/d/b/a/e/a/nq1;

    invoke-virtual {v8}, Lc/d/b/a/e/a/nq1;->g()Lc/d/b/a/e/a/oq1;

    move-result-object v0

    .line 27
    new-instance v8, Lc/d/b/a/e/a/g60;

    invoke-direct {v8, v0}, Lc/d/b/a/e/a/g60;-><init>(Ljava/util/Set;)V

    move-object v0, v9

    .line 28
    invoke-direct/range {v0 .. v8}, Lc/d/b/a/e/a/w00;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/p50;Lc/d/b/a/e/a/c60;Lc/d/b/a/e/a/md1;Lc/d/b/a/e/a/k40;Lc/d/b/a/e/a/p70;Lc/d/b/a/e/a/g60;)V

    iget-object v0, p1, Lc/d/b/a/e/a/ju;->c:Lc/d/b/a/e/a/yx;

    .line 29
    iget-object v2, v0, Lc/d/b/a/e/a/yx;->a:Landroid/view/View;

    .line 30
    iget-object v3, v0, Lc/d/b/a/e/a/yx;->b:Lc/d/b/a/e/a/ir;

    .line 31
    iget-object v4, v0, Lc/d/b/a/e/a/yx;->c:Lc/d/b/a/e/a/xf1;

    .line 32
    iget v5, v0, Lc/d/b/a/e/a/yx;->d:I

    .line 33
    iget-boolean v6, v0, Lc/d/b/a/e/a/yx;->e:Z

    .line 34
    iget-boolean v7, v0, Lc/d/b/a/e/a/yx;->f:Z

    .line 35
    new-instance v8, Lc/d/b/a/e/a/cy;

    iget-object v0, p1, Lc/d/b/a/e/a/ju;->G0:Lc/d/b/a/e/a/ku;

    iget-object v0, v0, Lc/d/b/a/e/a/ku;->Z1:Lc/d/b/a/e/a/hv;

    .line 36
    iget-object v0, v0, Lc/d/b/a/e/a/hv;->R:Lc/d/b/a/e/a/w92;

    .line 37
    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/xm0;

    iget-object v1, p1, Lc/d/b/a/e/a/ju;->b:Lc/d/b/a/e/a/m10;

    .line 38
    iget-object v1, v1, Lc/d/b/a/e/a/m10;->a:Lc/d/b/a/e/a/hg1;

    .line 39
    invoke-static {v1, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    iget-object p1, p1, Lc/d/b/a/e/a/ju;->G0:Lc/d/b/a/e/a/ku;

    iget-object p1, p1, Lc/d/b/a/e/a/ku;->Z1:Lc/d/b/a/e/a/hv;

    .line 41
    iget-object p1, p1, Lc/d/b/a/e/a/hv;->n:Lc/d/b/a/e/a/w92;

    .line 42
    invoke-interface {p1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/mk1;

    invoke-direct {v8, v0, v1, p1}, Lc/d/b/a/e/a/cy;-><init>(Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/mk1;)V

    .line 43
    new-instance p1, Lc/d/b/a/e/a/jy;

    move-object v0, p1

    move-object v1, v9

    invoke-direct/range {v0 .. v8}, Lc/d/b/a/e/a/jy;-><init>(Lc/d/b/a/e/a/w00;Landroid/view/View;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/xf1;IZZLc/d/b/a/e/a/cy;)V

    return-object p1
.end method
