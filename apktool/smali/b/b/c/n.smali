.class public Lb/b/c/n;
.super Lb/i/j/y;
.source ""


# instance fields
.field public final synthetic a:Lb/b/c/j;


# direct methods
.method public constructor <init>(Lb/b/c/j;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/n;->a:Lb/b/c/j;

    invoke-direct {p0}, Lb/i/j/y;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lb/b/c/n;->a:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setAlpha(F)V

    iget-object p1, p0, Lb/b/c/n;->a:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->t:Lb/i/j/w;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lb/i/j/w;->d(Lb/i/j/x;)Lb/i/j/w;

    iget-object p1, p0, Lb/b/c/n;->a:Lb/b/c/j;

    iput-object v0, p1, Lb/b/c/j;->t:Lb/i/j/w;

    return-void
.end method

.method public c(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lb/b/c/n;->a:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    iget-object p1, p0, Lb/b/c/n;->a:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    const/16 v0, 0x20

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->sendAccessibilityEvent(I)V

    iget-object p1, p0, Lb/b/c/n;->a:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of p1, p1, Landroid/view/View;

    if-eqz p1, :cond_0

    iget-object p1, p0, Lb/b/c/n;->a:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 1
    sget-object v0, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    :cond_0
    return-void
.end method
