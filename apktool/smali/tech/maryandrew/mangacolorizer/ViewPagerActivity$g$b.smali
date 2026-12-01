.class public Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$b;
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

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$b;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$b;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    const/4 v1, 0x1

    .line 1
    iput-boolean v1, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->F:Z

    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->z:Ljava/util/Set;

    iget v2, v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->G:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->y()V

    return-void
.end method
