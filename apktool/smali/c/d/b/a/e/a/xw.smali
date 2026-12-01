.class public final Lc/d/b/a/e/a/xw;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/zw;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/zw;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/xw;->a:Lc/d/b/a/e/a/zw;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    iget-object p1, p0, Lc/d/b/a/e/a/xw;->a:Lc/d/b/a/e/a/zw;

    .line 1
    iget-object v0, p1, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    .line 2
    iget-object v1, p1, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    .line 3
    iget-object v2, p1, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    .line 4
    iget-object v3, p1, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    .line 5
    iget-object v7, v3, Lc/d/b/a/e/a/wf1;->c:Ljava/util/List;

    const/4 v4, 0x0

    const-string v5, ""

    const-string v6, "failure_click_attok"

    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/bl1;->b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    .line 6
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 7
    iget-object v1, p0, Lc/d/b/a/e/a/xw;->a:Lc/d/b/a/e/a/zw;

    .line 8
    iget-object v1, v1, Lc/d/b/a/e/a/zw;->b:Landroid/content/Context;

    .line 9
    invoke-static {v1}, Lc/d/b/a/a/v/b/g1;->f(Landroid/content/Context;)Z

    move-result v1

    const/4 v2, 0x1

    if-eq v2, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    invoke-virtual {v0, p1, v2}, Lc/d/b/a/e/a/ug1;->b(Ljava/util/List;I)V

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 8

    move-object v5, p1

    check-cast v5, Ljava/lang/String;

    iget-object p1, p0, Lc/d/b/a/e/a/xw;->a:Lc/d/b/a/e/a/zw;

    .line 1
    iget-object v7, p1, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    .line 2
    iget-object v0, p1, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    .line 3
    iget-object v1, p1, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    .line 4
    iget-object v2, p1, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    .line 5
    iget-object v6, v2, Lc/d/b/a/e/a/wf1;->c:Ljava/util/List;

    const/4 v3, 0x0

    const-string v4, ""

    invoke-virtual/range {v0 .. v6}, Lc/d/b/a/e/a/bl1;->b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    .line 6
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 7
    iget-object v0, p0, Lc/d/b/a/e/a/xw;->a:Lc/d/b/a/e/a/zw;

    .line 8
    iget-object v0, v0, Lc/d/b/a/e/a/zw;->b:Landroid/content/Context;

    .line 9
    invoke-static {v0}, Lc/d/b/a/a/v/b/g1;->f(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    invoke-virtual {v7, p1, v1}, Lc/d/b/a/e/a/ug1;->b(Ljava/util/List;I)V

    return-void
.end method
