.class public Le/a/a/j;
.super Lb/m/b/m;
.source ""


# static fields
.field public static final synthetic s0:I


# instance fields
.field public U:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public V:Landroid/widget/RelativeLayout;

.field public W:Landroid/widget/RelativeLayout;

.field public X:Landroid/widget/ProgressBar;

.field public Y:Landroidx/core/widget/NestedScrollView;

.field public Z:Landroidx/recyclerview/widget/RecyclerView;

.field public a0:Landroidx/cardview/widget/CardView;

.field public b0:Landroid/widget/ImageView;

.field public c0:Landroid/widget/TextView;

.field public d0:Landroid/widget/TextView;

.field public e0:Landroid/widget/TextView;

.field public f0:Landroid/widget/ImageView;

.field public g0:Le/a/a/c;

.field public h0:Landroid/widget/FrameLayout;

.field public i0:Landroid/widget/FrameLayout;

.field public j0:Landroid/view/ViewGroup;

.field public k0:Lc/d/b/a/a/y/b;

.field public l0:Lcom/google/android/gms/ads/nativead/NativeAdView;

.field public m0:Landroid/widget/ImageView;

.field public n0:Landroid/widget/TextView;

.field public o0:Landroid/widget/TextView;

.field public p0:Landroid/widget/TextView;

.field public q0:Landroid/widget/TextView;

.field public r0:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lb/m/b/m;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Le/a/a/j;->r0:Z

    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 4

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v1, v0}, Ltech/maryandrew/mangacolorizer/Utils;->t(ILandroid/content/Context;)V

    new-array v0, v1, [Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget-object v1, p0, Le/a/a/j;->X:Landroid/widget/ProgressBar;

    invoke-virtual {v1, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object v1, p0, Le/a/a/j;->Z:Landroidx/recyclerview/widget/RecyclerView;

    const/16 v3, 0x8

    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->setVisibility(I)V

    invoke-virtual {p0}, Le/a/a/j;->y0()V

    iput-boolean v2, p0, Le/a/a/j;->r0:Z

    iget-object v1, p0, Le/a/a/j;->q0:Landroid/widget/TextView;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f1200d4

    invoke-virtual {p0, v3}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v3, 0x7f120064

    invoke-virtual {p0, v3}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Le/a/a/j$e;

    invoke-direct {v2, p0, v0}, Le/a/a/j$e;-><init>(Le/a/a/j;[Ljava/util/ArrayList;)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final B0()V
    .locals 4

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x2

    invoke-static {v1, v0}, Ltech/maryandrew/mangacolorizer/Utils;->t(ILandroid/content/Context;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Le/a/a/j;->r0:Z

    new-array v0, v0, [Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget-object v1, p0, Le/a/a/j;->X:Landroid/widget/ProgressBar;

    invoke-virtual {v1, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object v1, p0, Le/a/a/j;->Z:Landroidx/recyclerview/widget/RecyclerView;

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setVisibility(I)V

    invoke-virtual {p0}, Le/a/a/j;->y0()V

    iget-object v1, p0, Le/a/a/j;->q0:Landroid/widget/TextView;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f1200d4

    invoke-virtual {p0, v3}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v3, 0x7f120065

    invoke-virtual {p0, v3}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Le/a/a/j$f;

    invoke-direct {v2, p0, v0}, Le/a/a/j$f;-><init>(Le/a/a/j;[Ljava/util/ArrayList;)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final C0()V
    .locals 3

    .line 1
    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->g:Ljava/util/ArrayList;

    .line 2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-eqz v0, :cond_0

    iget-object v0, p0, Le/a/a/j;->e0:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, Le/a/a/j;->f0:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, Le/a/a/j;->Y:Landroidx/core/widget/NestedScrollView;

    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->setVisibility(I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Le/a/a/j;->e0:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, Le/a/a/j;->f0:Landroid/widget/ImageView;

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, Le/a/a/j;->Y:Landroidx/core/widget/NestedScrollView;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    :goto_0
    return-void
.end method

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
    .locals 12

    .line 1
    sget-object p3, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    .line 2
    iput-object p3, p0, Le/a/a/j;->U:Ljava/util/HashMap;

    iput-object p2, p0, Le/a/a/j;->j0:Landroid/view/ViewGroup;

    const p3, 0x7f0d0038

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

    const/4 v1, 0x1

    invoke-direct {p2, p3, v1}, Le/a/a/f;-><init>(Landroid/content/Context;I)V

    const p2, 0x7f0a0003

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p2, p0, Le/a/a/j;->Z:Landroidx/recyclerview/widget/RecyclerView;

    const p2, 0x7f0a00e4

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    const p3, 0x7f0a0125

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroidx/cardview/widget/CardView;

    iput-object p3, p0, Le/a/a/j;->a0:Landroidx/cardview/widget/CardView;

    const p3, 0x7f0a0124

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/ImageView;

    iput-object p3, p0, Le/a/a/j;->b0:Landroid/widget/ImageView;

    const p3, 0x7f0a0245

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iput-object p3, p0, Le/a/a/j;->d0:Landroid/widget/TextView;

    const p3, 0x7f0a024b

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iput-object p3, p0, Le/a/a/j;->c0:Landroid/widget/TextView;

    const p3, 0x7f0a007c

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/ImageView;

    const p3, 0x7f0a0085

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/RelativeLayout;

    iput-object p3, p0, Le/a/a/j;->V:Landroid/widget/RelativeLayout;

    const p3, 0x7f0a017c

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/RelativeLayout;

    iput-object p3, p0, Le/a/a/j;->W:Landroid/widget/RelativeLayout;

    const p3, 0x7f0a016e

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iput-object p3, p0, Le/a/a/j;->n0:Landroid/widget/TextView;

    const p3, 0x7f0a0122

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iput-object p3, p0, Le/a/a/j;->o0:Landroid/widget/TextView;

    const p3, 0x7f0a0123

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iput-object p3, p0, Le/a/a/j;->p0:Landroid/widget/TextView;

    const p3, 0x7f0a0086

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/ImageView;

    iput-object p3, p0, Le/a/a/j;->m0:Landroid/widget/ImageView;

    const p3, 0x7f0a024e

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iput-object p3, p0, Le/a/a/j;->q0:Landroid/widget/TextView;

    const p3, 0x7f0a0198

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/ProgressBar;

    iput-object p3, p0, Le/a/a/j;->X:Landroid/widget/ProgressBar;

    const p3, 0x7f0a01b9

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroidx/core/widget/NestedScrollView;

    iput-object p3, p0, Le/a/a/j;->Y:Landroidx/core/widget/NestedScrollView;

    const p3, 0x7f0a0254

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iput-object p3, p0, Le/a/a/j;->e0:Landroid/widget/TextView;

    const p3, 0x7f0a005c

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/ImageView;

    iput-object p3, p0, Le/a/a/j;->f0:Landroid/widget/ImageView;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    const p3, 0x7f0a005b

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    .line 3
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    const-string v2, " M  a  n  g  a    C  o  l  o  r  i  z  e  r "

    invoke-virtual {p3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    invoke-virtual {p0}, Le/a/a/j;->C0()V

    .line 5
    invoke-virtual {p0}, Le/a/a/j;->y0()V

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p3

    .line 6
    sget-boolean v2, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    const-string v2, "shared preferences"

    invoke-virtual {p3, v2, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p3

    const-string v2, "lastSorted"

    invoke-interface {p3, v2, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p3

    sput p3, Ltech/maryandrew/mangacolorizer/Utils;->m:I

    if-eqz p3, :cond_2

    if-eq p3, v1, :cond_1

    const/4 v2, 0x2

    if-eq p3, v2, :cond_0

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0}, Le/a/a/j;->B0()V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Le/a/a/j;->A0()V

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Le/a/a/j;->z0()V

    :goto_0
    iget-object p3, p0, Le/a/a/j;->V:Landroid/widget/RelativeLayout;

    new-instance v2, Le/a/a/k;

    invoke-direct {v2, p0}, Le/a/a/k;-><init>(Le/a/a/j;)V

    invoke-virtual {p3, v2}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p3, p0, Le/a/a/j;->Z:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v2, Le/a/a/l;

    invoke-direct {v2, p0}, Le/a/a/l;-><init>(Le/a/a/j;)V

    invoke-virtual {p3, v2}, Landroid/view/ViewGroup;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    const p3, 0x7f0a00ef

    .line 8
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/FrameLayout;

    iput-object p3, p0, Le/a/a/j;->h0:Landroid/widget/FrameLayout;

    const p3, 0x7f0a00dc

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/FrameLayout;

    iput-object p3, p0, Le/a/a/j;->i0:Landroid/widget/FrameLayout;

    const p3, 0x7f0a016f

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Lcom/google/android/gms/ads/nativead/NativeAdView;

    iput-object p3, p0, Le/a/a/j;->l0:Lcom/google/android/gms/ads/nativead/NativeAdView;

    const/16 v2, 0x8

    invoke-virtual {p3, v2}, Landroid/widget/FrameLayout;->setVisibility(I)V

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p3

    invoke-static {p3}, Ltech/maryandrew/mangacolorizer/Utils;->g(Landroid/content/Context;)Le/a/a/c;

    move-result-object p3

    iput-object p3, p0, Le/a/a/j;->g0:Le/a/a/c;

    if-eqz p3, :cond_3

    new-instance v3, Ljava/io/File;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5}, Ltech/maryandrew/mangacolorizer/Utils;->e(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "/Comic/"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 9
    iget-object v5, v5, Le/a/a/c;->a:Ljava/lang/String;

    .line 10
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 11
    iput-object v3, p3, Le/a/a/c;->c:Ljava/io/File;

    .line 12
    iget-object p3, p0, Le/a/a/j;->d0:Landroid/widget/TextView;

    iget-object v3, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 13
    iget-object v3, v3, Le/a/a/c;->a:Ljava/lang/String;

    .line 14
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p3, p0, Le/a/a/j;->c0:Landroid/widget/TextView;

    const-string v3, "("

    invoke-static {v3}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 15
    iget v4, v4, Le/a/a/c;->b:I

    .line 16
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " of "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Le/a/a/j;->U:Ljava/util/HashMap;

    iget-object v5, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 17
    iget-object v5, v5, Le/a/a/c;->a:Ljava/lang/String;

    .line 18
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ")"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p3

    invoke-static {p3}, Lc/b/a/b;->d(Landroid/content/Context;)Lc/b/a/h;

    move-result-object p3

    invoke-virtual {p3}, Lc/b/a/h;->k()Lc/b/a/g;

    move-result-object p3

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 19
    iget-object v4, v4, Le/a/a/c;->c:Ljava/io/File;

    .line 20
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "/"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v4, Ljava/text/DecimalFormat;

    const-string v5, "000"

    invoke-direct {v4, v5}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 21
    iget v5, v5, Le/a/a/c;->b:I

    int-to-long v5, v5

    .line 22
    invoke-virtual {v4, v5, v6}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ".jpeg"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 23
    iput-object v3, p3, Lc/b/a/g;->G:Ljava/lang/Object;

    iput-boolean v1, p3, Lc/b/a/g;->J:Z

    .line 24
    iget-object v1, p0, Le/a/a/j;->b0:Landroid/widget/ImageView;

    invoke-virtual {p3, v1}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    iget-object p3, p0, Le/a/a/j;->a0:Landroidx/cardview/widget/CardView;

    invoke-virtual {p3, v0}, Landroid/widget/FrameLayout;->setVisibility(I)V

    iget-object p3, p0, Le/a/a/j;->a0:Landroidx/cardview/widget/CardView;

    new-instance v1, Le/a/a/j$b;

    invoke-direct {v1, p0}, Le/a/a/j$b;-><init>(Le/a/a/j;)V

    invoke-virtual {p3, v1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_3
    :try_start_0
    iget-object p3, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 25
    iget-object p3, p3, Le/a/a/c;->c:Ljava/io/File;

    .line 26
    invoke-virtual {p3}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object p3

    array-length p3, p3
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    iget-object p3, p0, Le/a/a/j;->a0:Landroidx/cardview/widget/CardView;

    invoke-virtual {p3, v2}, Landroid/widget/FrameLayout;->setVisibility(I)V

    .line 27
    :goto_1
    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p3

    const-string v1, "context cannot be null"

    .line 28
    invoke-static {p3, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->b:Lc/d/b/a/e/a/at2;

    .line 30
    new-instance v2, Lc/d/b/a/e/a/uc;

    invoke-direct {v2}, Lc/d/b/a/e/a/uc;-><init>()V

    .line 31
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Lc/d/b/a/e/a/ys2;

    const-string v4, "ca-app-pub-6227804960857241/7560124071"

    invoke-direct {v3, v1, p3, v4, v2}, Lc/d/b/a/e/a/ys2;-><init>(Lc/d/b/a/e/a/at2;Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/xc;)V

    invoke-virtual {v3, p3, v0}, Lc/d/b/a/e/a/bt2;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/p;

    .line 32
    new-instance v1, Le/a/a/h;

    invoke-direct {v1, p0}, Le/a/a/h;-><init>(Le/a/a/j;)V

    .line 33
    :try_start_1
    new-instance v2, Lc/d/b/a/e/a/yf;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/yf;-><init>(Lc/d/b/a/a/y/b$c;)V

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/p;->O2(Lc/d/b/a/e/a/r6;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception v1

    const-string v2, "Failed to add google native ad listener"

    invoke-static {v2, v1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    :goto_2
    new-instance v1, Lc/d/b/a/a/r$a;

    invoke-direct {v1}, Lc/d/b/a/a/r$a;-><init>()V

    .line 35
    new-instance v2, Lc/d/b/a/a/r;

    invoke-direct {v2, v1}, Lc/d/b/a/a/r;-><init>(Lc/d/b/a/a/r$a;)V

    const/4 v11, 0x0

    const/4 v8, 0x0

    .line 36
    :try_start_2
    new-instance v1, Lc/d/b/a/e/a/b5;

    new-instance v9, Lc/d/b/a/e/a/d2;

    invoke-direct {v9, v2}, Lc/d/b/a/e/a/d2;-><init>(Lc/d/b/a/a/r;)V

    const/4 v4, 0x4

    const/4 v6, -0x1

    move-object v3, v1

    move v5, v11

    move v7, v11

    move v10, v11

    invoke-direct/range {v3 .. v11}, Lc/d/b/a/e/a/b5;-><init>(IZIZILc/d/b/a/e/a/d2;ZI)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/p;->r3(Lc/d/b/a/e/a/b5;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_3

    :catch_2
    move-exception v1

    const-string v2, "Failed to specify native ad options"

    invoke-static {v2, v1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 37
    :goto_3
    new-instance v1, Le/a/a/i;

    invoke-direct {v1, p0}, Le/a/a/i;-><init>(Le/a/a/j;)V

    .line 38
    :try_start_3
    new-instance v2, Lc/d/b/a/e/a/zr2;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/zr2;-><init>(Lc/d/b/a/a/c;)V

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/p;->C1(Lc/d/b/a/e/a/g;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_4

    :catch_3
    move-exception v1

    const-string v2, "Failed to set AdListener."

    invoke-static {v2, v1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    :goto_4
    sget-object v1, Lc/d/b/a/e/a/gs2;->a:Lc/d/b/a/e/a/gs2;

    :try_start_4
    new-instance v2, Lc/d/b/a/a/d;

    invoke-interface {v0}, Lc/d/b/a/e/a/p;->c()Lc/d/b/a/e/a/m;

    move-result-object v0

    invoke-direct {v2, p3, v0, v1}, Lc/d/b/a/a/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/m;Lc/d/b/a/e/a/gs2;)V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_5

    :catch_4
    move-exception v0

    const-string v2, "Failed to build AdLoader."

    invoke-static {v2, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lc/d/b/a/e/a/t1;

    invoke-direct {v0}, Lc/d/b/a/e/a/t1;-><init>()V

    new-instance v2, Lc/d/b/a/a/d;

    .line 40
    new-instance v3, Lc/d/b/a/e/a/s1;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/s1;-><init>(Lc/d/b/a/e/a/t1;)V

    .line 41
    invoke-direct {v2, p3, v3, v1}, Lc/d/b/a/a/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/m;Lc/d/b/a/e/a/gs2;)V

    .line 42
    :goto_5
    new-instance p3, Lc/d/b/a/e/a/g1;

    invoke-direct {p3}, Lc/d/b/a/e/a/g1;-><init>()V

    .line 43
    iget-object v0, p3, Lc/d/b/a/e/a/g1;->d:Ljava/util/HashSet;

    const-string v1, "B3EEABB8EE11C2BE770B684D95219ECB"

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 44
    new-instance v0, Lc/d/b/a/e/a/h1;

    invoke-direct {v0, p3}, Lc/d/b/a/e/a/h1;-><init>(Lc/d/b/a/e/a/g1;)V

    .line 45
    :try_start_5
    iget-object p3, v2, Lc/d/b/a/a/d;->c:Lc/d/b/a/e/a/m;

    iget-object v1, v2, Lc/d/b/a/a/d;->a:Lc/d/b/a/e/a/gs2;

    iget-object v2, v2, Lc/d/b/a/a/d;->b:Landroid/content/Context;

    invoke-virtual {v1, v2, v0}, Lc/d/b/a/e/a/gs2;->a(Landroid/content/Context;Lc/d/b/a/e/a/h1;)Lc/d/b/a/e/a/ds2;

    move-result-object v0

    invoke-interface {p3, v0}, Lc/d/b/a/e/a/m;->T(Lc/d/b/a/e/a/ds2;)V
    :try_end_5
    .catch Landroid/os/RemoteException; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_6

    :catch_5
    move-exception p3

    const-string v0, "Failed to load ad."

    invoke-static {v0, p3}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 46
    :goto_6
    new-instance p3, Le/a/a/j$c;

    invoke-direct {p3, p0}, Le/a/a/j$c;-><init>(Le/a/a/j;)V

    invoke-virtual {p2, p3}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p1
.end method

.method public Y()V
    .locals 1

    iget-object v0, p0, Le/a/a/j;->Y:Landroidx/core/widget/NestedScrollView;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getScrollY()I

    .line 1
    sget-boolean v0, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lb/m/b/m;->D:Z

    return-void
.end method

.method public c0()V
    .locals 6

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lb/m/b/m;->D:Z

    .line 2
    invoke-virtual {p0}, Le/a/a/j;->C0()V

    .line 3
    sget-object v1, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    .line 4
    iput-object v1, p0, Le/a/a/j;->U:Ljava/util/HashMap;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Ltech/maryandrew/mangacolorizer/Utils;->g(Landroid/content/Context;)Le/a/a/c;

    move-result-object v1

    iput-object v1, p0, Le/a/a/j;->g0:Le/a/a/c;

    if-eqz v1, :cond_1

    new-instance v2, Ljava/io/File;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v4

    invoke-static {v4}, Ltech/maryandrew/mangacolorizer/Utils;->e(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "/Comic/"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 5
    iget-object v4, v4, Le/a/a/c;->a:Ljava/lang/String;

    .line 6
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 7
    iput-object v2, v1, Le/a/a/c;->c:Ljava/io/File;

    .line 8
    :try_start_0
    iget-object v1, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 9
    iget v2, v1, Le/a/a/c;->b:I

    .line 10
    iget-object v3, p0, Le/a/a/j;->U:Ljava/util/HashMap;

    .line 11
    iget-object v1, v1, Le/a/a/c;->a:Ljava/lang/String;

    .line 12
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-le v2, v1, :cond_0

    iget-object v1, p0, Le/a/a/j;->g0:Le/a/a/c;

    iget-object v2, p0, Le/a/a/j;->U:Ljava/util/HashMap;

    .line 13
    iget-object v3, v1, Le/a/a/c;->a:Ljava/lang/String;

    .line 14
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v3, p0, Le/a/a/j;->U:Ljava/util/HashMap;

    iget-object v4, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 15
    iget-object v4, v4, Le/a/a/c;->a:Ljava/lang/String;

    .line 16
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v1, v2, v3}, Le/a/a/c;->a(II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Exception;->printStackTrace()V

    :cond_0
    :goto_0
    iget-object v1, p0, Le/a/a/j;->d0:Landroid/widget/TextView;

    iget-object v2, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 17
    iget-object v2, v2, Le/a/a/c;->a:Ljava/lang/String;

    .line 18
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Le/a/a/j;->c0:Landroid/widget/TextView;

    const-string v2, "("

    invoke-static {v2}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 19
    iget v3, v3, Le/a/a/c;->b:I

    .line 20
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " of "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Le/a/a/j;->U:Ljava/util/HashMap;

    iget-object v4, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 21
    iget-object v4, v4, Le/a/a/c;->a:Ljava/lang/String;

    .line 22
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lc/b/a/b;->d(Landroid/content/Context;)Lc/b/a/h;

    move-result-object v1

    invoke-virtual {v1}, Lc/b/a/h;->k()Lc/b/a/g;

    move-result-object v1

    new-instance v2, Lc/b/a/q/d;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lc/b/a/q/d;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Lc/b/a/p/a;->k(Lc/b/a/l/m;)Lc/b/a/p/a;

    move-result-object v1

    check-cast v1, Lc/b/a/g;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 23
    iget-object v3, v3, Le/a/a/c;->c:Ljava/io/File;

    .line 24
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "/"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v3, Ljava/text/DecimalFormat;

    const-string v4, "000"

    invoke-direct {v3, v4}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 25
    iget v4, v4, Le/a/a/c;->b:I

    int-to-long v4, v4

    .line 26
    invoke-virtual {v3, v4, v5}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ".jpeg"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 27
    iput-object v2, v1, Lc/b/a/g;->G:Ljava/lang/Object;

    iput-boolean v0, v1, Lc/b/a/g;->J:Z

    .line 28
    iget-object v0, p0, Le/a/a/j;->b0:Landroid/widget/ImageView;

    invoke-virtual {v1, v0}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    iget-object v0, p0, Le/a/a/j;->a0:Landroidx/cardview/widget/CardView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    iget-object v0, p0, Le/a/a/j;->a0:Landroidx/cardview/widget/CardView;

    new-instance v1, Le/a/a/j$a;

    invoke-direct {v1, p0}, Le/a/a/j$a;-><init>(Le/a/a/j;)V

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_1
    :try_start_1
    iget-object v0, p0, Le/a/a/j;->g0:Le/a/a/c;

    .line 29
    iget-object v0, v0, Le/a/a/c;->c:Ljava/io/File;

    .line 30
    invoke-virtual {v0}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object v0

    array-length v0, v0
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    iget-object v0, p0, Le/a/a/j;->a0:Landroidx/cardview/widget/CardView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    :goto_1
    iget-boolean v0, p0, Le/a/a/j;->r0:Z

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Le/a/a/j;->B0()V

    :cond_2
    return-void
.end method

.method public final y0()V
    .locals 2

    iget-object v0, p0, Le/a/a/j;->W:Landroid/widget/RelativeLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, Le/a/a/j;->m0:Landroid/widget/ImageView;

    const v1, 0x7f0800ab

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method

.method public final z0()V
    .locals 4

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ltech/maryandrew/mangacolorizer/Utils;->t(ILandroid/content/Context;)V

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/util/ArrayList;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    aput-object v2, v0, v1

    iget-object v2, p0, Le/a/a/j;->X:Landroid/widget/ProgressBar;

    invoke-virtual {v2, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object v2, p0, Le/a/a/j;->Z:Landroidx/recyclerview/widget/RecyclerView;

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->setVisibility(I)V

    invoke-virtual {p0}, Le/a/a/j;->y0()V

    iput-boolean v1, p0, Le/a/a/j;->r0:Z

    iget-object v1, p0, Le/a/a/j;->q0:Landroid/widget/TextView;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f1200d4

    invoke-virtual {p0, v3}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v3, 0x7f12009b

    invoke-virtual {p0, v3}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Le/a/a/j$d;

    invoke-direct {v2, p0, v0}, Le/a/a/j$d;-><init>(Le/a/a/j;[Ljava/util/ArrayList;)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    return-void
.end method
