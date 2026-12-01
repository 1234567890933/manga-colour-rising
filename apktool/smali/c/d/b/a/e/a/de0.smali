.class public final synthetic Lc/d/b/a/e/a/de0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/fe0;

.field public final c:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fe0;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/de0;->b:Lc/d/b/a/e/a/fe0;

    iput-boolean p2, p0, Lc/d/b/a/e/a/de0;->c:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/de0;->b:Lc/d/b/a/e/a/fe0;

    iget-boolean v1, p0, Lc/d/b/a/e/a/de0;->c:Z

    .line 1
    iget-object v2, v0, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    iget-object v3, v0, Lc/d/b/a/e/a/fe0;->t:Lc/d/b/a/e/a/eg0;

    invoke-interface {v3}, Lc/d/b/a/e/a/eg0;->T1()Landroid/view/View;

    move-result-object v3

    iget-object v4, v0, Lc/d/b/a/e/a/fe0;->t:Lc/d/b/a/e/a/eg0;

    invoke-interface {v4}, Lc/d/b/a/e/a/eg0;->h()Ljava/util/Map;

    move-result-object v4

    iget-object v0, v0, Lc/d/b/a/e/a/fe0;->t:Lc/d/b/a/e/a/eg0;

    invoke-interface {v0}, Lc/d/b/a/e/a/eg0;->j()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v2, v3, v4, v0, v1}, Lc/d/b/a/e/a/se0;->s(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Z)V

    return-void
.end method
