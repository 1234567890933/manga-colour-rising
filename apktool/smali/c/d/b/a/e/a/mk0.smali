.class public final Lc/d/b/a/e/a/mk0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/l50;


# instance fields
.field public final b:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/mk0;->b:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public final k(Landroid/content/Context;)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/mk0;->b:Lc/d/b/a/e/a/ir;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->onResume()V

    :cond_0
    return-void
.end method

.method public final n(Landroid/content/Context;)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/mk0;->b:Lc/d/b/a/e/a/ir;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->destroy()V

    :cond_0
    return-void
.end method

.method public final s(Landroid/content/Context;)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/e/a/mk0;->b:Lc/d/b/a/e/a/ir;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->onPause()V

    :cond_0
    return-void
.end method
