.class public final synthetic Lc/d/b/a/e/a/uh0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gl2;


# instance fields
.field public final b:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/uh0;->b:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public final Y(Lc/d/b/a/e/a/fl2;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/uh0;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    iget-object p1, p1, Lc/d/b/a/e/a/fl2;->d:Landroid/graphics/Rect;

    iget v1, p1, Landroid/graphics/Rect;->left:I

    iget p1, p1, Landroid/graphics/Rect;->top:I

    check-cast v0, Lc/d/b/a/e/a/pr;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Lc/d/b/a/e/a/pr;->i(IIZ)V

    return-void
.end method
