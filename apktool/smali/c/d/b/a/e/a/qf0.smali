.class public final synthetic Lc/d/b/a/e/a/qf0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# instance fields
.field public final a:Lc/d/b/a/e/a/uf0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uf0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qf0;->a:Lc/d/b/a/e/a/uf0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/qf0;->a:Lc/d/b/a/e/a/uf0;

    move-object v1, p1

    check-cast v1, Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object p1

    new-instance v2, Lc/d/b/a/e/a/tf0;

    invoke-direct {v2, v0, p2}, Lc/d/b/a/e/a/tf0;-><init>(Lc/d/b/a/e/a/uf0;Ljava/util/Map;)V

    check-cast p1, Lc/d/b/a/e/a/pr;

    .line 1
    iput-object v2, p1, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    const-string p1, "overlayHtml"

    .line 2
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Ljava/lang/String;

    const-string p1, "baseUrl"

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "text/html"

    const-string p2, "UTF-8"

    invoke-interface {v1, v3, p1, p2}, Lc/d/b/a/e/a/ir;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    const/4 v6, 0x0

    const-string v4, "text/html"

    const-string v5, "UTF-8"

    invoke-interface/range {v1 .. v6}, Lc/d/b/a/e/a/ir;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
