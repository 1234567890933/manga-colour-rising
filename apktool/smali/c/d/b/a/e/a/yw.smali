.class public final Lc/d/b/a/e/a/yw;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lc/d/b/a/e/a/zw;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/zw;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/yw;->b:Lc/d/b/a/e/a/zw;

    iput-object p2, p0, Lc/d/b/a/e/a/yw;->a:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    iget-object p1, p0, Lc/d/b/a/e/a/yw;->b:Lc/d/b/a/e/a/zw;

    .line 1
    iget-object v0, p1, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    .line 2
    iget-object v1, p1, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    .line 3
    iget-object v2, p1, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    .line 4
    iget-object v3, p1, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    const/4 v4, 0x0

    .line 5
    iget-object v5, p0, Lc/d/b/a/e/a/yw;->a:Ljava/lang/String;

    const/4 v6, 0x0

    iget-object v7, v3, Lc/d/b/a/e/a/wf1;->d:Ljava/util/List;

    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/bl1;->b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/ug1;->a(Ljava/util/List;)V

    return-void
.end method

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 8

    move-object v5, p1

    check-cast v5, Ljava/lang/String;

    iget-object p1, p0, Lc/d/b/a/e/a/yw;->b:Lc/d/b/a/e/a/zw;

    .line 1
    iget-object v7, p1, Lc/d/b/a/e/a/zw;->h:Lc/d/b/a/e/a/ug1;

    .line 2
    iget-object v0, p1, Lc/d/b/a/e/a/zw;->g:Lc/d/b/a/e/a/bl1;

    .line 3
    iget-object v1, p1, Lc/d/b/a/e/a/zw;->e:Lc/d/b/a/e/a/hg1;

    .line 4
    iget-object v2, p1, Lc/d/b/a/e/a/zw;->f:Lc/d/b/a/e/a/wf1;

    const/4 v3, 0x0

    .line 5
    iget-object v4, p0, Lc/d/b/a/e/a/yw;->a:Ljava/lang/String;

    iget-object v6, v2, Lc/d/b/a/e/a/wf1;->d:Ljava/util/List;

    invoke-virtual/range {v0 .. v6}, Lc/d/b/a/e/a/bl1;->b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {v7, p1}, Lc/d/b/a/e/a/ug1;->a(Ljava/util/List;)V

    return-void
.end method
