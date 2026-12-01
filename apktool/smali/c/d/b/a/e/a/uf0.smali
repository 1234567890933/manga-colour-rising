.class public final Lc/d/b/a/e/a/uf0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/hk0;

.field public final b:Lc/d/b/a/e/a/ej0;

.field public final c:Lc/d/b/a/e/a/ux;

.field public final d:Lc/d/b/a/e/a/se0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hk0;Lc/d/b/a/e/a/ej0;Lc/d/b/a/e/a/ux;Lc/d/b/a/e/a/se0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/uf0;->a:Lc/d/b/a/e/a/hk0;

    iput-object p2, p0, Lc/d/b/a/e/a/uf0;->b:Lc/d/b/a/e/a/ej0;

    iput-object p3, p0, Lc/d/b/a/e/a/uf0;->c:Lc/d/b/a/e/a/ux;

    iput-object p4, p0, Lc/d/b/a/e/a/uf0;->d:Lc/d/b/a/e/a/se0;

    return-void
.end method


# virtual methods
.method public final a()Landroid/view/View;
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/uf0;->a:Lc/d/b/a/e/a/hk0;

    invoke-static {}, Lc/d/b/a/e/a/hs2;->t()Lc/d/b/a/e/a/hs2;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, v2}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v0

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v1

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    new-instance v1, Lc/d/b/a/e/a/of0;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/of0;-><init>(Lc/d/b/a/e/a/uf0;)V

    const-string v2, "/sendMessageToSdk"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    new-instance v1, Lc/d/b/a/e/a/pf0;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/pf0;-><init>(Lc/d/b/a/e/a/uf0;)V

    const-string v2, "/adMuted"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    iget-object v1, p0, Lc/d/b/a/e/a/uf0;->b:Lc/d/b/a/e/a/ej0;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    new-instance v3, Lc/d/b/a/e/a/qf0;

    invoke-direct {v3, p0}, Lc/d/b/a/e/a/qf0;-><init>(Lc/d/b/a/e/a/uf0;)V

    .line 1
    new-instance v4, Lc/d/b/a/e/a/dj0;

    const-string v5, "/loadHtml"

    invoke-direct {v4, v1, v2, v5, v3}, Lc/d/b/a/e/a/dj0;-><init>(Lc/d/b/a/e/a/ej0;Ljava/lang/ref/WeakReference;Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-virtual {v1, v5, v4}, Lc/d/b/a/e/a/ej0;->b(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/uf0;->b:Lc/d/b/a/e/a/ej0;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    new-instance v3, Lc/d/b/a/e/a/rf0;

    invoke-direct {v3, p0}, Lc/d/b/a/e/a/rf0;-><init>(Lc/d/b/a/e/a/uf0;)V

    const-string v4, "/showOverlay"

    .line 3
    new-instance v5, Lc/d/b/a/e/a/dj0;

    invoke-direct {v5, v1, v2, v4, v3}, Lc/d/b/a/e/a/dj0;-><init>(Lc/d/b/a/e/a/ej0;Ljava/lang/ref/WeakReference;Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-virtual {v1, v4, v5}, Lc/d/b/a/e/a/ej0;->b(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 4
    iget-object v1, p0, Lc/d/b/a/e/a/uf0;->b:Lc/d/b/a/e/a/ej0;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    new-instance v3, Lc/d/b/a/e/a/sf0;

    invoke-direct {v3, p0}, Lc/d/b/a/e/a/sf0;-><init>(Lc/d/b/a/e/a/uf0;)V

    const-string v4, "/hideOverlay"

    .line 5
    new-instance v5, Lc/d/b/a/e/a/dj0;

    invoke-direct {v5, v1, v2, v4, v3}, Lc/d/b/a/e/a/dj0;-><init>(Lc/d/b/a/e/a/ej0;Ljava/lang/ref/WeakReference;Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-virtual {v1, v4, v5}, Lc/d/b/a/e/a/ej0;->b(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 6
    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v0

    return-object v0
.end method
