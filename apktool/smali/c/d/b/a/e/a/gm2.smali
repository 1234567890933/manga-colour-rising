.class public final Lc/d/b/a/e/a/gm2;
.super Ljava/lang/Thread;
.source ""


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0xe
.end annotation

.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public b:Z

.field public c:Z

.field public final d:Ljava/lang/Object;

.field public final e:Lc/d/b/a/e/a/wl2;

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:I

.field public final k:I

.field public final l:I

.field public final m:I

.field public final n:Ljava/lang/String;

.field public final o:Z

.field public final p:Z

.field public final q:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/wl2;

    invoke-direct {v0}, Lc/d/b/a/e/a/wl2;-><init>()V

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    const/4 v1, 0x0

    iput-boolean v1, p0, Lc/d/b/a/e/a/gm2;->b:Z

    iput-boolean v1, p0, Lc/d/b/a/e/a/gm2;->c:Z

    iput-object v0, p0, Lc/d/b/a/e/a/gm2;->e:Lc/d/b/a/e/a/wl2;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/gm2;->d:Ljava/lang/Object;

    sget-object v0, Lc/d/b/a/e/a/a4;->d:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/gm2;->g:I

    sget-object v0, Lc/d/b/a/e/a/a4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/gm2;->h:I

    sget-object v0, Lc/d/b/a/e/a/a4;->e:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/gm2;->i:I

    sget-object v0, Lc/d/b/a/e/a/a4;->c:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/gm2;->j:I

    sget-object v0, Lc/d/b/a/e/a/w2;->K:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/gm2;->k:I

    sget-object v0, Lc/d/b/a/e/a/w2;->L:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/gm2;->l:I

    sget-object v0, Lc/d/b/a/e/a/w2;->M:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/gm2;->m:I

    sget-object v0, Lc/d/b/a/e/a/a4;->f:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/gm2;->f:I

    sget-object v0, Lc/d/b/a/e/a/w2;->O:Lc/d/b/a/e/a/o2;

    .line 7
    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/e/a/gm2;->n:Ljava/lang/String;

    sget-object v0, Lc/d/b/a/e/a/w2;->P:Lc/d/b/a/e/a/o2;

    .line 9
    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 10
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, Lc/d/b/a/e/a/gm2;->o:Z

    sget-object v0, Lc/d/b/a/e/a/w2;->Q:Lc/d/b/a/e/a/o2;

    .line 11
    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 12
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, Lc/d/b/a/e/a/gm2;->p:Z

    sget-object v0, Lc/d/b/a/e/a/w2;->R:Lc/d/b/a/e/a/o2;

    .line 13
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 14
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, Lc/d/b/a/e/a/gm2;->q:Z

    const-string v0, "ContentFetchTask"

    invoke-virtual {p0, v0}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Lc/d/b/a/e/a/vl2;)Lc/d/b/a/e/a/fm2;
    .locals 10

    const/4 v0, 0x0

    if-nez p1, :cond_0

    new-instance p1, Lc/d/b/a/e/a/fm2;

    invoke-direct {p1, v0, v0}, Lc/d/b/a/e/a/fm2;-><init>(II)V

    return-object p1

    :cond_0
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p1, v1}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    move-result v4

    instance-of v1, p1, Landroid/widget/TextView;

    const/4 v9, 0x1

    if-eqz v1, :cond_2

    instance-of v1, p1, Landroid/widget/EditText;

    if-nez v1, :cond_2

    move-object v1, p1

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Landroid/view/View;->getX()F

    move-result v5

    invoke-virtual {p1}, Landroid/view/View;->getY()F

    move-result v6

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v7, v1

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float v8, p1

    move-object v2, p2

    .line 1
    invoke-virtual/range {v2 .. v8}, Lc/d/b/a/e/a/vl2;->c(Ljava/lang/String;ZFFFF)V

    .line 2
    new-instance p1, Lc/d/b/a/e/a/fm2;

    invoke-direct {p1, v9, v0}, Lc/d/b/a/e/a/fm2;-><init>(II)V

    return-object p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/fm2;

    invoke-direct {p1, v0, v0}, Lc/d/b/a/e/a/fm2;-><init>(II)V

    return-object p1

    :cond_2
    instance-of v1, p1, Landroid/webkit/WebView;

    if-eqz v1, :cond_3

    instance-of v1, p1, Lc/d/b/a/e/a/ir;

    if-nez v1, :cond_3

    check-cast p1, Landroid/webkit/WebView;

    .line 3
    iget-object v1, p2, Lc/d/b/a/e/a/vl2;->g:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget v2, p2, Lc/d/b/a/e/a/vl2;->m:I

    add-int/2addr v2, v9

    iput v2, p2, Lc/d/b/a/e/a/vl2;->m:I

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    new-instance v1, Lc/d/b/a/e/a/em2;

    invoke-direct {v1, p0, p2, p1, v4}, Lc/d/b/a/e/a/em2;-><init>(Lc/d/b/a/e/a/gm2;Lc/d/b/a/e/a/vl2;Landroid/webkit/WebView;Z)V

    invoke-virtual {p1, v1}, Landroid/webkit/WebView;->post(Ljava/lang/Runnable;)Z

    new-instance p1, Lc/d/b/a/e/a/fm2;

    invoke-direct {p1, v0, v9}, Lc/d/b/a/e/a/fm2;-><init>(II)V

    return-object p1

    :catchall_0
    move-exception p1

    .line 5
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    .line 6
    :cond_3
    instance-of v1, p1, Landroid/view/ViewGroup;

    if-eqz v1, :cond_5

    check-cast p1, Landroid/view/ViewGroup;

    move v1, v0

    move v2, v1

    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v3

    if-ge v0, v3, :cond_4

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {p0, v3, p2}, Lc/d/b/a/e/a/gm2;->a(Landroid/view/View;Lc/d/b/a/e/a/vl2;)Lc/d/b/a/e/a/fm2;

    move-result-object v3

    iget v4, v3, Lc/d/b/a/e/a/fm2;->a:I

    add-int/2addr v1, v4

    iget v3, v3, Lc/d/b/a/e/a/fm2;->b:I

    add-int/2addr v2, v3

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_4
    new-instance p1, Lc/d/b/a/e/a/fm2;

    invoke-direct {p1, v1, v2}, Lc/d/b/a/e/a/fm2;-><init>(II)V

    return-object p1

    :cond_5
    new-instance p1, Lc/d/b/a/e/a/fm2;

    invoke-direct {p1, v0, v0}, Lc/d/b/a/e/a/fm2;-><init>(II)V

    return-object p1
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/gm2;->d:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, p0, Lc/d/b/a/e/a/gm2;->c:Z

    const-string v1, "ContentFetchThread: paused, mPause = true"

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final run()V
    .locals 6

    .line 1
    :goto_0
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->f:Lc/d/b/a/e/a/bm2;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/bm2;->e()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    const-string v1, "activity"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/ActivityManager;

    const-string v2, "keyguard"

    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/KeyguardManager;

    if-eqz v1, :cond_4

    if-eqz v2, :cond_4

    invoke-virtual {v1}, Landroid/app/ActivityManager;->getRunningAppProcesses()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/ActivityManager$RunningAppProcessInfo;

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v4

    iget v5, v3, Landroid/app/ActivityManager$RunningAppProcessInfo;->pid:I

    if-ne v4, v5, :cond_1

    iget v1, v3, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    const/16 v3, 0x64

    if-ne v1, v3, :cond_4

    invoke-virtual {v2}, Landroid/app/KeyguardManager;->inKeyguardRestrictedInputMode()Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "power"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/PowerManager;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/os/PowerManager;->isScreenOn()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_4

    .line 3
    :try_start_1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->f:Lc/d/b/a/e/a/bm2;

    .line 4
    invoke-virtual {v0}, Lc/d/b/a/e/a/bm2;->d()Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_2

    const-string v0, "ContentFetchThread: no activity. Sleeping."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    :goto_1
    invoke-virtual {p0}, Lc/d/b/a/e/a/gm2;->b()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_4

    :cond_2
    const/4 v1, 0x0

    :try_start_2
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const v2, 0x1020002

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    .line 5
    :try_start_3
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    const-string v3, "ContentFetchTask.extractContent"

    .line 6
    iget-object v4, v2, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v2, v2, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v4, v2}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v2

    invoke-interface {v2, v0, v3}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    const-string v0, "Failed getting root view of activity. Content not extracted."

    .line 7
    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    :cond_3
    :goto_2
    if-eqz v1, :cond_5

    new-instance v0, Lc/d/b/a/e/a/cm2;

    invoke-direct {v0, p0, v1}, Lc/d/b/a/e/a/cm2;-><init>(Lc/d/b/a/e/a/gm2;Landroid/view/View;)V

    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_4

    :catchall_0
    move-exception v0

    .line 8
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    const-string v2, "ContentFetchTask.isInForeground"

    .line 9
    iget-object v3, v1, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v1, v1, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v3, v1}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v1

    invoke-interface {v1, v0, v2}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    :cond_4
    :goto_3
    const-string v0, "ContentFetchTask: sleeping"

    .line 10
    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    :goto_4
    iget v0, p0, Lc/d/b/a/e/a/gm2;->f:I

    mul-int/lit16 v0, v0, 0x3e8

    int-to-long v0, v0

    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_7

    :catch_1
    move-exception v0

    goto :goto_5

    :catch_2
    move-exception v0

    goto :goto_6

    :goto_5
    const-string v1, "Error in ContentFetchTask"

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 11
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    const-string v2, "ContentFetchTask.run"

    .line 12
    iget-object v3, v1, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v1, v1, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v3, v1}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v1

    invoke-interface {v1, v0, v2}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    goto :goto_7

    :goto_6
    const-string v1, "Error in ContentFetchTask"

    .line 13
    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_7
    iget-object v0, p0, Lc/d/b/a/e/a/gm2;->d:Ljava/lang/Object;

    monitor-enter v0

    :catch_3
    :goto_8
    :try_start_4
    iget-boolean v1, p0, Lc/d/b/a/e/a/gm2;->c:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-eqz v1, :cond_6

    :try_start_5
    const-string v1, "ContentFetchTask: waiting"

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object v1, p0, Lc/d/b/a/e/a/gm2;->d:Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_8

    :cond_6
    :try_start_6
    monitor-exit v0

    goto/16 :goto_0

    :catchall_1
    move-exception v1

    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    throw v1
.end method
