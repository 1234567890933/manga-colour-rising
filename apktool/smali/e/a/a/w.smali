.class public Le/a/a/w;
.super Lc/d/b/a/a/k;
.source ""


# instance fields
.field public final synthetic a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;)V
    .locals 0

    iput-object p1, p0, Le/a/a/w;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;

    invoke-direct {p0}, Lc/d/b/a/a/k;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    const-string v0, "TAG"

    const-string v1, "The ad was dismissed."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public b(Lc/d/b/a/a/a;)V
    .locals 1

    const-string p1, "TAG"

    const-string v0, "The ad failed to show."

    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public c()V
    .locals 4

    .line 1
    sget-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    .line 2
    iget-object v1, p0, Le/a/a/w;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 3
    iget v1, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->r:I

    add-int/lit8 v1, v1, -0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    iget-object v0, p0, Le/a/a/w;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    const/4 v1, 0x0

    .line 5
    iput-object v1, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->x:Lc/d/b/a/a/w/a;

    .line 6
    new-instance v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;

    .line 7
    sget-object v2, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->K:Ljava/io/File;

    const/4 v3, 0x0

    .line 8
    invoke-direct {v1, v0, v2, v3}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;Ljava/io/File;Z)V

    .line 9
    sget-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    .line 10
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lb/z/a/a;)V

    .line 11
    sget-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    .line 12
    iget-object v1, p0, Le/a/a/w;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 13
    iget v1, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->r:I

    add-int/lit8 v1, v1, -0x1

    .line 14
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    const-string v0, "TAG"

    const-string v1, "The ad was shown."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method
