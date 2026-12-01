.class public Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 1
    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->z:Ljava/util/Set;

    .line 2
    iget v0, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->G:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-virtual {v0}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->y()V

    return-void
.end method
