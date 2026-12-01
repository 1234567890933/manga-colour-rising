.class public Lb/b/c/j$d;
.super Lb/b/h/h;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/b/c/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic c:Lb/b/c/j;


# direct methods
.method public constructor <init>(Lb/b/c/j;Landroid/view/Window$Callback;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/j$d;->c:Lb/b/c/j;

    invoke-direct {p0, p2}, Lb/b/h/h;-><init>(Landroid/view/Window$Callback;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;
    .locals 10

    new-instance v0, Lb/b/h/e$a;

    iget-object v1, p0, Lb/b/c/j$d;->c:Lb/b/c/j;

    iget-object v1, v1, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-direct {v0, v1, p1}, Lb/b/h/e$a;-><init>(Landroid/content/Context;Landroid/view/ActionMode$Callback;)V

    iget-object p1, p0, Lb/b/c/j$d;->c:Lb/b/c/j;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p1, Lb/b/c/j;->p:Lb/b/h/a;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lb/b/h/a;->c()V

    :cond_0
    new-instance v1, Lb/b/c/j$c;

    invoke-direct {v1, p1, v0}, Lb/b/c/j$c;-><init>(Lb/b/c/j;Lb/b/h/a$a;)V

    .line 2
    invoke-virtual {p1}, Lb/b/c/j;->Q()V

    iget-object v2, p1, Lb/b/c/j;->j:Lb/b/c/a;

    const/16 v3, 0x20

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-eqz v2, :cond_3

    .line 3
    check-cast v2, Lb/b/c/t;

    .line 4
    iget-object v7, v2, Lb/b/c/t;->i:Lb/b/c/t$d;

    if-eqz v7, :cond_1

    invoke-virtual {v7}, Lb/b/c/t$d;->c()V

    :cond_1
    iget-object v7, v2, Lb/b/c/t;->c:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    invoke-virtual {v7, v5}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHideOnContentScrollEnabled(Z)V

    iget-object v7, v2, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v7}, Landroidx/appcompat/widget/ActionBarContextView;->h()V

    new-instance v7, Lb/b/c/t$d;

    iget-object v8, v2, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v8}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v8

    invoke-direct {v7, v2, v8, v1}, Lb/b/c/t$d;-><init>(Lb/b/c/t;Landroid/content/Context;Lb/b/h/a$a;)V

    .line 5
    iget-object v8, v7, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    invoke-virtual {v8}, Lb/b/h/i/g;->A()V

    :try_start_0
    iget-object v8, v7, Lb/b/c/t$d;->f:Lb/b/h/a$a;

    iget-object v9, v7, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    invoke-interface {v8, v7, v9}, Lb/b/h/a$a;->d(Lb/b/h/a;Landroid/view/Menu;)Z

    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v9, v7, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    invoke-virtual {v9}, Lb/b/h/i/g;->z()V

    if-eqz v8, :cond_2

    .line 6
    iput-object v7, v2, Lb/b/c/t;->i:Lb/b/c/t$d;

    invoke-virtual {v7}, Lb/b/c/t$d;->i()V

    iget-object v8, v2, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v8, v7}, Landroidx/appcompat/widget/ActionBarContextView;->f(Lb/b/h/a;)V

    invoke-virtual {v2, v4}, Lb/b/c/t;->d(Z)V

    iget-object v2, v2, Lb/b/c/t;->f:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->sendAccessibilityEvent(I)V

    goto :goto_0

    :cond_2
    move-object v7, v6

    .line 7
    :goto_0
    iput-object v7, p1, Lb/b/c/j;->p:Lb/b/h/a;

    if-eqz v7, :cond_3

    iget-object v2, p1, Lb/b/c/j;->i:Lb/b/c/h;

    if-eqz v2, :cond_3

    invoke-interface {v2, v7}, Lb/b/c/h;->f(Lb/b/h/a;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    .line 8
    iget-object v0, v7, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    invoke-virtual {v0}, Lb/b/h/i/g;->z()V

    throw p1

    .line 9
    :cond_3
    :goto_1
    iget-object v2, p1, Lb/b/c/j;->p:Lb/b/h/a;

    if-nez v2, :cond_12

    .line 10
    invoke-virtual {p1}, Lb/b/c/j;->J()V

    iget-object v2, p1, Lb/b/c/j;->p:Lb/b/h/a;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Lb/b/h/a;->c()V

    :cond_4
    iget-object v2, p1, Lb/b/c/j;->i:Lb/b/c/h;

    if-eqz v2, :cond_5

    iget-boolean v7, p1, Lb/b/c/j;->M:Z

    if-nez v7, :cond_5

    :try_start_1
    invoke-interface {v2, v1}, Lb/b/c/h;->k(Lb/b/h/a$a;)Lb/b/h/a;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/AbstractMethodError; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    :cond_5
    move-object v2, v6

    :goto_2
    if-eqz v2, :cond_6

    iput-object v2, p1, Lb/b/c/j;->p:Lb/b/h/a;

    goto/16 :goto_8

    :cond_6
    iget-object v2, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    if-nez v2, :cond_b

    iget-boolean v2, p1, Lb/b/c/j;->D:Z

    if-eqz v2, :cond_8

    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    iget-object v7, p1, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {v7}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    const v8, 0x7f040009

    invoke-virtual {v7, v8, v2, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v8, v2, Landroid/util/TypedValue;->resourceId:I

    if-eqz v8, :cond_7

    iget-object v8, p1, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    iget v7, v2, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v8, v7, v4}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    new-instance v7, Lb/b/h/c;

    iget-object v9, p1, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-direct {v7, v9, v5}, Lb/b/h/c;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v7}, Lb/b/h/c;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v9

    invoke-virtual {v9, v8}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    goto :goto_3

    :cond_7
    iget-object v7, p1, Lb/b/c/j;->f:Landroid/content/Context;

    :goto_3
    new-instance v8, Landroidx/appcompat/widget/ActionBarContextView;

    .line 11
    invoke-direct {v8, v7, v6}, Landroidx/appcompat/widget/ActionBarContextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 12
    iput-object v8, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    new-instance v8, Landroid/widget/PopupWindow;

    const v9, 0x7f040018

    invoke-direct {v8, v7, v6, v9}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object v8, p1, Lb/b/c/j;->r:Landroid/widget/PopupWindow;

    const/4 v9, 0x2

    .line 13
    invoke-virtual {v8, v9}, Landroid/widget/PopupWindow;->setWindowLayoutType(I)V

    .line 14
    iget-object v8, p1, Lb/b/c/j;->r:Landroid/widget/PopupWindow;

    iget-object v9, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v8, v9}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    iget-object v8, p1, Lb/b/c/j;->r:Landroid/widget/PopupWindow;

    const/4 v9, -0x1

    invoke-virtual {v8, v9}, Landroid/widget/PopupWindow;->setWidth(I)V

    invoke-virtual {v7}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v8

    const v9, 0x7f040003

    invoke-virtual {v8, v9, v2, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v2, v2, Landroid/util/TypedValue;->data:I

    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v7

    invoke-static {v2, v7}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    move-result v2

    iget-object v7, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v7, v2}, Landroidx/appcompat/widget/ActionBarContextView;->setContentHeight(I)V

    iget-object v2, p1, Lb/b/c/j;->r:Landroid/widget/PopupWindow;

    const/4 v7, -0x2

    invoke-virtual {v2, v7}, Landroid/widget/PopupWindow;->setHeight(I)V

    new-instance v2, Lb/b/c/m;

    invoke-direct {v2, p1}, Lb/b/c/m;-><init>(Lb/b/c/j;)V

    iput-object v2, p1, Lb/b/c/j;->s:Ljava/lang/Runnable;

    goto :goto_5

    :cond_8
    iget-object v2, p1, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    const v7, 0x7f0a0041

    invoke-virtual {v2, v7}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroidx/appcompat/widget/ViewStubCompat;

    if-eqz v2, :cond_b

    .line 15
    invoke-virtual {p1}, Lb/b/c/j;->Q()V

    iget-object v7, p1, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v7, :cond_9

    .line 16
    invoke-virtual {v7}, Lb/b/c/a;->b()Landroid/content/Context;

    move-result-object v7

    goto :goto_4

    :cond_9
    move-object v7, v6

    :goto_4
    if-nez v7, :cond_a

    iget-object v7, p1, Lb/b/c/j;->f:Landroid/content/Context;

    .line 17
    :cond_a
    invoke-static {v7}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v7

    invoke-virtual {v2, v7}, Landroidx/appcompat/widget/ViewStubCompat;->setLayoutInflater(Landroid/view/LayoutInflater;)V

    invoke-virtual {v2}, Landroidx/appcompat/widget/ViewStubCompat;->a()Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroidx/appcompat/widget/ActionBarContextView;

    iput-object v2, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    :cond_b
    :goto_5
    iget-object v2, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    if-eqz v2, :cond_10

    invoke-virtual {p1}, Lb/b/c/j;->J()V

    iget-object v2, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v2}, Landroidx/appcompat/widget/ActionBarContextView;->h()V

    new-instance v2, Lb/b/h/d;

    iget-object v7, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v7}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v7

    iget-object v8, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    iget-object v9, p1, Lb/b/c/j;->r:Landroid/widget/PopupWindow;

    if-nez v9, :cond_c

    goto :goto_6

    :cond_c
    move v4, v5

    :goto_6
    invoke-direct {v2, v7, v8, v1, v4}, Lb/b/h/d;-><init>(Landroid/content/Context;Landroidx/appcompat/widget/ActionBarContextView;Lb/b/h/a$a;Z)V

    .line 18
    iget-object v4, v2, Lb/b/h/d;->i:Lb/b/h/i/g;

    .line 19
    invoke-virtual {v1, v2, v4}, Lb/b/c/j$c;->d(Lb/b/h/a;Landroid/view/Menu;)Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-virtual {v2}, Lb/b/h/d;->i()V

    iget-object v1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/ActionBarContextView;->f(Lb/b/h/a;)V

    iput-object v2, p1, Lb/b/c/j;->p:Lb/b/h/a;

    invoke-virtual {p1}, Lb/b/c/j;->W()Z

    move-result v1

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz v1, :cond_d

    iget-object v1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->setAlpha(F)V

    iget-object v1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-static {v1}, Lb/i/j/p;->b(Landroid/view/View;)Lb/i/j/w;

    move-result-object v1

    invoke-virtual {v1, v2}, Lb/i/j/w;->a(F)Lb/i/j/w;

    iput-object v1, p1, Lb/b/c/j;->t:Lb/i/j/w;

    new-instance v2, Lb/b/c/n;

    invoke-direct {v2, p1}, Lb/b/c/n;-><init>(Lb/b/c/j;)V

    .line 20
    iget-object v3, v1, Lb/i/j/w;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_e

    invoke-virtual {v1, v3, v2}, Lb/i/j/w;->e(Landroid/view/View;Lb/i/j/x;)V

    goto :goto_7

    .line 21
    :cond_d
    iget-object v1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setAlpha(F)V

    iget-object v1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v1, v5}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    iget-object v1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->sendAccessibilityEvent(I)V

    iget-object v1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v1, v1, Landroid/view/View;

    if-eqz v1, :cond_e

    iget-object v1, p1, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    .line 22
    sget-object v2, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Landroid/view/View;->requestApplyInsets()V

    .line 23
    :cond_e
    :goto_7
    iget-object v1, p1, Lb/b/c/j;->r:Landroid/widget/PopupWindow;

    if-eqz v1, :cond_10

    iget-object v1, p1, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    iget-object v2, p1, Lb/b/c/j;->s:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_8

    :cond_f
    iput-object v6, p1, Lb/b/c/j;->p:Lb/b/h/a;

    :cond_10
    :goto_8
    iget-object v1, p1, Lb/b/c/j;->p:Lb/b/h/a;

    if-eqz v1, :cond_11

    iget-object v2, p1, Lb/b/c/j;->i:Lb/b/c/h;

    if-eqz v2, :cond_11

    invoke-interface {v2, v1}, Lb/b/c/h;->f(Lb/b/h/a;)V

    :cond_11
    iget-object v1, p1, Lb/b/c/j;->p:Lb/b/h/a;

    .line 24
    iput-object v1, p1, Lb/b/c/j;->p:Lb/b/h/a;

    :cond_12
    iget-object p1, p1, Lb/b/c/j;->p:Lb/b/h/a;

    if-eqz p1, :cond_13

    .line 25
    invoke-virtual {v0, p1}, Lb/b/h/e$a;->e(Lb/b/h/a;)Landroid/view/ActionMode;

    move-result-object p1

    return-object p1

    :cond_13
    return-object v6
.end method

.method public dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    iget-object v0, p0, Lb/b/c/j$d;->c:Lb/b/c/j;

    invoke-virtual {v0, p1}, Lb/b/c/j;->H(Landroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 1
    iget-object v0, p0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_7

    .line 2
    iget-object v0, p0, Lb/b/c/j$d;->c:Lb/b/c/j;

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v3

    .line 3
    invoke-virtual {v0}, Lb/b/c/j;->Q()V

    iget-object v4, v0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v4, :cond_3

    .line 4
    check-cast v4, Lb/b/c/t;

    .line 5
    iget-object v4, v4, Lb/b/c/t;->i:Lb/b/c/t$d;

    if-nez v4, :cond_0

    goto :goto_1

    .line 6
    :cond_0
    iget-object v4, v4, Lb/b/c/t$d;->e:Lb/b/h/i/g;

    if-eqz v4, :cond_2

    .line 7
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getDeviceId()I

    move-result v5

    invoke-static {v5}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    move-result-object v5

    invoke-virtual {v5}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    move-result v5

    if-eq v5, v2, :cond_1

    move v5, v2

    goto :goto_0

    :cond_1
    move v5, v1

    :goto_0
    invoke-interface {v4, v5}, Landroid/view/Menu;->setQwertyMode(Z)V

    invoke-virtual {v4, v3, p1, v1}, Lb/b/h/i/g;->performShortcut(ILandroid/view/KeyEvent;I)Z

    move-result v3

    goto :goto_2

    :cond_2
    :goto_1
    move v3, v1

    :goto_2
    if-eqz v3, :cond_3

    goto :goto_3

    .line 8
    :cond_3
    iget-object v3, v0, Lb/b/c/j;->H:Lb/b/c/j$i;

    if-eqz v3, :cond_4

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v4

    invoke-virtual {v0, v3, v4, p1, v2}, Lb/b/c/j;->U(Lb/b/c/j$i;ILandroid/view/KeyEvent;I)Z

    move-result v3

    if-eqz v3, :cond_4

    iget-object p1, v0, Lb/b/c/j;->H:Lb/b/c/j$i;

    if-eqz p1, :cond_5

    iput-boolean v2, p1, Lb/b/c/j$i;->l:Z

    goto :goto_3

    :cond_4
    iget-object v3, v0, Lb/b/c/j;->H:Lb/b/c/j$i;

    if-nez v3, :cond_6

    invoke-virtual {v0, v1}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v3

    invoke-virtual {v0, v3, p1}, Lb/b/c/j;->V(Lb/b/c/j$i;Landroid/view/KeyEvent;)Z

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v4

    invoke-virtual {v0, v3, v4, p1, v2}, Lb/b/c/j;->U(Lb/b/c/j$i;ILandroid/view/KeyEvent;I)Z

    move-result p1

    iput-boolean v1, v3, Lb/b/c/j$i;->k:Z

    if-eqz p1, :cond_6

    :cond_5
    :goto_3
    move p1, v2

    goto :goto_4

    :cond_6
    move p1, v1

    :goto_4
    if-eqz p1, :cond_8

    :cond_7
    move v1, v2

    :cond_8
    return v1
.end method

.method public onContentChanged()V
    .locals 0

    return-void
.end method

.method public onCreatePanelMenu(ILandroid/view/Menu;)Z
    .locals 1

    if-nez p1, :cond_0

    instance-of v0, p2, Lb/b/h/i/g;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    .line 1
    :cond_0
    iget-object v0, p0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public onMenuOpened(ILandroid/view/Menu;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 2
    iget-object p2, p0, Lb/b/c/j$d;->c:Lb/b/c/j;

    .line 3
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v0, 0x6c

    const/4 v1, 0x1

    if-ne p1, v0, :cond_0

    .line 4
    invoke-virtual {p2}, Lb/b/c/j;->Q()V

    iget-object p1, p2, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p1, v1}, Lb/b/c/a;->a(Z)V

    :cond_0
    return v1
.end method

.method public onPanelClosed(ILandroid/view/Menu;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    .line 2
    iget-object p2, p0, Lb/b/c/j$d;->c:Lb/b/c/j;

    .line 3
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    const/16 v1, 0x6c

    if-ne p1, v1, :cond_0

    .line 4
    invoke-virtual {p2}, Lb/b/c/j;->Q()V

    iget-object p1, p2, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz p1, :cond_1

    .line 5
    invoke-virtual {p1, v0}, Lb/b/c/a;->a(Z)V

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    invoke-virtual {p2, p1}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object p1

    iget-boolean v1, p1, Lb/b/c/j$i;->m:Z

    if-eqz v1, :cond_1

    invoke-virtual {p2, p1, v0}, Lb/b/c/j;->F(Lb/b/c/j$i;Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z
    .locals 3

    instance-of v0, p3, Lb/b/h/i/g;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lb/b/h/i/g;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-nez p1, :cond_1

    if-nez v0, :cond_1

    return v1

    :cond_1
    if-eqz v0, :cond_2

    const/4 v2, 0x1

    .line 1
    iput-boolean v2, v0, Lb/b/h/i/g;->x:Z

    .line 2
    :cond_2
    iget-object v2, p0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    invoke-interface {v2, p1, p2, p3}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result p1

    if-eqz v0, :cond_3

    .line 3
    iput-boolean v1, v0, Lb/b/h/i/g;->x:Z

    :cond_3
    return p1
.end method

.method public onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/view/KeyboardShortcutGroup;",
            ">;",
            "Landroid/view/Menu;",
            "I)V"
        }
    .end annotation

    iget-object v0, p0, Lb/b/c/j$d;->c:Lb/b/c/j;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v0

    iget-object v0, v0, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    if-eqz v0, :cond_0

    .line 1
    iget-object p2, p0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    invoke-interface {p2, p1, v0, p3}, Landroid/view/Window$Callback;->onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2, p3}, Landroid/view/Window$Callback;->onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V

    :goto_0
    return-void
.end method

.method public onWindowStartingActionMode(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public onWindowStartingActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
    .locals 1

    iget-object v0, p0, Lb/b/c/j$d;->c:Lb/b/c/j;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p2, :cond_0

    .line 2
    iget-object v0, p0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onWindowStartingActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    invoke-virtual {p0, p1}, Lb/b/c/j$d;->a(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;

    move-result-object p1

    return-object p1
.end method
