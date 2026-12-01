.class public Lc/d/b/b/h/e;
.super Landroid/view/ViewGroup;
.source ""

# interfaces
.implements Lb/b/h/i/n;


# static fields
.field public static final B:[I

.field public static final C:[I


# instance fields
.field public A:Lb/b/h/i/g;

.field public final b:Lb/w/n;

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:Landroid/view/View$OnClickListener;

.field public final i:Lb/i/i/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/i/i/c<",
            "Lc/d/b/b/h/b;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/view/View$OnTouchListener;",
            ">;"
        }
    .end annotation
.end field

.field public k:Z

.field public l:I

.field public m:[Lc/d/b/b/h/b;

.field public n:I

.field public o:I

.field public p:Landroid/content/res/ColorStateList;

.field public q:I

.field public r:Landroid/content/res/ColorStateList;

.field public final s:Landroid/content/res/ColorStateList;

.field public t:I

.field public u:I

.field public v:Landroid/graphics/drawable/Drawable;

.field public w:I

.field public x:[I

.field public y:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lc/d/b/b/e/a;",
            ">;"
        }
    .end annotation
.end field

.field public z:Lc/d/b/b/h/f;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    const/4 v0, 0x1

    new-array v1, v0, [I

    const v2, 0x10100a0

    const/4 v3, 0x0

    aput v2, v1, v3

    sput-object v1, Lc/d/b/b/h/e;->B:[I

    new-array v0, v0, [I

    const v1, -0x101009e

    aput v1, v0, v3

    sput-object v0, Lc/d/b/b/h/e;->C:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance p1, Lb/i/i/e;

    const/4 v0, 0x5

    invoke-direct {p1, v0}, Lb/i/i/e;-><init>(I)V

    iput-object p1, p0, Lc/d/b/b/h/e;->i:Lb/i/i/c;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1, v0}, Landroid/util/SparseArray;-><init>(I)V

    iput-object p1, p0, Lc/d/b/b/h/e;->j:Landroid/util/SparseArray;

    const/4 p1, 0x0

    iput p1, p0, Lc/d/b/b/h/e;->n:I

    iput p1, p0, Lc/d/b/b/h/e;->o:I

    new-instance v1, Landroid/util/SparseArray;

    invoke-direct {v1, v0}, Landroid/util/SparseArray;-><init>(I)V

    iput-object v1, p0, Lc/d/b/b/h/e;->y:Landroid/util/SparseArray;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f070068

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    iput v2, p0, Lc/d/b/b/h/e;->c:I

    const v2, 0x7f070069

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    iput v2, p0, Lc/d/b/b/h/e;->d:I

    const v2, 0x7f070062

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    iput v2, p0, Lc/d/b/b/h/e;->e:I

    const v2, 0x7f070063

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    iput v2, p0, Lc/d/b/b/h/e;->f:I

    const v2, 0x7f070066

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    iput v1, p0, Lc/d/b/b/h/e;->g:I

    const v1, 0x1010038

    invoke-virtual {p0, v1}, Lc/d/b/b/h/e;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/b/h/e;->s:Landroid/content/res/ColorStateList;

    new-instance v1, Lb/w/a;

    invoke-direct {v1}, Lb/w/a;-><init>()V

    iput-object v1, p0, Lc/d/b/b/h/e;->b:Lb/w/n;

    invoke-virtual {v1, p1}, Lb/w/n;->L(I)Lb/w/n;

    const-wide/16 v2, 0x73

    invoke-virtual {v1, v2, v3}, Lb/w/n;->J(J)Lb/w/n;

    new-instance p1, Lb/n/a/a/b;

    invoke-direct {p1}, Lb/n/a/a/b;-><init>()V

    invoke-virtual {v1, p1}, Lb/w/n;->K(Landroid/animation/TimeInterpolator;)Lb/w/n;

    new-instance p1, Lc/d/b/b/t/k;

    invoke-direct {p1}, Lc/d/b/b/t/k;-><init>()V

    invoke-virtual {v1, p1}, Lb/w/n;->H(Lb/w/h;)Lb/w/n;

    new-instance p1, Lc/d/b/b/h/d;

    invoke-direct {p1, p0}, Lc/d/b/b/h/d;-><init>(Lc/d/b/b/h/e;)V

    iput-object p1, p0, Lc/d/b/b/h/e;->h:Landroid/view/View$OnClickListener;

    new-array p1, v0, [I

    iput-object p1, p0, Lc/d/b/b/h/e;->x:[I

    .line 2
    sget-object p1, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    return-void
.end method

.method private getNewItem()Lc/d/b/b/h/b;
    .locals 2

    iget-object v0, p0, Lc/d/b/b/h/e;->i:Lb/i/i/c;

    invoke-interface {v0}, Lb/i/i/c;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/b/h/b;

    if-nez v0, :cond_0

    new-instance v0, Lc/d/b/b/h/b;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/d/b/b/h/b;-><init>(Landroid/content/Context;)V

    :cond_0
    return-object v0
.end method

.method private setBadgeIfNeeded(Lc/d/b/b/h/b;)V
    .locals 2

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getId()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_1

    return-void

    :cond_1
    iget-object v1, p0, Lc/d/b/b/h/e;->y:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/b/e/a;

    if-eqz v0, :cond_2

    invoke-virtual {p1, v0}, Lc/d/b/b/h/b;->setBadge(Lc/d/b/b/e/a;)V

    :cond_2
    return-void
.end method


# virtual methods
.method public a()V
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_5

    array-length v4, v0

    move v5, v2

    :goto_0
    if-ge v5, v4, :cond_5

    aget-object v6, v0, v5

    if-eqz v6, :cond_4

    iget-object v7, p0, Lc/d/b/b/h/e;->i:Lb/i/i/c;

    invoke-interface {v7, v6}, Lb/i/i/c;->a(Ljava/lang/Object;)Z

    .line 1
    iget-object v7, v6, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    .line 2
    invoke-virtual {v6}, Lc/d/b/b/h/b;->b()Z

    move-result v8

    if-nez v8, :cond_0

    goto :goto_2

    :cond_0
    if-eqz v7, :cond_3

    invoke-virtual {v6, v3}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    invoke-virtual {v6, v3}, Landroid/widget/FrameLayout;->setClipToPadding(Z)V

    iget-object v8, v6, Lc/d/b/b/h/b;->q:Lc/d/b/b/e/a;

    if-nez v8, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    invoke-virtual {v8}, Lc/d/b/b/e/a;->c()Landroid/widget/FrameLayout;

    move-result-object v9

    if-eqz v9, :cond_2

    invoke-virtual {v8}, Lc/d/b/b/e/a;->c()Landroid/widget/FrameLayout;

    move-result-object v7

    invoke-virtual {v7, v1}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v7}, Landroid/view/View;->getOverlay()Landroid/view/ViewOverlay;

    move-result-object v7

    invoke-virtual {v7, v8}, Landroid/view/ViewOverlay;->remove(Landroid/graphics/drawable/Drawable;)V

    .line 4
    :cond_3
    :goto_1
    iput-object v1, v6, Lc/d/b/b/h/b;->q:Lc/d/b/b/e/a;

    :cond_4
    :goto_2
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    .line 5
    :cond_5
    iget-object v0, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v0}, Lb/b/h/i/g;->size()I

    move-result v0

    if-nez v0, :cond_6

    iput v2, p0, Lc/d/b/b/h/e;->n:I

    iput v2, p0, Lc/d/b/b/h/e;->o:I

    iput-object v1, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    return-void

    .line 6
    :cond_6
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    move v1, v2

    :goto_3
    iget-object v4, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v4}, Lb/b/h/i/g;->size()I

    move-result v4

    if-ge v1, v4, :cond_7

    iget-object v4, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v4, v1}, Lb/b/h/i/g;->getItem(I)Landroid/view/MenuItem;

    move-result-object v4

    invoke-interface {v4}, Landroid/view/MenuItem;->getItemId()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_7
    move v1, v2

    :goto_4
    iget-object v4, p0, Lc/d/b/b/h/e;->y:Landroid/util/SparseArray;

    invoke-virtual {v4}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-ge v1, v4, :cond_9

    iget-object v4, p0, Lc/d/b/b/h/e;->y:Landroid/util/SparseArray;

    invoke-virtual {v4, v1}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8

    iget-object v5, p0, Lc/d/b/b/h/e;->y:Landroid/util/SparseArray;

    invoke-virtual {v5, v4}, Landroid/util/SparseArray;->delete(I)V

    :cond_8
    add-int/lit8 v1, v1, 0x1

    goto :goto_4

    .line 7
    :cond_9
    iget-object v0, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v0}, Lb/b/h/i/g;->size()I

    move-result v0

    new-array v0, v0, [Lc/d/b/b/h/b;

    iput-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    iget v0, p0, Lc/d/b/b/h/e;->l:I

    iget-object v1, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v1}, Lb/b/h/i/g;->l()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lc/d/b/b/h/e;->d(II)Z

    move-result v0

    move v1, v2

    :goto_5
    iget-object v4, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v4}, Lb/b/h/i/g;->size()I

    move-result v4

    if-ge v1, v4, :cond_c

    iget-object v4, p0, Lc/d/b/b/h/e;->z:Lc/d/b/b/h/f;

    .line 8
    iput-boolean v3, v4, Lc/d/b/b/h/f;->d:Z

    .line 9
    iget-object v4, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v4, v1}, Lb/b/h/i/g;->getItem(I)Landroid/view/MenuItem;

    move-result-object v4

    invoke-interface {v4, v3}, Landroid/view/MenuItem;->setCheckable(Z)Landroid/view/MenuItem;

    iget-object v4, p0, Lc/d/b/b/h/e;->z:Lc/d/b/b/h/f;

    .line 10
    iput-boolean v2, v4, Lc/d/b/b/h/f;->d:Z

    .line 11
    invoke-direct {p0}, Lc/d/b/b/h/e;->getNewItem()Lc/d/b/b/h/b;

    move-result-object v4

    iget-object v5, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    aput-object v4, v5, v1

    iget-object v5, p0, Lc/d/b/b/h/e;->p:Landroid/content/res/ColorStateList;

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setIconTintList(Landroid/content/res/ColorStateList;)V

    iget v5, p0, Lc/d/b/b/h/e;->q:I

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setIconSize(I)V

    iget-object v5, p0, Lc/d/b/b/h/e;->s:Landroid/content/res/ColorStateList;

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setTextColor(Landroid/content/res/ColorStateList;)V

    iget v5, p0, Lc/d/b/b/h/e;->t:I

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setTextAppearanceInactive(I)V

    iget v5, p0, Lc/d/b/b/h/e;->u:I

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setTextAppearanceActive(I)V

    iget-object v5, p0, Lc/d/b/b/h/e;->r:Landroid/content/res/ColorStateList;

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setTextColor(Landroid/content/res/ColorStateList;)V

    iget-object v5, p0, Lc/d/b/b/h/e;->v:Landroid/graphics/drawable/Drawable;

    if-eqz v5, :cond_a

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_6

    :cond_a
    iget v5, p0, Lc/d/b/b/h/e;->w:I

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setItemBackground(I)V

    :goto_6
    invoke-virtual {v4, v0}, Lc/d/b/b/h/b;->setShifting(Z)V

    iget v5, p0, Lc/d/b/b/h/e;->l:I

    invoke-virtual {v4, v5}, Lc/d/b/b/h/b;->setLabelVisibilityMode(I)V

    iget-object v5, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v5, v1}, Lb/b/h/i/g;->getItem(I)Landroid/view/MenuItem;

    move-result-object v5

    check-cast v5, Lb/b/h/i/i;

    invoke-virtual {v4, v5, v2}, Lc/d/b/b/h/b;->d(Lb/b/h/i/i;I)V

    invoke-virtual {v4, v1}, Lc/d/b/b/h/b;->setItemPosition(I)V

    .line 12
    iget v5, v5, Lb/b/h/i/i;->a:I

    .line 13
    iget-object v6, p0, Lc/d/b/b/h/e;->j:Landroid/util/SparseArray;

    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/view/View$OnTouchListener;

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    iget-object v6, p0, Lc/d/b/b/h/e;->h:Landroid/view/View$OnClickListener;

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget v6, p0, Lc/d/b/b/h/e;->n:I

    if-eqz v6, :cond_b

    if-ne v5, v6, :cond_b

    iput v1, p0, Lc/d/b/b/h/e;->o:I

    :cond_b
    invoke-direct {p0, v4}, Lc/d/b/b/h/e;->setBadgeIfNeeded(Lc/d/b/b/h/b;)V

    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_5

    :cond_c
    iget-object v0, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v0}, Lb/b/h/i/g;->size()I

    move-result v0

    sub-int/2addr v0, v3

    iget v1, p0, Lc/d/b/b/h/e;->o:I

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iput v0, p0, Lc/d/b/b/h/e;->o:I

    iget-object v1, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v1, v0}, Lb/b/h/i/g;->getItem(I)Landroid/view/MenuItem;

    move-result-object v0

    invoke-interface {v0, v3}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    return-void
.end method

.method public b(Lb/b/h/i/g;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    return-void
.end method

.method public c(I)Landroid/content/res/ColorStateList;
    .locals 10

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result p1

    const/4 v1, 0x0

    if-nez p1, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object p1

    iget v3, v0, Landroid/util/TypedValue;->resourceId:I

    .line 1
    sget-object v4, Lb/b/d/a/a;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {p1, v3}, Landroid/content/Context;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v3

    const v4, 0x7f0400c5

    invoke-virtual {v3, v4, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v3

    if-nez v3, :cond_1

    return-object v1

    :cond_1
    iget v0, v0, Landroid/util/TypedValue;->data:I

    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v1

    new-instance v3, Landroid/content/res/ColorStateList;

    const/4 v4, 0x3

    new-array v5, v4, [[I

    sget-object v6, Lc/d/b/b/h/e;->C:[I

    const/4 v7, 0x0

    aput-object v6, v5, v7

    sget-object v8, Lc/d/b/b/h/e;->B:[I

    aput-object v8, v5, v2

    sget-object v8, Landroid/view/ViewGroup;->EMPTY_STATE_SET:[I

    const/4 v9, 0x2

    aput-object v8, v5, v9

    new-array v4, v4, [I

    invoke-virtual {p1, v6, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result p1

    aput p1, v4, v7

    aput v0, v4, v2

    aput v1, v4, v9

    invoke-direct {v3, v5, v4}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    return-object v3
.end method

.method public final d(II)Z
    .locals 3

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-ne p1, v2, :cond_0

    const/4 p1, 0x3

    if-le p2, p1, :cond_1

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    return v0
.end method

.method public getBadgeDrawables()Landroid/util/SparseArray;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/SparseArray<",
            "Lc/d/b/b/e/a;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/b/h/e;->y:Landroid/util/SparseArray;

    return-object v0
.end method

.method public getIconTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/e;->p:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getItemBackground()Landroid/graphics/drawable/Drawable;
    .locals 2

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-eqz v0, :cond_0

    array-length v1, v0

    if-lez v1, :cond_0

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v0, p0, Lc/d/b/b/h/e;->v:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public getItemBackgroundRes()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget v0, p0, Lc/d/b/b/h/e;->w:I

    return v0
.end method

.method public getItemIconSize()I
    .locals 1

    iget v0, p0, Lc/d/b/b/h/e;->q:I

    return v0
.end method

.method public getItemTextAppearanceActive()I
    .locals 1

    iget v0, p0, Lc/d/b/b/h/e;->u:I

    return v0
.end method

.method public getItemTextAppearanceInactive()I
    .locals 1

    iget v0, p0, Lc/d/b/b/h/e;->t:I

    return v0
.end method

.method public getItemTextColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/e;->r:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getLabelVisibilityMode()I
    .locals 1

    iget v0, p0, Lc/d/b/b/h/e;->l:I

    return v0
.end method

.method public getSelectedItemId()I
    .locals 1

    iget v0, p0, Lc/d/b/b/h/e;->n:I

    return v0
.end method

.method public getWindowAnimations()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 3

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    iget-object v0, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {v0}, Lb/b/h/i/g;->l()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {v2, v0, v1, v2}, Lb/i/j/b0/b$b;->a(IIZI)Lb/i/j/b0/b$b;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lb/i/j/b0/b$b;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 4

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p1

    sub-int/2addr p4, p2

    sub-int/2addr p5, p3

    const/4 p2, 0x0

    move p3, p2

    move v0, p3

    :goto_0
    if-ge p3, p1, :cond_2

    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    move-result v2

    const/16 v3, 0x8

    if-ne v2, v3, :cond_0

    goto :goto_2

    .line 1
    :cond_0
    sget-object v2, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_1

    sub-int v2, p4, v0

    .line 2
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v3

    sub-int v3, v2, v3

    invoke-virtual {v1, v3, p2, v2, p5}, Landroid/view/View;->layout(IIII)V

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v2

    add-int/2addr v2, v0

    invoke-virtual {v1, v0, p2, v2, p5}, Landroid/view/View;->layout(IIII)V

    :goto_1
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v1

    add-int/2addr v0, v1

    :goto_2
    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public onMeasure(II)V
    .locals 10

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    iget-object p2, p0, Lc/d/b/b/h/e;->A:Lb/b/h/i/g;

    invoke-virtual {p2}, Lb/b/h/i/g;->l()Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    iget v1, p0, Lc/d/b/b/h/e;->g:I

    const/high16 v2, 0x40000000    # 2.0f

    invoke-static {v1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    iget v3, p0, Lc/d/b/b/h/e;->l:I

    invoke-virtual {p0, v3, p2}, Lc/d/b/b/h/e;->d(II)Z

    move-result v3

    const/16 v4, 0x8

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v3, :cond_6

    iget-boolean v3, p0, Lc/d/b/b/h/e;->k:Z

    if-eqz v3, :cond_6

    iget v3, p0, Lc/d/b/b/h/e;->o:I

    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    iget v7, p0, Lc/d/b/b/h/e;->f:I

    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    move-result v8

    if-eq v8, v4, :cond_0

    iget v8, p0, Lc/d/b/b/h/e;->e:I

    const/high16 v9, -0x80000000

    invoke-static {v8, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v8

    invoke-virtual {v3, v8, v1}, Landroid/view/View;->measure(II)V

    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    move-result v7

    :cond_0
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    move-result v3

    if-eq v3, v4, :cond_1

    move v3, v5

    goto :goto_0

    :cond_1
    move v3, v6

    :goto_0
    sub-int/2addr p2, v3

    iget v3, p0, Lc/d/b/b/h/e;->d:I

    mul-int/2addr v3, p2

    sub-int v3, p1, v3

    iget v8, p0, Lc/d/b/b/h/e;->e:I

    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    move-result v7

    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    move-result v3

    sub-int/2addr p1, v3

    if-nez p2, :cond_2

    move v7, v5

    goto :goto_1

    :cond_2
    move v7, p2

    :goto_1
    div-int v7, p1, v7

    iget v8, p0, Lc/d/b/b/h/e;->c:I

    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    move-result v7

    mul-int/2addr p2, v7

    sub-int/2addr p1, p2

    move p2, v6

    :goto_2
    if-ge p2, v0, :cond_a

    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    move-result v8

    if-eq v8, v4, :cond_4

    iget-object v8, p0, Lc/d/b/b/h/e;->x:[I

    iget v9, p0, Lc/d/b/b/h/e;->o:I

    if-ne p2, v9, :cond_3

    move v9, v3

    goto :goto_3

    :cond_3
    move v9, v7

    :goto_3
    aput v9, v8, p2

    if-lez p1, :cond_5

    aget v9, v8, p2

    add-int/2addr v9, v5

    aput v9, v8, p2

    add-int/lit8 p1, p1, -0x1

    goto :goto_4

    :cond_4
    iget-object v8, p0, Lc/d/b/b/h/e;->x:[I

    aput v6, v8, p2

    :cond_5
    :goto_4
    add-int/lit8 p2, p2, 0x1

    goto :goto_2

    :cond_6
    if-nez p2, :cond_7

    move v3, v5

    goto :goto_5

    :cond_7
    move v3, p2

    :goto_5
    div-int v3, p1, v3

    iget v7, p0, Lc/d/b/b/h/e;->e:I

    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    move-result v3

    mul-int/2addr p2, v3

    sub-int/2addr p1, p2

    move p2, v6

    :goto_6
    if-ge p2, v0, :cond_a

    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    move-result v7

    if-eq v7, v4, :cond_8

    iget-object v7, p0, Lc/d/b/b/h/e;->x:[I

    aput v3, v7, p2

    if-lez p1, :cond_9

    aget v8, v7, p2

    add-int/2addr v8, v5

    aput v8, v7, p2

    add-int/lit8 p1, p1, -0x1

    goto :goto_7

    :cond_8
    iget-object v7, p0, Lc/d/b/b/h/e;->x:[I

    aput v6, v7, p2

    :cond_9
    :goto_7
    add-int/lit8 p2, p2, 0x1

    goto :goto_6

    :cond_a
    move p1, v6

    move p2, p1

    :goto_8
    if-ge p1, v0, :cond_c

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    move-result v5

    if-ne v5, v4, :cond_b

    goto :goto_9

    :cond_b
    iget-object v5, p0, Lc/d/b/b/h/e;->x:[I

    aget v5, v5, p1

    invoke-static {v5, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v5

    invoke-virtual {v3, v5, v1}, Landroid/view/View;->measure(II)V

    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v5

    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    move-result v7

    iput v7, v5, Landroid/view/ViewGroup$LayoutParams;->width:I

    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    move-result v3

    add-int/2addr p2, v3

    :goto_9
    add-int/lit8 p1, p1, 0x1

    goto :goto_8

    :cond_c
    invoke-static {p2, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    invoke-static {p2, p1, v6}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result p1

    iget p2, p0, Lc/d/b/b/h/e;->g:I

    invoke-static {p2, v1, v6}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->setMeasuredDimension(II)V

    return-void
.end method

.method public setBadgeDrawables(Landroid/util/SparseArray;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lc/d/b/b/e/a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lc/d/b/b/h/e;->y:Landroid/util/SparseArray;

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-eqz v0, :cond_0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3}, Landroid/widget/FrameLayout;->getId()I

    move-result v4

    invoke-virtual {p1, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/b/e/a;

    invoke-virtual {v3, v4}, Lc/d/b/b/h/b;->setBadge(Lc/d/b/b/e/a;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public setIconTintList(Landroid/content/res/ColorStateList;)V
    .locals 4

    iput-object p1, p0, Lc/d/b/b/h/e;->p:Landroid/content/res/ColorStateList;

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-eqz v0, :cond_0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3, p1}, Lc/d/b/b/h/b;->setIconTintList(Landroid/content/res/ColorStateList;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public setItemBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    iput-object p1, p0, Lc/d/b/b/h/e;->v:Landroid/graphics/drawable/Drawable;

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-eqz v0, :cond_0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3, p1}, Lc/d/b/b/h/b;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public setItemBackgroundRes(I)V
    .locals 4

    iput p1, p0, Lc/d/b/b/h/e;->w:I

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-eqz v0, :cond_0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3, p1}, Lc/d/b/b/h/b;->setItemBackground(I)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public setItemHorizontalTranslationEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, Lc/d/b/b/h/e;->k:Z

    return-void
.end method

.method public setItemIconSize(I)V
    .locals 4

    iput p1, p0, Lc/d/b/b/h/e;->q:I

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-eqz v0, :cond_0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3, p1}, Lc/d/b/b/h/b;->setIconSize(I)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public setItemTextAppearanceActive(I)V
    .locals 5

    iput p1, p0, Lc/d/b/b/h/e;->u:I

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {v3, p1}, Lc/d/b/b/h/b;->setTextAppearanceActive(I)V

    iget-object v4, p0, Lc/d/b/b/h/e;->r:Landroid/content/res/ColorStateList;

    if-eqz v4, :cond_0

    invoke-virtual {v3, v4}, Lc/d/b/b/h/b;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemTextAppearanceInactive(I)V
    .locals 5

    iput p1, p0, Lc/d/b/b/h/e;->t:I

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {v3, p1}, Lc/d/b/b/h/b;->setTextAppearanceInactive(I)V

    iget-object v4, p0, Lc/d/b/b/h/e;->r:Landroid/content/res/ColorStateList;

    if-eqz v4, :cond_0

    invoke-virtual {v3, v4}, Lc/d/b/b/h/b;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemTextColor(Landroid/content/res/ColorStateList;)V
    .locals 4

    iput-object p1, p0, Lc/d/b/b/h/e;->r:Landroid/content/res/ColorStateList;

    iget-object v0, p0, Lc/d/b/b/h/e;->m:[Lc/d/b/b/h/b;

    if-eqz v0, :cond_0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3, p1}, Lc/d/b/b/h/b;->setTextColor(Landroid/content/res/ColorStateList;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public setLabelVisibilityMode(I)V
    .locals 0

    iput p1, p0, Lc/d/b/b/h/e;->l:I

    return-void
.end method

.method public setPresenter(Lc/d/b/b/h/f;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/h/e;->z:Lc/d/b/b/h/f;

    return-void
.end method
