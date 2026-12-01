.class public final synthetic Lc/d/b/a/e/a/oc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/zh1;

.field public final b:Lc/d/b/a/e/a/b20;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/qc1;Lc/d/b/a/e/a/zh1;Lc/d/b/a/e/a/b20;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/oc1;->a:Lc/d/b/a/e/a/zh1;

    iput-object p3, p0, Lc/d/b/a/e/a/oc1;->b:Lc/d/b/a/e/a/b20;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/oc1;->a:Lc/d/b/a/e/a/zh1;

    iget-object v1, p0, Lc/d/b/a/e/a/oc1;->b:Lc/d/b/a/e/a/b20;

    check-cast p1, Lc/d/b/a/e/a/hg1;

    iput-object p1, v0, Lc/d/b/a/e/a/zh1;->b:Lc/d/b/a/e/a/hg1;

    iget-object v0, p1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v0, v0, Lc/d/b/a/e/a/gg1;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/wf1;

    iget-object v3, v3, Lc/d/b/a/e/a/wf1;->a:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-string v4, "FirstPartyRenderer"

    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    const/4 v2, 0x1

    goto :goto_0

    :cond_2
    if-eqz v2, :cond_3

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/b20;->c(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    goto :goto_2

    :cond_3
    :goto_1
    const/4 p1, 0x0

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    :goto_2
    return-object p1
.end method
