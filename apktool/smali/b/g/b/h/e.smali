.class public Lb/g/b/h/e;
.super Lb/g/b/h/k;
.source ""


# instance fields
.field public A0:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lb/g/b/h/c;",
            ">;"
        }
    .end annotation
.end field

.field public B0:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lb/g/b/h/c;",
            ">;"
        }
    .end annotation
.end field

.field public C0:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lb/g/b/h/c;",
            ">;"
        }
    .end annotation
.end field

.field public D0:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lb/g/b/h/c;",
            ">;"
        }
    .end annotation
.end field

.field public E0:Lb/g/b/h/l/b$a;

.field public m0:Lb/g/b/h/l/b;

.field public n0:Lb/g/b/h/l/e;

.field public o0:Lb/g/b/h/l/b$b;

.field public p0:Z

.field public q0:Lb/g/b/d;

.field public r0:I

.field public s0:I

.field public t0:I

.field public u0:I

.field public v0:[Lb/g/b/h/b;

.field public w0:[Lb/g/b/h/b;

.field public x0:I

.field public y0:Z

.field public z0:Z


# direct methods
.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Lb/g/b/h/k;-><init>()V

    new-instance v0, Lb/g/b/h/l/b;

    invoke-direct {v0, p0}, Lb/g/b/h/l/b;-><init>(Lb/g/b/h/e;)V

    iput-object v0, p0, Lb/g/b/h/e;->m0:Lb/g/b/h/l/b;

    new-instance v0, Lb/g/b/h/l/e;

    invoke-direct {v0, p0}, Lb/g/b/h/l/e;-><init>(Lb/g/b/h/e;)V

    iput-object v0, p0, Lb/g/b/h/e;->n0:Lb/g/b/h/l/e;

    const/4 v0, 0x0

    iput-object v0, p0, Lb/g/b/h/e;->o0:Lb/g/b/h/l/b$b;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lb/g/b/h/e;->p0:Z

    new-instance v2, Lb/g/b/d;

    invoke-direct {v2}, Lb/g/b/d;-><init>()V

    iput-object v2, p0, Lb/g/b/h/e;->q0:Lb/g/b/d;

    iput v1, p0, Lb/g/b/h/e;->t0:I

    iput v1, p0, Lb/g/b/h/e;->u0:I

    const/4 v2, 0x4

    new-array v3, v2, [Lb/g/b/h/b;

    iput-object v3, p0, Lb/g/b/h/e;->v0:[Lb/g/b/h/b;

    new-array v2, v2, [Lb/g/b/h/b;

    iput-object v2, p0, Lb/g/b/h/e;->w0:[Lb/g/b/h/b;

    const/16 v2, 0x101

    iput v2, p0, Lb/g/b/h/e;->x0:I

    iput-boolean v1, p0, Lb/g/b/h/e;->y0:Z

    iput-boolean v1, p0, Lb/g/b/h/e;->z0:Z

    iput-object v0, p0, Lb/g/b/h/e;->A0:Ljava/lang/ref/WeakReference;

    iput-object v0, p0, Lb/g/b/h/e;->B0:Ljava/lang/ref/WeakReference;

    iput-object v0, p0, Lb/g/b/h/e;->C0:Ljava/lang/ref/WeakReference;

    iput-object v0, p0, Lb/g/b/h/e;->D0:Ljava/lang/ref/WeakReference;

    new-instance v0, Lb/g/b/h/l/b$a;

    invoke-direct {v0}, Lb/g/b/h/l/b$a;-><init>()V

    iput-object v0, p0, Lb/g/b/h/e;->E0:Lb/g/b/h/l/b$a;

    return-void
.end method

.method public static X(Lb/g/b/h/d;Lb/g/b/h/l/b$b;Lb/g/b/h/l/b$a;I)Z
    .locals 9

    sget-object v0, Lb/g/b/h/d$a;->c:Lb/g/b/h/d$a;

    sget-object v1, Lb/g/b/h/d$a;->b:Lb/g/b/h/d$a;

    const/4 v2, 0x0

    if-nez p1, :cond_0

    return v2

    :cond_0
    invoke-virtual {p0}, Lb/g/b/h/d;->m()Lb/g/b/h/d$a;

    move-result-object v3

    iput-object v3, p2, Lb/g/b/h/l/b$a;->a:Lb/g/b/h/d$a;

    invoke-virtual {p0}, Lb/g/b/h/d;->q()Lb/g/b/h/d$a;

    move-result-object v3

    iput-object v3, p2, Lb/g/b/h/l/b$a;->b:Lb/g/b/h/d$a;

    invoke-virtual {p0}, Lb/g/b/h/d;->r()I

    move-result v3

    iput v3, p2, Lb/g/b/h/l/b$a;->c:I

    invoke-virtual {p0}, Lb/g/b/h/d;->l()I

    move-result v3

    iput v3, p2, Lb/g/b/h/l/b$a;->d:I

    iput-boolean v2, p2, Lb/g/b/h/l/b$a;->i:Z

    iput p3, p2, Lb/g/b/h/l/b$a;->j:I

    iget-object p3, p2, Lb/g/b/h/l/b$a;->a:Lb/g/b/h/d$a;

    sget-object v3, Lb/g/b/h/d$a;->d:Lb/g/b/h/d$a;

    const/4 v4, 0x1

    if-ne p3, v3, :cond_1

    move p3, v4

    goto :goto_0

    :cond_1
    move p3, v2

    :goto_0
    iget-object v5, p2, Lb/g/b/h/l/b$a;->b:Lb/g/b/h/d$a;

    if-ne v5, v3, :cond_2

    move v3, v4

    goto :goto_1

    :cond_2
    move v3, v2

    :goto_1
    const/4 v5, 0x0

    if-eqz p3, :cond_3

    iget v6, p0, Lb/g/b/h/d;->S:F

    cmpl-float v6, v6, v5

    if-lez v6, :cond_3

    move v6, v4

    goto :goto_2

    :cond_3
    move v6, v2

    :goto_2
    if-eqz v3, :cond_4

    iget v7, p0, Lb/g/b/h/d;->S:F

    cmpl-float v5, v7, v5

    if-lez v5, :cond_4

    move v5, v4

    goto :goto_3

    :cond_4
    move v5, v2

    :goto_3
    if-eqz p3, :cond_6

    invoke-virtual {p0, v2}, Lb/g/b/h/d;->u(I)Z

    move-result v7

    if-eqz v7, :cond_6

    iget v7, p0, Lb/g/b/h/d;->l:I

    if-nez v7, :cond_6

    if-nez v6, :cond_6

    iput-object v0, p2, Lb/g/b/h/l/b$a;->a:Lb/g/b/h/d$a;

    if-eqz v3, :cond_5

    iget p3, p0, Lb/g/b/h/d;->m:I

    if-nez p3, :cond_5

    iput-object v1, p2, Lb/g/b/h/l/b$a;->a:Lb/g/b/h/d$a;

    :cond_5
    move p3, v2

    :cond_6
    if-eqz v3, :cond_8

    invoke-virtual {p0, v4}, Lb/g/b/h/d;->u(I)Z

    move-result v7

    if-eqz v7, :cond_8

    iget v7, p0, Lb/g/b/h/d;->m:I

    if-nez v7, :cond_8

    if-nez v5, :cond_8

    iput-object v0, p2, Lb/g/b/h/l/b$a;->b:Lb/g/b/h/d$a;

    if-eqz p3, :cond_7

    iget v3, p0, Lb/g/b/h/d;->l:I

    if-nez v3, :cond_7

    iput-object v1, p2, Lb/g/b/h/l/b$a;->b:Lb/g/b/h/d$a;

    :cond_7
    move v3, v2

    :cond_8
    invoke-virtual {p0}, Lb/g/b/h/d;->z()Z

    move-result v7

    if-eqz v7, :cond_9

    iput-object v1, p2, Lb/g/b/h/l/b$a;->a:Lb/g/b/h/d$a;

    move p3, v2

    :cond_9
    invoke-virtual {p0}, Lb/g/b/h/d;->A()Z

    move-result v7

    if-eqz v7, :cond_a

    iput-object v1, p2, Lb/g/b/h/l/b$a;->b:Lb/g/b/h/d$a;

    move v3, v2

    :cond_a
    const/4 v7, -0x1

    const/4 v8, 0x4

    if-eqz v6, :cond_f

    iget-object v6, p0, Lb/g/b/h/d;->n:[I

    aget v6, v6, v2

    if-ne v6, v8, :cond_b

    iput-object v1, p2, Lb/g/b/h/l/b$a;->a:Lb/g/b/h/d$a;

    goto :goto_7

    :cond_b
    if-nez v3, :cond_f

    iget-object v3, p2, Lb/g/b/h/l/b$a;->b:Lb/g/b/h/d$a;

    if-ne v3, v1, :cond_c

    iget v3, p2, Lb/g/b/h/l/b$a;->d:I

    goto :goto_4

    :cond_c
    iput-object v0, p2, Lb/g/b/h/l/b$a;->a:Lb/g/b/h/d$a;

    move-object v3, p1

    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-virtual {v3, p0, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b(Lb/g/b/h/d;Lb/g/b/h/l/b$a;)V

    iget v3, p2, Lb/g/b/h/l/b$a;->f:I

    :goto_4
    iput-object v1, p2, Lb/g/b/h/l/b$a;->a:Lb/g/b/h/d$a;

    iget v6, p0, Lb/g/b/h/d;->T:I

    if-eqz v6, :cond_e

    if-ne v6, v7, :cond_d

    goto :goto_5

    .line 1
    :cond_d
    iget v6, p0, Lb/g/b/h/d;->S:F

    int-to-float v3, v3

    div-float/2addr v6, v3

    goto :goto_6

    :cond_e
    :goto_5
    iget v6, p0, Lb/g/b/h/d;->S:F

    int-to-float v3, v3

    mul-float/2addr v6, v3

    :goto_6
    float-to-int v3, v6

    .line 2
    iput v3, p2, Lb/g/b/h/l/b$a;->c:I

    :cond_f
    :goto_7
    if-eqz v5, :cond_14

    iget-object v3, p0, Lb/g/b/h/d;->n:[I

    aget v3, v3, v4

    if-ne v3, v8, :cond_10

    iput-object v1, p2, Lb/g/b/h/l/b$a;->b:Lb/g/b/h/d$a;

    goto :goto_b

    :cond_10
    if-nez p3, :cond_14

    iget-object p3, p2, Lb/g/b/h/l/b$a;->a:Lb/g/b/h/d$a;

    if-ne p3, v1, :cond_11

    iget p3, p2, Lb/g/b/h/l/b$a;->c:I

    goto :goto_8

    :cond_11
    iput-object v0, p2, Lb/g/b/h/l/b$a;->b:Lb/g/b/h/d$a;

    move-object p3, p1

    check-cast p3, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-virtual {p3, p0, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b(Lb/g/b/h/d;Lb/g/b/h/l/b$a;)V

    iget p3, p2, Lb/g/b/h/l/b$a;->e:I

    :goto_8
    iput-object v1, p2, Lb/g/b/h/l/b$a;->b:Lb/g/b/h/d$a;

    iget v0, p0, Lb/g/b/h/d;->T:I

    if-eqz v0, :cond_13

    if-ne v0, v7, :cond_12

    goto :goto_9

    :cond_12
    int-to-float p3, p3

    .line 3
    iget v0, p0, Lb/g/b/h/d;->S:F

    mul-float/2addr p3, v0

    goto :goto_a

    :cond_13
    :goto_9
    int-to-float p3, p3

    iget v0, p0, Lb/g/b/h/d;->S:F

    div-float/2addr p3, v0

    :goto_a
    float-to-int p3, p3

    .line 4
    iput p3, p2, Lb/g/b/h/l/b$a;->d:I

    :cond_14
    :goto_b
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-virtual {p1, p0, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b(Lb/g/b/h/d;Lb/g/b/h/l/b$a;)V

    iget p1, p2, Lb/g/b/h/l/b$a;->e:I

    invoke-virtual {p0, p1}, Lb/g/b/h/d;->M(I)V

    iget p1, p2, Lb/g/b/h/l/b$a;->f:I

    invoke-virtual {p0, p1}, Lb/g/b/h/d;->H(I)V

    iget-boolean p1, p2, Lb/g/b/h/l/b$a;->h:Z

    .line 5
    iput-boolean p1, p0, Lb/g/b/h/d;->y:Z

    .line 6
    iget p1, p2, Lb/g/b/h/l/b$a;->g:I

    invoke-virtual {p0, p1}, Lb/g/b/h/d;->E(I)V

    iput v2, p2, Lb/g/b/h/l/b$a;->j:I

    iget-boolean p0, p2, Lb/g/b/h/l/b$a;->i:Z

    return p0
.end method


# virtual methods
.method public B()V
    .locals 1

    iget-object v0, p0, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v0}, Lb/g/b/d;->u()V

    const/4 v0, 0x0

    iput v0, p0, Lb/g/b/h/e;->r0:I

    iput v0, p0, Lb/g/b/h/e;->s0:I

    invoke-super {p0}, Lb/g/b/h/k;->B()V

    return-void
.end method

.method public N(ZZ)V
    .locals 3

    invoke-super {p0, p1, p2}, Lb/g/b/h/d;->N(ZZ)V

    iget-object v0, p0, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    iget-object v2, p0, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb/g/b/h/d;

    invoke-virtual {v2, p1, p2}, Lb/g/b/h/d;->N(ZZ)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public P()V
    .locals 28

    move-object/from16 v1, p0

    sget-object v2, Lb/g/b/h/i;->a:[Z

    sget-object v0, Lb/g/b/h/d$a;->d:Lb/g/b/h/d$a;

    sget-object v3, Lb/g/b/h/d$a;->c:Lb/g/b/h/d$a;

    sget-object v4, Lb/g/b/h/d$a;->b:Lb/g/b/h/d$a;

    const/4 v5, 0x0

    iput v5, v1, Lb/g/b/h/d;->U:I

    iput v5, v1, Lb/g/b/h/d;->V:I

    iput-boolean v5, v1, Lb/g/b/h/e;->y0:Z

    iput-boolean v5, v1, Lb/g/b/h/e;->z0:Z

    iget-object v6, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v6

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v7

    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v8

    invoke-static {v5, v8}, Ljava/lang/Math;->max(II)I

    move-result v8

    iget-object v9, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    const/4 v10, 0x1

    aget-object v11, v9, v10

    aget-object v9, v9, v5

    iget v12, v1, Lb/g/b/h/e;->x0:I

    invoke-static {v12, v10}, Lb/g/b/h/i;->b(II)Z

    move-result v12

    if-eqz v12, :cond_1c

    .line 1
    iget-object v12, v1, Lb/g/b/h/e;->o0:Lb/g/b/h/l/b$b;

    .line 2
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->m()Lb/g/b/h/d$a;

    move-result-object v13

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->q()Lb/g/b/h/d$a;

    move-result-object v14

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->C()V

    .line 3
    iget-object v15, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v10

    :goto_0
    if-ge v5, v10, :cond_0

    invoke-virtual {v15, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lb/g/b/h/d;

    invoke-virtual/range {v16 .. v16}, Lb/g/b/h/d;->C()V

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    .line 5
    :cond_0
    iget-boolean v5, v1, Lb/g/b/h/e;->p0:Z

    if-ne v13, v4, :cond_1

    .line 6
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v13

    move-object/from16 v16, v2

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v13}, Lb/g/b/h/d;->F(II)V

    move/from16 v17, v8

    goto :goto_1

    :cond_1
    move-object/from16 v16, v2

    const/4 v2, 0x0

    .line 7
    iget-object v13, v1, Lb/g/b/h/d;->D:Lb/g/b/h/c;

    .line 8
    iput v2, v13, Lb/g/b/h/c;->b:I

    move/from16 v17, v8

    const/4 v8, 0x1

    iput-boolean v8, v13, Lb/g/b/h/c;->c:Z

    .line 9
    iput v2, v1, Lb/g/b/h/d;->U:I

    :goto_1
    const/4 v2, 0x0

    const/4 v8, 0x0

    const/4 v13, 0x0

    :goto_2
    const/high16 v18, 0x3f000000    # 0.5f

    move/from16 v19, v7

    if-ge v8, v10, :cond_7

    .line 10
    invoke-virtual {v15, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v7, v20

    check-cast v7, Lb/g/b/h/d;

    move-object/from16 v20, v11

    instance-of v11, v7, Lb/g/b/h/f;

    if-eqz v11, :cond_5

    check-cast v7, Lb/g/b/h/f;

    .line 11
    iget v11, v7, Lb/g/b/h/f;->p0:I

    move-object/from16 v22, v3

    const/4 v3, 0x1

    if-ne v11, v3, :cond_6

    .line 12
    iget v2, v7, Lb/g/b/h/f;->m0:I

    const/4 v3, -0x1

    if-eq v2, v3, :cond_2

    goto :goto_3

    .line 13
    :cond_2
    iget v2, v7, Lb/g/b/h/f;->n0:I

    if-eq v2, v3, :cond_3

    .line 14
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->z()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v2

    .line 15
    iget v3, v7, Lb/g/b/h/f;->n0:I

    sub-int/2addr v2, v3

    goto :goto_3

    .line 16
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->z()Z

    move-result v2

    if-eqz v2, :cond_4

    .line 17
    iget v2, v7, Lb/g/b/h/f;->l0:F

    .line 18
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v3

    int-to-float v3, v3

    mul-float/2addr v2, v3

    add-float v2, v2, v18

    float-to-int v2, v2

    :goto_3
    invoke-virtual {v7, v2}, Lb/g/b/h/f;->P(I)V

    :cond_4
    const/4 v2, 0x1

    goto :goto_4

    :cond_5
    move-object/from16 v22, v3

    instance-of v3, v7, Lb/g/b/h/a;

    if-eqz v3, :cond_6

    check-cast v7, Lb/g/b/h/a;

    invoke-virtual {v7}, Lb/g/b/h/a;->R()I

    move-result v3

    if-nez v3, :cond_6

    const/4 v13, 0x1

    :cond_6
    :goto_4
    add-int/lit8 v8, v8, 0x1

    move/from16 v7, v19

    move-object/from16 v11, v20

    move-object/from16 v3, v22

    goto :goto_2

    :cond_7
    move-object/from16 v22, v3

    move-object/from16 v20, v11

    if-eqz v2, :cond_9

    const/4 v2, 0x0

    :goto_5
    if-ge v2, v10, :cond_9

    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/g/b/h/d;

    instance-of v7, v3, Lb/g/b/h/f;

    if-eqz v7, :cond_8

    check-cast v3, Lb/g/b/h/f;

    .line 19
    iget v7, v3, Lb/g/b/h/f;->p0:I

    const/4 v8, 0x1

    if-ne v7, v8, :cond_8

    .line 20
    invoke-static {v3, v12, v5}, Lb/g/b/h/l/h;->b(Lb/g/b/h/d;Lb/g/b/h/l/b$b;Z)V

    :cond_8
    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_9
    invoke-static {v1, v12, v5}, Lb/g/b/h/l/h;->b(Lb/g/b/h/d;Lb/g/b/h/l/b$b;Z)V

    if-eqz v13, :cond_b

    const/4 v2, 0x0

    :goto_6
    if-ge v2, v10, :cond_b

    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/g/b/h/d;

    instance-of v7, v3, Lb/g/b/h/a;

    if-eqz v7, :cond_a

    check-cast v3, Lb/g/b/h/a;

    invoke-virtual {v3}, Lb/g/b/h/a;->R()I

    move-result v7

    if-nez v7, :cond_a

    .line 21
    invoke-virtual {v3}, Lb/g/b/h/a;->Q()Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-static {v3, v12, v5}, Lb/g/b/h/l/h;->b(Lb/g/b/h/d;Lb/g/b/h/l/b$b;Z)V

    :cond_a
    add-int/lit8 v2, v2, 0x1

    goto :goto_6

    :cond_b
    if-ne v14, v4, :cond_c

    .line 22
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v1, v3, v2}, Lb/g/b/h/d;->G(II)V

    goto :goto_7

    :cond_c
    const/4 v3, 0x0

    .line 23
    iget-object v2, v1, Lb/g/b/h/d;->E:Lb/g/b/h/c;

    .line 24
    iput v3, v2, Lb/g/b/h/c;->b:I

    const/4 v7, 0x1

    iput-boolean v7, v2, Lb/g/b/h/c;->c:Z

    .line 25
    iput v3, v1, Lb/g/b/h/d;->V:I

    :goto_7
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v7, 0x0

    :goto_8
    if-ge v7, v10, :cond_13

    .line 26
    invoke-virtual {v15, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lb/g/b/h/d;

    instance-of v11, v8, Lb/g/b/h/f;

    if-eqz v11, :cond_11

    check-cast v8, Lb/g/b/h/f;

    .line 27
    iget v11, v8, Lb/g/b/h/f;->p0:I

    if-nez v11, :cond_10

    .line 28
    iget v2, v8, Lb/g/b/h/f;->m0:I

    const/4 v11, -0x1

    if-eq v2, v11, :cond_d

    goto :goto_9

    .line 29
    :cond_d
    iget v2, v8, Lb/g/b/h/f;->n0:I

    if-eq v2, v11, :cond_e

    .line 30
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->A()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v2

    .line 31
    iget v13, v8, Lb/g/b/h/f;->n0:I

    sub-int/2addr v2, v13

    goto :goto_9

    .line 32
    :cond_e
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->A()Z

    move-result v2

    if-eqz v2, :cond_f

    .line 33
    iget v2, v8, Lb/g/b/h/f;->l0:F

    .line 34
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v13

    int-to-float v13, v13

    mul-float/2addr v2, v13

    add-float v2, v2, v18

    float-to-int v2, v2

    :goto_9
    invoke-virtual {v8, v2}, Lb/g/b/h/f;->P(I)V

    :cond_f
    const/4 v2, 0x1

    goto :goto_a

    :cond_10
    const/4 v11, -0x1

    goto :goto_a

    :cond_11
    const/4 v11, -0x1

    instance-of v13, v8, Lb/g/b/h/a;

    if-eqz v13, :cond_12

    check-cast v8, Lb/g/b/h/a;

    invoke-virtual {v8}, Lb/g/b/h/a;->R()I

    move-result v8

    const/4 v13, 0x1

    if-ne v8, v13, :cond_12

    const/4 v3, 0x1

    :cond_12
    :goto_a
    add-int/lit8 v7, v7, 0x1

    goto :goto_8

    :cond_13
    if-eqz v2, :cond_15

    const/4 v2, 0x0

    :goto_b
    if-ge v2, v10, :cond_15

    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lb/g/b/h/d;

    instance-of v8, v7, Lb/g/b/h/f;

    if-eqz v8, :cond_14

    check-cast v7, Lb/g/b/h/f;

    .line 35
    iget v8, v7, Lb/g/b/h/f;->p0:I

    if-nez v8, :cond_14

    .line 36
    invoke-static {v7, v12}, Lb/g/b/h/l/h;->g(Lb/g/b/h/d;Lb/g/b/h/l/b$b;)V

    :cond_14
    add-int/lit8 v2, v2, 0x1

    goto :goto_b

    :cond_15
    invoke-static {v1, v12}, Lb/g/b/h/l/h;->g(Lb/g/b/h/d;Lb/g/b/h/l/b$b;)V

    if-eqz v3, :cond_17

    const/4 v2, 0x0

    :goto_c
    if-ge v2, v10, :cond_17

    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/g/b/h/d;

    instance-of v7, v3, Lb/g/b/h/a;

    if-eqz v7, :cond_16

    check-cast v3, Lb/g/b/h/a;

    invoke-virtual {v3}, Lb/g/b/h/a;->R()I

    move-result v7

    const/4 v8, 0x1

    if-ne v7, v8, :cond_16

    .line 37
    invoke-virtual {v3}, Lb/g/b/h/a;->Q()Z

    move-result v7

    if-eqz v7, :cond_16

    invoke-static {v3, v12}, Lb/g/b/h/l/h;->g(Lb/g/b/h/d;Lb/g/b/h/l/b$b;)V

    :cond_16
    add-int/lit8 v2, v2, 0x1

    goto :goto_c

    :cond_17
    const/4 v2, 0x0

    :goto_d
    if-ge v2, v10, :cond_19

    .line 38
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/g/b/h/d;

    invoke-virtual {v3}, Lb/g/b/h/d;->y()Z

    move-result v7

    if-eqz v7, :cond_18

    invoke-static {v3}, Lb/g/b/h/l/h;->a(Lb/g/b/h/d;)Z

    move-result v7

    if-eqz v7, :cond_18

    sget-object v7, Lb/g/b/h/l/h;->a:Lb/g/b/h/l/b$a;

    const/4 v8, 0x0

    invoke-static {v3, v12, v7, v8}, Lb/g/b/h/e;->X(Lb/g/b/h/d;Lb/g/b/h/l/b$b;Lb/g/b/h/l/b$a;I)Z

    invoke-static {v3, v12, v5}, Lb/g/b/h/l/h;->b(Lb/g/b/h/d;Lb/g/b/h/l/b$b;Z)V

    invoke-static {v3, v12}, Lb/g/b/h/l/h;->g(Lb/g/b/h/d;Lb/g/b/h/l/b$b;)V

    :cond_18
    add-int/lit8 v2, v2, 0x1

    goto :goto_d

    :cond_19
    const/4 v2, 0x0

    :goto_e
    if-ge v2, v6, :cond_1d

    .line 39
    iget-object v3, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/g/b/h/d;

    invoke-virtual {v3}, Lb/g/b/h/d;->y()Z

    move-result v5

    if-eqz v5, :cond_1b

    instance-of v5, v3, Lb/g/b/h/f;

    if-nez v5, :cond_1b

    instance-of v5, v3, Lb/g/b/h/a;

    if-nez v5, :cond_1b

    instance-of v5, v3, Lb/g/b/h/j;

    if-nez v5, :cond_1b

    .line 40
    iget-boolean v5, v3, Lb/g/b/h/d;->A:Z

    if-nez v5, :cond_1b

    const/4 v5, 0x0

    .line 41
    invoke-virtual {v3, v5}, Lb/g/b/h/d;->k(I)Lb/g/b/h/d$a;

    move-result-object v7

    const/4 v5, 0x1

    invoke-virtual {v3, v5}, Lb/g/b/h/d;->k(I)Lb/g/b/h/d$a;

    move-result-object v8

    if-ne v7, v0, :cond_1a

    iget v7, v3, Lb/g/b/h/d;->l:I

    if-eq v7, v5, :cond_1a

    if-ne v8, v0, :cond_1a

    iget v7, v3, Lb/g/b/h/d;->m:I

    if-eq v7, v5, :cond_1a

    const/4 v5, 0x1

    goto :goto_f

    :cond_1a
    const/4 v5, 0x0

    :goto_f
    if-nez v5, :cond_1b

    new-instance v5, Lb/g/b/h/l/b$a;

    invoke-direct {v5}, Lb/g/b/h/l/b$a;-><init>()V

    iget-object v7, v1, Lb/g/b/h/e;->o0:Lb/g/b/h/l/b$b;

    const/4 v8, 0x0

    invoke-static {v3, v7, v5, v8}, Lb/g/b/h/e;->X(Lb/g/b/h/d;Lb/g/b/h/l/b$b;Lb/g/b/h/l/b$a;I)Z

    :cond_1b
    add-int/lit8 v2, v2, 0x1

    goto :goto_e

    :cond_1c
    move-object/from16 v16, v2

    move-object/from16 v22, v3

    move/from16 v19, v7

    move/from16 v17, v8

    move-object/from16 v20, v11

    :cond_1d
    const/4 v2, 0x2

    if-le v6, v2, :cond_52

    move-object/from16 v5, v22

    move-object/from16 v7, v20

    if-eq v9, v5, :cond_1e

    if-ne v7, v5, :cond_51

    :cond_1e
    iget v8, v1, Lb/g/b/h/e;->x0:I

    const/16 v10, 0x400

    invoke-static {v8, v10}, Lb/g/b/h/i;->b(II)Z

    move-result v8

    if-eqz v8, :cond_51

    .line 42
    iget-object v8, v1, Lb/g/b/h/e;->o0:Lb/g/b/h/l/b$b;

    .line 43
    sget-object v10, Lb/g/b/h/c$a;->h:Lb/g/b/h/c$a;

    iget-object v11, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    .line 44
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v12

    const/4 v13, 0x0

    :goto_10
    if-ge v13, v12, :cond_20

    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lb/g/b/h/d;

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->m()Lb/g/b/h/d$a;

    move-result-object v15

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->q()Lb/g/b/h/d$a;

    move-result-object v2

    invoke-virtual {v14}, Lb/g/b/h/d;->m()Lb/g/b/h/d$a;

    move-result-object v3

    invoke-virtual {v14}, Lb/g/b/h/d;->q()Lb/g/b/h/d$a;

    move-result-object v14

    invoke-static {v15, v2, v3, v14}, Lb/e/a;->d(Lb/g/b/h/d$a;Lb/g/b/h/d$a;Lb/g/b/h/d$a;Lb/g/b/h/d$a;)Z

    move-result v2

    if-nez v2, :cond_1f

    move-object/from16 v26, v4

    move-object v4, v5

    move/from16 v24, v6

    move-object/from16 v23, v7

    move-object/from16 v25, v9

    goto/16 :goto_27

    :cond_1f
    add-int/lit8 v13, v13, 0x1

    const/4 v2, 0x2

    goto :goto_10

    :cond_20
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    :goto_11
    if-ge v2, v12, :cond_30

    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v23

    move/from16 v24, v6

    move-object/from16 v6, v23

    check-cast v6, Lb/g/b/h/d;

    move-object/from16 v23, v7

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->m()Lb/g/b/h/d$a;

    move-result-object v7

    move-object/from16 v25, v9

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->q()Lb/g/b/h/d$a;

    move-result-object v9

    move-object/from16 v26, v4

    invoke-virtual {v6}, Lb/g/b/h/d;->m()Lb/g/b/h/d$a;

    move-result-object v4

    move-object/from16 v27, v5

    invoke-virtual {v6}, Lb/g/b/h/d;->q()Lb/g/b/h/d$a;

    move-result-object v5

    invoke-static {v7, v9, v4, v5}, Lb/e/a;->d(Lb/g/b/h/d$a;Lb/g/b/h/d$a;Lb/g/b/h/d$a;Lb/g/b/h/d$a;)Z

    move-result v4

    if-nez v4, :cond_21

    iget-object v4, v1, Lb/g/b/h/e;->E0:Lb/g/b/h/l/b$a;

    const/4 v5, 0x0

    invoke-static {v6, v8, v4, v5}, Lb/g/b/h/e;->X(Lb/g/b/h/d;Lb/g/b/h/l/b$b;Lb/g/b/h/l/b$a;I)Z

    :cond_21
    instance-of v4, v6, Lb/g/b/h/f;

    if-eqz v4, :cond_25

    move-object v5, v6

    check-cast v5, Lb/g/b/h/f;

    .line 45
    iget v7, v5, Lb/g/b/h/f;->p0:I

    if-nez v7, :cond_23

    if-nez v14, :cond_22

    .line 46
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    move-object v14, v7

    :cond_22
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    :cond_23
    iget v7, v5, Lb/g/b/h/f;->p0:I

    const/4 v9, 0x1

    if-ne v7, v9, :cond_25

    if-nez v3, :cond_24

    .line 48
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    :cond_24
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_25
    instance-of v5, v6, Lb/g/b/h/h;

    if-eqz v5, :cond_2b

    instance-of v5, v6, Lb/g/b/h/a;

    if-eqz v5, :cond_28

    move-object v5, v6

    check-cast v5, Lb/g/b/h/a;

    invoke-virtual {v5}, Lb/g/b/h/a;->R()I

    move-result v7

    if-nez v7, :cond_27

    if-nez v13, :cond_26

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    move-object v13, v7

    :cond_26
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_27
    invoke-virtual {v5}, Lb/g/b/h/a;->R()I

    move-result v7

    const/4 v9, 0x1

    if-ne v7, v9, :cond_2b

    if-nez v15, :cond_2a

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    goto :goto_12

    :cond_28
    move-object v5, v6

    check-cast v5, Lb/g/b/h/h;

    if-nez v13, :cond_29

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    :cond_29
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-nez v15, :cond_2a

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    :goto_12
    move-object v15, v7

    :cond_2a
    invoke-virtual {v15, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2b
    iget-object v5, v6, Lb/g/b/h/d;->D:Lb/g/b/h/c;

    iget-object v5, v5, Lb/g/b/h/c;->f:Lb/g/b/h/c;

    if-nez v5, :cond_2d

    iget-object v5, v6, Lb/g/b/h/d;->F:Lb/g/b/h/c;

    iget-object v5, v5, Lb/g/b/h/c;->f:Lb/g/b/h/c;

    if-nez v5, :cond_2d

    if-nez v4, :cond_2d

    instance-of v5, v6, Lb/g/b/h/a;

    if-nez v5, :cond_2d

    if-nez v21, :cond_2c

    new-instance v21, Ljava/util/ArrayList;

    invoke-direct/range {v21 .. v21}, Ljava/util/ArrayList;-><init>()V

    :cond_2c
    move-object/from16 v5, v21

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v21, v5

    :cond_2d
    iget-object v5, v6, Lb/g/b/h/d;->E:Lb/g/b/h/c;

    iget-object v5, v5, Lb/g/b/h/c;->f:Lb/g/b/h/c;

    if-nez v5, :cond_2f

    iget-object v5, v6, Lb/g/b/h/d;->G:Lb/g/b/h/c;

    iget-object v5, v5, Lb/g/b/h/c;->f:Lb/g/b/h/c;

    if-nez v5, :cond_2f

    iget-object v5, v6, Lb/g/b/h/d;->H:Lb/g/b/h/c;

    iget-object v5, v5, Lb/g/b/h/c;->f:Lb/g/b/h/c;

    if-nez v5, :cond_2f

    if-nez v4, :cond_2f

    instance-of v4, v6, Lb/g/b/h/a;

    if-nez v4, :cond_2f

    if-nez v22, :cond_2e

    new-instance v22, Ljava/util/ArrayList;

    invoke-direct/range {v22 .. v22}, Ljava/util/ArrayList;-><init>()V

    :cond_2e
    move-object/from16 v4, v22

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v22, v4

    :cond_2f
    add-int/lit8 v2, v2, 0x1

    move-object/from16 v7, v23

    move/from16 v6, v24

    move-object/from16 v9, v25

    move-object/from16 v4, v26

    move-object/from16 v5, v27

    goto/16 :goto_11

    :cond_30
    move-object/from16 v26, v4

    move-object/from16 v27, v5

    move/from16 v24, v6

    move-object/from16 v23, v7

    move-object/from16 v25, v9

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    if-eqz v3, :cond_31

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_13
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_31

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/f;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_13

    :cond_31
    const/4 v5, 0x0

    const/4 v6, 0x0

    if-eqz v13, :cond_32

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_14
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_32

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/h;

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    move-result-object v7

    invoke-virtual {v4, v2, v6, v7}, Lb/g/b/h/h;->P(Ljava/util/ArrayList;ILb/g/b/h/l/n;)V

    invoke-virtual {v7, v2}, Lb/g/b/h/l/n;->b(Ljava/util/ArrayList;)V

    const/4 v5, 0x0

    const/4 v6, 0x0

    goto :goto_14

    :cond_32
    sget-object v3, Lb/g/b/h/c$a;->c:Lb/g/b/h/c$a;

    invoke-virtual {v1, v3}, Lb/g/b/h/d;->i(Lb/g/b/h/c$a;)Lb/g/b/h/c;

    move-result-object v3

    .line 49
    iget-object v3, v3, Lb/g/b/h/c;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_33

    .line 50
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_15
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_33

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/c;

    iget-object v4, v4, Lb/g/b/h/c;->d:Lb/g/b/h/d;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_15

    :cond_33
    sget-object v3, Lb/g/b/h/c$a;->e:Lb/g/b/h/c$a;

    invoke-virtual {v1, v3}, Lb/g/b/h/d;->i(Lb/g/b/h/c$a;)Lb/g/b/h/c;

    move-result-object v3

    .line 51
    iget-object v3, v3, Lb/g/b/h/c;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_34

    .line 52
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_34

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/c;

    iget-object v4, v4, Lb/g/b/h/c;->d:Lb/g/b/h/d;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_16

    :cond_34
    invoke-virtual {v1, v10}, Lb/g/b/h/d;->i(Lb/g/b/h/c$a;)Lb/g/b/h/c;

    move-result-object v3

    .line 53
    iget-object v3, v3, Lb/g/b/h/c;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_35

    .line 54
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_17
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_35

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/c;

    iget-object v4, v4, Lb/g/b/h/c;->d:Lb/g/b/h/d;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_17

    :cond_35
    const/4 v5, 0x0

    const/4 v6, 0x0

    if-eqz v21, :cond_36

    invoke-virtual/range {v21 .. v21}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_18
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_36

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/d;

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_18

    :cond_36
    if-eqz v14, :cond_37

    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_19
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_37

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/f;

    const/4 v6, 0x1

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_19

    :cond_37
    const/4 v6, 0x1

    if-eqz v15, :cond_38

    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_38

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/h;

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    move-result-object v7

    invoke-virtual {v4, v2, v6, v7}, Lb/g/b/h/h;->P(Ljava/util/ArrayList;ILb/g/b/h/l/n;)V

    invoke-virtual {v7, v2}, Lb/g/b/h/l/n;->b(Ljava/util/ArrayList;)V

    const/4 v5, 0x0

    const/4 v6, 0x1

    goto :goto_1a

    :cond_38
    sget-object v3, Lb/g/b/h/c$a;->d:Lb/g/b/h/c$a;

    invoke-virtual {v1, v3}, Lb/g/b/h/d;->i(Lb/g/b/h/c$a;)Lb/g/b/h/c;

    move-result-object v3

    .line 55
    iget-object v3, v3, Lb/g/b/h/c;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_39

    .line 56
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_39

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/c;

    iget-object v4, v4, Lb/g/b/h/c;->d:Lb/g/b/h/d;

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_1b

    :cond_39
    sget-object v3, Lb/g/b/h/c$a;->g:Lb/g/b/h/c$a;

    invoke-virtual {v1, v3}, Lb/g/b/h/d;->i(Lb/g/b/h/c$a;)Lb/g/b/h/c;

    move-result-object v3

    .line 57
    iget-object v3, v3, Lb/g/b/h/c;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_3a

    .line 58
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/c;

    iget-object v4, v4, Lb/g/b/h/c;->d:Lb/g/b/h/d;

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_1c

    :cond_3a
    sget-object v3, Lb/g/b/h/c$a;->f:Lb/g/b/h/c$a;

    invoke-virtual {v1, v3}, Lb/g/b/h/d;->i(Lb/g/b/h/c$a;)Lb/g/b/h/c;

    move-result-object v3

    .line 59
    iget-object v3, v3, Lb/g/b/h/c;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_3b

    .line 60
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3b

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/c;

    iget-object v4, v4, Lb/g/b/h/c;->d:Lb/g/b/h/d;

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_1d

    :cond_3b
    invoke-virtual {v1, v10}, Lb/g/b/h/d;->i(Lb/g/b/h/c$a;)Lb/g/b/h/c;

    move-result-object v3

    .line 61
    iget-object v3, v3, Lb/g/b/h/c;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_3c

    .line 62
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/c;

    iget-object v4, v4, Lb/g/b/h/c;->d:Lb/g/b/h/d;

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_1e

    :cond_3c
    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v22, :cond_3d

    invoke-virtual/range {v22 .. v22}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/d;

    invoke-static {v4, v6, v2, v5}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    goto :goto_1f

    :cond_3d
    const/4 v3, 0x0

    :goto_20
    if-ge v3, v12, :cond_40

    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/g/b/h/d;

    .line 63
    iget-object v5, v4, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    const/4 v7, 0x0

    aget-object v8, v5, v7

    if-ne v8, v0, :cond_3e

    aget-object v5, v5, v6

    if-ne v5, v0, :cond_3e

    const/4 v5, 0x1

    goto :goto_21

    :cond_3e
    const/4 v5, 0x0

    :goto_21
    if-eqz v5, :cond_3f

    .line 64
    iget v5, v4, Lb/g/b/h/d;->j0:I

    invoke-static {v2, v5}, Lb/e/a;->c(Ljava/util/ArrayList;I)Lb/g/b/h/l/n;

    move-result-object v5

    iget v4, v4, Lb/g/b/h/d;->k0:I

    invoke-static {v2, v4}, Lb/e/a;->c(Ljava/util/ArrayList;I)Lb/g/b/h/l/n;

    move-result-object v4

    if-eqz v5, :cond_3f

    if-eqz v4, :cond_3f

    const/4 v6, 0x0

    invoke-virtual {v5, v6, v4}, Lb/g/b/h/l/n;->d(ILb/g/b/h/l/n;)V

    const/4 v6, 0x2

    .line 65
    iput v6, v4, Lb/g/b/h/l/n;->c:I

    .line 66
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_3f
    add-int/lit8 v3, v3, 0x1

    const/4 v6, 0x1

    goto :goto_20

    :cond_40
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v3, 0x1

    if-gt v0, v3, :cond_41

    move-object/from16 v4, v27

    goto/16 :goto_27

    :cond_41
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->m()Lb/g/b/h/d$a;

    move-result-object v0

    move-object/from16 v4, v27

    if-ne v0, v4, :cond_45

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_22
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_44

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lb/g/b/h/l/n;

    .line 67
    iget v8, v7, Lb/g/b/h/l/n;->c:I

    if-ne v8, v3, :cond_42

    const/4 v8, 0x0

    goto :goto_23

    .line 68
    :cond_42
    iget-object v3, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    const/4 v8, 0x0

    .line 69
    invoke-virtual {v7, v3, v8}, Lb/g/b/h/l/n;->c(Lb/g/b/d;I)I

    move-result v3

    if-le v3, v5, :cond_43

    move v5, v3

    move-object v6, v7

    :cond_43
    :goto_23
    const/4 v3, 0x1

    goto :goto_22

    :cond_44
    const/4 v8, 0x0

    if-eqz v6, :cond_45

    .line 70
    iget-object v0, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    aput-object v26, v0, v8

    .line 71
    invoke-virtual {v1, v5}, Lb/g/b/h/d;->M(I)V

    goto :goto_24

    :cond_45
    const/4 v6, 0x0

    :goto_24
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->q()Lb/g/b/h/d$a;

    move-result-object v0

    if-ne v0, v4, :cond_49

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :cond_46
    :goto_25
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_48

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb/g/b/h/l/n;

    .line 72
    iget v7, v5, Lb/g/b/h/l/n;->c:I

    if-nez v7, :cond_47

    const/4 v8, 0x1

    goto :goto_25

    .line 73
    :cond_47
    iget-object v7, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    const/4 v8, 0x1

    .line 74
    invoke-virtual {v5, v7, v8}, Lb/g/b/h/l/n;->c(Lb/g/b/d;I)I

    move-result v7

    if-le v7, v2, :cond_46

    move-object v3, v5

    move v2, v7

    goto :goto_25

    :cond_48
    const/4 v8, 0x1

    if-eqz v3, :cond_49

    .line 75
    iget-object v0, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    aput-object v26, v0, v8

    .line 76
    invoke-virtual {v1, v2}, Lb/g/b/h/d;->H(I)V

    goto :goto_26

    :cond_49
    const/4 v3, 0x0

    :goto_26
    if-nez v6, :cond_4b

    if-eqz v3, :cond_4a

    goto :goto_28

    :cond_4a
    :goto_27
    const/4 v0, 0x0

    goto :goto_29

    :cond_4b
    :goto_28
    const/4 v0, 0x1

    :goto_29
    if-eqz v0, :cond_50

    move-object/from16 v2, v25

    if-ne v2, v4, :cond_4d

    .line 77
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v0

    move/from16 v3, v19

    if-ge v3, v0, :cond_4c

    if-lez v3, :cond_4c

    invoke-virtual {v1, v3}, Lb/g/b/h/d;->M(I)V

    const/4 v5, 0x1

    iput-boolean v5, v1, Lb/g/b/h/e;->y0:Z

    goto :goto_2a

    :cond_4c
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v7

    goto :goto_2b

    :cond_4d
    move/from16 v3, v19

    :goto_2a
    move v7, v3

    :goto_2b
    move-object/from16 v5, v23

    if-ne v5, v4, :cond_4f

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v0

    move/from16 v6, v17

    if-ge v6, v0, :cond_4e

    if-lez v6, :cond_4e

    invoke-virtual {v1, v6}, Lb/g/b/h/d;->H(I)V

    const/4 v3, 0x1

    iput-boolean v3, v1, Lb/g/b/h/e;->z0:Z

    goto :goto_2c

    :cond_4e
    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v8

    goto :goto_2d

    :cond_4f
    move/from16 v6, v17

    :goto_2c
    move v8, v6

    :goto_2d
    const/4 v0, 0x1

    goto :goto_2f

    :cond_50
    move/from16 v6, v17

    move/from16 v3, v19

    move-object/from16 v5, v23

    move-object/from16 v2, v25

    goto :goto_2e

    :cond_51
    move-object/from16 v26, v4

    move-object v4, v5

    move/from16 v24, v6

    move-object v5, v7

    move-object v2, v9

    move/from16 v6, v17

    move/from16 v3, v19

    goto :goto_2e

    :cond_52
    move-object/from16 v26, v4

    move/from16 v24, v6

    move-object v2, v9

    move/from16 v6, v17

    move/from16 v3, v19

    move-object/from16 v5, v20

    move-object/from16 v4, v22

    :goto_2e
    move v7, v3

    move v8, v6

    const/4 v0, 0x0

    :goto_2f
    const/16 v3, 0x40

    invoke-virtual {v1, v3}, Lb/g/b/h/e;->Y(I)Z

    move-result v6

    if-nez v6, :cond_54

    const/16 v6, 0x80

    invoke-virtual {v1, v6}, Lb/g/b/h/e;->Y(I)Z

    move-result v6

    if-eqz v6, :cond_53

    goto :goto_30

    :cond_53
    const/4 v6, 0x0

    goto :goto_31

    :cond_54
    :goto_30
    const/4 v6, 0x1

    :goto_31
    iget-object v9, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-static {v9}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v10, 0x0

    iput-boolean v10, v9, Lb/g/b/d;->g:Z

    iget v10, v1, Lb/g/b/h/e;->x0:I

    if-eqz v10, :cond_55

    if-eqz v6, :cond_55

    const/4 v6, 0x1

    iput-boolean v6, v9, Lb/g/b/d;->g:Z

    :cond_55
    iget-object v6, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->m()Lb/g/b/h/d$a;

    move-result-object v9

    if-eq v9, v4, :cond_57

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->q()Lb/g/b/h/d$a;

    move-result-object v9

    if-ne v9, v4, :cond_56

    goto :goto_32

    :cond_56
    const/4 v9, 0x0

    goto :goto_33

    :cond_57
    :goto_32
    const/4 v9, 0x1

    :goto_33
    const/4 v10, 0x0

    .line 78
    iput v10, v1, Lb/g/b/h/e;->t0:I

    iput v10, v1, Lb/g/b/h/e;->u0:I

    move/from16 v11, v24

    const/4 v10, 0x0

    :goto_34
    if-ge v10, v11, :cond_59

    .line 79
    iget-object v12, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lb/g/b/h/d;

    instance-of v13, v12, Lb/g/b/h/k;

    if-eqz v13, :cond_58

    check-cast v12, Lb/g/b/h/k;

    invoke-virtual {v12}, Lb/g/b/h/k;->P()V

    :cond_58
    add-int/lit8 v10, v10, 0x1

    goto :goto_34

    :cond_59
    invoke-virtual {v1, v3}, Lb/g/b/h/e;->Y(I)Z

    move-result v10

    move v12, v0

    const/4 v0, 0x0

    const/4 v13, 0x1

    :goto_35
    if-eqz v13, :cond_69

    const/4 v14, 0x1

    add-int/lit8 v15, v0, 0x1

    :try_start_0
    iget-object v0, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v0}, Lb/g/b/d;->u()V

    const/4 v14, 0x0

    .line 80
    iput v14, v1, Lb/g/b/h/e;->t0:I

    iput v14, v1, Lb/g/b/h/e;->u0:I

    .line 81
    iget-object v0, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v1, v0}, Lb/g/b/h/d;->g(Lb/g/b/d;)V

    const/4 v0, 0x0

    :goto_36
    if-ge v0, v11, :cond_5a

    iget-object v14, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lb/g/b/h/d;

    iget-object v3, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v14, v3}, Lb/g/b/h/d;->g(Lb/g/b/d;)V

    add-int/lit8 v0, v0, 0x1

    const/16 v3, 0x40

    goto :goto_36

    :cond_5a
    iget-object v0, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v1, v0}, Lb/g/b/h/e;->R(Lb/g/b/d;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    :try_start_1
    iget-object v0, v1, Lb/g/b/h/e;->A0:Ljava/lang/ref/WeakReference;

    const/4 v3, 0x5

    if-eqz v0, :cond_5b

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_5b

    iget-object v0, v1, Lb/g/b/h/e;->A0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/g/b/h/c;

    iget-object v13, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    iget-object v14, v1, Lb/g/b/h/d;->E:Lb/g/b/h/c;

    invoke-virtual {v13, v14}, Lb/g/b/d;->l(Ljava/lang/Object;)Lb/g/b/g;

    move-result-object v13

    .line 82
    iget-object v14, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v14, v0}, Lb/g/b/d;->l(Ljava/lang/Object;)Lb/g/b/g;

    move-result-object v0

    iget-object v14, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    move/from16 v19, v12

    const/4 v12, 0x0

    :try_start_2
    invoke-virtual {v14, v0, v13, v12, v3}, Lb/g/b/d;->f(Lb/g/b/g;Lb/g/b/g;II)V

    const/4 v12, 0x0

    .line 83
    iput-object v12, v1, Lb/g/b/h/e;->A0:Ljava/lang/ref/WeakReference;

    goto :goto_37

    :cond_5b
    move/from16 v19, v12

    :goto_37
    iget-object v0, v1, Lb/g/b/h/e;->C0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_5c

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_5c

    iget-object v0, v1, Lb/g/b/h/e;->C0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/g/b/h/c;

    iget-object v12, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    iget-object v13, v1, Lb/g/b/h/d;->G:Lb/g/b/h/c;

    invoke-virtual {v12, v13}, Lb/g/b/d;->l(Ljava/lang/Object;)Lb/g/b/g;

    move-result-object v12

    .line 84
    iget-object v13, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v13, v0}, Lb/g/b/d;->l(Ljava/lang/Object;)Lb/g/b/g;

    move-result-object v0

    iget-object v13, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    const/4 v14, 0x0

    invoke-virtual {v13, v12, v0, v14, v3}, Lb/g/b/d;->f(Lb/g/b/g;Lb/g/b/g;II)V

    const/4 v12, 0x0

    .line 85
    iput-object v12, v1, Lb/g/b/h/e;->C0:Ljava/lang/ref/WeakReference;

    :cond_5c
    iget-object v0, v1, Lb/g/b/h/e;->B0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_5d

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_5d

    iget-object v0, v1, Lb/g/b/h/e;->B0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/g/b/h/c;

    iget-object v12, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    iget-object v13, v1, Lb/g/b/h/d;->D:Lb/g/b/h/c;

    invoke-virtual {v12, v13}, Lb/g/b/d;->l(Ljava/lang/Object;)Lb/g/b/g;

    move-result-object v12

    .line 86
    iget-object v13, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v13, v0}, Lb/g/b/d;->l(Ljava/lang/Object;)Lb/g/b/g;

    move-result-object v0

    iget-object v13, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    const/4 v14, 0x0

    invoke-virtual {v13, v0, v12, v14, v3}, Lb/g/b/d;->f(Lb/g/b/g;Lb/g/b/g;II)V

    const/4 v12, 0x0

    .line 87
    iput-object v12, v1, Lb/g/b/h/e;->B0:Ljava/lang/ref/WeakReference;

    goto :goto_39

    :goto_38
    const/4 v3, 0x0

    goto :goto_3b

    :cond_5d
    :goto_39
    iget-object v0, v1, Lb/g/b/h/e;->D0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_5e

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_5e

    iget-object v0, v1, Lb/g/b/h/e;->D0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/g/b/h/c;

    iget-object v12, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    iget-object v13, v1, Lb/g/b/h/d;->F:Lb/g/b/h/c;

    invoke-virtual {v12, v13}, Lb/g/b/d;->l(Ljava/lang/Object;)Lb/g/b/g;

    move-result-object v12

    .line 88
    iget-object v13, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v13, v0}, Lb/g/b/d;->l(Ljava/lang/Object;)Lb/g/b/g;

    move-result-object v0

    iget-object v13, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    const/4 v14, 0x0

    invoke-virtual {v13, v12, v0, v14, v3}, Lb/g/b/d;->f(Lb/g/b/g;Lb/g/b/g;II)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    const/4 v3, 0x0

    .line 89
    :try_start_3
    iput-object v3, v1, Lb/g/b/h/e;->D0:Ljava/lang/ref/WeakReference;

    goto :goto_3a

    :catch_0
    move-exception v0

    goto :goto_38

    :cond_5e
    const/4 v3, 0x0

    :goto_3a
    iget-object v0, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v0}, Lb/g/b/d;->q()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    const/4 v13, 0x1

    goto :goto_3d

    :catch_1
    move-exception v0

    goto :goto_3b

    :catch_2
    move-exception v0

    move/from16 v19, v12

    goto :goto_38

    :goto_3b
    const/4 v13, 0x1

    goto :goto_3c

    :catch_3
    move-exception v0

    move/from16 v19, v12

    const/4 v3, 0x0

    :goto_3c
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    sget-object v12, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "EXCEPTION : "

    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :goto_3d
    iget-object v0, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    if-eqz v13, :cond_5f

    const/4 v3, 0x2

    const/4 v12, 0x0

    .line 90
    aput-boolean v12, v16, v3

    const/16 v3, 0x40

    invoke-virtual {v1, v3}, Lb/g/b/h/e;->Y(I)Z

    move-result v12

    invoke-virtual {v1, v0, v12}, Lb/g/b/h/d;->O(Lb/g/b/d;Z)V

    iget-object v13, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v13

    const/4 v14, 0x0

    :goto_3e
    if-ge v14, v13, :cond_60

    iget-object v3, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/g/b/h/d;

    invoke-virtual {v3, v0, v12}, Lb/g/b/h/d;->O(Lb/g/b/d;Z)V

    add-int/lit8 v14, v14, 0x1

    const/16 v3, 0x40

    goto :goto_3e

    .line 91
    :cond_5f
    invoke-virtual {v1, v0, v10}, Lb/g/b/h/d;->O(Lb/g/b/d;Z)V

    const/4 v0, 0x0

    :goto_3f
    if-ge v0, v11, :cond_60

    iget-object v3, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/g/b/h/d;

    iget-object v12, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    invoke-virtual {v3, v12, v10}, Lb/g/b/h/d;->O(Lb/g/b/d;Z)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_3f

    :cond_60
    if-eqz v9, :cond_63

    const/16 v0, 0x8

    if-ge v15, v0, :cond_63

    const/4 v3, 0x2

    aget-boolean v0, v16, v3

    if-eqz v0, :cond_63

    const/4 v0, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_40
    if-ge v0, v11, :cond_61

    iget-object v14, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lb/g/b/h/d;

    iget v3, v14, Lb/g/b/h/d;->U:I

    invoke-virtual {v14}, Lb/g/b/h/d;->r()I

    move-result v21

    add-int v3, v21, v3

    invoke-static {v12, v3}, Ljava/lang/Math;->max(II)I

    move-result v12

    iget v3, v14, Lb/g/b/h/d;->V:I

    invoke-virtual {v14}, Lb/g/b/h/d;->l()I

    move-result v14

    add-int/2addr v14, v3

    invoke-static {v13, v14}, Ljava/lang/Math;->max(II)I

    move-result v13

    add-int/lit8 v0, v0, 0x1

    const/4 v3, 0x2

    goto :goto_40

    :cond_61
    iget v0, v1, Lb/g/b/h/d;->X:I

    invoke-static {v0, v12}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget v3, v1, Lb/g/b/h/d;->Y:I

    invoke-static {v3, v13}, Ljava/lang/Math;->max(II)I

    move-result v3

    if-ne v2, v4, :cond_62

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v12

    if-ge v12, v0, :cond_62

    invoke-virtual {v1, v0}, Lb/g/b/h/d;->M(I)V

    iget-object v0, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    const/4 v12, 0x0

    aput-object v4, v0, v12

    const/4 v0, 0x1

    const/16 v19, 0x1

    goto :goto_41

    :cond_62
    const/4 v0, 0x0

    :goto_41
    if-ne v5, v4, :cond_64

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v12

    if-ge v12, v3, :cond_64

    invoke-virtual {v1, v3}, Lb/g/b/h/d;->H(I)V

    iget-object v0, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    const/4 v3, 0x1

    aput-object v4, v0, v3

    const/4 v0, 0x1

    const/16 v19, 0x1

    goto :goto_42

    :cond_63
    const/4 v0, 0x0

    :cond_64
    :goto_42
    iget v3, v1, Lb/g/b/h/d;->X:I

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v12

    invoke-static {v3, v12}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v12

    if-le v3, v12, :cond_65

    invoke-virtual {v1, v3}, Lb/g/b/h/d;->M(I)V

    iget-object v0, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    const/4 v3, 0x0

    aput-object v26, v0, v3

    const/4 v0, 0x1

    const/16 v19, 0x1

    :cond_65
    iget v3, v1, Lb/g/b/h/d;->Y:I

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v12

    invoke-static {v3, v12}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v12

    if-le v3, v12, :cond_66

    invoke-virtual {v1, v3}, Lb/g/b/h/d;->H(I)V

    iget-object v0, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    const/4 v3, 0x1

    aput-object v26, v0, v3

    move v0, v3

    move/from16 v19, v0

    goto :goto_43

    :cond_66
    const/4 v3, 0x1

    :goto_43
    if-nez v19, :cond_68

    iget-object v12, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    const/4 v13, 0x0

    aget-object v12, v12, v13

    if-ne v12, v4, :cond_67

    if-lez v7, :cond_67

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->r()I

    move-result v12

    if-le v12, v7, :cond_67

    iput-boolean v3, v1, Lb/g/b/h/e;->y0:Z

    iget-object v0, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    aput-object v26, v0, v13

    invoke-virtual {v1, v7}, Lb/g/b/h/d;->M(I)V

    move v0, v3

    move/from16 v19, v0

    :cond_67
    iget-object v12, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    aget-object v12, v12, v3

    if-ne v12, v4, :cond_68

    if-lez v8, :cond_68

    invoke-virtual/range {p0 .. p0}, Lb/g/b/h/d;->l()I

    move-result v12

    if-le v12, v8, :cond_68

    iput-boolean v3, v1, Lb/g/b/h/e;->z0:Z

    iget-object v0, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    aput-object v26, v0, v3

    invoke-virtual {v1, v8}, Lb/g/b/h/d;->H(I)V

    const/4 v12, 0x1

    const/4 v13, 0x1

    goto :goto_44

    :cond_68
    move v13, v0

    move/from16 v12, v19

    :goto_44
    move v0, v15

    const/16 v3, 0x40

    goto/16 :goto_35

    :cond_69
    move/from16 v19, v12

    iput-object v6, v1, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    if-eqz v19, :cond_6a

    iget-object v0, v1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    const/4 v3, 0x0

    aput-object v2, v0, v3

    const/4 v2, 0x1

    aput-object v5, v0, v2

    :cond_6a
    iget-object v0, v1, Lb/g/b/h/e;->q0:Lb/g/b/d;

    .line 92
    iget-object v0, v0, Lb/g/b/d;->l:Lb/g/b/c;

    .line 93
    invoke-virtual {v1, v0}, Lb/g/b/h/k;->D(Lb/g/b/c;)V

    return-void
.end method

.method public Q(Lb/g/b/h/d;I)V
    .locals 5

    const/4 v0, 0x1

    if-nez p2, :cond_1

    .line 1
    iget p2, p0, Lb/g/b/h/e;->t0:I

    add-int/2addr p2, v0

    iget-object v1, p0, Lb/g/b/h/e;->w0:[Lb/g/b/h/b;

    array-length v2, v1

    if-lt p2, v2, :cond_0

    array-length p2, v1

    mul-int/lit8 p2, p2, 0x2

    invoke-static {v1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lb/g/b/h/b;

    iput-object p2, p0, Lb/g/b/h/e;->w0:[Lb/g/b/h/b;

    :cond_0
    iget-object p2, p0, Lb/g/b/h/e;->w0:[Lb/g/b/h/b;

    iget v1, p0, Lb/g/b/h/e;->t0:I

    new-instance v2, Lb/g/b/h/b;

    const/4 v3, 0x0

    .line 2
    iget-boolean v4, p0, Lb/g/b/h/e;->p0:Z

    .line 3
    invoke-direct {v2, p1, v3, v4}, Lb/g/b/h/b;-><init>(Lb/g/b/h/d;IZ)V

    aput-object v2, p2, v1

    add-int/2addr v1, v0

    iput v1, p0, Lb/g/b/h/e;->t0:I

    goto :goto_0

    :cond_1
    if-ne p2, v0, :cond_3

    .line 4
    iget p2, p0, Lb/g/b/h/e;->u0:I

    add-int/2addr p2, v0

    iget-object v1, p0, Lb/g/b/h/e;->v0:[Lb/g/b/h/b;

    array-length v2, v1

    if-lt p2, v2, :cond_2

    array-length p2, v1

    mul-int/lit8 p2, p2, 0x2

    invoke-static {v1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lb/g/b/h/b;

    iput-object p2, p0, Lb/g/b/h/e;->v0:[Lb/g/b/h/b;

    :cond_2
    iget-object p2, p0, Lb/g/b/h/e;->v0:[Lb/g/b/h/b;

    iget v1, p0, Lb/g/b/h/e;->u0:I

    new-instance v2, Lb/g/b/h/b;

    .line 5
    iget-boolean v3, p0, Lb/g/b/h/e;->p0:Z

    .line 6
    invoke-direct {v2, p1, v0, v3}, Lb/g/b/h/b;-><init>(Lb/g/b/h/d;IZ)V

    aput-object v2, p2, v1

    add-int/2addr v1, v0

    iput v1, p0, Lb/g/b/h/e;->u0:I

    :cond_3
    :goto_0
    return-void
.end method

.method public R(Lb/g/b/d;)Z
    .locals 14

    sget-object v0, Lb/g/b/h/d$a;->b:Lb/g/b/h/d$a;

    sget-object v1, Lb/g/b/h/d$a;->c:Lb/g/b/h/d$a;

    const/16 v2, 0x40

    invoke-virtual {p0, v2}, Lb/g/b/h/e;->Y(I)Z

    move-result v2

    invoke-virtual {p0, p1, v2}, Lb/g/b/h/d;->d(Lb/g/b/d;Z)V

    iget-object v3, p0, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    move v6, v5

    :goto_0
    const/4 v7, 0x1

    if-ge v5, v3, :cond_1

    iget-object v8, p0, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lb/g/b/h/d;

    .line 1
    iget-object v9, v8, Lb/g/b/h/d;->N:[Z

    aput-boolean v4, v9, v4

    aput-boolean v4, v9, v7

    .line 2
    instance-of v8, v8, Lb/g/b/h/a;

    if-eqz v8, :cond_0

    move v6, v7

    :cond_0
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    if-eqz v6, :cond_7

    move v5, v4

    :goto_1
    if-ge v5, v3, :cond_7

    iget-object v6, p0, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb/g/b/h/d;

    instance-of v8, v6, Lb/g/b/h/a;

    if-eqz v8, :cond_6

    check-cast v6, Lb/g/b/h/a;

    move v8, v4

    .line 3
    :goto_2
    iget v9, v6, Lb/g/b/h/h;->m0:I

    if-ge v8, v9, :cond_6

    iget-object v9, v6, Lb/g/b/h/h;->l0:[Lb/g/b/h/d;

    aget-object v9, v9, v8

    iget v10, v6, Lb/g/b/h/a;->n0:I

    if-eqz v10, :cond_4

    if-ne v10, v7, :cond_2

    goto :goto_3

    :cond_2
    const/4 v11, 0x2

    if-eq v10, v11, :cond_3

    const/4 v11, 0x3

    if-ne v10, v11, :cond_5

    .line 4
    :cond_3
    iget-object v9, v9, Lb/g/b/h/d;->N:[Z

    aput-boolean v7, v9, v7

    goto :goto_4

    :cond_4
    :goto_3
    iget-object v9, v9, Lb/g/b/h/d;->N:[Z

    aput-boolean v7, v9, v4

    :cond_5
    :goto_4
    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_6
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_7
    move v5, v4

    :goto_5
    if-ge v5, v3, :cond_9

    .line 5
    iget-object v6, p0, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb/g/b/h/d;

    invoke-virtual {v6}, Lb/g/b/h/d;->c()Z

    move-result v8

    if-eqz v8, :cond_8

    invoke-virtual {v6, p1, v2}, Lb/g/b/h/d;->d(Lb/g/b/d;Z)V

    :cond_8
    add-int/lit8 v5, v5, 0x1

    goto :goto_5

    :cond_9
    sget-boolean v5, Lb/g/b/d;->p:Z

    if-eqz v5, :cond_d

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    move v5, v4

    :goto_6
    if-ge v5, v3, :cond_b

    iget-object v6, p0, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb/g/b/h/d;

    invoke-virtual {v6}, Lb/g/b/h/d;->c()Z

    move-result v8

    if-nez v8, :cond_a

    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_a
    add-int/lit8 v5, v5, 0x1

    goto :goto_6

    :cond_b
    invoke-virtual {p0}, Lb/g/b/h/d;->m()Lb/g/b/h/d$a;

    move-result-object v3

    if-ne v3, v1, :cond_c

    move v12, v4

    goto :goto_7

    :cond_c
    move v12, v7

    :goto_7
    const/4 v13, 0x0

    move-object v8, p0

    move-object v9, p0

    move-object v10, p1

    move-object v11, v0

    invoke-virtual/range {v8 .. v13}, Lb/g/b/h/d;->b(Lb/g/b/h/e;Lb/g/b/d;Ljava/util/HashSet;IZ)V

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_13

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/g/b/h/d;

    invoke-static {p0, p1, v1}, Lb/g/b/h/i;->a(Lb/g/b/h/e;Lb/g/b/d;Lb/g/b/h/d;)V

    invoke-virtual {v1, p1, v2}, Lb/g/b/h/d;->d(Lb/g/b/d;Z)V

    goto :goto_8

    :cond_d
    move v5, v4

    :goto_9
    if-ge v5, v3, :cond_13

    iget-object v6, p0, Lb/g/b/h/k;->l0:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb/g/b/h/d;

    instance-of v8, v6, Lb/g/b/h/e;

    if-eqz v8, :cond_11

    iget-object v8, v6, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    aget-object v9, v8, v4

    aget-object v10, v8, v7

    if-ne v9, v1, :cond_e

    .line 6
    aput-object v0, v8, v4

    :cond_e
    if-ne v10, v1, :cond_f

    .line 7
    aput-object v0, v8, v7

    .line 8
    :cond_f
    invoke-virtual {v6, p1, v2}, Lb/g/b/h/d;->d(Lb/g/b/d;Z)V

    if-ne v9, v1, :cond_10

    invoke-virtual {v6, v9}, Lb/g/b/h/d;->I(Lb/g/b/h/d$a;)V

    :cond_10
    if-ne v10, v1, :cond_12

    invoke-virtual {v6, v10}, Lb/g/b/h/d;->L(Lb/g/b/h/d$a;)V

    goto :goto_a

    :cond_11
    invoke-static {p0, p1, v6}, Lb/g/b/h/i;->a(Lb/g/b/h/e;Lb/g/b/d;Lb/g/b/h/d;)V

    invoke-virtual {v6}, Lb/g/b/h/d;->c()Z

    move-result v8

    if-nez v8, :cond_12

    invoke-virtual {v6, p1, v2}, Lb/g/b/h/d;->d(Lb/g/b/d;Z)V

    :cond_12
    :goto_a
    add-int/lit8 v5, v5, 0x1

    goto :goto_9

    :cond_13
    iget v0, p0, Lb/g/b/h/e;->t0:I

    const/4 v1, 0x0

    if-lez v0, :cond_14

    invoke-static {p0, p1, v1, v4}, Lb/e/a;->a(Lb/g/b/h/e;Lb/g/b/d;Ljava/util/ArrayList;I)V

    :cond_14
    iget v0, p0, Lb/g/b/h/e;->u0:I

    if-lez v0, :cond_15

    invoke-static {p0, p1, v1, v7}, Lb/e/a;->a(Lb/g/b/h/e;Lb/g/b/d;Ljava/util/ArrayList;I)V

    :cond_15
    return v7
.end method

.method public S(Lb/g/b/h/c;)V
    .locals 2

    iget-object v0, p0, Lb/g/b/h/e;->D0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lb/g/b/h/c;->c()I

    move-result v0

    iget-object v1, p0, Lb/g/b/h/e;->D0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/g/b/h/c;

    invoke-virtual {v1}, Lb/g/b/h/c;->c()I

    move-result v1

    if-le v0, v1, :cond_1

    :cond_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lb/g/b/h/e;->D0:Ljava/lang/ref/WeakReference;

    :cond_1
    return-void
.end method

.method public T(Lb/g/b/h/c;)V
    .locals 2

    iget-object v0, p0, Lb/g/b/h/e;->C0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lb/g/b/h/c;->c()I

    move-result v0

    iget-object v1, p0, Lb/g/b/h/e;->C0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/g/b/h/c;

    invoke-virtual {v1}, Lb/g/b/h/c;->c()I

    move-result v1

    if-le v0, v1, :cond_1

    :cond_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lb/g/b/h/e;->C0:Ljava/lang/ref/WeakReference;

    :cond_1
    return-void
.end method

.method public U(Lb/g/b/h/c;)V
    .locals 2

    iget-object v0, p0, Lb/g/b/h/e;->A0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lb/g/b/h/c;->c()I

    move-result v0

    iget-object v1, p0, Lb/g/b/h/e;->A0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/g/b/h/c;

    invoke-virtual {v1}, Lb/g/b/h/c;->c()I

    move-result v1

    if-le v0, v1, :cond_1

    :cond_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lb/g/b/h/e;->A0:Ljava/lang/ref/WeakReference;

    :cond_1
    return-void
.end method

.method public V(ZI)Z
    .locals 13

    iget-object v0, p0, Lb/g/b/h/e;->n0:Lb/g/b/h/l/e;

    .line 1
    sget-object v1, Lb/g/b/h/d$a;->e:Lb/g/b/h/d$a;

    sget-object v2, Lb/g/b/h/d$a;->c:Lb/g/b/h/d$a;

    sget-object v3, Lb/g/b/h/d$a;->b:Lb/g/b/h/d$a;

    const/4 v4, 0x1

    and-int/2addr p1, v4

    iget-object v5, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    const/4 v6, 0x0

    invoke-virtual {v5, v6}, Lb/g/b/h/d;->k(I)Lb/g/b/h/d$a;

    move-result-object v5

    iget-object v7, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    invoke-virtual {v7, v4}, Lb/g/b/h/d;->k(I)Lb/g/b/h/d$a;

    move-result-object v7

    iget-object v8, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    invoke-virtual {v8}, Lb/g/b/h/d;->s()I

    move-result v8

    iget-object v9, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    invoke-virtual {v9}, Lb/g/b/h/d;->t()I

    move-result v9

    if-eqz p1, :cond_4

    if-eq v5, v2, :cond_0

    if-ne v7, v2, :cond_4

    :cond_0
    iget-object v10, v0, Lb/g/b/h/l/e;->e:Ljava/util/ArrayList;

    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_2

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lb/g/b/h/l/o;

    iget v12, v11, Lb/g/b/h/l/o;->f:I

    if-ne v12, p2, :cond_1

    invoke-virtual {v11}, Lb/g/b/h/l/o;->k()Z

    move-result v11

    if-nez v11, :cond_1

    move p1, v6

    :cond_2
    if-nez p2, :cond_3

    if-eqz p1, :cond_4

    if-ne v5, v2, :cond_4

    iget-object p1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    .line 2
    iget-object v2, p1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    aput-object v3, v2, v6

    .line 3
    invoke-virtual {v0, p1, v6}, Lb/g/b/h/l/e;->d(Lb/g/b/h/e;I)I

    move-result v2

    invoke-virtual {p1, v2}, Lb/g/b/h/d;->M(I)V

    iget-object p1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    iget-object v2, p1, Lb/g/b/h/d;->d:Lb/g/b/h/l/k;

    iget-object v2, v2, Lb/g/b/h/l/o;->e:Lb/g/b/h/l/g;

    invoke-virtual {p1}, Lb/g/b/h/d;->r()I

    move-result p1

    goto :goto_0

    :cond_3
    if-eqz p1, :cond_4

    if-ne v7, v2, :cond_4

    iget-object p1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    .line 4
    iget-object v2, p1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    aput-object v3, v2, v4

    .line 5
    invoke-virtual {v0, p1, v4}, Lb/g/b/h/l/e;->d(Lb/g/b/h/e;I)I

    move-result v2

    invoke-virtual {p1, v2}, Lb/g/b/h/d;->H(I)V

    iget-object p1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    iget-object v2, p1, Lb/g/b/h/d;->e:Lb/g/b/h/l/m;

    iget-object v2, v2, Lb/g/b/h/l/o;->e:Lb/g/b/h/l/g;

    invoke-virtual {p1}, Lb/g/b/h/d;->l()I

    move-result p1

    :goto_0
    invoke-virtual {v2, p1}, Lb/g/b/h/l/g;->c(I)V

    :cond_4
    iget-object p1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    iget-object v2, p1, Lb/g/b/h/d;->O:[Lb/g/b/h/d$a;

    if-nez p2, :cond_6

    aget-object v9, v2, v6

    if-eq v9, v3, :cond_5

    aget-object v2, v2, v6

    if-ne v2, v1, :cond_7

    :cond_5
    invoke-virtual {p1}, Lb/g/b/h/d;->r()I

    move-result p1

    add-int/2addr p1, v8

    iget-object v1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    iget-object v1, v1, Lb/g/b/h/d;->d:Lb/g/b/h/l/k;

    iget-object v1, v1, Lb/g/b/h/l/o;->i:Lb/g/b/h/l/f;

    invoke-virtual {v1, p1}, Lb/g/b/h/l/f;->c(I)V

    iget-object v1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    iget-object v1, v1, Lb/g/b/h/d;->d:Lb/g/b/h/l/k;

    iget-object v1, v1, Lb/g/b/h/l/o;->e:Lb/g/b/h/l/g;

    sub-int/2addr p1, v8

    goto :goto_2

    :cond_6
    aget-object v8, v2, v4

    if-eq v8, v3, :cond_8

    aget-object v2, v2, v4

    if-ne v2, v1, :cond_7

    goto :goto_1

    :cond_7
    move p1, v6

    goto :goto_3

    :cond_8
    :goto_1
    invoke-virtual {p1}, Lb/g/b/h/d;->l()I

    move-result p1

    add-int/2addr p1, v9

    iget-object v1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    iget-object v1, v1, Lb/g/b/h/d;->e:Lb/g/b/h/l/m;

    iget-object v1, v1, Lb/g/b/h/l/o;->i:Lb/g/b/h/l/f;

    invoke-virtual {v1, p1}, Lb/g/b/h/l/f;->c(I)V

    iget-object v1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    iget-object v1, v1, Lb/g/b/h/d;->e:Lb/g/b/h/l/m;

    iget-object v1, v1, Lb/g/b/h/l/o;->e:Lb/g/b/h/l/g;

    sub-int/2addr p1, v9

    :goto_2
    invoke-virtual {v1, p1}, Lb/g/b/h/l/g;->c(I)V

    move p1, v4

    :goto_3
    invoke-virtual {v0}, Lb/g/b/h/l/e;->g()V

    iget-object v1, v0, Lb/g/b/h/l/e;->e:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb/g/b/h/l/o;

    iget v3, v2, Lb/g/b/h/l/o;->f:I

    if-eq v3, p2, :cond_9

    goto :goto_4

    :cond_9
    iget-object v3, v2, Lb/g/b/h/l/o;->b:Lb/g/b/h/d;

    iget-object v8, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    if-ne v3, v8, :cond_a

    iget-boolean v3, v2, Lb/g/b/h/l/o;->g:Z

    if-nez v3, :cond_a

    goto :goto_4

    :cond_a
    invoke-virtual {v2}, Lb/g/b/h/l/o;->e()V

    goto :goto_4

    :cond_b
    iget-object v1, v0, Lb/g/b/h/l/e;->e:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_c
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_11

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb/g/b/h/l/o;

    iget v3, v2, Lb/g/b/h/l/o;->f:I

    if-eq v3, p2, :cond_d

    goto :goto_5

    :cond_d
    if-nez p1, :cond_e

    iget-object v3, v2, Lb/g/b/h/l/o;->b:Lb/g/b/h/d;

    iget-object v8, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    if-ne v3, v8, :cond_e

    goto :goto_5

    :cond_e
    iget-object v3, v2, Lb/g/b/h/l/o;->h:Lb/g/b/h/l/f;

    iget-boolean v3, v3, Lb/g/b/h/l/f;->j:Z

    if-nez v3, :cond_f

    goto :goto_6

    :cond_f
    iget-object v3, v2, Lb/g/b/h/l/o;->i:Lb/g/b/h/l/f;

    iget-boolean v3, v3, Lb/g/b/h/l/f;->j:Z

    if-nez v3, :cond_10

    goto :goto_6

    :cond_10
    instance-of v3, v2, Lb/g/b/h/l/c;

    if-nez v3, :cond_c

    iget-object v2, v2, Lb/g/b/h/l/o;->e:Lb/g/b/h/l/g;

    iget-boolean v2, v2, Lb/g/b/h/l/f;->j:Z

    if-nez v2, :cond_c

    :goto_6
    move v4, v6

    :cond_11
    iget-object p1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    invoke-virtual {p1, v5}, Lb/g/b/h/d;->I(Lb/g/b/h/d$a;)V

    iget-object p1, v0, Lb/g/b/h/l/e;->a:Lb/g/b/h/e;

    invoke-virtual {p1, v7}, Lb/g/b/h/d;->L(Lb/g/b/h/d$a;)V

    return v4
.end method

.method public W()V
    .locals 2

    iget-object v0, p0, Lb/g/b/h/e;->n0:Lb/g/b/h/l/e;

    const/4 v1, 0x1

    .line 1
    iput-boolean v1, v0, Lb/g/b/h/l/e;->b:Z

    return-void
.end method

.method public Y(I)Z
    .locals 1

    iget v0, p0, Lb/g/b/h/e;->x0:I

    and-int/2addr v0, p1

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public Z(I)V
    .locals 0

    iput p1, p0, Lb/g/b/h/e;->x0:I

    const/16 p1, 0x200

    invoke-virtual {p0, p1}, Lb/g/b/h/e;->Y(I)Z

    move-result p1

    sput-boolean p1, Lb/g/b/d;->p:Z

    return-void
.end method
