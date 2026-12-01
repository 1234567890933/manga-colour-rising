.class public Ltech/maryandrew/mangacolorizer/ViewPagerActivity$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$c;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(IFI)V
    .locals 0

    return-void
.end method

.method public b(I)V
    .locals 0

    return-void
.end method

.method public c(I)V
    .locals 4

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$c;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 1
    iget-boolean v1, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->B:Z

    if-eqz v1, :cond_0

    .line 2
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->p:Landroid/widget/TextView;

    add-int/lit8 p1, p1, 0x1

    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->p:Landroid/widget/TextView;

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    add-int/lit8 v2, p1, 0x1

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " / "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$c;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 6
    iget v3, v3, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->r:I

    .line 7
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$c;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 8
    iget v0, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->r:I

    add-int/lit8 v0, v0, 0x1

    if-ne v2, v0, :cond_2

    .line 9
    sget-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$c;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 11
    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->x:Lc/d/b/a/a/w/a;

    if-eqz v1, :cond_1

    .line 12
    invoke-virtual {v1, v0}, Lc/d/b/a/a/w/a;->d(Landroid/app/Activity;)V

    goto :goto_0

    .line 13
    :cond_1
    sget-object v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->J:Landroidx/viewpager/widget/ViewPager;

    add-int/lit8 p1, p1, -0x1

    .line 14
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    :cond_2
    :goto_0
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$c;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 15
    iget-object v0, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->w:Le/a/a/c;

    .line 16
    iget p1, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->r:I

    .line 17
    invoke-virtual {v0, v2, p1}, Le/a/a/c;->a(II)V

    return-void
.end method
