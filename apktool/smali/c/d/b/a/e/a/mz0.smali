.class public final synthetic Lc/d/b/a/e/a/mz0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/k50;


# instance fields
.field public final b:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/mz0;->b:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public final i()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/mz0;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/pr;

    invoke-virtual {v0}, Lc/d/b/a/e/a/pr;->n()V

    :cond_0
    return-void
.end method
