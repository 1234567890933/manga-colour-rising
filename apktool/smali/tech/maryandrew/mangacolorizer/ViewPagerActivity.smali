.class public Ltech/maryandrew/mangacolorizer/ViewPagerActivity;
.super Lb/b/c/g;
.source ""

# interfaces
.implements Le/a/a/s$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;,
        Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;
    }
.end annotation


# static fields
.field public static H:Landroid/view/View;

.field public static I:Landroid/view/View;

.field public static J:Landroidx/viewpager/widget/ViewPager;

.field public static K:Ljava/io/File;


# instance fields
.field public A:Landroid/graphics/Bitmap;

.field public B:Z

.field public C:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;

.field public D:[I

.field public E:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;

.field public F:Z

.field public G:I

.field public o:Z

.field public p:Landroid/widget/TextView;

.field public q:I

.field public r:I

.field public s:Landroid/widget/ImageView;

.field public t:Landroid/widget/ImageView;

.field public u:Landroidx/cardview/widget/CardView;

.field public v:Landroid/widget/TextView;

.field public w:Le/a/a/c;

.field public x:Lc/d/b/a/a/w/a;

.field public y:Z

.field public z:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "native-lib"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lb/b/c/g;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->o:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->y:Z

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->z:Ljava/util/Set;

    return-void
.end method


# virtual methods
.method public l(I)V
    .locals 2

    const v0, 0x7f1200b3

    invoke-virtual {p0, v0}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->d(Landroid/content/Context;)[I

    move-result-object v0

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->D:[I

    .line 1
    iput-boolean v1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->F:Z

    new-instance v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;

    invoke-direct {v0, p0, p1}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;I)V

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->E:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;

    sget-object p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    move-result p1

    iput p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->G:I

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->E:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;

    invoke-virtual {p1}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->run()V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1}, Lb/m/b/p;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->requestWindowFeature(I)Z

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const/16 v1, 0x400

    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setFlags(II)V

    const v0, 0x7f0d0021

    invoke-virtual {p0, v0}, Lb/b/c/g;->setContentView(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const v1, 0x7f0600e6

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    const v0, 0x7f0a0252

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->p:Landroid/widget/TextView;

    const v0, 0x7f0a00e5

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    sput-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->H:Landroid/view/View;

    const v0, 0x7f0a006e

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    sput-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->I:Landroid/view/View;

    .line 1
    sget-boolean v0, Ltech/maryandrew/mangacolorizer/Utils;->j:Z

    .line 2
    iput-boolean v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->B:Z

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    new-instance v1, Ljava/io/File;

    const-string v2, "parentDir"

    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    sput-object v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->K:Ljava/io/File;

    new-instance v2, Le/a/a/c;

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Le/a/a/c;-><init>(Ljava/lang/String;)V

    iput-object v2, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->w:Le/a/a/c;

    const/4 v1, 0x0

    const-string v2, "pageNo"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->q:I

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->w:Le/a/a/c;

    add-int/2addr v0, p1

    iget v2, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->r:I

    invoke-virtual {v1, v0, v2}, Le/a/a/c;->a(II)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->w:Le/a/a/c;

    invoke-static {v0, p0}, Ltech/maryandrew/mangacolorizer/Utils;->s(Le/a/a/c;Landroid/content/Context;)V

    sget-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->K:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object v0

    array-length v0, v0

    iput v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->r:I

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->p:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget v2, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->q:I

    add-int/2addr v2, p1

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " / "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->r:I

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f0a025a

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    sput-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    const v0, 0x7f0a025b

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->s:Landroid/widget/ImageView;

    const v0, 0x7f0a0084

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->t:Landroid/widget/ImageView;

    const v0, 0x7f0a0088

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->v:Landroid/widget/TextView;

    const v0, 0x7f0a0080

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/cardview/widget/CardView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->u:Landroidx/cardview/widget/CardView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;

    sget-object v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->K:Ljava/io/File;

    invoke-direct {v0, p0, v1, p1}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;Ljava/io/File;Z)V

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->C:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;

    sget-object p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lb/z/a/a;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    iget v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->q:I

    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->v:Landroid/widget/TextView;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v1, 0x7f12003a

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " | "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v1, 0x7f1200a7

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->v:Landroid/widget/TextView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance p1, Lc/d/b/a/a/e$a;

    invoke-direct {p1}, Lc/d/b/a/a/e$a;-><init>()V

    .line 3
    new-instance v0, Lc/d/b/a/a/e;

    invoke-direct {v0, p1}, Lc/d/b/a/a/e;-><init>(Lc/d/b/a/a/e$a;)V

    .line 4
    new-instance p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;

    invoke-direct {p1, p0}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;)V

    const-string v1, "ca-app-pub-6227804960857241/7993284638"

    invoke-static {p0, v1, v0, p1}, Lc/d/b/a/a/w/a;->a(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/a/e;Lc/d/b/a/a/w/b;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    new-instance v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$c;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$c;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;)V

    .line 5
    iget-object v1, p1, Landroidx/viewpager/widget/ViewPager;->S:Ljava/util/List;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p1, Landroidx/viewpager/widget/ViewPager;->S:Ljava/util/List;

    :cond_0
    iget-object p1, p1, Landroidx/viewpager/widget/ViewPager;->S:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->s:Landroid/widget/ImageView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$d;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$d;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->u:Landroidx/cardview/widget/CardView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$e;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$e;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->t:Landroid/widget/ImageView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$f;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$f;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public onPause()V
    .locals 1

    invoke-super {p0}, Lb/m/b/p;->onPause()V

    iget-boolean v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->o:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->w:Le/a/a/c;

    if-eqz v0, :cond_0

    invoke-static {v0, p0}, Ltech/maryandrew/mangacolorizer/Utils;->s(Le/a/a/c;Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method public y()V
    .locals 4

    sget-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    move-result v0

    new-instance v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;

    sget-object v2, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->K:Ljava/io/File;

    const/4 v3, 0x1

    invoke-direct {v1, p0, v2, v3}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;Ljava/io/File;Z)V

    sget-object v2, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v2, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lb/z/a/a;)V

    sget-object v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    return-void
.end method
