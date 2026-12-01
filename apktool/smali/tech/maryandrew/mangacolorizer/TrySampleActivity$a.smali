.class public Ltech/maryandrew/mangacolorizer/TrySampleActivity$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/TrySampleActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Landroid/widget/ImageView;

.field public final synthetic c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;Landroid/widget/ImageView;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$a;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iput-object p2, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$a;->b:Landroid/widget/ImageView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$a;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    .line 1
    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->w:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    iget v0, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->y:I

    const/4 v1, 0x3

    const/4 v2, 0x4

    if-ne v0, v2, :cond_0

    .line 3
    invoke-virtual {p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$a;->b:Landroid/widget/ImageView;

    const v0, 0x7f0800ab

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_0
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$a;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    .line 4
    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->w:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 5
    iget v0, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->y:I

    if-ne v0, v1, :cond_1

    .line 6
    invoke-virtual {p1, v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$a;->b:Landroid/widget/ImageView;

    const v0, 0x7f0800ac

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_1
    return-void
.end method
