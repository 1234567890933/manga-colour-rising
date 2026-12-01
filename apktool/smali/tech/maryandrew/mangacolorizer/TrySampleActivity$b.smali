.class public Ltech/maryandrew/mangacolorizer/TrySampleActivity$b;
.super Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/TrySampleActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/ImageView;

.field public final synthetic b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;Landroid/widget/ImageView;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$b;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iput-object p2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$b;->a:Landroid/widget/ImageView;

    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;F)V
    .locals 0

    return-void
.end method

.method public b(Landroid/view/View;I)V
    .locals 2

    const/4 p1, 0x3

    if-eq p2, p1, :cond_2

    const p1, 0x7f0800ac

    const/4 v0, 0x4

    if-eq p2, v0, :cond_1

    const/4 v1, 0x5

    if-eq p2, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$b;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    .line 1
    iget-object p2, p2, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->w:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    invoke-virtual {p2, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J(I)V

    :cond_1
    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$b;->a:Landroid/widget/ImageView;

    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_0

    :cond_2
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$b;->a:Landroid/widget/ImageView;

    const p2, 0x7f0800ab

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    :goto_0
    return-void
.end method
