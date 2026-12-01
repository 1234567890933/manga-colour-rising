.class public Ltech/maryandrew/mangacolorizer/TrySampleActivity;
.super Lb/b/c/g;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;
    }
.end annotation


# static fields
.field public static H:Landroidx/cardview/widget/CardView;

.field public static I:Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;

.field public static J:Landroid/widget/ProgressBar;

.field public static K:Landroid/widget/ImageView;

.field public static L:Landroid/widget/ImageView;

.field public static M:Landroid/widget/TextView;


# instance fields
.field public A:Landroid/widget/ImageView;

.field public B:Z

.field public C:Landroid/widget/RelativeLayout;

.field public D:Landroid/widget/ImageView;

.field public E:Landroid/widget/TextView;

.field public F:Landroid/graphics/Bitmap;

.field public G:I

.field public o:Landroidx/recyclerview/widget/RecyclerView;

.field public p:Landroidx/recyclerview/widget/RecyclerView;

.field public q:Le/a/a/r;

.field public r:Le/a/a/r;

.field public s:[Ljava/lang/String;

.field public t:[Ljava/lang/String;

.field public u:[I

.field public v:Landroid/widget/FrameLayout;

.field public w:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

.field public x:[I

.field public y:Landroid/graphics/Bitmap;

.field public z:Landroid/widget/ImageView;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "native-lib"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lb/b/c/g;-><init>()V

    const/high16 v0, 0x40000

    new-array v0, v0, [I

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->u:[I

    const/4 v0, 0x0

    iput-boolean v0, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->B:Z

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v1, 0x200

    invoke-static {v1, v1, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->F:Landroid/graphics/Bitmap;

    return-void
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    invoke-super {p0, p1, p2, p3}, Lb/m/b/p;->onActivityResult(IILandroid/content/Intent;)V

    const/4 v0, -0x1

    if-ne p2, v0, :cond_0

    const/4 p2, 0x4

    if-ne p1, p2, :cond_0

    if-eqz p3, :cond_0

    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p1

    invoke-static {p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->y:Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/io/FileNotFoundException;->printStackTrace()V

    :goto_0
    invoke-static {p0}, Lc/b/a/b;->e(Lb/m/b/p;)Lc/b/a/h;

    move-result-object p1

    invoke-virtual {p1}, Lc/b/a/h;->k()Lc/b/a/g;

    move-result-object p1

    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->y:Landroid/graphics/Bitmap;

    invoke-virtual {p1, p2}, Lc/b/a/g;->t(Landroid/graphics/Bitmap;)Lc/b/a/g;

    move-result-object p1

    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->A:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->C:Landroid/widget/RelativeLayout;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->D:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->z:Landroid/widget/ImageView;

    new-instance p2, Ltech/maryandrew/mangacolorizer/TrySampleActivity$g;

    invoke-direct {p2, p0}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$g;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->B:Z

    :cond_0
    return-void
.end method

.method public onBackPressed()V
    .locals 3

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->w:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 1
    iget v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->y:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    const/4 v1, 0x4

    .line 2
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J(I)V

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->g:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->a()V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 6

    const-string v0, "sample_images/"

    invoke-super {p0, p1}, Lb/m/b/p;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0d001c

    invoke-virtual {p0, p1}, Lb/b/c/g;->setContentView(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v1, 0x7f060021

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getColor(I)I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/high16 v1, -0x80000000

    invoke-virtual {p1, v1}, Landroid/view/Window;->addFlags(I)V

    invoke-virtual {p0}, Lb/b/c/g;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f060065

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/view/Window;->setStatusBarColor(I)V

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->G:I

    const p1, 0x7f0d0020

    invoke-virtual {p0, p1}, Lb/b/c/g;->setContentView(I)V

    const p1, 0x7f0a01af

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->o:Landroidx/recyclerview/widget/RecyclerView;

    const p1, 0x7f0a01ae

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->p:Landroidx/recyclerview/widget/RecyclerView;

    const p1, 0x7f0a007a

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/cardview/widget/CardView;

    sput-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->H:Landroidx/cardview/widget/CardView;

    const p1, 0x7f0a022f

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    sput-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->L:Landroid/widget/ImageView;

    const p1, 0x7f0a01b0

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    sput-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->K:Landroid/widget/ImageView;

    const p1, 0x7f0a019c

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ProgressBar;

    sput-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->J:Landroid/widget/ProgressBar;

    const p1, 0x7f0a00f5

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout;

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->v:Landroid/widget/FrameLayout;

    const p1, 0x7f0a023b

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    sput-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->M:Landroid/widget/TextView;

    const p1, 0x7f0a006f

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    const v1, 0x7f0a005c

    invoke-virtual {p0, v1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    const v2, 0x7f0a0113

    invoke-virtual {p0, v2}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    iput-object v2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->A:Landroid/widget/ImageView;

    const v2, 0x7f0a0127

    invoke-virtual {p0, v2}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RelativeLayout;

    iput-object v2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->C:Landroid/widget/RelativeLayout;

    const v2, 0x7f0a0081

    invoke-virtual {p0, v2}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    iput-object v2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->z:Landroid/widget/ImageView;

    const v2, 0x7f0a012a

    invoke-virtual {p0, v2}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    iput-object v2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->D:Landroid/widget/ImageView;

    const v2, 0x7f0a008a

    invoke-virtual {p0, v2}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->E:Landroid/widget/TextView;

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    instance-of v2, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    if-eqz v2, :cond_4

    check-cast p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 2
    iget-object p1, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->a:Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;

    .line 3
    instance-of v2, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-eqz v2, :cond_3

    check-cast p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 4
    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->w:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    const/4 v2, 0x3

    invoke-virtual {p1, v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J(I)V

    const p1, 0x7f0800ab

    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    new-instance p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$a;

    invoke-direct {p1, p0, v1}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$a;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;Landroid/widget/ImageView;)V

    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->w:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    new-instance v2, Ltech/maryandrew/mangacolorizer/TrySampleActivity$b;

    invoke-direct {v2, p0, v1}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$b;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;Landroid/widget/ImageView;)V

    .line 5
    iget-object v1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I:Ljava/util/ArrayList;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I:Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    :cond_0
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->E:Landroid/widget/TextView;

    new-instance v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$c;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$c;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->H:Landroidx/cardview/widget/CardView;

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, Landroid/widget/FrameLayout;->setClickable(Z)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->J:Landroid/widget/ProgressBar;

    const/16 v2, 0x8

    invoke-virtual {p1, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 7
    new-instance p1, Le/a/a/r;

    invoke-direct {p1, p0, v1}, Le/a/a/r;-><init>(Landroid/content/Context;Z)V

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->r:Le/a/a/r;

    invoke-virtual {p0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p1

    const/4 v1, 0x0

    :try_start_0
    const-string v3, "sample_images"

    invoke-virtual {p1, v3}, Landroid/content/res/AssetManager;->list(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->t:[Ljava/lang/String;

    move p1, v1

    :goto_0
    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->t:[Ljava/lang/String;

    array-length v4, v3

    if-ge p1, v4, :cond_1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->t:[Ljava/lang/String;

    aget-object v5, v5, p1

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    aput-object v4, v3, p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :cond_1
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->r:Le/a/a/r;

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->t:[Ljava/lang/String;

    invoke-virtual {p1, v3}, Le/a/a/r;->e([Ljava/lang/String;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->p:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->r:Le/a/a/r;

    invoke-virtual {p1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->p:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v3, v1, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(IZ)V

    invoke-virtual {p1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 8
    new-instance p1, Le/a/a/r;

    invoke-direct {p1, p0}, Le/a/a/r;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->q:Le/a/a/r;

    invoke-virtual {p0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p1

    :try_start_1
    const-string v3, "pellets"

    invoke-virtual {p1, v3}, Landroid/content/res/AssetManager;->list(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->s:[Ljava/lang/String;

    move p1, v1

    :goto_1
    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->s:[Ljava/lang/String;

    array-length v4, v3

    if-ge p1, v4, :cond_2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "pellets/"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->s:[Ljava/lang/String;

    aget-object v5, v5, p1

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    aput-object v4, v3, p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :catch_1
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :cond_2
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->q:Le/a/a/r;

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->s:[Ljava/lang/String;

    invoke-virtual {p1, v3}, Le/a/a/r;->e([Ljava/lang/String;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->o:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->q:Le/a/a/r;

    invoke-virtual {p1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->o:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v3, v1, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(IZ)V

    invoke-virtual {p1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 9
    iput-boolean v1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->B:Z

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->C:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->D:Landroid/widget/ImageView;

    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 10
    :try_start_2
    invoke-virtual {p0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v0, Ljava/text/DecimalFormat;

    const-string v2, "00"

    invoke-direct {v0, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->r:Le/a/a/r;

    .line 11
    iget v2, v2, Le/a/a/r;->d:I

    int-to-long v2, v2

    .line 12
    invoke-virtual {v0, v2, v3}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ".png"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object p1

    invoke-static {p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->F:Landroid/graphics/Bitmap;
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :goto_2
    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->K:Landroid/widget/ImageView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$d;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$d;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->K:Landroid/widget/ImageView;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->F:Landroid/graphics/Bitmap;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->H:Landroidx/cardview/widget/CardView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->L:Landroid/widget/ImageView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$f;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$f;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void

    .line 13
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The view is not associated with BottomSheetBehavior"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The view is not a child of CoordinatorLayout"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
