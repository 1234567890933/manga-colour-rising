.class public Lc/d/b/a/a/v/a/o;
.super Lc/d/b/a/e/a/ng;
.source ""

# interfaces
.implements Lc/d/b/a/a/v/a/b;


# static fields
.field public static final y:I


# instance fields
.field public final c:Landroid/app/Activity;

.field public d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

.field public e:Lc/d/b/a/e/a/ir;

.field public f:Lc/d/b/a/a/v/a/l;

.field public g:Lc/d/b/a/a/v/a/t;

.field public h:Z

.field public i:Landroid/widget/FrameLayout;

.field public j:Landroid/webkit/WebChromeClient$CustomViewCallback;

.field public k:Z

.field public l:Z

.field public m:Lc/d/b/a/a/v/a/k;

.field public n:Z

.field public final o:Ljava/lang/Object;

.field public final p:Ljava/lang/Object;

.field public q:Ljava/lang/Runnable;

.field public r:Ljava/lang/Runnable;

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0, v0, v0, v0}, Landroid/graphics/Color;->argb(IIII)I

    move-result v0

    sput v0, Lc/d/b/a/a/v/a/o;->y:I

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 3

    invoke-direct {p0}, Lc/d/b/a/e/a/ng;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->h:Z

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->k:Z

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->l:Z

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->n:Z

    const/4 v1, 0x1

    iput v1, p0, Lc/d/b/a/a/v/a/o;->x:I

    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, p0, Lc/d/b/a/a/v/a/o;->o:Ljava/lang/Object;

    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, p0, Lc/d/b/a/a/v/a/o;->p:Ljava/lang/Object;

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->u:Z

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->v:Z

    iput-boolean v1, p0, Lc/d/b/a/a/v/a/o;->w:Z

    iput-object p1, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public final D3()V
    .locals 6

    iget-boolean v0, p0, Lc/d/b/a/a/v/a/o;->v:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->v:Z

    sget-object v0, Lc/d/b/a/e/a/w2;->D2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->p:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v2, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->C()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-boolean v2, p0, Lc/d/b/a/a/v/a/o;->s:Z

    if-nez v2, :cond_1

    new-instance v2, Lc/d/b/a/a/v/a/i;

    invoke-direct {v2, p0}, Lc/d/b/a/a/v/a/i;-><init>(Lc/d/b/a/a/v/a/o;)V

    iput-object v2, p0, Lc/d/b/a/a/v/a/o;->r:Ljava/lang/Runnable;

    sget-object v3, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    sget-object v4, Lc/d/b/a/e/a/w2;->D0:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-virtual {v3, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lc/d/b/a/a/v/a/o;->E3()V

    :goto_0
    monitor-exit v0

    goto :goto_1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_2
    invoke-virtual {p0}, Lc/d/b/a/a/v/a/o;->E3()V

    :goto_1
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v0, :cond_3

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz v0, :cond_3

    iget v1, p0, Lc/d/b/a/a/v/a/o;->x:I

    invoke-interface {v0, v1}, Lc/d/b/a/a/v/a/r;->f3(I)V

    :cond_3
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v0, :cond_4

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->I0()Lc/d/b/a/c/a;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v1, v1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v1

    if-eqz v0, :cond_4

    if-eqz v1, :cond_4

    .line 5
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 6
    invoke-interface {v2, v0, v1}, Lc/d/b/a/e/a/ig;->g0(Lc/d/b/a/c/a;Landroid/view/View;)V

    :cond_4
    return-void
.end method

.method public final E3()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->removeView(Landroid/view/View;)V

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->f:Lc/d/b/a/a/v/a/l;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v2, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    iget-object v0, v0, Lc/d/b/a/a/v/a/l;->d:Landroid/content/Context;

    invoke-interface {v2, v0}, Lc/d/b/a/e/a/ir;->y0(Landroid/content/Context;)V

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/ir;->C0(Z)V

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->f:Lc/d/b/a/a/v/a/l;

    iget-object v0, v0, Lc/d/b/a/a/v/a/l;->c:Landroid/view/ViewGroup;

    iget-object v2, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/a/v/a/o;->f:Lc/d/b/a/a/v/a/l;

    iget v4, v3, Lc/d/b/a/a/v/a/l;->a:I

    iget-object v3, v3, Lc/d/b/a/a/v/a/l;->b:Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v0, v2, v4, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    iput-object v1, p0, Lc/d/b/a/a/v/a/o;->f:Lc/d/b/a/a/v/a/l;

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    iget-object v2, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v2}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/ir;->y0(Landroid/content/Context;)V

    :cond_2
    :goto_0
    iput-object v1, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    return-void
.end method

.method public final F3()V
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/w2;->D2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->p:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-boolean v1, p0, Lc/d/b/a/a/v/a/o;->s:Z

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->r:Ljava/lang/Runnable;

    if-eqz v1, :cond_0

    sget-object v2, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->r:Ljava/lang/Runnable;

    invoke-virtual {v2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_1
    iput-boolean v1, p0, Lc/d/b/a/a/v/a/o;->s:Z

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->q:Ljava/lang/Runnable;

    if-eqz v1, :cond_2

    sget-object v2, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->q:Ljava/lang/Runnable;

    invoke-virtual {v2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    monitor-exit v0

    return-void

    :catchall_1
    move-exception v1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw v1
.end method

.method public final G3(Landroid/content/res/Configuration;)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->p:Lc/d/b/a/a/v/l;

    if-eqz v0, :cond_0

    iget-boolean v0, v0, Lc/d/b/a/a/v/l;->c:Z

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    .line 1
    :goto_0
    sget-object v3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v3, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 2
    iget-object v4, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v3, v4, p1}, Lc/d/b/a/a/v/b/d;->o(Landroid/app/Activity;Landroid/content/res/Configuration;)Z

    move-result p1

    iget-boolean v3, p0, Lc/d/b/a/a/v/a/o;->l:Z

    if-eqz v3, :cond_1

    if-eqz v0, :cond_2

    :cond_1
    if-nez p1, :cond_2

    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz p1, :cond_3

    iget-object p1, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->p:Lc/d/b/a/a/v/l;

    if-eqz p1, :cond_3

    iget-boolean p1, p1, Lc/d/b/a/a/v/l;->h:Z

    if-eqz p1, :cond_3

    move v2, v1

    goto :goto_1

    :cond_2
    move v1, v2

    :cond_3
    :goto_1
    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    sget-object v0, Lc/d/b/a/e/a/w2;->G0:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v3, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    if-eqz v1, :cond_5

    if-eqz v2, :cond_4

    const/16 v0, 0x1706

    goto :goto_2

    :cond_4
    const/16 v0, 0x1504

    goto :goto_2

    :cond_5
    const/16 v0, 0x100

    :goto_2
    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    return-void

    :cond_6
    const/16 v0, 0x400

    const/16 v3, 0x800

    if-eqz v1, :cond_8

    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    invoke-virtual {p1, v3}, Landroid/view/Window;->clearFlags(I)V

    if-eqz v2, :cond_7

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    const/16 v0, 0x1002

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_7
    return-void

    :cond_8
    invoke-virtual {p1, v3}, Landroid/view/Window;->addFlags(I)V

    invoke-virtual {p1, v0}, Landroid/view/Window;->clearFlags(I)V

    return-void
.end method

.method public final H(Lc/d/b/a/c/a;)V
    .locals 0

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/res/Configuration;

    invoke-virtual {p0, p1}, Lc/d/b/a/a/v/a/o;->G3(Landroid/content/res/Configuration;)V

    return-void
.end method

.method public final H3(Z)V
    .locals 5

    sget-object v0, Lc/d/b/a/e/a/w2;->H2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    new-instance v1, Lc/d/b/a/a/v/a/s;

    invoke-direct {v1}, Lc/d/b/a/a/v/a/s;-><init>()V

    const/16 v2, 0x32

    iput v2, v1, Lc/d/b/a/a/v/a/s;->d:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v3, p1, :cond_0

    move v4, v2

    goto :goto_0

    :cond_0
    move v4, v0

    :goto_0
    iput v4, v1, Lc/d/b/a/a/v/a/s;->a:I

    if-eq v3, p1, :cond_1

    move v2, v0

    :cond_1
    iput v2, v1, Lc/d/b/a/a/v/a/s;->b:I

    iput v0, v1, Lc/d/b/a/a/v/a/s;->c:I

    new-instance v0, Lc/d/b/a/a/v/a/t;

    iget-object v2, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-direct {v0, v2, v1, p0}, Lc/d/b/a/a/v/a/t;-><init>(Landroid/content/Context;Lc/d/b/a/a/v/a/s;Lc/d/b/a/a/v/a/b;)V

    iput-object v0, p0, Lc/d/b/a/a/v/a/o;->g:Lc/d/b/a/a/v/a/t;

    new-instance v0, Landroid/widget/RelativeLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v1, 0xa

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    if-eq v3, p1, :cond_2

    const/16 v1, 0x9

    goto :goto_1

    :cond_2
    const/16 v1, 0xb

    :goto_1
    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-boolean v1, v1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->h:Z

    invoke-virtual {p0, p1, v1}, Lc/d/b/a/a/v/a/o;->I3(ZZ)V

    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->g:Lc/d/b/a/a/v/a/t;

    invoke-virtual {p1, v1, v0}, Landroid/widget/RelativeLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public final I3(ZZ)V
    .locals 8

    sget-object v0, Lc/d/b/a/e/a/w2;->E0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->p:Lc/d/b/a/a/v/l;

    if-eqz v0, :cond_0

    iget-boolean v0, v0, Lc/d/b/a/a/v/l;->i:Z

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    sget-object v4, Lc/d/b/a/e/a/w2;->F0:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v1, :cond_1

    iget-object v1, v1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->p:Lc/d/b/a/a/v/l;

    if-eqz v1, :cond_1

    iget-boolean v1, v1, Lc/d/b/a/a/v/l;->j:Z

    if-eqz v1, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    move v1, v3

    :goto_1
    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    if-eqz v0, :cond_2

    if-nez v1, :cond_2

    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    const-string v4, "useCustomClose"

    const-string v5, "Custom close has been disabled for interstitial ads in this ad slot."

    .line 5
    :try_start_0
    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    const-string v7, "message"

    invoke-virtual {v6, v7, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v5

    const-string v6, "action"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v4

    if-eqz p1, :cond_2

    const-string v5, "onError"

    invoke-interface {p1, v5, v4}, Lc/d/b/a/e/a/fa;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    const-string v4, "Error occurred while dispatching error event."

    invoke-static {v4, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    :cond_2
    :goto_2
    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->g:Lc/d/b/a/a/v/a/t;

    if-eqz p1, :cond_6

    if-nez v1, :cond_4

    if-eqz p2, :cond_3

    if-nez v0, :cond_3

    goto :goto_3

    :cond_3
    move v2, v3

    .line 7
    :cond_4
    :goto_3
    iget-object p1, p1, Lc/d/b/a/a/v/a/t;->b:Landroid/widget/ImageButton;

    if-eqz v2, :cond_5

    const/16 v3, 0x8

    :cond_5
    invoke-virtual {p1, v3}, Landroid/widget/ImageButton;->setVisibility(I)V

    :cond_6
    return-void
.end method

.method public final J3(I)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    sget-object v1, Lc/d/b/a/e/a/w2;->x3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-lt v0, v1, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    sget-object v1, Lc/d/b/a/e/a/w2;->y3:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-gt v0, v1, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    sget-object v1, Lc/d/b/a/e/a/w2;->z3:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-lt v0, v1, :cond_1

    sget-object v1, Lc/d/b/a/e/a/w2;->A3:Lc/d/b/a/e/a/o2;

    .line 7
    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-le v0, v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 9
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    const-string v1, "AdOverlay.setRequestedOrientation"

    .line 10
    invoke-virtual {v0, p1, v1}, Lc/d/b/a/e/a/am;->d(Ljava/lang/Throwable;Ljava/lang/String;)V

    return-void
.end method

.method public final K3(Z)V
    .locals 26

    move-object/from16 v9, p0

    iget-boolean v0, v9, Lc/d/b/a/a/v/a/o;->t:Z

    const/4 v1, 0x1

    if-nez v0, :cond_0

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0, v1}, Landroid/app/Activity;->requestWindowFeature(I)Z

    :cond_0
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_16

    iget-object v2, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v2, v2, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v2

    goto :goto_0

    :cond_1
    move-object v2, v3

    :goto_0
    const/4 v4, 0x0

    if-eqz v2, :cond_2

    check-cast v2, Lc/d/b/a/e/a/pr;

    invoke-virtual {v2}, Lc/d/b/a/e/a/pr;->k()Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v1

    goto :goto_1

    :cond_2
    move v2, v4

    :goto_1
    iput-boolean v4, v9, Lc/d/b/a/a/v/a/o;->n:Z

    if-eqz v2, :cond_5

    iget-object v5, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget v5, v5, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->k:I

    const/4 v6, 0x6

    if-ne v5, v6, :cond_3

    iget-object v5, v9, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v5}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v5

    iget v5, v5, Landroid/content/res/Configuration;->orientation:I

    if-ne v5, v1, :cond_4

    goto :goto_2

    :cond_3
    const/4 v6, 0x7

    if-ne v5, v6, :cond_5

    iget-object v5, v9, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v5}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v5

    iget v5, v5, Landroid/content/res/Configuration;->orientation:I

    const/4 v6, 0x2

    if-ne v5, v6, :cond_4

    :goto_2
    move v4, v1

    :cond_4
    iput-boolean v4, v9, Lc/d/b/a/a/v/a/o;->n:Z

    :cond_5
    new-instance v5, Ljava/lang/StringBuilder;

    const/16 v6, 0x2e

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v6, "Delay onShow to next orientation change: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object v4, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget v4, v4, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->k:I

    invoke-virtual {v9, v4}, Lc/d/b/a/a/v/a/o;->J3(I)V

    const/high16 v4, 0x1000000

    invoke-virtual {v0, v4, v4}, Landroid/view/Window;->setFlags(II)V

    const-string v0, "Hardware acceleration on the AdActivity window enabled."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-boolean v0, v9, Lc/d/b/a/a/v/a/o;->l:Z

    if-nez v0, :cond_6

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    const/high16 v4, -0x1000000

    goto :goto_3

    :cond_6
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    sget v4, Lc/d/b/a/a/v/a/o;->y:I

    :goto_3
    invoke-virtual {v0, v4}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    iget-object v4, v9, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    invoke-virtual {v0, v4}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    iput-boolean v1, v9, Lc/d/b/a/a/v/a/o;->t:Z

    if-eqz p1, :cond_d

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->d:Lc/d/b/a/e/a/ur;

    .line 2
    iget-object v10, v9, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_7

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v0

    move-object v11, v0

    goto :goto_4

    :cond_7
    move-object v11, v3

    :goto_4
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_8

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->v0()Ljava/lang/String;

    move-result-object v0

    move-object v12, v0

    goto :goto_5

    :cond_8
    move-object v12, v3

    :goto_5
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v4, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->n:Lc/d/b/a/e/a/tm;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_9

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->j()Lc/d/b/a/a/v/c;

    move-result-object v0

    move-object/from16 v20, v0

    goto :goto_6

    :cond_9
    move-object/from16 v20, v3

    :goto_6
    const/4 v13, 0x1

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    .line 3
    new-instance v21, Lc/d/b/a/e/a/yn2;

    invoke-direct/range {v21 .. v21}, Lc/d/b/a/e/a/yn2;-><init>()V

    const/16 v22, 0x0

    const/16 v23, 0x0

    move v14, v2

    move-object/from16 v17, v4

    .line 4
    invoke-static/range {v10 .. v23}, Lc/d/b/a/e/a/ur;->a(Landroid/content/Context;Lc/d/b/a/e/a/ws;Ljava/lang/String;ZZLc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/j3;Lc/d/b/a/a/v/n;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v0

    iput-object v0, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    iget-object v4, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v12, v4, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->q:Lc/d/b/a/e/a/j7;

    iget-object v14, v4, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->f:Lc/d/b/a/e/a/l7;

    iget-object v15, v4, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->j:Lc/d/b/a/a/v/a/y;

    iget-object v4, v4, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    if-eqz v4, :cond_a

    invoke-interface {v4}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/pr;

    .line 5
    iget-object v3, v3, Lc/d/b/a/e/a/pr;->s:Lc/d/b/a/a/v/d;

    :cond_a
    move-object/from16 v18, v3

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x1

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    .line 6
    move-object v10, v0

    check-cast v10, Lc/d/b/a/e/a/pr;

    invoke-virtual/range {v10 .. v25}, Lc/d/b/a/e/a/pr;->b(Lc/d/b/a/e/a/tr2;Lc/d/b/a/e/a/j7;Lc/d/b/a/a/v/a/r;Lc/d/b/a/e/a/l7;Lc/d/b/a/a/v/a/y;ZLc/d/b/a/e/a/i8;Lc/d/b/a/a/v/d;Lc/d/b/a/e/a/fk0;Lc/d/b/a/e/a/yj;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Lc/d/b/a/e/a/g8;)V

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    new-instance v3, Lc/d/b/a/a/v/a/g;

    invoke-direct {v3, v9}, Lc/d/b/a/a/v/a/g;-><init>(Lc/d/b/a/a/v/a/o;)V

    check-cast v0, Lc/d/b/a/e/a/pr;

    .line 7
    iput-object v3, v0, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    .line 8
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v3, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->m:Ljava/lang/String;

    if-eqz v3, :cond_b

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, v3}, Lc/d/b/a/e/a/ir;->loadUrl(Ljava/lang/String;)V

    goto :goto_7

    :cond_b
    iget-object v12, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->i:Ljava/lang/String;

    if-eqz v12, :cond_c

    iget-object v10, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    iget-object v11, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->g:Ljava/lang/String;

    const/4 v15, 0x0

    const-string v13, "text/html"

    const-string v14, "UTF-8"

    invoke-interface/range {v10 .. v15}, Lc/d/b/a/e/a/ir;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_7
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_e

    invoke-interface {v0, v9}, Lc/d/b/a/e/a/ir;->o0(Lc/d/b/a/a/v/a/o;)V

    goto :goto_8

    :cond_c
    new-instance v0, Lc/d/b/a/a/v/a/j;

    const-string v1, "No URL or HTML to display in ad overlay."

    invoke-direct {v0, v1}, Lc/d/b/a/a/v/a/j;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_0
    move-exception v0

    const-string v1, "Error obtaining webview."

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lc/d/b/a/a/v/a/j;

    const-string v1, "Could not obtain webview for the overlay."

    invoke-direct {v0, v1}, Lc/d/b/a/a/v/a/j;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    iput-object v0, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    iget-object v3, v9, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-interface {v0, v3}, Lc/d/b/a/e/a/ir;->y0(Landroid/content/Context;)V

    :cond_e
    :goto_8
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, v9}, Lc/d/b/a/e/a/ir;->t0(Lc/d/b/a/a/v/a/o;)V

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_f

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->I0()Lc/d/b/a/c/a;

    move-result-object v0

    iget-object v3, v9, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    if-eqz v0, :cond_f

    if-eqz v3, :cond_f

    .line 9
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 10
    invoke-interface {v4, v0, v3}, Lc/d/b/a/e/a/ig;->g0(Lc/d/b/a/c/a;Landroid/view/View;)V

    .line 11
    :cond_f
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->l:I

    const/4 v3, 0x5

    if-eq v0, v3, :cond_12

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_10

    instance-of v4, v0, Landroid/view/ViewGroup;

    if-eqz v4, :cond_10

    check-cast v0, Landroid/view/ViewGroup;

    iget-object v4, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v4}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_10
    iget-boolean v0, v9, Lc/d/b/a/a/v/a/o;->l:Z

    if-eqz v0, :cond_11

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->H0()V

    :cond_11
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    iget-object v4, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v4}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v4

    const/4 v5, -0x1

    invoke-virtual {v0, v4, v5, v5}, Landroid/widget/RelativeLayout;->addView(Landroid/view/View;II)V

    :cond_12
    if-nez p1, :cond_13

    iget-boolean v0, v9, Lc/d/b/a/a/v/a/o;->n:Z

    if-nez v0, :cond_13

    .line 12
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->F()V

    .line 13
    :cond_13
    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget v4, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->l:I

    if-eq v4, v3, :cond_15

    invoke-virtual {v9, v2}, Lc/d/b/a/a/v/a/o;->H3(Z)V

    iget-object v0, v9, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->i0()Z

    move-result v0

    if-eqz v0, :cond_14

    invoke-virtual {v9, v2, v1}, Lc/d/b/a/a/v/a/o;->I3(ZZ)V

    :cond_14
    return-void

    :cond_15
    iget-object v1, v9, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    iget-object v3, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->v:Lc/d/b/a/a/v/b/g0;

    iget-object v4, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->s:Lc/d/b/a/e/a/uu0;

    iget-object v5, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->t:Lc/d/b/a/e/a/xm0;

    iget-object v6, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->u:Lc/d/b/a/e/a/mk1;

    iget-object v7, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->r:Ljava/lang/String;

    iget-object v8, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->w:Ljava/lang/String;

    move-object/from16 v2, p0

    invoke-static/range {v1 .. v8}, Lc/d/b/a/e/a/dv0;->D3(Landroid/app/Activity;Lc/d/b/a/a/v/a/o;Lc/d/b/a/a/v/b/g0;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_16
    new-instance v0, Lc/d/b/a/a/v/a/j;

    const-string v1, "Invalid activity, no window available."

    invoke-direct {v0, v1}, Lc/d/b/a/a/v/a/j;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final L3()V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lc/d/b/a/a/v/a/o;->u:Z

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->u:Z

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_3

    iget v1, p0, Lc/d/b/a/a/v/a/o;->x:I

    if-eqz v1, :cond_2

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/ir;->J0(I)V

    sget-object v0, Lc/d/b/a/e/a/w2;->D2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v2, p0, Lc/d/b/a/a/v/a/o;->s:Z

    if-nez v2, :cond_1

    iget-object v2, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->C()Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v2, Lc/d/b/a/a/v/a/h;

    invoke-direct {v2, p0}, Lc/d/b/a/a/v/a/h;-><init>(Lc/d/b/a/a/v/a/o;)V

    iput-object v2, p0, Lc/d/b/a/a/v/a/o;->q:Ljava/lang/Runnable;

    sget-object v3, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    sget-object v4, Lc/d/b/a/e/a/w2;->D0:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-virtual {v3, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_0

    :cond_1
    monitor-exit v0

    goto :goto_1

    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_2
    const/4 v0, 0x0

    throw v0

    :cond_3
    :goto_1
    invoke-virtual {p0}, Lc/d/b/a/a/v/a/o;->D3()V

    :cond_4
    :goto_2
    return-void
.end method

.method public final S1(Landroid/os/Bundle;)V
    .locals 2

    iget-boolean v0, p0, Lc/d/b/a/a/v/a/o;->k:Z

    const-string v1, "com.google.android.gms.ads.internal.overlay.hasResumed"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    return-void
.end method

.method public final Z1(IILandroid/content/Intent;)V
    .locals 0

    return-void
.end method

.method public final a()V
    .locals 2

    const/4 v0, 0x3

    iput v0, p0, Lc/d/b/a/a/v/a/o;->x:I

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v0, :cond_0

    iget v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->l:I

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    :cond_0
    return-void
.end method

.method public a3(Landroid/os/Bundle;)V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/app/Activity;->requestWindowFeature(I)Z

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const-string v2, "com.google.android.gms.ads.internal.overlay.hasResumed"

    invoke-virtual {p1, v2, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    iput-boolean v2, p0, Lc/d/b/a/a/v/a/o;->k:Z

    const/4 v2, 0x4

    :try_start_0
    iget-object v3, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    invoke-static {v3}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->t(Landroid/content/Intent;)Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    move-result-object v3

    iput-object v3, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v3, :cond_c

    iget-object v3, v3, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->n:Lc/d/b/a/e/a/tm;

    iget v3, v3, Lc/d/b/a/e/a/tm;->d:I

    const v4, 0x7270e0

    if-le v3, v4, :cond_1

    iput v2, p0, Lc/d/b/a/a/v/a/o;->x:I

    :cond_1
    iget-object v3, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    if-eqz v3, :cond_2

    iget-object v3, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    const-string v4, "shouldCallOnOverlayOpened"

    invoke-virtual {v3, v4, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v3

    iput-boolean v3, p0, Lc/d/b/a/a/v/a/o;->w:Z

    :cond_2
    iget-object v3, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v4, v3, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->p:Lc/d/b/a/a/v/l;

    const/4 v5, 0x5

    if-eqz v4, :cond_3

    iget-boolean v6, v4, Lc/d/b/a/a/v/l;->b:Z

    iput-boolean v6, p0, Lc/d/b/a/a/v/a/o;->l:Z

    if-eqz v6, :cond_5

    goto :goto_1

    :cond_3
    iget v6, v3, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->l:I

    if-ne v6, v5, :cond_4

    iput-boolean v1, p0, Lc/d/b/a/a/v/a/o;->l:Z

    :goto_1
    iget v3, v3, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->l:I

    if-eq v3, v5, :cond_5

    iget v3, v4, Lc/d/b/a/a/v/l;->g:I

    const/4 v4, -0x1

    if-eq v3, v4, :cond_5

    new-instance v3, Lc/d/b/a/a/v/a/n;

    invoke-direct {v3, p0}, Lc/d/b/a/a/v/a/n;-><init>(Lc/d/b/a/a/v/a/o;)V

    invoke-virtual {v3}, Lc/d/b/a/a/v/b/z;->b()Lc/d/b/a/e/a/ct1;

    goto :goto_2

    :cond_4
    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->l:Z

    :cond_5
    :goto_2
    if-nez p1, :cond_7

    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object p1, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz p1, :cond_6

    iget-boolean v3, p0, Lc/d/b/a/a/v/a/o;->w:Z

    if-eqz v3, :cond_6

    invoke-interface {p1}, Lc/d/b/a/a/v/a/r;->h0()V

    :cond_6
    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget v3, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->l:I

    if-eq v3, v1, :cond_7

    iget-object p1, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->c:Lc/d/b/a/e/a/tr2;

    if-eqz p1, :cond_7

    invoke-interface {p1}, Lc/d/b/a/e/a/tr2;->z()V

    :cond_7
    new-instance p1, Lc/d/b/a/a/v/a/k;

    iget-object v3, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    iget-object v4, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v6, v4, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->o:Ljava/lang/String;

    iget-object v7, v4, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->n:Lc/d/b/a/e/a/tm;

    iget-object v7, v7, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    iget-object v4, v4, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->x:Ljava/lang/String;

    invoke-direct {p1, v3, v6, v7, v4}, Lc/d/b/a/a/v/a/k;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object p1, p0, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    const/16 v3, 0x3e8

    invoke-virtual {p1, v3}, Landroid/widget/RelativeLayout;->setId(I)V

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 2
    iget-object v3, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {p1, v3}, Lc/d/b/a/a/v/b/d;->q(Landroid/app/Activity;)V

    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget v3, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->l:I

    if-eq v3, v1, :cond_b

    const/4 v4, 0x2

    if-eq v3, v4, :cond_a

    const/4 p1, 0x3

    if-eq v3, p1, :cond_9

    if-ne v3, v5, :cond_8

    invoke-virtual {p0, v0}, Lc/d/b/a/a/v/a/o;->K3(Z)V

    return-void

    :cond_8
    new-instance p1, Lc/d/b/a/a/v/a/j;

    const-string v0, "Could not determine ad overlay type."

    invoke-direct {p1, v0}, Lc/d/b/a/a/v/a/j;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_9
    invoke-virtual {p0, v1}, Lc/d/b/a/a/v/a/o;->K3(Z)V

    return-void

    :cond_a
    new-instance v1, Lc/d/b/a/a/v/a/l;

    iget-object p1, p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->e:Lc/d/b/a/e/a/ir;

    invoke-direct {v1, p1}, Lc/d/b/a/a/v/a/l;-><init>(Lc/d/b/a/e/a/ir;)V

    iput-object v1, p0, Lc/d/b/a/a/v/a/o;->f:Lc/d/b/a/a/v/a/l;

    invoke-virtual {p0, v0}, Lc/d/b/a/a/v/a/o;->K3(Z)V

    return-void

    :cond_b
    invoke-virtual {p0, v0}, Lc/d/b/a/a/v/a/o;->K3(Z)V

    return-void

    :cond_c
    new-instance p1, Lc/d/b/a/a/v/a/j;

    const-string v0, "Could not get info for ad overlay."

    invoke-direct {p1, v0}, Lc/d/b/a/a/v/a/j;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Lc/d/b/a/a/v/a/j; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    iput v2, p0, Lc/d/b/a/a/v/a/o;->x:I

    iget-object p1, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public final b()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v0, :cond_0

    iget-boolean v1, p0, Lc/d/b/a/a/v/a/o;->h:Z

    if-eqz v1, :cond_0

    iget v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->k:I

    invoke-virtual {p0, v0}, Lc/d/b/a/a/v/a/o;->J3(I)V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->i:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    iget-object v2, p0, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    invoke-virtual {v0, v2}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->t:Z

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->i:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    iput-object v1, p0, Lc/d/b/a/a/v/a/o;->i:Landroid/widget/FrameLayout;

    :cond_1
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->j:Landroid/webkit/WebChromeClient$CustomViewCallback;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Landroid/webkit/WebChromeClient$CustomViewCallback;->onCustomViewHidden()V

    iput-object v1, p0, Lc/d/b/a/a/v/a/o;->j:Landroid/webkit/WebChromeClient$CustomViewCallback;

    :cond_2
    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->h:Z

    return-void
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lc/d/b/a/a/v/a/o;->x:I

    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/a/v/a/r;->p2()V

    :cond_0
    return-void
.end method

.method public final e()V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lc/d/b/a/a/v/a/o;->x:I

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public final g()Z
    .locals 4

    const/4 v0, 0x1

    iput v0, p0, Lc/d/b/a/a/v/a/o;->x:I

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    if-nez v1, :cond_0

    return v0

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/w2;->g5:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->canGoBack()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->goBack()V

    const/4 v0, 0x0

    return v0

    :cond_2
    :goto_0
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->F0()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v2

    const-string v3, "onbackblocked"

    invoke-interface {v1, v3, v2}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V

    :cond_3
    return v0
.end method

.method public final h()V
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->F2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->f0()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->onResume()V

    return-void

    :cond_0
    const-string v0, "The webview does not exist. Ignoring action."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public final i()V
    .locals 0

    return-void
.end method

.method public final j()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/a/v/a/r;->R2()V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    invoke-virtual {p0, v0}, Lc/d/b/a/a/v/a/o;->G3(Landroid/content/res/Configuration;)V

    sget-object v0, Lc/d/b/a/e/a/w2;->F2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->f0()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->onResume()V

    return-void

    :cond_1
    const-string v0, "The webview does not exist. Ignoring action."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    :cond_2
    return-void
.end method

.method public final k()V
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/a/v/a/o;->b()V

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->d:Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->d:Lc/d/b/a/a/v/a/r;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/a/v/a/r;->n3()V

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/w2;->F2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->f:Lc/d/b/a/a/v/a/l;

    if-nez v0, :cond_2

    :cond_1
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->onPause()V

    :cond_2
    invoke-virtual {p0}, Lc/d/b/a/a/v/a/o;->L3()V

    return-void
.end method

.method public final l()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->removeView(Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/a/v/a/o;->L3()V

    return-void
.end method

.method public final n()V
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->F2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->c:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->f:Lc/d/b/a/a/v/a/l;

    if-nez v0, :cond_1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/a/v/a/o;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->onPause()V

    :cond_1
    invoke-virtual {p0}, Lc/d/b/a/a/v/a/o;->L3()V

    return-void
.end method

.method public final r()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/a/v/a/o;->t:Z

    return-void
.end method
