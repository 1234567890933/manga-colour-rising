.class public final Lc/d/b/a/a/v/a/t;
.super Landroid/widget/FrameLayout;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final b:Landroid/widget/ImageButton;

.field public final c:Lc/d/b/a/a/v/a/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/a/v/a/s;Lc/d/b/a/a/v/a/b;)V
    .locals 5

    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lc/d/b/a/a/v/a/t;->c:Lc/d/b/a/a/v/a/b;

    invoke-virtual {p0, p0}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance p3, Landroid/widget/ImageButton;

    invoke-direct {p3, p1}, Landroid/widget/ImageButton;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lc/d/b/a/a/v/a/t;->b:Landroid/widget/ImageButton;

    const v0, 0x1080017

    invoke-virtual {p3, v0}, Landroid/widget/ImageButton;->setImageResource(I)V

    const/4 v0, 0x0

    invoke-virtual {p3, v0}, Landroid/widget/ImageButton;->setBackgroundColor(I)V

    invoke-virtual {p3, p0}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 2
    iget v1, p2, Lc/d/b/a/a/v/a/s;->a:I

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    invoke-static {v2, v1}, Lc/d/b/a/e/a/im;->d(Landroid/util/DisplayMetrics;I)I

    move-result v1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    invoke-static {v2, v0}, Lc/d/b/a/e/a/im;->d(Landroid/util/DisplayMetrics;I)I

    move-result v0

    .line 4
    iget v2, p2, Lc/d/b/a/a/v/a/s;->b:I

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    invoke-static {v3, v2}, Lc/d/b/a/e/a/im;->d(Landroid/util/DisplayMetrics;I)I

    move-result v2

    .line 6
    iget v3, p2, Lc/d/b/a/a/v/a/s;->c:I

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v4

    invoke-static {v4, v3}, Lc/d/b/a/e/a/im;->d(Landroid/util/DisplayMetrics;I)I

    move-result v3

    .line 8
    invoke-virtual {p3, v1, v0, v2, v3}, Landroid/widget/ImageButton;->setPadding(IIII)V

    const-string v0, "Interstitial close button"

    invoke-virtual {p3, v0}, Landroid/widget/ImageButton;->setContentDescription(Ljava/lang/CharSequence;)V

    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    iget v1, p2, Lc/d/b/a/a/v/a/s;->d:I

    iget v2, p2, Lc/d/b/a/a/v/a/s;->a:I

    iget v3, p2, Lc/d/b/a/a/v/a/s;->b:I

    add-int/2addr v1, v2

    add-int/2addr v1, v3

    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    invoke-static {v2, v1}, Lc/d/b/a/e/a/im;->d(Landroid/util/DisplayMetrics;I)I

    move-result v1

    .line 10
    iget v2, p2, Lc/d/b/a/a/v/a/s;->d:I

    iget p2, p2, Lc/d/b/a/a/v/a/s;->c:I

    add-int/2addr v2, p2

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    invoke-static {p1, v2}, Lc/d/b/a/e/a/im;->d(Landroid/util/DisplayMetrics;I)I

    move-result p1

    const/16 p2, 0x11

    .line 12
    invoke-direct {v0, v1, p1, p2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {p0, p3, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    iget-object p1, p0, Lc/d/b/a/a/v/a/t;->c:Lc/d/b/a/a/v/a/b;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lc/d/b/a/a/v/a/b;->e()V

    :cond_0
    return-void
.end method
