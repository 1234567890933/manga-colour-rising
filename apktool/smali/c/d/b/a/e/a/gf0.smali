.class public final synthetic Lc/d/b/a/e/a/gf0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/jf0;

.field public final c:Lc/d/b/a/e/a/eg0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/jf0;Lc/d/b/a/e/a/eg0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/gf0;->b:Lc/d/b/a/e/a/jf0;

    iput-object p2, p0, Lc/d/b/a/e/a/gf0;->c:Lc/d/b/a/e/a/eg0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget-object v0, p0, Lc/d/b/a/e/a/gf0;->b:Lc/d/b/a/e/a/jf0;

    iget-object v1, p0, Lc/d/b/a/e/a/gf0;->c:Lc/d/b/a/e/a/eg0;

    .line 1
    iget-object v2, v0, Lc/d/b/a/e/a/jf0;->c:Lc/d/b/a/e/a/pe0;

    invoke-virtual {v2}, Lc/d/b/a/e/a/pe0;->d()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-nez v2, :cond_0

    iget-object v2, v0, Lc/d/b/a/e/a/jf0;->c:Lc/d/b/a/e/a/pe0;

    invoke-virtual {v2}, Lc/d/b/a/e/a/pe0;->b()Z

    move-result v2

    if-eqz v2, :cond_2

    :cond_0
    const-string v2, "1098"

    const-string v5, "3011"

    filled-new-array {v2, v5}, [Ljava/lang/String;

    move-result-object v2

    move v5, v3

    :goto_0
    const/4 v6, 0x2

    if-ge v5, v6, :cond_2

    aget-object v6, v2, v5

    invoke-interface {v1, v6}, Lc/d/b/a/e/a/eg0;->z3(Ljava/lang/String;)Landroid/view/View;

    move-result-object v6

    if-eqz v6, :cond_1

    instance-of v7, v6, Landroid/view/ViewGroup;

    if-eqz v7, :cond_1

    check-cast v6, Landroid/view/ViewGroup;

    goto :goto_1

    :cond_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    move-object v6, v4

    :goto_1
    invoke-interface {v1}, Lc/d/b/a/e/a/eg0;->T1()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    new-instance v5, Landroid/widget/RelativeLayout$LayoutParams;

    const/4 v7, -0x2

    invoke-direct {v5, v7, v7}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    iget-object v7, v0, Lc/d/b/a/e/a/jf0;->d:Lc/d/b/a/e/a/ke0;

    .line 2
    monitor-enter v7

    :try_start_0
    iget-object v8, v7, Lc/d/b/a/e/a/ke0;->d:Landroid/view/View;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v7

    if-eqz v8, :cond_4

    .line 3
    iget-object v2, v0, Lc/d/b/a/e/a/jf0;->d:Lc/d/b/a/e/a/ke0;

    .line 4
    monitor-enter v2

    :try_start_1
    iget-object v7, v2, Lc/d/b/a/e/a/ke0;->d:Landroid/view/View;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v2

    .line 5
    iget-object v2, v0, Lc/d/b/a/e/a/jf0;->i:Lc/d/b/a/e/a/b5;

    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    if-nez v6, :cond_7

    iget v2, v2, Lc/d/b/a/e/a/b5;->f:I

    invoke-static {v5, v2}, Lc/d/b/a/e/a/jf0;->c(Landroid/widget/RelativeLayout$LayoutParams;I)V

    invoke-virtual {v7, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_2

    :catchall_0
    move-exception v0

    .line 6
    monitor-exit v2

    throw v0

    .line 7
    :cond_4
    iget-object v7, v0, Lc/d/b/a/e/a/jf0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v7}, Lc/d/b/a/e/a/ke0;->t()Lc/d/b/a/e/a/f5;

    move-result-object v7

    instance-of v7, v7, Lc/d/b/a/e/a/v4;

    if-nez v7, :cond_5

    move-object v7, v4

    goto :goto_2

    :cond_5
    iget-object v7, v0, Lc/d/b/a/e/a/jf0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v7}, Lc/d/b/a/e/a/ke0;->t()Lc/d/b/a/e/a/f5;

    move-result-object v7

    check-cast v7, Lc/d/b/a/e/a/v4;

    if-nez v6, :cond_6

    .line 8
    iget v8, v7, Lc/d/b/a/e/a/v4;->i:I

    .line 9
    invoke-static {v5, v8}, Lc/d/b/a/e/a/jf0;->c(Landroid/widget/RelativeLayout$LayoutParams;I)V

    :cond_6
    new-instance v8, Lc/d/b/a/e/a/w4;

    invoke-direct {v8, v2, v7, v5}, Lc/d/b/a/e/a/w4;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/v4;Landroid/widget/RelativeLayout$LayoutParams;)V

    sget-object v2, Lc/d/b/a/e/a/w2;->O1:Lc/d/b/a/e/a/o2;

    .line 10
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 11
    invoke-virtual {v5, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v8, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    move-object v7, v8

    :cond_7
    :goto_2
    const/4 v2, -0x1

    if-nez v7, :cond_8

    goto :goto_4

    :cond_8
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    instance-of v5, v5, Landroid/view/ViewGroup;

    if-eqz v5, :cond_9

    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    check-cast v5, Landroid/view/ViewGroup;

    invoke-virtual {v5, v7}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_9
    if-eqz v6, :cond_a

    invoke-virtual {v6}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-virtual {v6, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_3

    :cond_a
    new-instance v5, Lc/d/b/a/a/t/h;

    invoke-interface {v1}, Lc/d/b/a/e/a/eg0;->T1()Landroid/view/View;

    move-result-object v6

    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v5, v6}, Lc/d/b/a/a/t/h;-><init>(Landroid/content/Context;)V

    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v6, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v6}, Landroid/widget/RelativeLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v5, v7}, Landroid/widget/RelativeLayout;->addView(Landroid/view/View;)V

    invoke-interface {v1}, Lc/d/b/a/e/a/eg0;->X()Landroid/widget/FrameLayout;

    move-result-object v6

    if-eqz v6, :cond_b

    invoke-virtual {v6, v5}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    :cond_b
    :goto_3
    invoke-interface {v1}, Lc/d/b/a/e/a/eg0;->p()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x1

    invoke-interface {v1, v5, v7, v6}, Lc/d/b/a/e/a/eg0;->J1(Ljava/lang/String;Landroid/view/View;Z)V

    :goto_4
    sget-object v5, Lc/d/b/a/e/a/ff0;->p:Lc/d/b/a/e/a/kq1;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    :cond_c
    if-ge v3, v6, :cond_d

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v1, v7}, Lc/d/b/a/e/a/eg0;->z3(Ljava/lang/String;)Landroid/view/View;

    move-result-object v7

    add-int/lit8 v3, v3, 0x1

    instance-of v8, v7, Landroid/view/ViewGroup;

    if-eqz v8, :cond_c

    check-cast v7, Landroid/view/ViewGroup;

    goto :goto_5

    :cond_d
    move-object v7, v4

    :goto_5
    iget-object v3, v0, Lc/d/b/a/e/a/jf0;->h:Ljava/util/concurrent/Executor;

    new-instance v5, Lc/d/b/a/e/a/hf0;

    invoke-direct {v5, v0, v7}, Lc/d/b/a/e/a/hf0;-><init>(Lc/d/b/a/e/a/jf0;Landroid/view/ViewGroup;)V

    invoke-interface {v3, v5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    if-nez v7, :cond_e

    goto/16 :goto_8

    :cond_e
    invoke-virtual {v0, v7}, Lc/d/b/a/e/a/jf0;->b(Landroid/view/ViewGroup;)Z

    move-result v3

    if-eqz v3, :cond_f

    iget-object v2, v0, Lc/d/b/a/e/a/jf0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v2}, Lc/d/b/a/e/a/ke0;->i()Lc/d/b/a/e/a/ir;

    move-result-object v2

    if-eqz v2, :cond_13

    iget-object v0, v0, Lc/d/b/a/e/a/jf0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ke0;->i()Lc/d/b/a/e/a/ir;

    move-result-object v0

    new-instance v2, Lc/d/b/a/e/a/if0;

    invoke-direct {v2, v1, v7}, Lc/d/b/a/e/a/if0;-><init>(Lc/d/b/a/e/a/eg0;Landroid/view/ViewGroup;)V

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/ir;->P(Lc/d/b/a/e/a/z4;)V

    goto :goto_8

    :cond_f
    invoke-virtual {v7}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-interface {v1}, Lc/d/b/a/e/a/eg0;->T1()Landroid/view/View;

    move-result-object v3

    if-eqz v3, :cond_10

    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    :cond_10
    if-eqz v4, :cond_13

    iget-object v0, v0, Lc/d/b/a/e/a/jf0;->j:Lc/d/b/a/e/a/he0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/he0;->a()Lc/d/b/a/e/a/j5;

    move-result-object v0

    if-eqz v0, :cond_13

    :try_start_2
    invoke-interface {v0}, Lc/d/b/a/e/a/j5;->g()Lc/d/b/a/c/a;

    move-result-object v0
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0

    if-eqz v0, :cond_13

    invoke-static {v0}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_13

    new-instance v3, Landroid/widget/ImageView;

    invoke-direct {v3, v4}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-interface {v1}, Lc/d/b/a/e/a/eg0;->u()Lc/d/b/a/c/a;

    move-result-object v0

    if-eqz v0, :cond_12

    sget-object v1, Lc/d/b/a/e/a/w2;->H3:Lc/d/b/a/e/a/o2;

    .line 12
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 13
    invoke-virtual {v4, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_6

    :cond_11
    invoke-static {v0}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView$ScaleType;

    goto :goto_7

    :cond_12
    :goto_6
    sget-object v0, Landroid/widget/ImageView$ScaleType;->CENTER_INSIDE:Landroid/widget/ImageView$ScaleType;

    :goto_7
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v0, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v7, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_8

    :catch_0
    const-string v0, "Could not get main image drawable"

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    :cond_13
    :goto_8
    return-void

    :catchall_1
    move-exception v0

    .line 14
    monitor-exit v7

    throw v0
.end method
