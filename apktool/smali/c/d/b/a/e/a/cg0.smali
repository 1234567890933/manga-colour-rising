.class public final Lc/d/b/a/e/a/cg0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/hk0;

.field public final b:Lc/d/b/a/e/a/ej0;

.field public c:Landroid/view/ViewTreeObserver$OnScrollChangedListener;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hk0;Lc/d/b/a/e/a/ej0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/cg0;->a:Lc/d/b/a/e/a/hk0;

    iput-object p2, p0, Lc/d/b/a/e/a/cg0;->b:Lc/d/b/a/e/a/ej0;

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/e/a/cg0;->c:Landroid/view/ViewTreeObserver$OnScrollChangedListener;

    return-void
.end method

.method public static final b(Landroid/content/Context;Ljava/lang/String;I)I
    .locals 0

    :try_start_0
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1
    :catch_0
    sget-object p1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p1, p1, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    invoke-static {p0, p2}, Lc/d/b/a/e/a/im;->d(Landroid/util/DisplayMetrics;I)I

    move-result p0

    return p0
.end method


# virtual methods
.method public final a(Landroid/view/View;Landroid/view/WindowManager;)Landroid/view/View;
    .locals 9

    iget-object v0, p0, Lc/d/b/a/e/a/cg0;->a:Lc/d/b/a/e/a/hk0;

    invoke-static {}, Lc/d/b/a/e/a/hs2;->t()Lc/d/b/a/e/a/hs2;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, v2}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v0

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v1

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v1

    const-string v2, "policy_validator"

    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    new-instance v1, Lc/d/b/a/e/a/wf0;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/wf0;-><init>(Lc/d/b/a/e/a/cg0;)V

    const-string v2, "/sendMessageToSdk"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    new-instance v1, Lc/d/b/a/e/a/xf0;

    invoke-direct {v1, p0, p2, p1}, Lc/d/b/a/e/a/xf0;-><init>(Lc/d/b/a/e/a/cg0;Landroid/view/WindowManager;Landroid/view/View;)V

    const-string v2, "/hideValidatorOverlay"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    new-instance v1, Lc/d/b/a/e/a/p8;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v3, v1

    invoke-direct/range {v3 .. v8}, Lc/d/b/a/e/a/p8;-><init>(Lc/d/b/a/a/v/d;Lc/d/b/a/e/a/of;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;)V

    const-string v2, "/open"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    iget-object v1, p0, Lc/d/b/a/e/a/cg0;->b:Lc/d/b/a/e/a/ej0;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    new-instance v3, Lc/d/b/a/e/a/yf0;

    invoke-direct {v3, p0, p1, p2}, Lc/d/b/a/e/a/yf0;-><init>(Lc/d/b/a/e/a/cg0;Landroid/view/View;Landroid/view/WindowManager;)V

    .line 1
    new-instance p1, Lc/d/b/a/e/a/dj0;

    const-string p2, "/loadNativeAdPolicyViolations"

    invoke-direct {p1, v1, v2, p2, v3}, Lc/d/b/a/e/a/dj0;-><init>(Lc/d/b/a/e/a/ej0;Ljava/lang/ref/WeakReference;Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-virtual {v1, p2, p1}, Lc/d/b/a/e/a/ej0;->b(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 2
    iget-object p1, p0, Lc/d/b/a/e/a/cg0;->b:Lc/d/b/a/e/a/ej0;

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sget-object v1, Lc/d/b/a/e/a/zf0;->a:Lc/d/b/a/e/a/f8;

    .line 3
    new-instance v2, Lc/d/b/a/e/a/dj0;

    const-string v3, "/showValidatorOverlay"

    invoke-direct {v2, p1, p2, v3, v1}, Lc/d/b/a/e/a/dj0;-><init>(Lc/d/b/a/e/a/ej0;Ljava/lang/ref/WeakReference;Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-virtual {p1, v3, v2}, Lc/d/b/a/e/a/ej0;->b(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 4
    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object p1

    return-object p1
.end method
