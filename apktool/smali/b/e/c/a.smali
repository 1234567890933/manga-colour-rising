.class public Lb/e/c/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/e/c/c;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lb/e/c/b;)Lb/e/c/d;
    .locals 0

    check-cast p1, Landroidx/cardview/widget/CardView$a;

    .line 1
    iget-object p1, p1, Landroidx/cardview/widget/CardView$a;->a:Landroid/graphics/drawable/Drawable;

    .line 2
    check-cast p1, Lb/e/c/d;

    return-object p1
.end method

.method public b(Lb/e/c/b;F)V
    .locals 4

    invoke-virtual {p0, p1}, Lb/e/c/a;->a(Lb/e/c/b;)Lb/e/c/d;

    move-result-object v0

    move-object v1, p1

    check-cast v1, Landroidx/cardview/widget/CardView$a;

    .line 1
    iget-object v2, v1, Landroidx/cardview/widget/CardView$a;->b:Landroidx/cardview/widget/CardView;

    invoke-virtual {v2}, Landroidx/cardview/widget/CardView;->getUseCompatPadding()Z

    move-result v2

    .line 2
    invoke-virtual {v1}, Landroidx/cardview/widget/CardView$a;->a()Z

    move-result v1

    .line 3
    iget v3, v0, Lb/e/c/d;->e:F

    cmpl-float v3, p2, v3

    if-nez v3, :cond_0

    iget-boolean v3, v0, Lb/e/c/d;->f:Z

    if-ne v3, v2, :cond_0

    iget-boolean v3, v0, Lb/e/c/d;->g:Z

    if-ne v3, v1, :cond_0

    goto :goto_0

    :cond_0
    iput p2, v0, Lb/e/c/d;->e:F

    iput-boolean v2, v0, Lb/e/c/d;->f:Z

    iput-boolean v1, v0, Lb/e/c/d;->g:Z

    const/4 p2, 0x0

    invoke-virtual {v0, p2}, Lb/e/c/d;->c(Landroid/graphics/Rect;)V

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 4
    :goto_0
    invoke-virtual {p0, p1}, Lb/e/c/a;->c(Lb/e/c/b;)V

    return-void
.end method

.method public c(Lb/e/c/b;)V
    .locals 5

    move-object v0, p1

    check-cast v0, Landroidx/cardview/widget/CardView$a;

    .line 1
    iget-object v1, v0, Landroidx/cardview/widget/CardView$a;->b:Landroidx/cardview/widget/CardView;

    invoke-virtual {v1}, Landroidx/cardview/widget/CardView;->getUseCompatPadding()Z

    move-result v1

    if-nez v1, :cond_0

    const/4 p1, 0x0

    .line 2
    invoke-virtual {v0, p1, p1, p1, p1}, Landroidx/cardview/widget/CardView$a;->b(IIII)V

    return-void

    .line 3
    :cond_0
    invoke-virtual {p0, p1}, Lb/e/c/a;->a(Lb/e/c/b;)Lb/e/c/d;

    move-result-object v1

    .line 4
    iget v1, v1, Lb/e/c/d;->e:F

    .line 5
    invoke-virtual {p0, p1}, Lb/e/c/a;->a(Lb/e/c/b;)Lb/e/c/d;

    move-result-object p1

    .line 6
    iget p1, p1, Lb/e/c/d;->a:F

    .line 7
    invoke-virtual {v0}, Landroidx/cardview/widget/CardView$a;->a()Z

    move-result v2

    invoke-static {v1, p1, v2}, Lb/e/c/e;->a(FFZ)F

    move-result v2

    float-to-double v2, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v2

    double-to-int v2, v2

    invoke-virtual {v0}, Landroidx/cardview/widget/CardView$a;->a()Z

    move-result v3

    invoke-static {v1, p1, v3}, Lb/e/c/e;->b(FFZ)F

    move-result p1

    float-to-double v3, p1

    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v3

    double-to-int p1, v3

    invoke-virtual {v0, v2, p1, v2, p1}, Landroidx/cardview/widget/CardView$a;->b(IIII)V

    return-void
.end method
