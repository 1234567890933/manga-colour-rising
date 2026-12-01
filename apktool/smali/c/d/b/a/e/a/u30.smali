.class public final Lc/d/b/a/e/a/u30;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/e60;
.implements Lc/d/b/a/e/a/l50;


# instance fields
.field public final b:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/rg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/u30;->b:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final k(Landroid/content/Context;)V
    .locals 0

    return-void
.end method

.method public final m()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/u30;->b:Lc/d/b/a/e/a/wf1;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->X:Lc/d/b/a/e/a/sg;

    if-eqz v0, :cond_1

    iget-boolean v0, v0, Lc/d/b/a/e/a/sg;->a:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/u30;->b:Lc/d/b/a/e/a/wf1;

    iget-object v1, v1, Lc/d/b/a/e/a/wf1;->X:Lc/d/b/a/e/a/sg;

    iget-object v1, v1, Lc/d/b/a/e/a/sg;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/u30;->b:Lc/d/b/a/e/a/wf1;

    iget-object v1, v1, Lc/d/b/a/e/a/wf1;->X:Lc/d/b/a/e/a/sg;

    iget-object v1, v1, Lc/d/b/a/e/a/sg;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_0
    return-void
.end method

.method public final n(Landroid/content/Context;)V
    .locals 0

    return-void
.end method

.method public final s(Landroid/content/Context;)V
    .locals 0

    return-void
.end method
