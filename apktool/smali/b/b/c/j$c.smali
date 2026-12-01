.class public Lb/b/c/j$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/b/h/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/b/c/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:Lb/b/h/a$a;

.field public final synthetic b:Lb/b/c/j;


# direct methods
.method public constructor <init>(Lb/b/c/j;Lb/b/h/a$a;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/j$c;->b:Lb/b/c/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lb/b/c/j$c;->a:Lb/b/h/a$a;

    return-void
.end method


# virtual methods
.method public a(Lb/b/h/a;Landroid/view/Menu;)Z
    .locals 2

    iget-object v0, p0, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object v0, v0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    .line 1
    sget-object v1, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Landroid/view/View;->requestApplyInsets()V

    .line 2
    iget-object v0, p0, Lb/b/c/j$c;->a:Lb/b/h/a$a;

    invoke-interface {v0, p1, p2}, Lb/b/h/a$a;->a(Lb/b/h/a;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public b(Lb/b/h/a;)V
    .locals 2

    iget-object v0, p0, Lb/b/c/j$c;->a:Lb/b/h/a$a;

    invoke-interface {v0, p1}, Lb/b/h/a$a;->b(Lb/b/h/a;)V

    iget-object p1, p0, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object v0, p1, Lb/b/c/j;->r:Landroid/widget/PopupWindow;

    if-eqz v0, :cond_0

    iget-object p1, p1, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object v0, v0, Lb/b/c/j;->s:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_0
    iget-object p1, p0, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object v0, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lb/b/c/j;->J()V

    iget-object p1, p0, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object v0, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-static {v0}, Lb/i/j/p;->b(Landroid/view/View;)Lb/i/j/w;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lb/i/j/w;->a(F)Lb/i/j/w;

    iput-object v0, p1, Lb/b/c/j;->t:Lb/i/j/w;

    iget-object p1, p0, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object p1, p1, Lb/b/c/j;->t:Lb/i/j/w;

    new-instance v0, Lb/b/c/j$c$a;

    invoke-direct {v0, p0}, Lb/b/c/j$c$a;-><init>(Lb/b/c/j$c;)V

    .line 1
    iget-object v1, p1, Lb/i/j/w;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    if-eqz v1, :cond_1

    invoke-virtual {p1, v1, v0}, Lb/i/j/w;->e(Landroid/view/View;Lb/i/j/x;)V

    .line 2
    :cond_1
    iget-object p1, p0, Lb/b/c/j$c;->b:Lb/b/c/j;

    iget-object v0, p1, Lb/b/c/j;->i:Lb/b/c/h;

    if-eqz v0, :cond_2

    iget-object p1, p1, Lb/b/c/j;->p:Lb/b/h/a;

    invoke-interface {v0, p1}, Lb/b/c/h;->h(Lb/b/h/a;)V

    :cond_2
    iget-object p1, p0, Lb/b/c/j$c;->b:Lb/b/c/j;

    const/4 v0, 0x0

    iput-object v0, p1, Lb/b/c/j;->p:Lb/b/h/a;

    iget-object p1, p1, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    .line 3
    sget-object v0, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    return-void
.end method

.method public c(Lb/b/h/a;Landroid/view/MenuItem;)Z
    .locals 1

    iget-object v0, p0, Lb/b/c/j$c;->a:Lb/b/h/a$a;

    invoke-interface {v0, p1, p2}, Lb/b/h/a$a;->c(Lb/b/h/a;Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public d(Lb/b/h/a;Landroid/view/Menu;)Z
    .locals 1

    iget-object v0, p0, Lb/b/c/j$c;->a:Lb/b/h/a$a;

    invoke-interface {v0, p1, p2}, Lb/b/h/a$a;->d(Lb/b/h/a;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method
