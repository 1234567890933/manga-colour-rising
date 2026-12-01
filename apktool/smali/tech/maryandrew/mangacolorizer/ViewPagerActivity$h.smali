.class public Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;
.super Lb/z/a/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ltech/maryandrew/mangacolorizer/ViewPagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public a:Z

.field public b:I

.field public c:Ljava/io/File;

.field public d:Ljava/io/File;

.field public e:Landroid/view/LayoutInflater;

.field public f:Ljava/io/InputStream;

.field public final synthetic g:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;Ljava/io/File;Z)V
    .locals 3

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;->g:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-direct {p0}, Lb/z/a/a;-><init>()V

    const/4 v0, 0x1

    :try_start_0
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    .line 1
    sget-object v2, Ltech/maryandrew/mangacolorizer/Utils;->i:Le/a/a/c;

    .line 2
    iget-object v2, v2, Le/a/a/c;->a:Ljava/lang/String;

    .line 3
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    move v1, v0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 4
    :goto_0
    iput-boolean v1, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->o:Z
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    iput-boolean v0, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->o:Z

    .line 5
    :goto_1
    iput-object p2, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;->c:Ljava/io/File;

    iput-boolean p3, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;->a:Z

    invoke-virtual {p2}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object p2

    array-length p2, p2

    if-eqz p3, :cond_1

    add-int/2addr p2, v0

    :cond_1
    iput p2, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;->b:I

    const-string p2, "layout_inflater"

    invoke-virtual {p1, p2}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/LayoutInflater;

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$h;->e:Landroid/view/LayoutInflater;

    return-void
.end method
