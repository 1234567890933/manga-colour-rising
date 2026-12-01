.class public Le/a/a/b0;
.super Lb/m/b/m;
.source ""


# instance fields
.field public U:Lc/d/b/a/a/y/b;

.field public V:Lcom/google/android/gms/ads/nativead/NativeAdView;

.field public W:Landroid/widget/FrameLayout;

.field public X:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/m/b/m;-><init>()V

    return-void
.end method


# virtual methods
.method public M(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Lb/m/b/m;->M(Landroid/os/Bundle;)V

    .line 1
    iget-object p1, p0, Lb/m/b/m;->g:Landroid/os/Bundle;

    if-eqz p1, :cond_0

    const-string v0, "param1"

    .line 2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 3
    iget-object p1, p0, Lb/m/b/m;->g:Landroid/os/Bundle;

    const-string v0, "param2"

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 11

    const p3, 0x7f0d0037

    const/4 v0, 0x0

    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object p2

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p3

    invoke-static {p2, p3}, Ltech/maryandrew/mangacolorizer/Utils;->u(Lb/m/b/p;Landroid/content/Context;)V

    new-instance p2, Le/a/a/f;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p3

    const/4 v1, 0x2

    invoke-direct {p2, p3, v1}, Le/a/a/f;-><init>(Landroid/content/Context;I)V

    const p3, 0x7f0a0003

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroidx/recyclerview/widget/RecyclerView;

    const v2, 0x7f0a00ef

    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/FrameLayout;

    iput-object v2, p0, Le/a/a/b0;->W:Landroid/widget/FrameLayout;

    const v2, 0x7f0a016f

    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/ads/nativead/NativeAdView;

    iput-object v2, p0, Le/a/a/b0;->V:Lcom/google/android/gms/ads/nativead/NativeAdView;

    const v2, 0x7f0a024c

    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Le/a/a/b0;->X:Landroid/widget/TextView;

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v2, p0, Le/a/a/b0;->V:Lcom/google/android/gms/ads/nativead/NativeAdView;

    invoke-virtual {v2, v3}, Landroid/widget/FrameLayout;->setVisibility(I)V

    .line 1
    sget-object v2, Ltech/maryandrew/mangacolorizer/Utils;->h:Ljava/util/ArrayList;

    .line 2
    invoke-virtual {p2, v2}, Le/a/a/f;->e(Ljava/util/ArrayList;)V

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {p2}, Le/a/a/f;->a()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(I)V

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v3, "adapter ready"

    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    new-instance p2, Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v2

    invoke-direct {p2, v2, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 3
    sget-object p2, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    .line 4
    invoke-interface {p2}, Ljava/util/Set;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_0

    .line 5
    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p2

    const-string p3, "context cannot be null"

    .line 6
    invoke-static {p2, p3}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    sget-object p3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p3, p3, Lc/d/b/a/e/a/ct2;->b:Lc/d/b/a/e/a/at2;

    .line 8
    new-instance v1, Lc/d/b/a/e/a/uc;

    invoke-direct {v1}, Lc/d/b/a/e/a/uc;-><init>()V

    .line 9
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/d/b/a/e/a/ys2;

    const-string v3, "ca-app-pub-6227804960857241/6680202968"

    invoke-direct {v2, p3, p2, v3, v1}, Lc/d/b/a/e/a/ys2;-><init>(Lc/d/b/a/e/a/at2;Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/xc;)V

    invoke-virtual {v2, p2, v0}, Lc/d/b/a/e/a/bt2;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lc/d/b/a/e/a/p;

    .line 10
    new-instance v0, Le/a/a/z;

    invoke-direct {v0, p0}, Le/a/a/z;-><init>(Le/a/a/b0;)V

    .line 11
    :try_start_0
    new-instance v1, Lc/d/b/a/e/a/yf;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/yf;-><init>(Lc/d/b/a/a/y/b$c;)V

    invoke-interface {p3, v1}, Lc/d/b/a/e/a/p;->O2(Lc/d/b/a/e/a/r6;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "Failed to add google native ad listener"

    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    :goto_0
    new-instance v0, Lc/d/b/a/a/r$a;

    invoke-direct {v0}, Lc/d/b/a/a/r$a;-><init>()V

    .line 13
    new-instance v1, Lc/d/b/a/a/r;

    invoke-direct {v1, v0}, Lc/d/b/a/a/r;-><init>(Lc/d/b/a/a/r$a;)V

    const/4 v10, 0x0

    const/4 v7, 0x0

    .line 14
    :try_start_1
    new-instance v0, Lc/d/b/a/e/a/b5;

    new-instance v8, Lc/d/b/a/e/a/d2;

    invoke-direct {v8, v1}, Lc/d/b/a/e/a/d2;-><init>(Lc/d/b/a/a/r;)V

    const/4 v3, 0x4

    const/4 v5, -0x1

    move-object v2, v0

    move v4, v10

    move v6, v10

    move v9, v10

    invoke-direct/range {v2 .. v10}, Lc/d/b/a/e/a/b5;-><init>(IZIZILc/d/b/a/e/a/d2;ZI)V

    invoke-interface {p3, v0}, Lc/d/b/a/e/a/p;->r3(Lc/d/b/a/e/a/b5;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    const-string v1, "Failed to specify native ad options"

    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    :goto_1
    new-instance v0, Le/a/a/a0;

    invoke-direct {v0, p0}, Le/a/a/a0;-><init>(Le/a/a/b0;)V

    .line 16
    :try_start_2
    new-instance v1, Lc/d/b/a/e/a/zr2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/zr2;-><init>(Lc/d/b/a/a/c;)V

    invoke-interface {p3, v1}, Lc/d/b/a/e/a/p;->C1(Lc/d/b/a/e/a/g;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception v0

    const-string v1, "Failed to set AdListener."

    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    :goto_2
    sget-object v0, Lc/d/b/a/e/a/gs2;->a:Lc/d/b/a/e/a/gs2;

    :try_start_3
    new-instance v1, Lc/d/b/a/a/d;

    invoke-interface {p3}, Lc/d/b/a/e/a/p;->c()Lc/d/b/a/e/a/m;

    move-result-object p3

    invoke-direct {v1, p2, p3, v0}, Lc/d/b/a/a/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/m;Lc/d/b/a/e/a/gs2;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_3

    :catch_3
    move-exception p3

    const-string v1, "Failed to build AdLoader."

    invoke-static {v1, p3}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p3, Lc/d/b/a/e/a/t1;

    invoke-direct {p3}, Lc/d/b/a/e/a/t1;-><init>()V

    new-instance v1, Lc/d/b/a/a/d;

    .line 18
    new-instance v2, Lc/d/b/a/e/a/s1;

    invoke-direct {v2, p3}, Lc/d/b/a/e/a/s1;-><init>(Lc/d/b/a/e/a/t1;)V

    .line 19
    invoke-direct {v1, p2, v2, v0}, Lc/d/b/a/a/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/m;Lc/d/b/a/e/a/gs2;)V

    .line 20
    :goto_3
    new-instance p2, Lc/d/b/a/e/a/g1;

    invoke-direct {p2}, Lc/d/b/a/e/a/g1;-><init>()V

    .line 21
    iget-object p3, p2, Lc/d/b/a/e/a/g1;->d:Ljava/util/HashSet;

    const-string v0, "B3EEABB8EE11C2BE770B684D95219ECB"

    invoke-virtual {p3, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 22
    new-instance p3, Lc/d/b/a/e/a/h1;

    invoke-direct {p3, p2}, Lc/d/b/a/e/a/h1;-><init>(Lc/d/b/a/e/a/g1;)V

    .line 23
    :try_start_4
    iget-object p2, v1, Lc/d/b/a/a/d;->c:Lc/d/b/a/e/a/m;

    iget-object v0, v1, Lc/d/b/a/a/d;->a:Lc/d/b/a/e/a/gs2;

    iget-object v1, v1, Lc/d/b/a/a/d;->b:Landroid/content/Context;

    invoke-virtual {v0, v1, p3}, Lc/d/b/a/e/a/gs2;->a(Landroid/content/Context;Lc/d/b/a/e/a/h1;)Lc/d/b/a/e/a/ds2;

    move-result-object p3

    invoke-interface {p2, p3}, Lc/d/b/a/e/a/m;->T(Lc/d/b/a/e/a/ds2;)V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_4

    :catch_4
    move-exception p2

    const-string p3, "Failed to load ad."

    invoke-static {p3, p2}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_4
    return-object p1
.end method
