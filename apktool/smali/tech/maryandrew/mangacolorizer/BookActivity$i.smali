.class public Ltech/maryandrew/mangacolorizer/BookActivity$i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/BookActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/BookActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$i;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$i;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 1
    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/BookActivity;->A:Landroidx/cardview/widget/CardView;

    .line 2
    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getVisibility()I

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$i;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 3
    invoke-virtual {p1}, Ltech/maryandrew/mangacolorizer/BookActivity;->z()V

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$i;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 5
    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/BookActivity;->A:Landroidx/cardview/widget/CardView;

    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setVisibility(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$i;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 7
    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/BookActivity;->x:Landroid/widget/ImageView;

    const v0, 0x7f080075

    .line 8
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    :goto_0
    return-void
.end method
