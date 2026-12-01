.class public Ltech/maryandrew/mangacolorizer/TrySampleActivity$g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/TrySampleActivity;->onActivityResult(IILandroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$g;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$g;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->B:Z

    iget-object v0, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->C:Landroid/widget/RelativeLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->D:Landroid/widget/ImageView;

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    return-void
.end method
