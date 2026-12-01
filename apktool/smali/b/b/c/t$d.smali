.class public Lb/b/c/t$d;
.super Lb/b/h/a;
.source ""

# interfaces
.implements Lb/b/h/i/g$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/b/c/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final d:Landroid/content/Context;

.field public final e:Lb/b/h/i/g;

.field public f:Lb/b/h/a$a;

.field public g:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Lb/b/c/t;


# direct methods
.method public constructor <init>(Lb/b/c/t;Landroid/content/Context;Lb/b/h/a$a;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    invoke-direct {p0}, Lb/b/h/a;-><init>()V

    iput-object p2, p0, Lb/b/c/t$d;->d:Landroid/content/Context;

    iput-object p3, p0, Lb/b/c/t$d;->f:Lb/b/h/a$a;

    new-instance p1, Lb/b/h/i/g;

    invoke-direct {p1, p2}, Lb/b/h/i/g;-><init>(Landroid/content/Context;)V

    const/4 p2, 0x1

    .line 1
    iput p2, p1, Lb/b/h/i/g;->l:I

    .line 2
    iput-object p1, p0, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    .line 3
    iput-object p0, p1, Lb/b/h/i/g;->e:Lb/b/h/i/g$a;

    return-void
.end method


# virtual methods
.method public a(Lb/b/h/i/g;Landroid/view/MenuItem;)Z
    .locals 0

    iget-object p1, p0, Lb/b/c/t$d;->f:Lb/b/h/a$a;

    if-eqz p1, :cond_0

    invoke-interface {p1, p0, p2}, Lb/b/h/a$a;->c(Lb/b/h/a;Landroid/view/MenuItem;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public b(Lb/b/h/i/g;)V
    .locals 0

    iget-object p1, p0, Lb/b/c/t$d;->f:Lb/b/h/a$a;

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lb/b/c/t$d;->i()V

    iget-object p1, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object p1, p1, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    .line 1
    iget-object p1, p1, Lb/b/i/a;->e:Lb/b/i/c;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lb/b/i/c;->g()Z

    :cond_1
    return-void
.end method

.method public c()V
    .locals 3

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v1, v0, Lb/b/c/t;->i:Lb/b/c/t$d;

    if-eq v1, p0, :cond_0

    return-void

    :cond_0
    iget-boolean v1, v0, Lb/b/c/t;->q:Z

    const/4 v2, 0x0

    xor-int/lit8 v1, v1, 0x1

    if-nez v1, :cond_1

    iput-object p0, v0, Lb/b/c/t;->j:Lb/b/h/a;

    iget-object v1, p0, Lb/b/c/t$d;->f:Lb/b/h/a$a;

    iput-object v1, v0, Lb/b/c/t;->k:Lb/b/h/a$a;

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lb/b/c/t$d;->f:Lb/b/h/a$a;

    invoke-interface {v0, p0}, Lb/b/h/a$a;->b(Lb/b/h/a;)V

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, Lb/b/c/t$d;->f:Lb/b/h/a$a;

    iget-object v1, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    invoke-virtual {v1, v2}, Lb/b/c/t;->d(Z)V

    iget-object v1, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v1, v1, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    .line 1
    iget-object v2, v1, Landroidx/appcompat/widget/ActionBarContextView;->l:Landroid/view/View;

    if-nez v2, :cond_2

    invoke-virtual {v1}, Landroidx/appcompat/widget/ActionBarContextView;->h()V

    .line 2
    :cond_2
    iget-object v1, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v1, v1, Lb/b/c/t;->e:Lb/b/i/f0;

    invoke-interface {v1}, Lb/b/i/f0;->k()Landroid/view/ViewGroup;

    move-result-object v1

    const/16 v2, 0x20

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->sendAccessibilityEvent(I)V

    iget-object v1, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v2, v1, Lb/b/c/t;->c:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    iget-boolean v1, v1, Lb/b/c/t;->v:Z

    invoke-virtual {v2, v1}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHideOnContentScrollEnabled(Z)V

    iget-object v1, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iput-object v0, v1, Lb/b/c/t;->i:Lb/b/c/t$d;

    return-void
.end method

.method public d()Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->g:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public e()Landroid/view/Menu;
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    return-object v0
.end method

.method public f()Landroid/view/MenuInflater;
    .locals 2

    new-instance v0, Lb/b/h/f;

    iget-object v1, p0, Lb/b/c/t$d;->d:Landroid/content/Context;

    invoke-direct {v0, v1}, Lb/b/h/f;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method public g()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->getSubtitle()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public h()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public i()V
    .locals 2

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->i:Lb/b/c/t$d;

    if-eq v0, p0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    invoke-virtual {v0}, Lb/b/h/i/g;->A()V

    :try_start_0
    iget-object v0, p0, Lb/b/c/t$d;->f:Lb/b/h/a$a;

    iget-object v1, p0, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    invoke-interface {v0, p0, v1}, Lb/b/h/a$a;->a(Lb/b/h/a;Landroid/view/Menu;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    invoke-virtual {v0}, Lb/b/h/i/g;->z()V

    return-void

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    invoke-virtual {v1}, Lb/b/h/i/g;->z()V

    throw v0
.end method

.method public j()Z
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    .line 1
    iget-boolean v0, v0, Landroidx/appcompat/widget/ActionBarContextView;->t:Z

    return v0
.end method

.method public k(Landroid/view/View;)V
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setCustomView(Landroid/view/View;)V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lb/b/c/t$d;->g:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public l(I)V
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 1
    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setSubtitle(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public m(Ljava/lang/CharSequence;)V
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setSubtitle(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public n(I)V
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 1
    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setTitle(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public o(Ljava/lang/CharSequence;)V
    .locals 1

    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setTitle(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public p(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lb/b/h/a;->c:Z

    .line 2
    iget-object v0, p0, Lb/b/c/t$d;->h:Lb/b/c/t;

    iget-object v0, v0, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setTitleOptional(Z)V

    return-void
.end method
