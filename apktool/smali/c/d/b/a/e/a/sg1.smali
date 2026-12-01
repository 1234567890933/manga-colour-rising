.class public final synthetic Lc/d/b/a/e/a/sg1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# instance fields
.field public final a:Lc/d/b/a/e/a/el1;

.field public final b:Lc/d/b/a/e/a/uu0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/uu0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sg1;->a:Lc/d/b/a/e/a/el1;

    iput-object p2, p0, Lc/d/b/a/e/a/sg1;->b:Lc/d/b/a/e/a/uu0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/sg1;->a:Lc/d/b/a/e/a/el1;

    iget-object v1, p0, Lc/d/b/a/e/a/sg1;->b:Lc/d/b/a/e/a/uu0;

    check-cast p1, Lc/d/b/a/e/a/zq;

    const-string v2, "u"

    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    if-nez p2, :cond_0

    const-string p1, "URL missing from click GMSG."

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {p1, p2}, Lc/d/b/a/e/a/e8;->a(Lc/d/b/a/e/a/ks;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {p1}, Lc/d/b/a/e/a/zq;->x()Lc/d/b/a/e/a/wf1;

    move-result-object p2

    iget-boolean p2, p2, Lc/d/b/a/e/a/wf1;->d0:Z

    if-nez p2, :cond_1

    invoke-virtual {v0, v6}, Lc/d/b/a/e/a/el1;->b(Ljava/lang/String;)V

    return-void

    :cond_1
    new-instance p2, Lc/d/b/a/e/a/xu0;

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v2}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v3

    move-object v2, p1

    check-cast v2, Lc/d/b/a/e/a/fs;

    invoke-interface {v2}, Lc/d/b/a/e/a/fs;->r()Lc/d/b/a/e/a/zf1;

    move-result-object v2

    iget-object v5, v2, Lc/d/b/a/e/a/zf1;->b:Ljava/lang/String;

    .line 3
    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 4
    check-cast p1, Lc/d/b/a/e/a/ks;

    invoke-interface {p1}, Lc/d/b/a/e/a/ks;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/a/v/b/g1;->f(Landroid/content/Context;)Z

    move-result p1

    const/4 v0, 0x1

    if-eq v0, p1, :cond_2

    move v7, v0

    goto :goto_0

    :cond_2
    const/4 p1, 0x2

    move v7, p1

    :goto_0
    move-object v2, p2

    invoke-direct/range {v2 .. v7}, Lc/d/b/a/e/a/xu0;-><init>(JLjava/lang/String;Ljava/lang/String;I)V

    .line 5
    new-instance p1, Lc/d/b/a/e/a/su0;

    invoke-direct {p1, v1, p2}, Lc/d/b/a/e/a/su0;-><init>(Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xu0;)V

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/uu0;->a(Lc/d/b/a/e/a/gj1;)V

    return-void
.end method
