.class public final Lc/d/b/a/e/a/of;
.super Lc/d/b/a/e/a/uf;
.source ""


# instance fields
.field public c:Ljava/lang/String;

.field public d:Z

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public final k:Ljava/lang/Object;

.field public final l:Lc/d/b/a/e/a/ir;

.field public final m:Landroid/app/Activity;

.field public n:Lc/d/b/a/e/a/ws;

.field public o:Landroid/widget/ImageView;

.field public p:Landroid/widget/LinearLayout;

.field public final q:Lc/d/b/a/e/a/fk0;

.field public r:Landroid/widget/PopupWindow;

.field public s:Landroid/widget/RelativeLayout;

.field public t:Landroid/view/ViewGroup;


# direct methods
.method public static constructor <clinit>()V
    .locals 7

    const-string v0, "top-left"

    const-string v1, "top-right"

    const-string v2, "top-center"

    const-string v3, "center"

    const-string v4, "bottom-left"

    const-string v5, "bottom-right"

    const-string v6, "bottom-center"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x7

    .line 1
    invoke-static {v2, v1}, Lb/v/c;->s0(IZ)Ljava/util/Set;

    move-result-object v1

    invoke-static {v1, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/fk0;)V
    .locals 2

    const-string v0, "resize"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/a/uf;-><init>(Lc/d/b/a/e/a/ir;Ljava/lang/String;)V

    const-string v0, "top-right"

    iput-object v0, p0, Lc/d/b/a/e/a/of;->c:Ljava/lang/String;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/of;->d:Z

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/of;->e:I

    iput v0, p0, Lc/d/b/a/e/a/of;->f:I

    const/4 v1, -0x1

    iput v1, p0, Lc/d/b/a/e/a/of;->g:I

    iput v0, p0, Lc/d/b/a/e/a/of;->h:I

    iput v0, p0, Lc/d/b/a/e/a/of;->i:I

    iput v1, p0, Lc/d/b/a/e/a/of;->j:I

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/of;->k:Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->h()Landroid/app/Activity;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    iput-object p2, p0, Lc/d/b/a/e/a/of;->q:Lc/d/b/a/e/a/fk0;

    return-void
.end method


# virtual methods
.method public final f(Z)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/of;->k:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/of;->r:Landroid/widget/PopupWindow;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroid/widget/PopupWindow;->dismiss()V

    iget-object v1, p0, Lc/d/b/a/e/a/of;->s:Landroid/widget/RelativeLayout;

    iget-object v2, p0, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    check-cast v2, Landroid/view/View;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->removeView(Landroid/view/View;)V

    iget-object v1, p0, Lc/d/b/a/e/a/of;->t:Landroid/view/ViewGroup;

    if-eqz v1, :cond_0

    iget-object v2, p0, Lc/d/b/a/e/a/of;->o:Landroid/widget/ImageView;

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object v1, p0, Lc/d/b/a/e/a/of;->t:Landroid/view/ViewGroup;

    iget-object v2, p0, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    check-cast v2, Landroid/view/View;

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object v1, p0, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    iget-object v2, p0, Lc/d/b/a/e/a/of;->n:Lc/d/b/a/e/a/ws;

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/ir;->a0(Lc/d/b/a/e/a/ws;)V

    :cond_0
    if-eqz p1, :cond_1

    const-string p1, "default"

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/uf;->d(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/of;->q:Lc/d/b/a/e/a/fk0;

    if-eqz p1, :cond_1

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/fk0;->a:Lc/d/b/a/e/a/gk0;

    .line 2
    iget-object p1, p1, Lc/d/b/a/e/a/gk0;->b:Lc/d/b/a/e/a/y50;

    .line 3
    sget-object v1, Lc/d/b/a/e/a/r50;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {p1, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lc/d/b/a/e/a/of;->r:Landroid/widget/PopupWindow;

    iput-object p1, p0, Lc/d/b/a/e/a/of;->s:Landroid/widget/RelativeLayout;

    iput-object p1, p0, Lc/d/b/a/e/a/of;->t:Landroid/view/ViewGroup;

    iput-object p1, p0, Lc/d/b/a/e/a/of;->p:Landroid/widget/LinearLayout;

    :cond_2
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
