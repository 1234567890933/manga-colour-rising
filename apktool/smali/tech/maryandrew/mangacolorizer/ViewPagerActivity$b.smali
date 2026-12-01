.class public Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;
.super Lc/d/b/a/a/w/b;
.source ""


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

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-direct {p0}, Lc/d/b/a/a/w/b;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/b/a/a/l;)V
    .locals 1

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    const/4 v0, 0x0

    .line 1
    iput-object v0, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->x:Lc/d/b/a/a/w/a;

    return-void
.end method

.method public b(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Lc/d/b/a/a/w/a;

    .line 1
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;->a:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 2
    iput-object p1, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->x:Lc/d/b/a/a/w/a;

    .line 3
    new-instance v0, Le/a/a/w;

    invoke-direct {v0, p0}, Le/a/a/w;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity$b;)V

    invoke-virtual {p1, v0}, Lc/d/b/a/a/w/a;->b(Lc/d/b/a/a/k;)V

    return-void
.end method
