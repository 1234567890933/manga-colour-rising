.class public Lc/d/b/b/h/b;
.super Landroid/widget/FrameLayout;
.source ""

# interfaces
.implements Lb/b/h/i/n$a;


# static fields
.field public static final r:[I


# instance fields
.field public final b:I

.field public c:F

.field public d:F

.field public e:F

.field public f:I

.field public g:Z

.field public h:Landroid/widget/ImageView;

.field public final i:Landroid/view/ViewGroup;

.field public final j:Landroid/widget/TextView;

.field public final k:Landroid/widget/TextView;

.field public l:I

.field public m:Lb/b/h/i/i;

.field public n:Landroid/content/res/ColorStateList;

.field public o:Landroid/graphics/drawable/Drawable;

.field public p:Landroid/graphics/drawable/Drawable;

.field public q:Lc/d/b/b/e/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [I

    const/4 v1, 0x0

    const v2, 0x10100a0

    aput v2, v0, v1

    sput-object v0, Lc/d/b/b/h/b;->r:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 5

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v1, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v0, -0x1

    iput v0, p0, Lc/d/b/b/h/b;->l:I

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    const v1, 0x7f0d0027

    const/4 v2, 0x1

    invoke-virtual {p1, v1, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    const p1, 0x7f080065

    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->setBackgroundResource(I)V

    const p1, 0x7f07006b

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    iput p1, p0, Lc/d/b/b/h/b;->b:I

    const p1, 0x7f0a010b

    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    iput-object p1, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    const p1, 0x7f0a011f

    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    iput-object p1, p0, Lc/d/b/b/h/b;->i:Landroid/view/ViewGroup;

    const v0, 0x7f0a01d4

    invoke-virtual {p0, v0}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    const v1, 0x7f0a0121

    invoke-virtual {p0, v1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getPaddingBottom()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const v4, 0x7f0a016b

    invoke-virtual {p1, v4, v3}, Landroid/view/ViewGroup;->setTag(ILjava/lang/Object;)V

    .line 2
    sget-object p1, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 p1, 0x2

    invoke-virtual {v0, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    invoke-virtual {v1, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 3
    invoke-virtual {p0, v2}, Landroid/widget/FrameLayout;->setFocusable(Z)V

    invoke-virtual {v0}, Landroid/widget/TextView;->getTextSize()F

    move-result p1

    invoke-virtual {v1}, Landroid/widget/TextView;->getTextSize()F

    move-result v0

    invoke-virtual {p0, p1, v0}, Lc/d/b/b/h/b;->a(FF)V

    iget-object p1, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    if-eqz p1, :cond_0

    new-instance v0, Lc/d/b/b/h/a;

    invoke-direct {v0, p0}, Lc/d/b/b/h/a;-><init>(Lc/d/b/b/h/b;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    :cond_0
    return-void
.end method

.method public static c(Landroid/view/View;II)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    iput p2, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public static e(Landroid/view/View;FFI)V
    .locals 0

    invoke-virtual {p0, p1}, Landroid/view/View;->setScaleX(F)V

    invoke-virtual {p0, p2}, Landroid/view/View;->setScaleY(F)V

    invoke-virtual {p0, p3}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public static f(Landroid/view/View;I)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    invoke-virtual {p0, v0, v1, v2, p1}, Landroid/view/View;->setPadding(IIII)V

    return-void
.end method

.method private getItemVisiblePosition()I
    .locals 6

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    instance-of v5, v4, Lc/d/b/b/h/b;

    if-eqz v5, :cond_0

    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    move-result v4

    if-nez v4, :cond_0

    add-int/lit8 v3, v3, 0x1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v3
.end method


# virtual methods
.method public final a(FF)V
    .locals 2

    sub-float v0, p1, p2

    iput v0, p0, Lc/d/b/b/h/b;->c:F

    const/high16 v0, 0x3f800000    # 1.0f

    mul-float v1, p2, v0

    div-float/2addr v1, p1

    iput v1, p0, Lc/d/b/b/h/b;->d:F

    mul-float/2addr p1, v0

    div-float/2addr p1, p2

    iput p1, p0, Lc/d/b/b/h/b;->e:F

    return-void
.end method

.method public final b()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/b;->q:Lc/d/b/b/e/a;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public d(Lb/b/h/i/i;I)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    invoke-virtual {p1}, Lb/b/h/i/i;->isCheckable()Z

    move-result p2

    invoke-virtual {p0, p2}, Lc/d/b/b/h/b;->setCheckable(Z)V

    invoke-virtual {p1}, Lb/b/h/i/i;->isChecked()Z

    move-result p2

    invoke-virtual {p0, p2}, Lc/d/b/b/h/b;->setChecked(Z)V

    invoke-virtual {p1}, Lb/b/h/i/i;->isEnabled()Z

    move-result p2

    invoke-virtual {p0, p2}, Lc/d/b/b/h/b;->setEnabled(Z)V

    invoke-virtual {p1}, Lb/b/h/i/i;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-virtual {p0, p2}, Lc/d/b/b/h/b;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 1
    iget-object p2, p1, Lb/b/h/i/i;->e:Ljava/lang/CharSequence;

    .line 2
    invoke-virtual {p0, p2}, Lc/d/b/b/h/b;->setTitle(Ljava/lang/CharSequence;)V

    .line 3
    iget p2, p1, Lb/b/h/i/i;->a:I

    .line 4
    invoke-virtual {p0, p2}, Landroid/widget/FrameLayout;->setId(I)V

    .line 5
    iget-object p2, p1, Lb/b/h/i/i;->q:Ljava/lang/CharSequence;

    .line 6
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p2

    if-nez p2, :cond_0

    .line 7
    iget-object p2, p1, Lb/b/h/i/i;->q:Ljava/lang/CharSequence;

    .line 8
    invoke-virtual {p0, p2}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 9
    :cond_0
    iget-object p2, p1, Lb/b/h/i/i;->r:Ljava/lang/CharSequence;

    .line 10
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p2

    if-nez p2, :cond_1

    .line 11
    iget-object p2, p1, Lb/b/h/i/i;->r:Ljava/lang/CharSequence;

    goto :goto_0

    .line 12
    :cond_1
    iget-object p2, p1, Lb/b/h/i/i;->e:Ljava/lang/CharSequence;

    .line 13
    :goto_0
    invoke-static {p0, p2}, Lb/b/a;->c(Landroid/view/View;Ljava/lang/CharSequence;)V

    invoke-virtual {p1}, Lb/b/h/i/i;->isVisible()Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x0

    goto :goto_1

    :cond_2
    const/16 p1, 0x8

    :goto_1
    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    return-void
.end method

.method public getBadge()Lc/d/b/b/e/a;
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/b;->q:Lc/d/b/b/e/a;

    return-object v0
.end method

.method public getItemData()Lb/b/h/i/i;
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    return-object v0
.end method

.method public getItemPosition()I
    .locals 1

    iget v0, p0, Lc/d/b/b/h/b;->l:I

    return v0
.end method

.method public onCreateDrawableState(I)[I
    .locals 1

    add-int/lit8 p1, p1, 0x1

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onCreateDrawableState(I)[I

    move-result-object p1

    iget-object v0, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb/b/h/i/i;->isCheckable()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    invoke-virtual {v0}, Lb/b/h/i/i;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lc/d/b/b/h/b;->r:[I

    invoke-static {p1, v0}, Landroid/widget/FrameLayout;->mergeDrawableStates([I[I)[I

    :cond_0
    return-object p1
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 8

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    iget-object v0, p0, Lc/d/b/b/h/b;->q:Lc/d/b/b/e/a;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    .line 1
    iget-object v2, v0, Lb/b/h/i/i;->e:Ljava/lang/CharSequence;

    .line 2
    iget-object v0, v0, Lb/b/h/i/i;->q:Ljava/lang/CharSequence;

    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    .line 4
    iget-object v2, v0, Lb/b/h/i/i;->q:Ljava/lang/CharSequence;

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lc/d/b/b/h/b;->q:Lc/d/b/b/e/a;

    .line 6
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Lc/d/b/b/e/a;->e()Z

    move-result v3

    if-eqz v3, :cond_4

    iget-object v3, v2, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 7
    iget v3, v3, Lc/d/b/b/e/a$a;->h:I

    if-lez v3, :cond_5

    .line 8
    iget-object v3, v2, Lc/d/b/b/e/a;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/Context;

    if-nez v3, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, Lc/d/b/b/e/a;->d()I

    move-result v4

    iget v5, v2, Lc/d/b/b/e/a;->l:I

    const/4 v6, 0x1

    if-gt v4, v5, :cond_3

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    iget-object v4, v2, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 9
    iget v4, v4, Lc/d/b/b/e/a$a;->h:I

    .line 10
    invoke-virtual {v2}, Lc/d/b/b/e/a;->d()I

    move-result v5

    new-array v6, v6, [Ljava/lang/Object;

    invoke-virtual {v2}, Lc/d/b/b/e/a;->d()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v6, v1

    invoke-virtual {v3, v4, v5, v6}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    goto :goto_0

    :cond_3
    iget-object v2, v2, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 11
    iget v2, v2, Lc/d/b/b/e/a$a;->i:I

    new-array v4, v6, [Ljava/lang/Object;

    .line 12
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    aput-object v5, v4, v1

    invoke-virtual {v3, v2, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    goto :goto_0

    :cond_4
    iget-object v2, v2, Lc/d/b/b/e/a;->i:Lc/d/b/b/e/a$a;

    .line 13
    iget-object v4, v2, Lc/d/b/b/e/a$a;->g:Ljava/lang/CharSequence;

    .line 14
    :cond_5
    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_6
    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {p0}, Lc/d/b/b/h/b;->getItemVisiblePosition()I

    move-result v4

    const/4 v5, 0x1

    const/4 v6, 0x0

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->isSelected()Z

    move-result v7

    invoke-static/range {v2 .. v7}, Lb/i/j/b0/b$c;->a(IIIIZZ)Lb/i/j/b0/b$c;

    move-result-object v0

    .line 15
    iget-object v0, v0, Lb/i/j/b0/b$c;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionItemInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;)V

    .line 16
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->isSelected()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 17
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 18
    sget-object v0, Lb/i/j/b0/b$a;->e:Lb/i/j/b0/b$a;

    .line 19
    iget-object v0, v0, Lb/i/j/b0/b$a;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->removeAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)Z

    .line 20
    :cond_7
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f120063

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 21
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    const-string v1, "AccessibilityNodeInfo.roleDescription"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setBadge(Lc/d/b/b/e/a;)V
    .locals 3

    iput-object p1, p0, Lc/d/b/b/h/b;->q:Lc/d/b/b/e/a;

    iget-object p1, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    if-eqz p1, :cond_2

    .line 1
    invoke-virtual {p0}, Lc/d/b/b/h/b;->b()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_2

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    invoke-virtual {p0, v0}, Landroid/widget/FrameLayout;->setClipToPadding(Z)V

    iget-object v0, p0, Lc/d/b/b/h/b;->q:Lc/d/b/b/e/a;

    const/4 v1, 0x0

    .line 2
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p1, v2}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    invoke-virtual {v0, v2}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    invoke-virtual {v0, p1, v1}, Lc/d/b/b/e/a;->f(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 3
    invoke-virtual {v0}, Lc/d/b/b/e/a;->c()Landroid/widget/FrameLayout;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lc/d/b/b/e/a;->c()Landroid/widget/FrameLayout;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getOverlay()Landroid/view/ViewOverlay;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/ViewOverlay;->add(Landroid/graphics/drawable/Drawable;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public setCheckable(Z)V
    .locals 0

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->refreshDrawableState()V

    return-void
.end method

.method public setChecked(Z)V
    .locals 9

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getWidth()I

    move-result v1

    const/4 v2, 0x2

    div-int/2addr v1, v2

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setPivotX(F)V

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getBaseline()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setPivotY(F)V

    iget-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getWidth()I

    move-result v1

    div-int/2addr v1, v2

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setPivotX(F)V

    iget-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getBaseline()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setPivotY(F)V

    iget v0, p0, Lc/d/b/b/h/b;->f:I

    const/4 v1, -0x1

    const/16 v3, 0x11

    const v4, 0x7f0a016b

    const/16 v5, 0x31

    const/high16 v6, 0x3f800000    # 1.0f

    const/4 v7, 0x4

    const/4 v8, 0x0

    if-eq v0, v1, :cond_5

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    if-eq v0, v2, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v0, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    iget v1, p0, Lc/d/b/b/h/b;->b:I

    invoke-static {v0, v1, v3}, Lc/d/b/b/h/b;->c(Landroid/view/View;II)V

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    goto/16 :goto_3

    :cond_1
    iget-object v0, p0, Lc/d/b/b/h/b;->i:Landroid/view/ViewGroup;

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v0, v1}, Lc/d/b/b/h/b;->f(Landroid/view/View;I)V

    if-eqz p1, :cond_2

    :goto_0
    iget-object v0, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    iget v1, p0, Lc/d/b/b/h/b;->b:I

    int-to-float v1, v1

    iget v2, p0, Lc/d/b/b/h/b;->c:F

    add-float/2addr v1, v2

    float-to-int v1, v1

    invoke-static {v0, v1, v5}, Lc/d/b/b/h/b;->c(Landroid/view/View;II)V

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-static {v0, v6, v6, v8}, Lc/d/b/b/h/b;->e(Landroid/view/View;FFI)V

    iget-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    iget v1, p0, Lc/d/b/b/h/b;->d:F

    invoke-static {v0, v1, v1, v7}, Lc/d/b/b/h/b;->e(Landroid/view/View;FFI)V

    goto :goto_3

    :cond_2
    iget-object v0, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    iget v1, p0, Lc/d/b/b/h/b;->b:I

    invoke-static {v0, v1, v5}, Lc/d/b/b/h/b;->c(Landroid/view/View;II)V

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    iget v1, p0, Lc/d/b/b/h/b;->e:F

    invoke-static {v0, v1, v1, v7}, Lc/d/b/b/h/b;->e(Landroid/view/View;FFI)V

    iget-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-static {v0, v6, v6, v8}, Lc/d/b/b/h/b;->e(Landroid/view/View;FFI)V

    goto :goto_3

    :cond_3
    iget-object v0, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    iget v1, p0, Lc/d/b/b/h/b;->b:I

    if-eqz p1, :cond_4

    :goto_1
    invoke-static {v0, v1, v5}, Lc/d/b/b/h/b;->c(Landroid/view/View;II)V

    iget-object v0, p0, Lc/d/b/b/h/b;->i:Landroid/view/ViewGroup;

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v0, v1}, Lc/d/b/b/h/b;->f(Landroid/view/View;I)V

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {v0, v8}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_2

    :cond_4
    invoke-static {v0, v1, v3}, Lc/d/b/b/h/b;->c(Landroid/view/View;II)V

    iget-object v0, p0, Lc/d/b/b/h/b;->i:Landroid/view/ViewGroup;

    invoke-static {v0, v8}, Lc/d/b/b/h/b;->f(Landroid/view/View;I)V

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setVisibility(I)V

    :goto_2
    iget-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_3

    :cond_5
    iget-boolean v0, p0, Lc/d/b/b/h/b;->g:Z

    if-eqz v0, :cond_6

    iget-object v0, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    iget v1, p0, Lc/d/b/b/h/b;->b:I

    if-eqz p1, :cond_4

    goto :goto_1

    :cond_6
    iget-object v0, p0, Lc/d/b/b/h/b;->i:Landroid/view/ViewGroup;

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v0, v1}, Lc/d/b/b/h/b;->f(Landroid/view/View;I)V

    if-eqz p1, :cond_2

    goto :goto_0

    :goto_3
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->refreshDrawableState()V

    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->setSelected(Z)V

    return-void
.end method

.method public setEnabled(Z)V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setEnabled(Z)V

    iget-object v1, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object v1, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object v1, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setEnabled(Z)V

    const/4 v1, 0x0

    const/16 v2, 0x18

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p1

    const/16 v3, 0x3ea

    if-lt v0, v2, :cond_0

    .line 1
    new-instance v1, Lb/i/j/o;

    invoke-static {p1, v3}, Landroid/view/PointerIcon;->getSystemIcon(Landroid/content/Context;I)Landroid/view/PointerIcon;

    move-result-object p1

    invoke-direct {v1, p1}, Lb/i/j/o;-><init>(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lb/i/j/o;

    invoke-direct {p1, v1}, Lb/i/j/o;-><init>(Ljava/lang/Object;)V

    move-object v1, p1

    .line 2
    :goto_0
    sget-object p1, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    if-lt v0, v2, :cond_2

    .line 3
    iget-object p1, v1, Lb/i/j/o;->a:Ljava/lang/Object;

    .line 4
    check-cast p1, Landroid/view/PointerIcon;

    invoke-virtual {p0, p1}, Landroid/view/View;->setPointerIcon(Landroid/view/PointerIcon;)V

    goto :goto_1

    :cond_1
    sget-object p1, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    if-lt v0, v2, :cond_2

    invoke-virtual {p0, v1}, Landroid/view/View;->setPointerIcon(Landroid/view/PointerIcon;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public setIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/b;->o:Landroid/graphics/drawable/Drawable;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput-object p1, p0, Lc/d/b/b/h/b;->o:Landroid/graphics/drawable/Drawable;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    :goto_0
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/b/h/b;->p:Landroid/graphics/drawable/Drawable;

    iget-object v0, p0, Lc/d/b/b/h/b;->n:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_2

    .line 1
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    :cond_2
    iget-object v0, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setIconSize(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->width:I

    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->height:I

    iget-object p1, p0, Lc/d/b/b/h/b;->h:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public setIconTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    iput-object p1, p0, Lc/d/b/b/h/b;->n:Landroid/content/res/ColorStateList;

    iget-object v0, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/b/h/b;->p:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    .line 1
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    iget-object p1, p0, Lc/d/b/b/h/b;->p:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_0
    return-void
.end method

.method public setItemBackground(I)V
    .locals 2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 1
    sget-object v1, Lb/i/c/a;->a:Ljava/lang/Object;

    invoke-static {v0, p1}, Lb/i/c/a$c;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 2
    :goto_0
    invoke-virtual {p0, p1}, Lc/d/b/b/h/b;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setItemBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 3
    :cond_0
    sget-object v0, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setItemPosition(I)V
    .locals 0

    iput p1, p0, Lc/d/b/b/h/b;->l:I

    return-void
.end method

.method public setLabelVisibilityMode(I)V
    .locals 1

    iget v0, p0, Lc/d/b/b/h/b;->f:I

    if-eq v0, p1, :cond_1

    iput p1, p0, Lc/d/b/b/h/b;->f:I

    iget-object p1, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lb/b/h/i/i;->isChecked()Z

    move-result p1

    invoke-virtual {p0, p1}, Lc/d/b/b/h/b;->setChecked(Z)V

    :cond_1
    return-void
.end method

.method public setShifting(Z)V
    .locals 1

    iget-boolean v0, p0, Lc/d/b/b/h/b;->g:Z

    if-eq v0, p1, :cond_1

    iput-boolean p1, p0, Lc/d/b/b/h/b;->g:Z

    iget-object p1, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lb/b/h/i/i;->isChecked()Z

    move-result p1

    invoke-virtual {p0, p1}, Lc/d/b/b/h/b;->setChecked(Z)V

    :cond_1
    return-void
.end method

.method public setTextAppearanceActive(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    .line 1
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextAppearance(I)V

    .line 2
    iget-object p1, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getTextSize()F

    move-result p1

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getTextSize()F

    move-result v0

    invoke-virtual {p0, p1, v0}, Lc/d/b/b/h/b;->a(FF)V

    return-void
.end method

.method public setTextAppearanceInactive(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    .line 1
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextAppearance(I)V

    .line 2
    iget-object p1, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getTextSize()F

    move-result p1

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getTextSize()F

    move-result v0

    invoke-virtual {p0, p1, v0}, Lc/d/b/b/h/b;->a(FF)V

    return-void
.end method

.method public setTextColor(Landroid/content/res/ColorStateList;)V
    .locals 1

    if-eqz p1, :cond_0

    iget-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_0
    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/b/h/b;->j:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lc/d/b/b/h/b;->k:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lb/b/h/i/i;->q:Ljava/lang/CharSequence;

    .line 2
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v0, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    if-eqz v0, :cond_3

    .line 3
    iget-object v0, v0, Lb/b/h/i/i;->r:Ljava/lang/CharSequence;

    .line 4
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lc/d/b/b/h/b;->m:Lb/b/h/i/i;

    .line 5
    iget-object p1, p1, Lb/b/h/i/i;->r:Ljava/lang/CharSequence;

    .line 6
    :cond_3
    :goto_0
    invoke-static {p0, p1}, Lb/b/a;->c(Landroid/view/View;Ljava/lang/CharSequence;)V

    return-void
.end method
