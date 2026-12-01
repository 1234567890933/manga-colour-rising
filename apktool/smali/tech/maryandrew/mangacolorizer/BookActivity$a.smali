.class public Ltech/maryandrew/mangacolorizer/BookActivity$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/BookActivity;->y(Le/a/a/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/c;

.field public final synthetic c:Ltech/maryandrew/mangacolorizer/BookActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/BookActivity;Le/a/a/c;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    iput-object p2, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->b:Le/a/a/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 10

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p1, Ltech/maryandrew/mangacolorizer/BookActivity;->D:Z

    .line 2
    sput-boolean v0, Le/a/a/f;->g:Z

    .line 3
    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    move-result-object p1

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->b:Le/a/a/c;

    iget-object v2, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-virtual {p1, v1, v2}, Ltech/maryandrew/mangacolorizer/Utils;->b(Le/a/a/c;Landroid/content/Context;)Z

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->b:Le/a/a/c;

    .line 4
    invoke-virtual {p1, v1}, Ltech/maryandrew/mangacolorizer/BookActivity;->y(Le/a/a/c;)V

    .line 5
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$a;->c:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p1

    .line 6
    sget-object v1, Lcom/google/android/material/snackbar/Snackbar;->t:[I

    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f120026

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    move-result-object v1

    const/4 v2, 0x0

    move-object v3, v2

    .line 7
    :cond_0
    instance-of v4, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_1
    instance-of v4, p1, Landroid/widget/FrameLayout;

    if-eqz v4, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v3

    const v4, 0x1020002

    if-ne v3, v4, :cond_2

    :goto_0
    check-cast p1, Landroid/view/ViewGroup;

    goto :goto_2

    :cond_2
    move-object v3, p1

    check-cast v3, Landroid/view/ViewGroup;

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of v4, p1, Landroid/view/View;

    if-eqz v4, :cond_4

    check-cast p1, Landroid/view/View;

    goto :goto_1

    :cond_4
    move-object p1, v2

    :goto_1
    if-nez p1, :cond_0

    move-object p1, v3

    :goto_2
    if-eqz p1, :cond_b

    .line 8
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v4

    .line 9
    sget-object v5, Lcom/google/android/material/snackbar/Snackbar;->t:[I

    invoke-virtual {v3, v5}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, -0x1

    invoke-virtual {v5, v6, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    invoke-virtual {v5, v0, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v9

    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    if-eq v8, v7, :cond_5

    if-eq v9, v7, :cond_5

    move v5, v0

    goto :goto_3

    :cond_5
    move v5, v6

    :goto_3
    if-eqz v5, :cond_6

    const v5, 0x7f0d0060

    goto :goto_4

    :cond_6
    const v5, 0x7f0d002a

    .line 10
    :goto_4
    invoke-virtual {v4, v5, p1, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v4

    check-cast v4, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    new-instance v5, Lcom/google/android/material/snackbar/Snackbar;

    invoke-direct {v5, v3, p1, v4, v4}, Lcom/google/android/material/snackbar/Snackbar;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View;Lc/d/b/b/z/n;)V

    .line 11
    iget-object p1, v5, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->c:Lcom/google/android/material/snackbar/BaseTransientBottomBar$i;

    invoke-virtual {p1, v6}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    invoke-virtual {p1}, Lcom/google/android/material/snackbar/SnackbarContentLayout;->getMessageView()Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 12
    iput v7, v5, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->e:I

    const p1, 0x7f1200c9

    .line 13
    new-instance v1, Ltech/maryandrew/mangacolorizer/BookActivity$a$a;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/BookActivity$a$a;-><init>(Ltech/maryandrew/mangacolorizer/BookActivity$a;)V

    .line 14
    iget-object v3, v5, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->b:Landroid/content/Context;

    .line 15
    invoke-virtual {v3, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    .line 16
    iget-object v3, v5, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->c:Lcom/google/android/material/snackbar/BaseTransientBottomBar$i;

    invoke-virtual {v3, v6}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    invoke-virtual {v3}, Lcom/google/android/material/snackbar/SnackbarContentLayout;->getActionView()Landroid/widget/Button;

    move-result-object v3

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_7

    iput-boolean v0, v5, Lcom/google/android/material/snackbar/Snackbar;->s:Z

    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setVisibility(I)V

    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance p1, Lc/d/b/b/z/o;

    invoke-direct {p1, v5, v1}, Lc/d/b/b/z/o;-><init>(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View$OnClickListener;)V

    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto :goto_5

    :cond_7
    const/16 p1, 0x8

    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setVisibility(I)V

    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iput-boolean v6, v5, Lcom/google/android/material/snackbar/Snackbar;->s:Z

    .line 17
    :goto_5
    invoke-static {}, Lc/d/b/b/z/p;->b()Lc/d/b/b/z/p;

    move-result-object p1

    invoke-virtual {v5}, Lcom/google/android/material/snackbar/Snackbar;->i()I

    move-result v0

    iget-object v1, v5, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->n:Lc/d/b/b/z/p$b;

    .line 18
    iget-object v3, p1, Lc/d/b/b/z/p;->a:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    invoke-virtual {p1, v1}, Lc/d/b/b/z/p;->c(Lc/d/b/b/z/p$b;)Z

    move-result v4

    if-eqz v4, :cond_8

    iget-object v1, p1, Lc/d/b/b/z/p;->c:Lc/d/b/b/z/p$c;

    iput v0, v1, Lc/d/b/b/z/p$c;->b:I

    iget-object v0, p1, Lc/d/b/b/z/p;->b:Landroid/os/Handler;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object v0, p1, Lc/d/b/b/z/p;->c:Lc/d/b/b/z/p$c;

    invoke-virtual {p1, v0}, Lc/d/b/b/z/p;->g(Lc/d/b/b/z/p$c;)V

    goto :goto_7

    :cond_8
    invoke-virtual {p1, v1}, Lc/d/b/b/z/p;->d(Lc/d/b/b/z/p$b;)Z

    move-result v4

    if-eqz v4, :cond_9

    iget-object v1, p1, Lc/d/b/b/z/p;->d:Lc/d/b/b/z/p$c;

    iput v0, v1, Lc/d/b/b/z/p$c;->b:I

    goto :goto_6

    :cond_9
    new-instance v4, Lc/d/b/b/z/p$c;

    invoke-direct {v4, v0, v1}, Lc/d/b/b/z/p$c;-><init>(ILc/d/b/b/z/p$b;)V

    iput-object v4, p1, Lc/d/b/b/z/p;->d:Lc/d/b/b/z/p$c;

    :goto_6
    iget-object v0, p1, Lc/d/b/b/z/p;->c:Lc/d/b/b/z/p$c;

    if-eqz v0, :cond_a

    const/4 v1, 0x4

    invoke-virtual {p1, v0, v1}, Lc/d/b/b/z/p;->a(Lc/d/b/b/z/p$c;I)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_7

    :cond_a
    iput-object v2, p1, Lc/d/b/b/z/p;->c:Lc/d/b/b/z/p$c;

    invoke-virtual {p1}, Lc/d/b/b/z/p;->h()V

    :goto_7
    monitor-exit v3

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 19
    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "No suitable parent found from the given view. Please provide a valid view."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
