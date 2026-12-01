.class public Lb/b/c/j$c$a;
.super Lb/i/j/y;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/b/c/j$c;->b(Lb/b/h/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/b/c/j$c;


# direct methods
.method public constructor <init>(Lb/b/c/j$c;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/j$c$a;->a:Lb/b/c/j$c;

    invoke-direct {p0}, Lb/i/j/y;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lb/b/c/j$c$a;->a:Lb/b/c/j$c;

    iget-object p1, p1, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    iget-object p1, p0, Lb/b/c/j$c$a;->a:Lb/b/c/j$c;

    iget-object p1, p1, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object v0, p1, Lb/b/c/j;->r:Landroid/widget/PopupWindow;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of p1, p1, Landroid/view/View;

    if-eqz p1, :cond_1

    iget-object p1, p0, Lb/b/c/j$c$a;->a:Lb/b/c/j$c;

    iget-object p1, p1, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 1
    sget-object v0, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    .line 2
    :cond_1
    :goto_0
    iget-object p1, p0, Lb/b/c/j$c$a;->a:Lb/b/c/j$c;

    iget-object p1, p1, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroidx/appcompat/widget/ActionBarContextView;->h()V

    iget-object p1, p0, Lb/b/c/j$c$a;->a:Lb/b/c/j$c;

    iget-object p1, p1, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->t:Lb/i/j/w;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lb/i/j/w;->d(Lb/i/j/x;)Lb/i/j/w;

    iget-object p1, p0, Lb/b/c/j$c$a;->a:Lb/b/c/j$c;

    iget-object p1, p1, Lb/b/c/j$c;->b:Lb/b/c/j;

    iput-object v0, p1, Lb/b/c/j;->t:Lb/i/j/w;

    iget-object p1, p1, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    .line 3
    sget-object v0, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    return-void
.end method
