.class public Lb/w/a0$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source ""

# interfaces
.implements Lb/w/h$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/w/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/view/View;

.field public final b:I

.field public final c:Landroid/view/ViewGroup;

.field public final d:Z

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>(Landroid/view/View;IZ)V
    .locals 1

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/w/a0$a;->f:Z

    iput-object p1, p0, Lb/w/a0$a;->a:Landroid/view/View;

    iput p2, p0, Lb/w/a0$a;->b:I

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    iput-object p1, p0, Lb/w/a0$a;->c:Landroid/view/ViewGroup;

    iput-boolean p3, p0, Lb/w/a0$a;->d:Z

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lb/w/a0$a;->g(Z)V

    return-void
.end method


# virtual methods
.method public a(Lb/w/h;)V
    .locals 0

    return-void
.end method

.method public b(Lb/w/h;)V
    .locals 0

    return-void
.end method

.method public c(Lb/w/h;)V
    .locals 0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lb/w/a0$a;->g(Z)V

    return-void
.end method

.method public d(Lb/w/h;)V
    .locals 0

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lb/w/a0$a;->g(Z)V

    return-void
.end method

.method public e(Lb/w/h;)V
    .locals 0

    invoke-virtual {p0}, Lb/w/a0$a;->f()V

    invoke-virtual {p1, p0}, Lb/w/h;->v(Lb/w/h$d;)Lb/w/h;

    return-void
.end method

.method public final f()V
    .locals 3

    iget-boolean v0, p0, Lb/w/a0$a;->f:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/w/a0$a;->a:Landroid/view/View;

    iget v1, p0, Lb/w/a0$a;->b:I

    .line 1
    sget-object v2, Lb/w/s;->a:Lb/w/y;

    invoke-virtual {v2, v0, v1}, Lb/w/y;->f(Landroid/view/View;I)V

    .line 2
    iget-object v0, p0, Lb/w/a0$a;->c:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/ViewGroup;->invalidate()V

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lb/w/a0$a;->g(Z)V

    return-void
.end method

.method public final g(Z)V
    .locals 1

    iget-boolean v0, p0, Lb/w/a0$a;->d:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lb/w/a0$a;->e:Z

    if-eq v0, p1, :cond_0

    iget-object v0, p0, Lb/w/a0$a;->c:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    iput-boolean p1, p0, Lb/w/a0$a;->e:Z

    invoke-static {v0, p1}, Lb/w/r;->a(Landroid/view/ViewGroup;Z)V

    :cond_0
    return-void
.end method

.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/w/a0$a;->f:Z

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    invoke-virtual {p0}, Lb/w/a0$a;->f()V

    return-void
.end method

.method public onAnimationPause(Landroid/animation/Animator;)V
    .locals 2

    iget-boolean p1, p0, Lb/w/a0$a;->f:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Lb/w/a0$a;->a:Landroid/view/View;

    iget v0, p0, Lb/w/a0$a;->b:I

    .line 1
    sget-object v1, Lb/w/s;->a:Lb/w/y;

    invoke-virtual {v1, p1, v0}, Lb/w/y;->f(Landroid/view/View;I)V

    :cond_0
    return-void
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0

    return-void
.end method

.method public onAnimationResume(Landroid/animation/Animator;)V
    .locals 2

    iget-boolean p1, p0, Lb/w/a0$a;->f:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Lb/w/a0$a;->a:Landroid/view/View;

    const/4 v0, 0x0

    .line 1
    sget-object v1, Lb/w/s;->a:Lb/w/y;

    invoke-virtual {v1, p1, v0}, Lb/w/y;->f(Landroid/view/View;I)V

    :cond_0
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    return-void
.end method
