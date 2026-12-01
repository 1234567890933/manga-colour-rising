.class public Lc/c/a/a/a;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:I

.field public b:I

.field public final c:Landroid/view/ScaleGestureDetector;

.field public d:Landroid/view/VelocityTracker;

.field public e:Z

.field public f:F

.field public g:F

.field public final h:F

.field public final i:F

.field public j:Lc/c/a/a/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/c/a/a/b;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lc/c/a/a/a;->a:I

    const/4 v0, 0x0

    iput v0, p0, Lc/c/a/a/a;->b:I

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    move-result v1

    int-to-float v1, v1

    iput v1, p0, Lc/c/a/a/a;->i:F

    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v0

    int-to-float v0, v0

    iput v0, p0, Lc/c/a/a/a;->h:F

    iput-object p2, p0, Lc/c/a/a/a;->j:Lc/c/a/a/b;

    new-instance p2, Lc/c/a/a/a$a;

    invoke-direct {p2, p0}, Lc/c/a/a/a$a;-><init>(Lc/c/a/a/a;)V

    new-instance v0, Landroid/view/ScaleGestureDetector;

    invoke-direct {v0, p1, p2}, Landroid/view/ScaleGestureDetector;-><init>(Landroid/content/Context;Landroid/view/ScaleGestureDetector$OnScaleGestureListener;)V

    iput-object v0, p0, Lc/c/a/a/a;->c:Landroid/view/ScaleGestureDetector;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MotionEvent;)F
    .locals 1

    :try_start_0
    iget v0, p0, Lc/c/a/a/a;->b:I

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    return p1
.end method

.method public final b(Landroid/view/MotionEvent;)F
    .locals 1

    :try_start_0
    iget v0, p0, Lc/c/a/a/a;->b:I

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    return p1
.end method

.method public c()Z
    .locals 1

    iget-object v0, p0, Lc/c/a/a/a;->c:Landroid/view/ScaleGestureDetector;

    invoke-virtual {v0}, Landroid/view/ScaleGestureDetector;->isInProgress()Z

    move-result v0

    return v0
.end method

.method public final d(Landroid/view/MotionEvent;)Z
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v2

    and-int/lit16 v2, v2, 0xff

    const/4 v3, -0x1

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_12

    const/4 v6, 0x0

    if-eq v2, v4, :cond_b

    const/4 v7, 0x2

    if-eq v2, v7, :cond_3

    const/4 v7, 0x3

    if-eq v2, v7, :cond_2

    const/4 v6, 0x6

    if-eq v2, v6, :cond_0

    goto/16 :goto_7

    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v2

    const v6, 0xff00

    and-int/2addr v2, v6

    shr-int/lit8 v2, v2, 0x8

    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v6

    iget v7, v0, Lc/c/a/a/a;->a:I

    if-ne v6, v7, :cond_14

    if-nez v2, :cond_1

    move v2, v4

    goto :goto_0

    :cond_1
    move v2, v5

    :goto_0
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v6

    iput v6, v0, Lc/c/a/a/a;->a:I

    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getX(I)F

    move-result v6

    iput v6, v0, Lc/c/a/a/a;->f:F

    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getY(I)F

    move-result v2

    iput v2, v0, Lc/c/a/a/a;->g:F

    goto/16 :goto_7

    :cond_2
    iput v3, v0, Lc/c/a/a/a;->a:I

    iget-object v2, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    if-eqz v2, :cond_14

    :goto_1
    invoke-virtual {v2}, Landroid/view/VelocityTracker;->recycle()V

    iput-object v6, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    goto/16 :goto_7

    :cond_3
    invoke-virtual/range {p0 .. p1}, Lc/c/a/a/a;->a(Landroid/view/MotionEvent;)F

    move-result v2

    invoke-virtual/range {p0 .. p1}, Lc/c/a/a/a;->b(Landroid/view/MotionEvent;)F

    move-result v6

    iget v8, v0, Lc/c/a/a/a;->f:F

    sub-float v8, v2, v8

    iget v9, v0, Lc/c/a/a/a;->g:F

    sub-float v9, v6, v9

    iget-boolean v10, v0, Lc/c/a/a/a;->e:Z

    if-nez v10, :cond_5

    mul-float v10, v8, v8

    mul-float v11, v9, v9

    add-float/2addr v11, v10

    float-to-double v10, v11

    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v10

    iget v12, v0, Lc/c/a/a/a;->h:F

    float-to-double v12, v12

    cmpl-double v10, v10, v12

    if-ltz v10, :cond_4

    move v10, v4

    goto :goto_2

    :cond_4
    move v10, v5

    :goto_2
    iput-boolean v10, v0, Lc/c/a/a/a;->e:Z

    :cond_5
    iget-boolean v10, v0, Lc/c/a/a/a;->e:Z

    if-eqz v10, :cond_14

    iget-object v10, v0, Lc/c/a/a/a;->j:Lc/c/a/a/b;

    check-cast v10, Lc/c/a/a/h;

    .line 1
    iget-object v11, v10, Lc/c/a/a/h;->k:Lc/c/a/a/a;

    invoke-virtual {v11}, Lc/c/a/a/a;->c()Z

    move-result v11

    if-eqz v11, :cond_6

    goto :goto_3

    :cond_6
    iget-object v11, v10, Lc/c/a/a/h;->n:Landroid/graphics/Matrix;

    invoke-virtual {v11, v8, v9}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    invoke-virtual {v10}, Lc/c/a/a/h;->a()V

    iget-object v9, v10, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    invoke-virtual {v9}, Landroid/widget/ImageView;->getParent()Landroid/view/ViewParent;

    move-result-object v9

    iget-boolean v11, v10, Lc/c/a/a/h;->g:Z

    if-eqz v11, :cond_9

    iget-object v11, v10, Lc/c/a/a/h;->k:Lc/c/a/a/a;

    invoke-virtual {v11}, Lc/c/a/a/a;->c()Z

    move-result v11

    if-nez v11, :cond_9

    iget-boolean v11, v10, Lc/c/a/a/h;->h:Z

    if-nez v11, :cond_9

    iget v10, v10, Lc/c/a/a/h;->y:I

    if-eq v10, v7, :cond_8

    if-nez v10, :cond_7

    const/high16 v7, 0x3f800000    # 1.0f

    cmpl-float v7, v8, v7

    if-gez v7, :cond_8

    :cond_7
    if-ne v10, v4, :cond_a

    const/high16 v7, -0x40800000    # -1.0f

    cmpg-float v7, v8, v7

    if-gtz v7, :cond_a

    :cond_8
    if-eqz v9, :cond_a

    invoke-interface {v9, v5}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    goto :goto_3

    :cond_9
    if-eqz v9, :cond_a

    invoke-interface {v9, v4}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 2
    :cond_a
    :goto_3
    iput v2, v0, Lc/c/a/a/a;->f:F

    iput v6, v0, Lc/c/a/a/a;->g:F

    iget-object v2, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    if-eqz v2, :cond_14

    invoke-virtual {v2, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    goto/16 :goto_7

    :cond_b
    iput v3, v0, Lc/c/a/a/a;->a:I

    iget-boolean v2, v0, Lc/c/a/a/a;->e:Z

    if-eqz v2, :cond_11

    iget-object v2, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    if-eqz v2, :cond_11

    invoke-virtual/range {p0 .. p1}, Lc/c/a/a/a;->a(Landroid/view/MotionEvent;)F

    move-result v2

    iput v2, v0, Lc/c/a/a/a;->f:F

    invoke-virtual/range {p0 .. p1}, Lc/c/a/a/a;->b(Landroid/view/MotionEvent;)F

    move-result v2

    iput v2, v0, Lc/c/a/a/a;->g:F

    iget-object v2, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    invoke-virtual {v2, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    iget-object v2, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    const/16 v7, 0x3e8

    invoke-virtual {v2, v7}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    iget-object v2, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    invoke-virtual {v2}, Landroid/view/VelocityTracker;->getXVelocity()F

    move-result v2

    iget-object v7, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    invoke-virtual {v7}, Landroid/view/VelocityTracker;->getYVelocity()F

    move-result v7

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v8

    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    move-result v9

    invoke-static {v8, v9}, Ljava/lang/Math;->max(FF)F

    move-result v8

    iget v9, v0, Lc/c/a/a/a;->i:F

    cmpl-float v8, v8, v9

    if-ltz v8, :cond_11

    iget-object v8, v0, Lc/c/a/a/a;->j:Lc/c/a/a/b;

    neg-float v2, v2

    neg-float v7, v7

    check-cast v8, Lc/c/a/a/h;

    .line 3
    new-instance v9, Lc/c/a/a/h$e;

    iget-object v10, v8, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    invoke-virtual {v10}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object v10

    invoke-direct {v9, v8, v10}, Lc/c/a/a/h$e;-><init>(Lc/c/a/a/h;Landroid/content/Context;)V

    iput-object v9, v8, Lc/c/a/a/h;->x:Lc/c/a/a/h$e;

    iget-object v10, v8, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    invoke-virtual {v8, v10}, Lc/c/a/a/h;->i(Landroid/widget/ImageView;)I

    move-result v10

    iget-object v11, v8, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    invoke-virtual {v8, v11}, Lc/c/a/a/h;->g(Landroid/widget/ImageView;)I

    move-result v11

    float-to-int v15, v2

    float-to-int v2, v7

    .line 4
    iget-object v7, v9, Lc/c/a/a/h$e;->e:Lc/c/a/a/h;

    invoke-virtual {v7}, Lc/c/a/a/h;->c()Landroid/graphics/RectF;

    move-result-object v7

    if-nez v7, :cond_c

    goto :goto_6

    :cond_c
    iget v12, v7, Landroid/graphics/RectF;->left:F

    neg-float v12, v12

    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    move-result v13

    int-to-float v10, v10

    invoke-virtual {v7}, Landroid/graphics/RectF;->width()F

    move-result v12

    cmpg-float v12, v10, v12

    if-gez v12, :cond_d

    invoke-virtual {v7}, Landroid/graphics/RectF;->width()F

    move-result v12

    sub-float/2addr v12, v10

    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    move-result v10

    move/from16 v17, v5

    goto :goto_4

    :cond_d
    move v10, v13

    move/from16 v17, v10

    :goto_4
    iget v12, v7, Landroid/graphics/RectF;->top:F

    neg-float v12, v12

    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    move-result v14

    int-to-float v11, v11

    invoke-virtual {v7}, Landroid/graphics/RectF;->height()F

    move-result v12

    cmpg-float v12, v11, v12

    if-gez v12, :cond_e

    invoke-virtual {v7}, Landroid/graphics/RectF;->height()F

    move-result v7

    sub-float/2addr v7, v11

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    move/from16 v19, v5

    goto :goto_5

    :cond_e
    move v7, v14

    move/from16 v19, v7

    :goto_5
    iput v13, v9, Lc/c/a/a/h$e;->c:I

    iput v14, v9, Lc/c/a/a/h$e;->d:I

    if-ne v13, v10, :cond_f

    if-eq v14, v7, :cond_10

    :cond_f
    iget-object v12, v9, Lc/c/a/a/h$e;->b:Landroid/widget/OverScroller;

    const/16 v21, 0x0

    const/16 v22, 0x0

    move/from16 v16, v2

    move/from16 v18, v10

    move/from16 v20, v7

    invoke-virtual/range {v12 .. v22}, Landroid/widget/OverScroller;->fling(IIIIIIIIII)V

    .line 5
    :cond_10
    :goto_6
    iget-object v2, v8, Lc/c/a/a/h;->i:Landroid/widget/ImageView;

    iget-object v7, v8, Lc/c/a/a/h;->x:Lc/c/a/a/h$e;

    invoke-virtual {v2, v7}, Landroid/widget/ImageView;->post(Ljava/lang/Runnable;)Z

    .line 6
    :cond_11
    iget-object v2, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    if-eqz v2, :cond_14

    goto/16 :goto_1

    :cond_12
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v2

    iput v2, v0, Lc/c/a/a/a;->a:I

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v2

    iput-object v2, v0, Lc/c/a/a/a;->d:Landroid/view/VelocityTracker;

    if-eqz v2, :cond_13

    invoke-virtual {v2, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    :cond_13
    invoke-virtual/range {p0 .. p1}, Lc/c/a/a/a;->a(Landroid/view/MotionEvent;)F

    move-result v2

    iput v2, v0, Lc/c/a/a/a;->f:F

    invoke-virtual/range {p0 .. p1}, Lc/c/a/a/a;->b(Landroid/view/MotionEvent;)F

    move-result v2

    iput v2, v0, Lc/c/a/a/a;->g:F

    iput-boolean v5, v0, Lc/c/a/a/a;->e:Z

    :cond_14
    :goto_7
    iget v2, v0, Lc/c/a/a/a;->a:I

    if-eq v2, v3, :cond_15

    move v5, v2

    :cond_15
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v1

    iput v1, v0, Lc/c/a/a/a;->b:I

    return v4
.end method
