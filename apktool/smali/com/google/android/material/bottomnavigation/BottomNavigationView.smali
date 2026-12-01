.class public Lcom/google/android/material/bottomnavigation/BottomNavigationView;
.super Landroid/widget/FrameLayout;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/bottomnavigation/BottomNavigationView$c;,
        Lcom/google/android/material/bottomnavigation/BottomNavigationView$a;,
        Lcom/google/android/material/bottomnavigation/BottomNavigationView$b;
    }
.end annotation


# instance fields
.field public final b:Lb/b/h/i/g;

.field public final c:Lc/d/b/b/h/e;

.field public final d:Lc/d/b/b/h/f;

.field public e:Landroid/content/res/ColorStateList;

.field public f:Landroid/view/MenuInflater;

.field public g:Lcom/google/android/material/bottomnavigation/BottomNavigationView$b;

.field public h:Lcom/google/android/material/bottomnavigation/BottomNavigationView$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v7, p2

    const v8, 0x7f130254

    const v9, 0x7f04005f

    move-object/from16 v1, p1

    .line 1
    invoke-static {v1, v7, v9, v8}, Lc/d/b/b/c0/a/a;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, v7, v9}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance v10, Lc/d/b/b/h/f;

    invoke-direct {v10}, Lc/d/b/b/h/f;-><init>()V

    iput-object v10, v0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->d:Lc/d/b/b/h/f;

    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v11

    new-instance v12, Lc/d/b/b/h/c;

    invoke-direct {v12, v11}, Lc/d/b/b/h/c;-><init>(Landroid/content/Context;)V

    iput-object v12, v0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->b:Lb/b/h/i/g;

    new-instance v13, Lc/d/b/b/h/e;

    invoke-direct {v13, v11}, Lc/d/b/b/h/e;-><init>(Landroid/content/Context;)V

    iput-object v13, v0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    new-instance v14, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v14, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    const/16 v1, 0x11

    iput v1, v14, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    invoke-virtual {v13, v14}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 2
    iput-object v13, v10, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    const/4 v15, 0x1

    .line 3
    iput v15, v10, Lc/d/b/b/h/f;->e:I

    .line 4
    invoke-virtual {v13, v10}, Lc/d/b/b/h/e;->setPresenter(Lc/d/b/b/h/f;)V

    .line 5
    iget-object v1, v12, Lb/b/h/i/g;->a:Landroid/content/Context;

    invoke-virtual {v12, v10, v1}, Lb/b/h/i/g;->b(Lb/b/h/i/m;Landroid/content/Context;)V

    .line 6
    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    .line 7
    iput-object v12, v10, Lc/d/b/b/h/f;->b:Lb/b/h/i/g;

    iget-object v1, v10, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    .line 8
    iput-object v12, v1, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    .line 9
    sget-object v6, Lc/d/b/b/b;->b:[I

    const/4 v5, 0x2

    new-array v4, v5, [I

    fill-array-data v4, :array_0

    .line 10
    invoke-static {v11, v7, v9, v8}, Lc/d/b/b/t/m;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const v16, 0x7f130254

    const v17, 0x7f04005f

    move-object v1, v11

    move-object/from16 v2, p2

    move-object v3, v6

    move-object/from16 v18, v4

    move/from16 v4, v17

    move/from16 v5, v16

    move-object v15, v6

    move-object/from16 v6, v18

    invoke-static/range {v1 .. v6}, Lc/d/b/b/t/m;->b(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 11
    new-instance v1, Lb/b/i/a1;

    invoke-virtual {v11, v7, v15, v9, v8}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    invoke-direct {v1, v11, v2}, Lb/b/i/a1;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    const/4 v2, 0x5

    .line 12
    invoke-virtual {v1, v2}, Lb/b/i/a1;->p(I)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1, v2}, Lb/b/i/a1;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    goto :goto_0

    :cond_0
    const v2, 0x1010038

    invoke-virtual {v13, v2}, Lc/d/b/b/h/e;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    :goto_0
    invoke-virtual {v13, v2}, Lc/d/b/b/h/e;->setIconTintList(Landroid/content/res/ColorStateList;)V

    const/4 v2, 0x4

    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f070067

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v3

    invoke-virtual {v1, v2, v3}, Lb/b/i/a1;->f(II)I

    move-result v2

    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setItemIconSize(I)V

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Lb/b/i/a1;->p(I)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    invoke-virtual {v1, v2, v4}, Lb/b/i/a1;->m(II)I

    move-result v2

    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setItemTextAppearanceInactive(I)V

    :cond_1
    const/4 v2, 0x7

    invoke-virtual {v1, v2}, Lb/b/i/a1;->p(I)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v1, v2, v4}, Lb/b/i/a1;->m(II)I

    move-result v2

    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setItemTextAppearanceActive(I)V

    :cond_2
    const/16 v2, 0x9

    invoke-virtual {v1, v2}, Lb/b/i/a1;->p(I)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v1, v2}, Lb/b/i/a1;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    :cond_3
    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    instance-of v2, v2, Landroid/graphics/drawable/ColorDrawable;

    if-eqz v2, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    const/4 v2, 0x1

    goto :goto_3

    .line 13
    :cond_5
    :goto_2
    new-instance v2, Lc/d/b/b/y/g;

    invoke-direct {v2}, Lc/d/b/b/y/g;-><init>()V

    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    instance-of v5, v3, Landroid/graphics/drawable/ColorDrawable;

    if-eqz v5, :cond_6

    check-cast v3, Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {v3}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    move-result v3

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    invoke-virtual {v2, v3}, Lc/d/b/b/y/g;->q(Landroid/content/res/ColorStateList;)V

    .line 14
    :cond_6
    iget-object v3, v2, Lc/d/b/b/y/g;->b:Lc/d/b/b/y/g$b;

    new-instance v5, Lc/d/b/b/q/a;

    invoke-direct {v5, v11}, Lc/d/b/b/q/a;-><init>(Landroid/content/Context;)V

    iput-object v5, v3, Lc/d/b/b/y/g$b;->b:Lc/d/b/b/q/a;

    invoke-virtual {v2}, Lc/d/b/b/y/g;->y()V

    .line 15
    sget-object v3, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_1

    .line 16
    :goto_3
    invoke-virtual {v1, v2}, Lb/b/i/a1;->p(I)Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-virtual {v1, v2, v4}, Lb/b/i/a1;->f(II)I

    move-result v3

    int-to-float v2, v3

    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setElevation(F)V

    :cond_7
    invoke-static {v11, v1, v4}, Lc/d/b/b/a;->m(Landroid/content/Context;Lb/b/i/a1;I)Landroid/content/res/ColorStateList;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    .line 17
    invoke-virtual {v3, v2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    const/16 v2, 0xa

    const/4 v3, -0x1

    .line 18
    invoke-virtual {v1, v2, v3}, Lb/b/i/a1;->k(II)I

    move-result v2

    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setLabelVisibilityMode(I)V

    const/4 v2, 0x3

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Lb/b/i/a1;->a(IZ)Z

    move-result v2

    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setItemHorizontalTranslationEnabled(Z)V

    const/4 v2, 0x2

    invoke-virtual {v1, v2, v4}, Lb/b/i/a1;->m(II)I

    move-result v2

    if-eqz v2, :cond_8

    invoke-virtual {v13, v2}, Lc/d/b/b/h/e;->setItemBackgroundRes(I)V

    goto :goto_4

    :cond_8
    const/4 v2, 0x6

    invoke-static {v11, v1, v2}, Lc/d/b/b/a;->m(Landroid/content/Context;Lb/b/i/a1;I)Landroid/content/res/ColorStateList;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    :goto_4
    const/16 v2, 0xb

    invoke-virtual {v1, v2}, Lb/b/i/a1;->p(I)Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-virtual {v1, v2, v4}, Lb/b/i/a1;->m(II)I

    move-result v2

    const/4 v3, 0x1

    .line 19
    iput-boolean v3, v10, Lc/d/b/b/h/f;->d:Z

    .line 20
    invoke-direct/range {p0 .. p0}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v5

    invoke-virtual {v5, v2, v12}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 21
    iput-boolean v4, v10, Lc/d/b/b/h/f;->d:Z

    .line 22
    invoke-virtual {v10, v3}, Lc/d/b/b/h/f;->c0(Z)V

    .line 23
    :cond_9
    iget-object v1, v1, Lb/b/i/a1;->b:Landroid/content/res/TypedArray;

    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 24
    invoke-virtual {v0, v13, v14}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v1, Lc/d/b/b/h/g;

    invoke-direct {v1, v0}, Lc/d/b/b/h/g;-><init>(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V

    invoke-virtual {v12, v1}, Lb/b/h/i/g;->x(Lb/b/h/i/g$a;)V

    .line 25
    new-instance v1, Lc/d/b/b/h/h;

    invoke-direct {v1, v0}, Lc/d/b/b/h/h;-><init>(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V

    invoke-static {v0, v1}, Lc/d/b/b/a;->i(Landroid/view/View;Lc/d/b/b/t/p;)V

    return-void

    nop

    :array_0
    .array-data 4
        0x8
        0x7
    .end array-data
.end method

.method private getMenuInflater()Landroid/view/MenuInflater;
    .locals 2

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->f:Landroid/view/MenuInflater;

    if-nez v0, :cond_0

    new-instance v0, Lb/b/h/f;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lb/b/h/f;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->f:Landroid/view/MenuInflater;

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->f:Landroid/view/MenuInflater;

    return-object v0
.end method


# virtual methods
.method public getItemBackground()Landroid/graphics/drawable/Drawable;
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getItemBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method public getItemBackgroundResource()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getItemBackgroundRes()I

    move-result v0

    return v0
.end method

.method public getItemIconSize()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getItemIconSize()I

    move-result v0

    return v0
.end method

.method public getItemIconTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getIconTintList()Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public getItemRippleColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->e:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getItemTextAppearanceActive()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getItemTextAppearanceActive()I

    move-result v0

    return v0
.end method

.method public getItemTextAppearanceInactive()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getItemTextAppearanceInactive()I

    move-result v0

    return v0
.end method

.method public getItemTextColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getItemTextColor()Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public getLabelVisibilityMode()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getLabelVisibilityMode()I

    move-result v0

    return v0
.end method

.method public getMaxItemCount()I
    .locals 1

    const/4 v0, 0x5

    return v0
.end method

.method public getMenu()Landroid/view/Menu;
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->b:Lb/b/h/i/g;

    return-object v0
.end method

.method public getSelectedItemId()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getSelectedItemId()I

    move-result v0

    return v0
.end method

.method public onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/b/y/g;

    if-eqz v1, :cond_0

    check-cast v0, Lc/d/b/b/y/g;

    invoke-static {p0, v0}, Lc/d/b/b/a;->A(Landroid/view/View;Lc/d/b/b/y/g;)V

    :cond_0
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 4

    instance-of v0, p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView$c;

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void

    :cond_0
    check-cast p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView$c;

    .line 1
    iget-object v0, p1, Lb/k/a/a;->b:Landroid/os/Parcelable;

    .line 2
    invoke-super {p0, v0}, Landroid/widget/FrameLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->b:Lb/b/h/i/g;

    iget-object p1, p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView$c;->d:Landroid/os/Bundle;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "android:menu:presenters"

    .line 4
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    move-result-object p1

    if-eqz p1, :cond_4

    iget-object v1, v0, Lb/b/h/i/g;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v1, v0, Lb/b/h/i/g;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/b/h/i/m;

    if-nez v3, :cond_3

    iget-object v3, v0, Lb/b/h/i/g;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v3, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-interface {v3}, Lb/b/h/i/m;->Y()I

    move-result v2

    if-lez v2, :cond_2

    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Parcelable;

    if-eqz v2, :cond_2

    invoke-interface {v3, v2}, Lb/b/h/i/m;->a0(Landroid/os/Parcelable;)V

    goto :goto_0

    :cond_4
    :goto_1
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 7

    invoke-super {p0}, Landroid/widget/FrameLayout;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    new-instance v1, Lcom/google/android/material/bottomnavigation/BottomNavigationView$c;

    invoke-direct {v1, v0}, Lcom/google/android/material/bottomnavigation/BottomNavigationView$c;-><init>(Landroid/os/Parcelable;)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iput-object v0, v1, Lcom/google/android/material/bottomnavigation/BottomNavigationView$c;->d:Landroid/os/Bundle;

    iget-object v2, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->b:Lb/b/h/i/g;

    .line 1
    iget-object v3, v2, Lb/b/h/i/g;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_1

    :cond_0
    new-instance v3, Landroid/util/SparseArray;

    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    iget-object v4, v2, Lb/b/h/i/g;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/WeakReference;

    invoke-virtual {v5}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb/b/h/i/m;

    if-nez v6, :cond_2

    iget-object v6, v2, Lb/b/h/i/g;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v6, v5}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-interface {v6}, Lb/b/h/i/m;->Y()I

    move-result v5

    if-lez v5, :cond_1

    invoke-interface {v6}, Lb/b/h/i/m;->e0()Landroid/os/Parcelable;

    move-result-object v6

    if-eqz v6, :cond_1

    invoke-virtual {v3, v5, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_0

    :cond_3
    const-string v2, "android:menu:presenters"

    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    :goto_1
    return-object v1
.end method

.method public setElevation(F)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setElevation(F)V

    invoke-static {p0, p1}, Lc/d/b/b/a;->z(Landroid/view/View;F)V

    return-void
.end method

.method public setItemBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0, p1}, Lc/d/b/b/h/e;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->e:Landroid/content/res/ColorStateList;

    return-void
.end method

.method public setItemBackgroundResource(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0, p1}, Lc/d/b/b/h/e;->setItemBackgroundRes(I)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->e:Landroid/content/res/ColorStateList;

    return-void
.end method

.method public setItemHorizontalTranslationEnabled(Z)V
    .locals 2

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    .line 1
    iget-boolean v1, v0, Lc/d/b/b/h/e;->k:Z

    if-eq v1, p1, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/b/h/e;->setItemHorizontalTranslationEnabled(Z)V

    iget-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->d:Lc/d/b/b/h/f;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lc/d/b/b/h/f;->c0(Z)V

    :cond_0
    return-void
.end method

.method public setItemIconSize(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0, p1}, Lc/d/b/b/h/e;->setItemIconSize(I)V

    return-void
.end method

.method public setItemIconSizeRes(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setItemIconSize(I)V

    return-void
.end method

.method public setItemIconTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0, p1}, Lc/d/b/b/h/e;->setIconTintList(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setItemRippleColor(Landroid/content/res/ColorStateList;)V
    .locals 5

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->e:Landroid/content/res/ColorStateList;

    const/4 v1, 0x0

    if-ne v0, p1, :cond_1

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {p1}, Lc/d/b/b/h/e;->getItemBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {p1, v1}, Lc/d/b/b/h/e;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    return-void

    :cond_1
    iput-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->e:Landroid/content/res/ColorStateList;

    if-nez p1, :cond_2

    iget-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {p1, v1}, Lc/d/b/b/h/e;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_2
    const/4 v0, 0x2

    new-array v2, v0, [[I

    new-array v0, v0, [I

    const/4 v3, 0x0

    .line 1
    sget-object v4, Lc/d/b/b/w/a;->i:[I

    aput-object v4, v2, v3

    sget-object v4, Lc/d/b/b/w/a;->e:[I

    invoke-static {p1, v4}, Lc/d/b/b/w/a;->a(Landroid/content/res/ColorStateList;[I)I

    move-result v4

    aput v4, v0, v3

    const/4 v3, 0x1

    sget-object v4, Landroid/util/StateSet;->NOTHING:[I

    aput-object v4, v2, v3

    sget-object v4, Lc/d/b/b/w/a;->a:[I

    invoke-static {p1, v4}, Lc/d/b/b/w/a;->a(Landroid/content/res/ColorStateList;[I)I

    move-result p1

    aput p1, v0, v3

    new-instance p1, Landroid/content/res/ColorStateList;

    invoke-direct {p1, v2, v0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 2
    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    new-instance v2, Landroid/graphics/drawable/RippleDrawable;

    invoke-direct {v2, p1, v1, v1}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0, v2}, Lc/d/b/b/h/e;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    :goto_0
    return-void
.end method

.method public setItemTextAppearanceActive(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0, p1}, Lc/d/b/b/h/e;->setItemTextAppearanceActive(I)V

    return-void
.end method

.method public setItemTextAppearanceInactive(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0, p1}, Lc/d/b/b/h/e;->setItemTextAppearanceInactive(I)V

    return-void
.end method

.method public setItemTextColor(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0, p1}, Lc/d/b/b/h/e;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setLabelVisibilityMode(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Lc/d/b/b/h/e;->getLabelVisibilityMode()I

    move-result v0

    if-eq v0, p1, :cond_0

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0, p1}, Lc/d/b/b/h/e;->setLabelVisibilityMode(I)V

    iget-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->d:Lc/d/b/b/h/f;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lc/d/b/b/h/f;->c0(Z)V

    :cond_0
    return-void
.end method

.method public setOnNavigationItemReselectedListener(Lcom/google/android/material/bottomnavigation/BottomNavigationView$a;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->h:Lcom/google/android/material/bottomnavigation/BottomNavigationView$a;

    return-void
.end method

.method public setOnNavigationItemSelectedListener(Lcom/google/android/material/bottomnavigation/BottomNavigationView$b;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->g:Lcom/google/android/material/bottomnavigation/BottomNavigationView$b;

    return-void
.end method

.method public setSelectedItemId(I)V
    .locals 3

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->b:Lb/b/h/i/g;

    invoke-virtual {v0, p1}, Lb/b/h/i/g;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->b:Lb/b/h/i/g;

    iget-object v1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->d:Lc/d/b/b/h/f;

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, v2}, Lb/b/h/i/g;->s(Landroid/view/MenuItem;Lb/b/h/i/m;I)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_0
    return-void
.end method
