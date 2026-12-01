.class public final Lc/d/b/a/e/a/ff0;
.super Lc/d/b/a/e/a/o5;
.source ""

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;
.implements Landroid/view/ViewTreeObserver$OnScrollChangedListener;
.implements Lc/d/b/a/e/a/eg0;


# static fields
.field public static final p:Lc/d/b/a/e/a/kq1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/kq1<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final c:Ljava/lang/String;

.field public d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public e:Landroid/widget/FrameLayout;

.field public f:Landroid/widget/FrameLayout;

.field public final g:Lc/d/b/a/e/a/dt1;

.field public h:Landroid/view/View;

.field public final i:I

.field public j:Lc/d/b/a/e/a/fe0;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public k:Lc/d/b/a/e/a/hl2;

.field public l:Lc/d/b/a/c/a;

.field public m:Lc/d/b/a/e/a/j5;

.field public n:Z

.field public o:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lc/d/b/a/e/a/kq1;->c:Lc/d/b/a/e/a/fq1;

    const/4 v0, 0x3

    new-array v1, v0, [Ljava/lang/Object;

    const/4 v2, 0x0

    const-string v3, "2011"

    aput-object v3, v1, v2

    const/4 v2, 0x1

    const-string v3, "1009"

    aput-object v3, v1, v2

    const/4 v2, 0x2

    const-string v3, "3010"

    aput-object v3, v1, v2

    invoke-static {v1, v0}, Lc/d/b/a/e/a/wh1;->h0([Ljava/lang/Object;I)[Ljava/lang/Object;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/kq1;->t([Ljava/lang/Object;I)Lc/d/b/a/e/a/kq1;

    move-result-object v0

    .line 2
    sput-object v0, Lc/d/b/a/e/a/ff0;->p:Lc/d/b/a/e/a/kq1;

    return-void
.end method

.method public constructor <init>(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;I)V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/o5;-><init>()V

    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lc/d/b/a/e/a/ff0;->d:Ljava/util/Map;

    const/4 p3, 0x0

    iput-object p3, p0, Lc/d/b/a/e/a/ff0;->l:Lc/d/b/a/c/a;

    const/4 p3, 0x0

    iput-boolean p3, p0, Lc/d/b/a/e/a/ff0;->o:Z

    iput-object p1, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    iput-object p2, p0, Lc/d/b/a/e/a/ff0;->f:Landroid/widget/FrameLayout;

    const p2, 0xc8a7ad0

    iput p2, p0, Lc/d/b/a/e/a/ff0;->i:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p2

    const-string p3, "com.google.android.gms.ads.formats.NativeContentAdView"

    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    const-string p2, "1007"

    goto :goto_0

    :cond_0
    const-string p3, "com.google.android.gms.ads.formats.NativeAppInstallAdView"

    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_1

    const-string p2, "2009"

    goto :goto_0

    :cond_1
    const-string p3, "com.google.android.gms.ads.formats.UnifiedNativeAdView"

    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    const-string p2, "3012"

    :goto_0
    iput-object p2, p0, Lc/d/b/a/e/a/ff0;->c:Ljava/lang/String;

    .line 1
    sget-object p2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p2, p2, Lc/d/b/a/a/v/u;->A:Lc/d/b/a/e/a/ln;

    .line 2
    invoke-static {p1, p0}, Lc/d/b/a/e/a/ln;->a(Landroid/view/View;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    invoke-static {p1, p0}, Lc/d/b/a/e/a/ln;->b(Landroid/view/View;Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    sget-object p2, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    iput-object p2, p0, Lc/d/b/a/e/a/ff0;->g:Lc/d/b/a/e/a/dt1;

    new-instance p2, Lc/d/b/a/e/a/hl2;

    iget-object p3, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-virtual {p3}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p3

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-direct {p2, p3, v0}, Lc/d/b/a/e/a/hl2;-><init>(Landroid/content/Context;Landroid/view/View;)V

    iput-object p2, p0, Lc/d/b/a/e/a/ff0;->k:Lc/d/b/a/e/a/hl2;

    invoke-virtual {p1, p0}, Landroid/widget/FrameLayout;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    invoke-virtual {p1, p0}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
.method public final A3(Lc/d/b/a/c/a;)V
    .locals 1

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/MotionEvent;

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-virtual {p0, v0, p1}, Lc/d/b/a/e/a/ff0;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    return-void
.end method

.method public final declared-synchronized J1(Ljava/lang/String;Landroid/view/View;Z)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean p3, p0, Lc/d/b/a/e/a/ff0;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p3, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    if-nez p2, :cond_1

    :try_start_1
    iget-object p2, p0, Lc/d/b/a/e/a/ff0;->d:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    :try_start_2
    iget-object p3, p0, Lc/d/b/a/e/a/ff0;->d:Ljava/util/Map;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-interface {p3, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p3, "1098"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_4

    const-string p3, "3011"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    iget p1, p0, Lc/d/b/a/e/a/ff0;->i:I

    invoke-static {p1}, Lb/v/c;->x0(I)Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-virtual {p2, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    :cond_3
    const/4 p1, 0x1

    invoke-virtual {p2, p1}, Landroid/view/View;->setClickable(Z)V

    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :cond_4
    :goto_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized M(Lc/d/b/a/c/a;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 1
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/se0;->j(Landroid/view/View;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    .line 3
    :try_start_3
    monitor-exit v0

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized Q2(Lc/d/b/a/c/a;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/ff0;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iput-object p1, p0, Lc/d/b/a/e/a/ff0;->l:Lc/d/b/a/c/a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final bridge synthetic T1()Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    return-object v0
.end method

.method public final X()Landroid/widget/FrameLayout;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->f:Landroid/widget/FrameLayout;

    return-object v0
.end method

.method public final declared-synchronized c()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/ff0;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0, p0}, Lc/d/b/a/e/a/fe0;->k(Lc/d/b/a/e/a/eg0;)V

    iput-object v1, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->d:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->f:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    iput-object v1, p0, Lc/d/b/a/e/a/ff0;->d:Ljava/util/Map;

    iput-object v1, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    iput-object v1, p0, Lc/d/b/a/e/a/ff0;->f:Landroid/widget/FrameLayout;

    iput-object v1, p0, Lc/d/b/a/e/a/ff0;->h:Landroid/view/View;

    iput-object v1, p0, Lc/d/b/a/e/a/ff0;->k:Lc/d/b/a/e/a/hl2;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/ff0;->o:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized c2(Lc/d/b/a/c/a;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/ff0;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Lc/d/b/a/e/a/fe0;

    if-nez v0, :cond_1

    const-string p1, "Not an instance of native engine. This is most likely a transient error"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    monitor-exit p0

    return-void

    :cond_1
    :try_start_2
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p0}, Lc/d/b/a/e/a/fe0;->k(Lc/d/b/a/e/a/eg0;)V

    .line 1
    :cond_2
    monitor-enter p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->g:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/ef0;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/ef0;-><init>(Lc/d/b/a/e/a/ff0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    monitor-exit p0

    .line 2
    check-cast p1, Lc/d/b/a/e/a/fe0;

    iput-object p1, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p1, p0}, Lc/d/b/a/e/a/fe0;->j(Lc/d/b/a/e/a/eg0;)V

    iget-object p1, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/fe0;->d(Landroid/view/View;)V

    iget-object p1, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->f:Landroid/widget/FrameLayout;

    .line 3
    iget-object v1, p1, Lc/d/b/a/e/a/fe0;->j:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v1}, Lc/d/b/a/e/a/ke0;->k()Lc/d/b/a/c/a;

    move-result-object v1

    iget-object p1, p1, Lc/d/b/a/e/a/fe0;->m:Lc/d/b/a/e/a/pe0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/pe0;->c()Z

    move-result p1

    if-eqz p1, :cond_3

    if-eqz v1, :cond_3

    if-eqz v0, :cond_3

    .line 4
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 5
    invoke-interface {p1, v1, v0}, Lc/d/b/a/e/a/ig;->e0(Lc/d/b/a/c/a;Landroid/view/View;)V

    .line 6
    :cond_3
    iget-boolean p1, p0, Lc/d/b/a/e/a/ff0;->n:Z

    if-eqz p1, :cond_4

    iget-object p1, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    .line 7
    iget-object p1, p1, Lc/d/b/a/e/a/fe0;->A:Lc/d/b/a/e/a/he0;

    .line 8
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->m:Lc/d/b/a/e/a/j5;

    .line 9
    monitor-enter p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    iput-object v0, p1, Lc/d/b/a/e/a/he0;->a:Lc/d/b/a/e/a/j5;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    monitor-exit p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 10
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    .line 11
    :try_start_7
    monitor-exit p1

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 12
    :cond_4
    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    .line 13
    :try_start_8
    monitor-exit p0

    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    :catchall_2
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final f()Lc/d/b/a/e/a/hl2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->k:Lc/d/b/a/e/a/hl2;

    return-object v0
.end method

.method public final declared-synchronized f0(Lc/d/b/a/c/a;I)V
    .locals 0

    monitor-enter p0

    monitor-exit p0

    return-void
.end method

.method public final declared-synchronized h()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;"
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->d:Ljava/util/Map;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized j()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;"
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->d:Ljava/util/Map;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized k()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;>;"
        }
    .end annotation

    monitor-enter p0

    monitor-exit p0

    const/4 v0, 0x0

    return-object v0
.end method

.method public final declared-synchronized l3(Lc/d/b/a/e/a/j5;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/ff0;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    const/4 v0, 0x1

    :try_start_1
    iput-boolean v0, p0, Lc/d/b/a/e/a/ff0;->n:Z

    iput-object p1, p0, Lc/d/b/a/e/a/ff0;->m:Lc/d/b/a/e/a/j5;

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_1

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/fe0;->A:Lc/d/b/a/e/a/he0;

    .line 2
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iput-object p1, v0, Lc/d/b/a/e/a/he0;->a:Lc/d/b/a/e/a/j5;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    .line 4
    :try_start_4
    monitor-exit v0

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 5
    :cond_1
    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized n()Lorg/json/JSONObject;
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ff0;->h()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ff0;->j()Ljava/util/Map;

    move-result-object v3

    .line 1
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v4, v0, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    invoke-interface {v4, v1, v2, v3}, Lc/d/b/a/e/a/se0;->e(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;)Lorg/json/JSONObject;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 2
    monitor-exit p0

    return-object v1

    :catchall_0
    move-exception v1

    .line 3
    :try_start_3
    monitor-exit v0

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :cond_0
    const/4 v0, 0x0

    .line 4
    monitor-exit p0

    return-object v0

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized onClick(Landroid/view/View;)V
    .locals 8

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_0

    .line 1
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    invoke-interface {v1}, Lc/d/b/a/e/a/se0;->n()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    iget-object v4, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ff0;->h()Ljava/util/Map;

    move-result-object v5

    invoke-virtual {p0}, Lc/d/b/a/e/a/ff0;->j()Ljava/util/Map;

    move-result-object v6

    const/4 v7, 0x0

    move-object v3, p1

    invoke-virtual/range {v2 .. v7}, Lc/d/b/a/e/a/fe0;->l(Landroid/view/View;Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    .line 3
    :try_start_3
    monitor-exit v0

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 4
    :cond_0
    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized onGlobalLayout()V
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ff0;->h()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ff0;->j()Ljava/util/Map;

    move-result-object v3

    iget-object v4, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-static {v4}, Lc/d/b/a/e/a/fe0;->n(Landroid/view/View;)Z

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/fe0;->m(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized onScrollChanged()V
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Lc/d/b/a/e/a/ff0;->h()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ff0;->j()Ljava/util/Map;

    move-result-object v3

    iget-object v4, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    invoke-static {v4}, Lc/d/b/a/e/a/fe0;->n(Landroid/view/View;)Z

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/fe0;->m(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->j:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/ff0;->e:Landroid/widget/FrameLayout;

    .line 1
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, v0, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    invoke-interface {v2, p1, p2, v1}, Lc/d/b/a/e/a/se0;->a(Landroid/view/View;Landroid/view/MotionEvent;Landroid/view/View;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_0
    :goto_0
    const/4 p1, 0x0

    .line 2
    monitor-exit p0

    return p1

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized p()Ljava/lang/String;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->c:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final u()Lc/d/b/a/c/a;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->l:Lc/d/b/a/c/a;

    return-object v0
.end method

.method public final declared-synchronized w(Ljava/lang/String;)Lc/d/b/a/c/a;
    .locals 1

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/ff0;->z3(Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    .line 1
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized w2(Ljava/lang/String;Lc/d/b/a/c/a;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    invoke-static {p2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/view/View;

    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, v0}, Lc/d/b/a/e/a/ff0;->J1(Ljava/lang/String;Landroid/view/View;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized z3(Ljava/lang/String;)Landroid/view/View;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/ff0;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-object v1

    :cond_0
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/ff0;->d:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/ref/WeakReference;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez p1, :cond_1

    monitor-exit p0

    return-object v1

    :cond_1
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
