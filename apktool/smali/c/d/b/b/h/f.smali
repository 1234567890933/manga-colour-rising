.class public Lc/d/b/b/h/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/b/h/i/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/b/b/h/f$a;
    }
.end annotation


# instance fields
.field public b:Lb/b/h/i/g;

.field public c:Lc/d/b/b/h/e;

.field public d:Z

.field public e:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/b/h/f;->d:Z

    return-void
.end method


# virtual methods
.method public Y()I
    .locals 1

    iget v0, p0, Lc/d/b/b/h/f;->e:I

    return v0
.end method

.method public Z(Landroid/content/Context;Lb/b/h/i/g;)V
    .locals 0

    iput-object p2, p0, Lc/d/b/b/h/f;->b:Lb/b/h/i/g;

    iget-object p1, p0, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    .line 1
    iput-object p2, p1, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    return-void
.end method

.method public a0(Landroid/os/Parcelable;)V
    .locals 14

    instance-of v0, p1, Lc/d/b/b/h/f$a;

    if-eqz v0, :cond_a

    iget-object v0, p0, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    check-cast p1, Lc/d/b/b/h/f$a;

    iget v1, p1, Lc/d/b/b/h/f$a;->b:I

    .line 1
    iget-object v2, v0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v2}, Lb/b/h/i/g;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    const/4 v5, 0x1

    if-ge v4, v2, :cond_1

    iget-object v6, v0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v6, v4}, Lb/b/h/i/g;->getItem(I)Landroid/view/MenuItem;

    move-result-object v6

    invoke-interface {v6}, Landroid/view/MenuItem;->getItemId()I

    move-result v7

    if-ne v1, v7, :cond_0

    iput v1, v0, Lc/d/b/b/h/e;->n:I

    iput v4, v0, Lc/d/b/b/h/e;->o:I

    invoke-interface {v6, v5}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    goto :goto_1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 2
    :cond_1
    :goto_1
    iget-object v0, p0, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-object p1, p1, Lc/d/b/b/h/f$a;->c:Lc/d/b/b/t/g;

    .line 3
    new-instance v1, Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v2

    invoke-direct {v1, v2}, Landroid/util/SparseArray;-><init>(I)V

    move v2, v3

    :goto_2
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-ge v2, v4, :cond_9

    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/b/e/a$a;

    if-eqz v6, :cond_8

    .line 4
    new-instance v7, Lc/d/b/b/e/a;

    invoke-direct {v7, v0}, Lc/d/b/b/e/a;-><init>(Landroid/content/Context;)V

    .line 5
    iget v8, v6, Lc/d/b/b/e/a$a;->f:I

    .line 6
    iget-object v9, v7, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 7
    iget v10, v9, Lc/d/b/b/e/a$a;->f:I

    const/4 v11, -0x1

    if-eq v10, v8, :cond_2

    .line 8
    iput v8, v9, Lc/d/b/b/e/a$a;->f:I

    int-to-double v8, v8

    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    sub-double/2addr v8, v12

    const-wide/high16 v12, 0x4024000000000000L    # 10.0

    .line 9
    invoke-static {v12, v13, v8, v9}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v8

    double-to-int v8, v8

    add-int/2addr v8, v11

    iput v8, v7, Lc/d/b/b/e/a;->l:I

    .line 10
    iget-object v8, v7, Lc/d/b/b/e/a;->d:Lc/d/b/b/t/j;

    .line 11
    iput-boolean v5, v8, Lc/d/b/b/t/j;->d:Z

    .line 12
    invoke-virtual {v7}, Lc/d/b/b/e/a;->g()V

    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 13
    :cond_2
    iget v8, v6, Lc/d/b/b/e/a$a;->e:I

    if-eq v8, v11, :cond_3

    .line 14
    invoke-static {v3, v8}, Ljava/lang/Math;->max(II)I

    move-result v8

    iget-object v9, v7, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 15
    iget v10, v9, Lc/d/b/b/e/a$a;->e:I

    if-eq v10, v8, :cond_3

    .line 16
    iput v8, v9, Lc/d/b/b/e/a$a;->e:I

    .line 17
    iget-object v8, v7, Lc/d/b/b/e/a;->d:Lc/d/b/b/t/j;

    .line 18
    iput-boolean v5, v8, Lc/d/b/b/t/j;->d:Z

    .line 19
    invoke-virtual {v7}, Lc/d/b/b/e/a;->g()V

    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 20
    :cond_3
    iget v8, v6, Lc/d/b/b/e/a$a;->b:I

    .line 21
    iget-object v9, v7, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 22
    iput v8, v9, Lc/d/b/b/e/a$a;->b:I

    .line 23
    invoke-static {v8}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v8

    iget-object v9, v7, Lc/d/b/b/e/a;->c:Lc/d/b/b/y/g;

    .line 24
    iget-object v10, v9, Lc/d/b/b/y/g;->b:Lc/d/b/b/y/g$b;

    iget-object v10, v10, Lc/d/b/b/y/g$b;->d:Landroid/content/res/ColorStateList;

    if-eq v10, v8, :cond_4

    .line 25
    invoke-virtual {v9, v8}, Lc/d/b/b/y/g;->q(Landroid/content/res/ColorStateList;)V

    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 26
    :cond_4
    iget v8, v6, Lc/d/b/b/e/a$a;->c:I

    .line 27
    iget-object v9, v7, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 28
    iput v8, v9, Lc/d/b/b/e/a$a;->c:I

    .line 29
    iget-object v9, v7, Lc/d/b/b/e/a;->d:Lc/d/b/b/t/j;

    .line 30
    iget-object v9, v9, Lc/d/b/b/t/j;->a:Landroid/text/TextPaint;

    .line 31
    invoke-virtual {v9}, Landroid/text/TextPaint;->getColor()I

    move-result v9

    if-eq v9, v8, :cond_5

    iget-object v9, v7, Lc/d/b/b/e/a;->d:Lc/d/b/b/t/j;

    .line 32
    iget-object v9, v9, Lc/d/b/b/t/j;->a:Landroid/text/TextPaint;

    .line 33
    invoke-virtual {v9, v8}, Landroid/text/TextPaint;->setColor(I)V

    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 34
    :cond_5
    iget v8, v6, Lc/d/b/b/e/a$a;->j:I

    .line 35
    iget-object v9, v7, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 36
    iget v10, v9, Lc/d/b/b/e/a$a;->j:I

    if-eq v10, v8, :cond_7

    .line 37
    iput v8, v9, Lc/d/b/b/e/a$a;->j:I

    .line 38
    iget-object v8, v7, Lc/d/b/b/e/a;->p:Ljava/lang/ref/WeakReference;

    if-eqz v8, :cond_7

    invoke-virtual {v8}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v8

    if-eqz v8, :cond_7

    iget-object v8, v7, Lc/d/b/b/e/a;->p:Ljava/lang/ref/WeakReference;

    invoke-virtual {v8}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/view/View;

    iget-object v9, v7, Lc/d/b/b/e/a;->q:Ljava/lang/ref/WeakReference;

    if-eqz v9, :cond_6

    invoke-virtual {v9}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/widget/FrameLayout;

    goto :goto_3

    :cond_6
    const/4 v9, 0x0

    :goto_3
    invoke-virtual {v7, v8, v9}, Lc/d/b/b/e/a;->f(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 39
    :cond_7
    iget v8, v6, Lc/d/b/b/e/a$a;->l:I

    .line 40
    iget-object v9, v7, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 41
    iput v8, v9, Lc/d/b/b/e/a$a;->l:I

    .line 42
    invoke-virtual {v7}, Lc/d/b/b/e/a;->g()V

    .line 43
    iget v8, v6, Lc/d/b/b/e/a$a;->m:I

    .line 44
    iget-object v9, v7, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 45
    iput v8, v9, Lc/d/b/b/e/a$a;->m:I

    .line 46
    invoke-virtual {v7}, Lc/d/b/b/e/a;->g()V

    .line 47
    iget-boolean v6, v6, Lc/d/b/b/e/a$a;->k:Z

    .line 48
    invoke-virtual {v7, v6, v3}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    iget-object v8, v7, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 49
    iput-boolean v6, v8, Lc/d/b/b/e/a$a;->k:Z

    .line 50
    invoke-virtual {v1, v4, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_2

    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "BadgeDrawable\'s savedState cannot be null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 51
    :cond_9
    iget-object p1, p0, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    invoke-virtual {p1, v1}, Lc/d/b/b/h/e;->setBadgeDrawables(Landroid/util/SparseArray;)V

    :cond_a
    return-void
.end method

.method public b(Lb/b/h/i/g;Z)V
    .locals 0

    return-void
.end method

.method public b0(Lb/b/h/i/r;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public c0(Z)V
    .locals 6

    iget-boolean v0, p0, Lc/d/b/b/h/f;->d:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    if-eqz p1, :cond_1

    iget-object p1, p0, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    invoke-virtual {p1}, Lc/d/b/b/h/e;->a()V

    goto/16 :goto_2

    :cond_1
    iget-object p1, p0, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    .line 1
    iget-object v0, p1, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    if-eqz v0, :cond_7

    iget-object v1, p1, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-nez v1, :cond_2

    goto/16 :goto_2

    :cond_2
    invoke-virtual {v0}, Lb/b/h/i/g;->size()I

    move-result v0

    iget-object v1, p1, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    array-length v1, v1

    if-eq v0, v1, :cond_3

    invoke-virtual {p1}, Lc/d/b/b/h/e;->a()V

    goto :goto_2

    :cond_3
    iget v1, p1, Lc/d/b/b/h/e;->n:I

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_5

    iget-object v4, p1, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v4, v3}, Lb/b/h/i/g;->getItem(I)Landroid/view/MenuItem;

    move-result-object v4

    invoke-interface {v4}, Landroid/view/MenuItem;->isChecked()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Landroid/view/MenuItem;->getItemId()I

    move-result v4

    iput v4, p1, Lc/d/b/b/h/e;->n:I

    iput v3, p1, Lc/d/b/b/h/e;->o:I

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_5
    iget v3, p1, Lc/d/b/b/h/e;->n:I

    if-eq v1, v3, :cond_6

    iget-object v1, p1, Lc/d/b/b/h/e;->b:Lb/w/n;

    invoke-static {p1, v1}, Lb/w/l;->a(Landroid/view/ViewGroup;Lb/w/h;)V

    :cond_6
    iget v1, p1, Lc/d/b/b/h/e;->l:I

    iget-object v3, p1, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v3}, Lb/b/h/i/g;->l()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-virtual {p1, v1, v3}, Lc/d/b/b/h/e;->d(II)Z

    move-result v1

    move v3, v2

    :goto_1
    if-ge v3, v0, :cond_7

    iget-object v4, p1, Lc/d/b/b/h/e;->z:Lc/d/b/b/h/f;

    const/4 v5, 0x1

    .line 2
    iput-boolean v5, v4, Lc/d/b/b/h/f;->d:Z

    .line 3
    iget-object v4, p1, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    aget-object v4, v4, v3

    iget v5, p1, Lc/d/b/b/h/e;->l:I

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setLabelVisibilityMode(I)V

    iget-object v4, p1, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    aget-object v4, v4, v3

    invoke-virtual {v4, v1}, Lc/d/b/b/h/b;->setShifting(Z)V

    iget-object v4, p1, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    aget-object v4, v4, v3

    iget-object v5, p1, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v5, v3}, Lb/b/h/i/g;->getItem(I)Landroid/view/MenuItem;

    move-result-object v5

    check-cast v5, Lb/b/h/i/i;

    invoke-virtual {v4, v5, v2}, Lc/d/b/b/h/b;->d(Lb/b/h/i/i;I)V

    iget-object v4, p1, Lc/d/b/b/h/e;->z:Lc/d/b/b/h/f;

    .line 4
    iput-boolean v2, v4, Lc/d/b/b/h/f;->d:Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_7
    :goto_2
    return-void
.end method

.method public d0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public e0()Landroid/os/Parcelable;
    .locals 6

    new-instance v0, Lc/d/b/b/h/f$a;

    invoke-direct {v0}, Lc/d/b/b/h/f$a;-><init>()V

    iget-object v1, p0, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    invoke-virtual {v1}, Lc/d/b/b/h/e;->getSelectedItemId()I

    move-result v1

    iput v1, v0, Lc/d/b/b/h/f$a;->b:I

    iget-object v1, p0, Lc/d/b/b/h/f;->c:Lc/d/b/b/h/e;

    invoke-virtual {v1}, Lc/d/b/b/h/e;->getBadgeDrawables()Landroid/util/SparseArray;

    move-result-object v1

    .line 1
    new-instance v2, Lc/d/b/b/t/g;

    invoke-direct {v2}, Lc/d/b/b/t/g;-><init>()V

    const/4 v3, 0x0

    :goto_0
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc/d/b/b/e/a;

    if-eqz v5, :cond_0

    .line 2
    iget-object v5, v5, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 3
    invoke-virtual {v2, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "badgeDrawable cannot be null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 4
    :cond_1
    iput-object v2, v0, Lc/d/b/b/h/f$a;->c:Lc/d/b/b/t/g;

    return-object v0
.end method

.method public f0(Lb/b/h/i/g;Lb/b/h/i/i;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public g0(Lb/b/h/i/g;Lb/b/h/i/i;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method
