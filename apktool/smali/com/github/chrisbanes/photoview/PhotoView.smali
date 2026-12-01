.class public Lcom/github/chrisbanes/photoview/PhotoView;
.super Landroid/widget/ImageView;
.source ""


# instance fields
.field public b:Lc/c/a/a/h;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    new-instance p1, Lc/c/a/a/h;

    invoke-direct {p1, p0}, Lc/c/a/a/h;-><init>(Landroid/widget/ImageView;)V

    iput-object p1, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    sget-object p1, Landroid/widget/ImageView$ScaleType;->MATRIX:Landroid/widget/ImageView$ScaleType;

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    return-void
.end method


# virtual methods
.method public getAttacher()Lc/c/a/a/h;
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    return-object v0
.end method

.method public getDisplayRect()Landroid/graphics/RectF;
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    invoke-virtual {v0}, Lc/c/a/a/h;->c()Landroid/graphics/RectF;

    move-result-object v0

    return-object v0
.end method

.method public getImageMatrix()Landroid/graphics/Matrix;
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget-object v0, v0, Lc/c/a/a/h;->m:Landroid/graphics/Matrix;

    return-object v0
.end method

.method public getMaximumScale()F
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget v0, v0, Lc/c/a/a/h;->f:F

    return v0
.end method

.method public getMediumScale()F
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget v0, v0, Lc/c/a/a/h;->e:F

    return v0
.end method

.method public getMinimumScale()F
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget v0, v0, Lc/c/a/a/h;->d:F

    return v0
.end method

.method public getScale()F
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    invoke-virtual {v0}, Lc/c/a/a/h;->l()F

    move-result v0

    return v0
.end method

.method public getScaleType()Landroid/widget/ImageView$ScaleType;
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget-object v0, v0, Lc/c/a/a/h;->A:Landroid/widget/ImageView$ScaleType;

    return-object v0
.end method

.method public setAllowParentInterceptOnEdge(Z)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput-boolean p1, v0, Lc/c/a/a/h;->g:Z

    return-void
.end method

.method public setFrame(IIII)Z
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ImageView;->setFrame(IIII)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    invoke-virtual {p2}, Lc/c/a/a/h;->s()V

    :cond_0
    return p1
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object p1, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lc/c/a/a/h;->s()V

    :cond_0
    return-void
.end method

.method public setImageResource(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lc/c/a/a/h;->s()V

    :cond_0
    return-void
.end method

.method public setImageURI(Landroid/net/Uri;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageURI(Landroid/net/Uri;)V

    iget-object p1, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lc/c/a/a/h;->s()V

    :cond_0
    return-void
.end method

.method public setMaximumScale(F)V
    .locals 3

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget v1, v0, Lc/c/a/a/h;->d:F

    iget v2, v0, Lc/c/a/a/h;->e:F

    invoke-static {v1, v2, p1}, Lb/v/c;->l(FFF)V

    iput p1, v0, Lc/c/a/a/h;->f:F

    return-void
.end method

.method public setMediumScale(F)V
    .locals 3

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget v1, v0, Lc/c/a/a/h;->d:F

    iget v2, v0, Lc/c/a/a/h;->f:F

    invoke-static {v1, p1, v2}, Lb/v/c;->l(FFF)V

    iput p1, v0, Lc/c/a/a/h;->e:F

    return-void
.end method

.method public setMinimumScale(F)V
    .locals 3

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget v1, v0, Lc/c/a/a/h;->e:F

    iget v2, v0, Lc/c/a/a/h;->f:F

    invoke-static {p1, v1, v2}, Lb/v/c;->l(FFF)V

    iput p1, v0, Lc/c/a/a/h;->d:F

    return-void
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput-object p1, v0, Lc/c/a/a/h;->t:Landroid/view/View$OnClickListener;

    return-void
.end method

.method public setOnDoubleTapListener(Landroid/view/GestureDetector$OnDoubleTapListener;)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget-object v0, v0, Lc/c/a/a/h;->j:Landroid/view/GestureDetector;

    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->setOnDoubleTapListener(Landroid/view/GestureDetector$OnDoubleTapListener;)V

    return-void
.end method

.method public setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput-object p1, v0, Lc/c/a/a/h;->u:Landroid/view/View$OnLongClickListener;

    return-void
.end method

.method public setOnMatrixChangeListener(Lc/c/a/a/c;)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput-object p1, v0, Lc/c/a/a/h;->q:Lc/c/a/a/c;

    return-void
.end method

.method public setOnOutsidePhotoTapListener(Lc/c/a/a/d;)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput-object p1, v0, Lc/c/a/a/h;->s:Lc/c/a/a/d;

    return-void
.end method

.method public setOnPhotoTapListener(Lc/c/a/a/e;)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput-object p1, v0, Lc/c/a/a/h;->r:Lc/c/a/a/e;

    return-void
.end method

.method public setOnScaleChangeListener(Lc/c/a/a/f;)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput-object p1, v0, Lc/c/a/a/h;->v:Lc/c/a/a/f;

    return-void
.end method

.method public setOnSingleFlingListener(Lc/c/a/a/g;)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput-object p1, v0, Lc/c/a/a/h;->w:Lc/c/a/a/g;

    return-void
.end method

.method public setRotationBy(F)V
    .locals 3

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget-object v1, v0, Lc/c/a/a/h;->n:Landroid/graphics/Matrix;

    const/high16 v2, 0x43b40000    # 360.0f

    rem-float/2addr p1, v2

    invoke-virtual {v1, p1}, Landroid/graphics/Matrix;->postRotate(F)Z

    invoke-virtual {v0}, Lc/c/a/a/h;->a()V

    return-void
.end method

.method public setRotationTo(F)V
    .locals 3

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget-object v1, v0, Lc/c/a/a/h;->n:Landroid/graphics/Matrix;

    const/high16 v2, 0x43b40000    # 360.0f

    rem-float/2addr p1, v2

    invoke-virtual {v1, p1}, Landroid/graphics/Matrix;->setRotate(F)V

    invoke-virtual {v0}, Lc/c/a/a/h;->a()V

    return-void
.end method

.method public setScale(F)V
    .locals 4

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iget-object v1, v0, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getRight()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    int-to-float v1, v1

    iget-object v2, v0, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    invoke-virtual {v2}, Landroid/widget/ImageView;->getBottom()I

    move-result v2

    div-int/lit8 v2, v2, 0x2

    int-to-float v2, v2

    const/4 v3, 0x0

    invoke-virtual {v0, p1, v1, v2, v3}, Lc/c/a/a/h;->r(FFFZ)V

    return-void
.end method

.method public setScaleType(Landroid/widget/ImageView$ScaleType;)V
    .locals 3

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    if-eqz v0, :cond_2

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    .line 2
    :cond_0
    sget-object v1, Lc/c/a/a/i;->a:[I

    invoke-virtual {p1}, Landroid/widget/ImageView$ScaleType;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    move v1, v2

    :goto_0
    if-eqz v1, :cond_2

    .line 3
    iget-object v1, v0, Lc/c/a/a/h;->A:Landroid/widget/ImageView$ScaleType;

    if-eq p1, v1, :cond_2

    iput-object p1, v0, Lc/c/a/a/h;->A:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v0}, Lc/c/a/a/h;->s()V

    goto :goto_1

    .line 4
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Matrix scale type is not supported"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_1
    return-void
.end method

.method public setZoomTransitionDuration(I)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput p1, v0, Lc/c/a/a/h;->c:I

    return-void
.end method

.method public setZoomable(Z)V
    .locals 1

    iget-object v0, p0, Lcom/github/chrisbanes/photoview/PhotoView;->b:Lc/c/a/a/h;

    .line 1
    iput-boolean p1, v0, Lc/c/a/a/h;->z:Z

    invoke-virtual {v0}, Lc/c/a/a/h;->s()V

    return-void
.end method
