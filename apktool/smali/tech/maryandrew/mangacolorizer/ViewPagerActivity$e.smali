.class public Ltech/maryandrew/mangacolorizer/ViewPagerActivity$e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$e;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$e;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Le/a/a/s;

    invoke-direct {v0}, Le/a/a/s;-><init>()V

    invoke-virtual {p1}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object p1

    const-string v1, "example dialog"

    invoke-virtual {v0, p1, v1}, Lb/m/b/l;->C0(Lb/m/b/c0;Ljava/lang/String;)V

    return-void
.end method
