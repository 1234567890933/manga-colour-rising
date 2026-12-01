.class public Lc/c/a/a/h$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/GestureDetector$OnDoubleTapListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/a/h;-><init>(Landroid/widget/ImageView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lc/c/a/a/h;


# direct methods
.method public constructor <init>(Lc/c/a/a/h;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/a/h$b;->a:Lc/c/a/a/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDoubleTap(Landroid/view/MotionEvent;)Z
    .locals 6

    const/4 v0, 0x1

    :try_start_0
    iget-object v1, p0, Lc/c/a/a/h$b;->a:Lc/c/a/a/h;

    invoke-virtual {v1}, Lc/c/a/a/h;->l()F

    move-result v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iget-object v3, p0, Lc/c/a/a/h$b;->a:Lc/c/a/a/h;

    .line 1
    iget v4, v3, Lc/c/a/a/h;->e:F

    cmpg-float v5, v1, v4

    if-gez v5, :cond_0

    goto :goto_0

    :cond_0
    cmpl-float v4, v1, v4

    if-ltz v4, :cond_1

    .line 2
    iget v4, v3, Lc/c/a/a/h;->f:F

    cmpg-float v1, v1, v4

    if-gez v1, :cond_1

    .line 3
    :goto_0
    invoke-virtual {v3, v4, v2, p1, v0}, Lc/c/a/a/h;->r(FFFZ)V

    goto :goto_1

    .line 4
    :cond_1
    iget v1, v3, Lc/c/a/a/h;->d:F

    .line 5
    invoke-virtual {v3, v1, v2, p1, v0}, Lc/c/a/a/h;->r(FFFZ)V
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_1
    return v0
.end method

.method public onDoubleTapEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public onSingleTapConfirmed(Landroid/view/MotionEvent;)Z
    .locals 3

    iget-object v0, p0, Lc/c/a/a/h$b;->a:Lc/c/a/a/h;

    .line 1
    iget-object v1, v0, Lc/c/a/a/h;->t:Landroid/view/View$OnClickListener;

    if-eqz v1, :cond_0

    .line 2
    iget-object v0, v0, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    .line 3
    invoke-interface {v1, v0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    :cond_0
    iget-object v0, p0, Lc/c/a/a/h$b;->a:Lc/c/a/a/h;

    invoke-virtual {v0}, Lc/c/a/a/h;->c()Landroid/graphics/RectF;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    invoke-virtual {v0, v1, p1}, Landroid/graphics/RectF;->contains(FF)Z

    move-result v2

    if-eqz v2, :cond_2

    iget v2, v0, Landroid/graphics/RectF;->left:F

    sub-float/2addr v1, v2

    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    move-result v2

    div-float/2addr v1, v2

    iget v2, v0, Landroid/graphics/RectF;->top:F

    sub-float/2addr p1, v2

    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    move-result v0

    div-float/2addr p1, v0

    iget-object v0, p0, Lc/c/a/a/h$b;->a:Lc/c/a/a/h;

    .line 4
    iget-object v2, v0, Lc/c/a/a/h;->r:Lc/c/a/a/e;

    if-eqz v2, :cond_1

    .line 5
    iget-object v0, v0, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    .line 6
    invoke-interface {v2, v0, v1, p1}, Lc/c/a/a/e;->a(Landroid/widget/ImageView;FF)V

    :cond_1
    const/4 p1, 0x1

    return p1

    :cond_2
    iget-object p1, p0, Lc/c/a/a/h$b;->a:Lc/c/a/a/h;

    .line 7
    iget-object v0, p1, Lc/c/a/a/h;->s:Lc/c/a/a/d;

    if-eqz v0, :cond_3

    .line 8
    iget-object p1, p1, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    .line 9
    invoke-interface {v0, p1}, Lc/c/a/a/d;->a(Landroid/widget/ImageView;)V

    :cond_3
    const/4 p1, 0x0

    return p1
.end method
