.class public Le/a/a/x;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->H:Landroid/view/View;

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result p1

    if-nez p1, :cond_0

    .line 3
    sget-object p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->H:Landroid/view/View;

    const/16 v0, 0x8

    goto :goto_0

    :cond_0
    sget-object p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->H:Landroid/view/View;

    const/4 v0, 0x0

    .line 4
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method
