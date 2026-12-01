.class public final Lc/d/b/a/e/a/xr;
.super Landroid/widget/FrameLayout;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ir;


# instance fields
.field public final b:Lc/d/b/a/e/a/ir;

.field public final c:Lc/d/b/a/e/a/jo;

.field public final d:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;)V
    .locals 2

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/xr;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p1, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    new-instance v0, Lc/d/b/a/e/a/jo;

    move-object v1, p1

    check-cast v1, Lc/d/b/a/e/a/bs;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/bs;->b:Lc/d/b/a/e/a/vs;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/vs;->c:Landroid/content/Context;

    .line 3
    invoke-direct {v0, v1, p0, p0}, Lc/d/b/a/e/a/jo;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Lc/d/b/a/e/a/ir;)V

    iput-object v0, p0, Lc/d/b/a/e/a/xr;->c:Lc/d/b/a/e/a/jo;

    check-cast p1, Landroid/view/View;

    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;)Lc/d/b/a/e/a/qq;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/so;->A(Ljava/lang/String;)Lc/d/b/a/e/a/qq;

    move-result-object p1

    return-object p1
.end method

.method public final A0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ir;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ir;->A0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    return-void
.end method

.method public final B()Lc/d/b/a/a/v/a/o;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->B()Lc/d/b/a/a/v/a/o;

    move-result-object v0

    return-object v0
.end method

.method public final B0(Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ir;->B0(Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V

    return-void
.end method

.method public final C()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->C()Z

    move-result v0

    return v0
.end method

.method public final C0(Z)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->C0(Z)V

    return-void
.end method

.method public final D()Lc/d/b/a/e/a/ga2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->D()Lc/d/b/a/e/a/ga2;

    move-result-object v0

    return-object v0
.end method

.method public final D0(ZI)Z
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    return v2

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/w2;->t0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v3, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    return v1

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    iget-object v1, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_2
    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ir;->D0(ZI)Z

    return v2
.end method

.method public final E()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->E()V

    return-void
.end method

.method public final E0(ZILjava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2, p3}, Lc/d/b/a/e/a/ns;->E0(ZILjava/lang/String;)V

    return-void
.end method

.method public final F()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->F()V

    return-void
.end method

.method public final F0()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->F0()Z

    move-result v0

    return v0
.end method

.method public final G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ir;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    return-void
.end method

.method public final G0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object p3, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    const/4 v0, 0x0

    invoke-interface {p3, p1, p2, v0}, Lc/d/b/a/e/a/ir;->G0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final H(Lc/d/b/a/c/a;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->H(Lc/d/b/a/c/a;)V

    return-void
.end method

.method public final H0()V
    .locals 2

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/widget/FrameLayout;->setBackgroundColor(I)V

    iget-object v1, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/ir;->setBackgroundColor(I)V

    return-void
.end method

.method public final I(Lc/d/b/a/e/a/x4;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->I(Lc/d/b/a/e/a/x4;)V

    return-void
.end method

.method public final I0()Lc/d/b/a/c/a;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->I0()Lc/d/b/a/c/a;

    move-result-object v0

    return-object v0
.end method

.method public final J()Landroid/view/View;
    .locals 0

    return-object p0
.end method

.method public final J0(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->J0(I)V

    return-void
.end method

.method public final K(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    const-string v0, "window.inspectorInfo"

    invoke-interface {p1, v0, p2}, Lc/d/b/a/e/a/qa;->K(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final K0(ZJ)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2, p3}, Lc/d/b/a/e/a/so;->K0(ZJ)V

    return-void
.end method

.method public final L()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    return v0
.end method

.method public final L0()Lc/d/b/a/e/a/us;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    check-cast v0, Lc/d/b/a/e/a/bs;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/bs;->n:Lc/d/b/a/e/a/pr;

    return-object v0
.end method

.method public final M()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->M()Z

    move-result v0

    return v0
.end method

.method public final N(Z)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/so;->N(Z)V

    return-void
.end method

.method public final N0(ZI)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ns;->N0(ZI)V

    return-void
.end method

.method public final O()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/so;->O()I

    move-result v0

    return v0
.end method

.method public final P(Lc/d/b/a/e/a/z4;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->P(Lc/d/b/a/e/a/z4;)V

    return-void
.end method

.method public final Q()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/so;->Q()V

    return-void
.end method

.method public final R(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/so;->R(I)V

    return-void
.end method

.method public final S()Landroid/webkit/WebViewClient;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->S()Landroid/webkit/WebViewClient;

    move-result-object v0

    return-object v0
.end method

.method public final T(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->T(I)V

    return-void
.end method

.method public final U(Z)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->U(Z)V

    return-void
.end method

.method public final V(Lc/d/b/a/e/a/sm2;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->V(Lc/d/b/a/e/a/sm2;)V

    return-void
.end method

.method public final W()Lc/d/b/a/a/v/a/o;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->W()Lc/d/b/a/a/v/a/o;

    move-result-object v0

    return-object v0
.end method

.method public final X()Lc/d/b/a/e/a/z4;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->X()Lc/d/b/a/e/a/z4;

    move-result-object v0

    return-object v0
.end method

.method public final Y(Lc/d/b/a/e/a/fl2;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/gl2;->Y(Lc/d/b/a/e/a/fl2;)V

    return-void
.end method

.method public final Z(ZILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2, p3, p4}, Lc/d/b/a/e/a/ns;->Z(ZILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final a()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/a/v/n;->a()V

    return-void
.end method

.method public final a0(Lc/d/b/a/e/a/ws;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->a0(Lc/d/b/a/e/a/ws;)V

    return-void
.end method

.method public final b(Lc/d/b/a/a/v/b/g0;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    move v7, p7

    invoke-interface/range {v0 .. v7}, Lc/d/b/a/e/a/ns;->b(Lc/d/b/a/a/v/b/g0;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public final b0(I)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->c:Lc/d/b/a/e/a/jo;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "setPlayerBackgroundColor must be called from the UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, v0, Lc/d/b/a/e/a/jo;->d:Lc/d/b/a/e/a/io;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/io;->c:Landroid/widget/FrameLayout;

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->setBackgroundColor(I)V

    :cond_0
    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final c0()Landroid/webkit/WebView;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    check-cast v0, Landroid/webkit/WebView;

    return-object v0
.end method

.method public final canGoBack()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->canGoBack()Z

    move-result v0

    return v0
.end method

.method public final d()Lc/d/b/a/e/a/jo;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->c:Lc/d/b/a/e/a/jo;

    return-object v0
.end method

.method public final d0()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/so;->d0()I

    move-result v0

    return v0
.end method

.method public final destroy()V
    .locals 5

    invoke-virtual {p0}, Lc/d/b/a/e/a/xr;->I0()Lc/d/b/a/c/a;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v1, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v2, Lc/d/b/a/e/a/vr;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/vr;-><init>(Lc/d/b/a/c/a;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1
    new-instance v2, Lc/d/b/a/e/a/wr;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/wr;-><init>(Lc/d/b/a/e/a/ir;)V

    .line 2
    sget-object v0, Lc/d/b/a/e/a/w2;->P2:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v3, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-long v3, v0

    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->destroy()V

    return-void
.end method

.method public final e()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/a/v/n;->e()V

    return-void
.end method

.method public final e0()V
    .locals 4

    new-instance v0, Landroid/widget/TextView;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-static {}, Lc/d/b/a/a/v/b/g1;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v1, 0x41700000    # 15.0f

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 v1, 0x5

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, v1, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const v2, -0xbbbbbc

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/high16 v2, 0x41000000    # 8.0f

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v2, 0x31

    const/4 v3, -0x2

    invoke-direct {v1, v3, v3, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {p0, v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0, v0}, Landroid/widget/FrameLayout;->bringChildToFront(Landroid/view/View;)V

    return-void
.end method

.method public final f()Lc/d/b/a/e/a/es;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->f()Lc/d/b/a/e/a/es;

    move-result-object v0

    return-object v0
.end method

.method public final f0()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->f0()Z

    move-result v0

    return v0
.end method

.method public final g(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    check-cast v0, Lc/d/b/a/e/a/bs;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/bs;->Q0(Ljava/lang/String;)V

    return-void
.end method

.method public final g0()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->g0()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method public final goBack()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->goBack()V

    return-void
.end method

.method public final h()Landroid/app/Activity;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->h()Landroid/app/Activity;

    move-result-object v0

    return-object v0
.end method

.method public final h0(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/fa;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void
.end method

.method public final i()Lc/d/b/a/e/a/g3;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/so;->i()Lc/d/b/a/e/a/g3;

    move-result-object v0

    return-object v0
.end method

.method public final i0()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->i0()Z

    move-result v0

    return v0
.end method

.method public final j()Lc/d/b/a/a/v/c;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->j()Lc/d/b/a/a/v/c;

    move-result-object v0

    return-object v0
.end method

.method public final j0()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->j0()V

    return-void
.end method

.method public final k()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/so;->k()V

    return-void
.end method

.method public final k0()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->k0()V

    return-void
.end method

.method public final l()Lc/d/b/a/e/a/h3;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->l()Lc/d/b/a/e/a/h3;

    move-result-object v0

    return-object v0
.end method

.method public final l0()Lc/d/b/a/e/a/sm2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->l0()Lc/d/b/a/e/a/sm2;

    move-result-object v0

    return-object v0
.end method

.method public final loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    iget-object p2, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    const-string p3, "text/html"

    const-string v0, "UTF-8"

    invoke-interface {p2, p1, p3, v0}, Lc/d/b/a/e/a/ir;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    const-string v3, "text/html"

    const-string v4, "UTF-8"

    const/4 v5, 0x0

    move-object v1, p1

    move-object v2, p2

    invoke-interface/range {v0 .. v5}, Lc/d/b/a/e/a/ir;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final loadUrl(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->loadUrl(Ljava/lang/String;)V

    return-void
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/so;->m()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final m0(Ljava/lang/String;Lc/d/b/a/e/a/ma;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/ma<",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ir;",
            ">;>;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ir;->m0(Ljava/lang/String;Lc/d/b/a/e/a/ma;)V

    return-void
.end method

.method public final n()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/so;->n()I

    move-result v0

    return v0
.end method

.method public final n0(Z)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->n0(Z)V

    return-void
.end method

.method public final o()Lc/d/b/a/e/a/tm;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->o()Lc/d/b/a/e/a/tm;

    move-result-object v0

    return-object v0
.end method

.method public final o0(Lc/d/b/a/a/v/a/o;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->o0(Lc/d/b/a/a/v/a/o;)V

    return-void
.end method

.method public final onPause()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->c:Lc/d/b/a/e/a/jo;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onPause must be called from the UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, v0, Lc/d/b/a/e/a/jo;->d:Lc/d/b/a/e/a/io;

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/io;->g:Lc/d/b/a/e/a/ao;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lc/d/b/a/e/a/ao;->k()V

    .line 3
    :cond_1
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->onPause()V

    return-void
.end method

.method public final onResume()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->onResume()V

    return-void
.end method

.method public final p()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/so;->p()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final p0(Z)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->p0(Z)V

    return-void
.end method

.method public final q()Lc/d/b/a/e/a/ws;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v0

    return-object v0
.end method

.method public final q0()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->q0()V

    return-void
.end method

.method public final r()Lc/d/b/a/e/a/zf1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->r()Lc/d/b/a/e/a/zf1;

    move-result-object v0

    return-object v0
.end method

.method public final r0(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/so;->r0(I)V

    return-void
.end method

.method public final s()I
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->R1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->getMeasuredHeight()I

    move-result v0

    return v0

    :cond_0
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getMeasuredHeight()I

    move-result v0

    return v0
.end method

.method public final s0(Z)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->s0(Z)V

    return-void
.end method

.method public final setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public final setOnTouchListener(Landroid/view/View$OnTouchListener;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    return-void
.end method

.method public final setWebChromeClient(Landroid/webkit/WebChromeClient;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    return-void
.end method

.method public final setWebViewClient(Landroid/webkit/WebViewClient;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    return-void
.end method

.method public final t(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    check-cast v0, Lc/d/b/a/e/a/bs;

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/bs;->K(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final t0(Lc/d/b/a/a/v/a/o;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->t0(Lc/d/b/a/a/v/a/o;)V

    return-void
.end method

.method public final u(Ljava/lang/String;Lc/d/b/a/e/a/qq;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ir;->u(Ljava/lang/String;Lc/d/b/a/e/a/qq;)V

    return-void
.end method

.method public final u0()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->c:Lc/d/b/a/e/a/jo;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onDestroy must be called from the UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v1, v0, Lc/d/b/a/e/a/jo;->d:Lc/d/b/a/e/a/io;

    if-eqz v1, :cond_1

    .line 2
    iget-object v2, v1, Lc/d/b/a/e/a/io;->e:Lc/d/b/a/e/a/uo;

    invoke-virtual {v2}, Lc/d/b/a/e/a/uo;->a()V

    iget-object v2, v1, Lc/d/b/a/e/a/io;->g:Lc/d/b/a/e/a/ao;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lc/d/b/a/e/a/ao;->i()V

    :cond_0
    invoke-virtual {v1}, Lc/d/b/a/e/a/io;->d()V

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/jo;->c:Landroid/view/ViewGroup;

    iget-object v2, v0, Lc/d/b/a/e/a/jo;->d:Lc/d/b/a/e/a/io;

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    const/4 v1, 0x0

    iput-object v1, v0, Lc/d/b/a/e/a/jo;->d:Lc/d/b/a/e/a/io;

    .line 4
    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->u0()V

    return-void
.end method

.method public final v()I
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->R1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->getMeasuredWidth()I

    move-result v0

    return v0

    :cond_0
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getMeasuredWidth()I

    move-result v0

    return v0
.end method

.method public final v0()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->v0()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final w(Lc/d/b/a/e/a/es;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->w(Lc/d/b/a/e/a/es;)V

    return-void
.end method

.method public final w0(Z)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->w0(Z)V

    return-void
.end method

.method public final x()Lc/d/b/a/e/a/wf1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->x()Lc/d/b/a/e/a/wf1;

    move-result-object v0

    return-object v0
.end method

.method public final y(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/so;->y(I)V

    return-void
.end method

.method public final y0(Landroid/content/Context;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->y0(Landroid/content/Context;)V

    return-void
.end method

.method public final z()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/tr2;->z()V

    :cond_0
    return-void
.end method

.method public final z0(Lc/d/b/a/a/v/a/f;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/xr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ns;->z0(Lc/d/b/a/a/v/a/f;)V

    return-void
.end method
