.class public final Lc/d/b/a/e/a/fi0;
.super Lc/d/b/a/e/a/x9;
.source ""

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;
.implements Landroid/view/ViewTreeObserver$OnScrollChangedListener;
.implements Lc/d/b/a/e/a/x4;


# instance fields
.field public b:Landroid/view/View;

.field public c:Lc/d/b/a/e/a/a1;

.field public d:Lc/d/b/a/e/a/fe0;

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fe0;Lc/d/b/a/e/a/ke0;)V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/x9;-><init>()V

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->f()Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/fi0;->c:Lc/d/b/a/e/a/a1;

    iput-object p1, p0, Lc/d/b/a/e/a/fi0;->d:Lc/d/b/a/e/a/fe0;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/fi0;->e:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/fi0;->f:Z

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->i()Lc/d/b/a/e/a/ir;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->i()Lc/d/b/a/e/a/ir;

    move-result-object p1

    invoke-interface {p1, p0}, Lc/d/b/a/e/a/ir;->I(Lc/d/b/a/e/a/x4;)V

    :cond_0
    return-void
.end method

.method public static final E3(Lc/d/b/a/e/a/aa;I)V
    .locals 0

    :try_start_0
    invoke-interface {p0, p1}, Lc/d/b/a/e/a/aa;->G(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    const-string p1, "#007 Could not call remote method."

    invoke-static {p1, p0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public final D3(Lc/d/b/a/c/a;Lc/d/b/a/e/a/aa;)V
    .locals 3

    const-string v0, "#008 Must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-boolean v0, p0, Lc/d/b/a/e/a/fi0;->e:Z

    if-eqz v0, :cond_0

    const-string p1, "Instream ad can not be shown after destroy()."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    const/4 p1, 0x2

    invoke-static {p2, p1}, Lc/d/b/a/e/a/fi0;->E3(Lc/d/b/a/e/a/aa;I)V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    if-eqz v0, :cond_3

    iget-object v1, p0, Lc/d/b/a/e/a/fi0;->c:Lc/d/b/a/e/a/a1;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    iget-boolean v0, p0, Lc/d/b/a/e/a/fi0;->f:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    const-string p1, "Instream ad should not be used again."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    invoke-static {p2, v1}, Lc/d/b/a/e/a/fi0;->E3(Lc/d/b/a/e/a/aa;I)V

    return-void

    :cond_2
    iput-boolean v1, p0, Lc/d/b/a/e/a/fi0;->f:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/fi0;->g()V

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    iget-object v0, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, p1, Lc/d/b/a/a/v/u;->A:Lc/d/b/a/e/a/ln;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    invoke-static {v0, p0}, Lc/d/b/a/e/a/ln;->a(Landroid/view/View;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 3
    iget-object p1, p1, Lc/d/b/a/a/v/u;->A:Lc/d/b/a/e/a/ln;

    .line 4
    iget-object p1, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    invoke-static {p1, p0}, Lc/d/b/a/e/a/ln;->b(Landroid/view/View;Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/fi0;->f()V

    :try_start_0
    invoke-interface {p2}, Lc/d/b/a/e/a/aa;->c()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string p2, "#007 Could not call remote method."

    invoke-static {p2, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_3
    :goto_0
    if-nez v0, :cond_4

    const-string p1, "can not get video view."

    goto :goto_1

    :cond_4
    const-string p1, "can not get video controller."

    :goto_1
    const-string v0, "Instream internal error: "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-eqz v1, :cond_5

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_5
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_2
    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    const/4 p1, 0x0

    invoke-static {p2, p1}, Lc/d/b/a/e/a/fi0;->E3(Lc/d/b/a/e/a/aa;I)V

    return-void
.end method

.method public final b()V
    .locals 1

    const-string v0, "#008 Must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/fi0;->g()V

    iget-object v0, p0, Lc/d/b/a/e/a/fi0;->d:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/fe0;->b()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/fi0;->d:Lc/d/b/a/e/a/fe0;

    iput-object v0, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    iput-object v0, p0, Lc/d/b/a/e/a/fi0;->c:Lc/d/b/a/e/a/a1;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/fi0;->e:Z

    return-void
.end method

.method public final f()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/fi0;->d:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    if-eqz v1, :cond_0

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v2

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v3

    iget-object v4, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    invoke-static {v4}, Lc/d/b/a/e/a/fe0;->n(Landroid/view/View;)Z

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/fe0;->m(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Z)V

    :cond_0
    return-void
.end method

.method public final g()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/view/ViewGroup;

    iget-object v1, p0, Lc/d/b/a/e/a/fi0;->b:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_1
    return-void
.end method

.method public final onGlobalLayout()V
    .locals 0

    invoke-virtual {p0}, Lc/d/b/a/e/a/fi0;->f()V

    return-void
.end method

.method public final onScrollChanged()V
    .locals 0

    invoke-virtual {p0}, Lc/d/b/a/e/a/fi0;->f()V

    return-void
.end method
