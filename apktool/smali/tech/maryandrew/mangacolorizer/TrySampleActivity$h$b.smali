.class public Ltech/maryandrew/mangacolorizer/TrySampleActivity$h$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h$b;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h$b;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;

    iget-boolean v0, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->b:Z

    if-eqz v0, :cond_0

    sget-object v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->M:Landroid/widget/TextView;

    const-string v1, "Colorise"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget-object v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->H:Landroidx/cardview/widget/CardView;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClickable(Z)V

    sget-object v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->J:Landroid/widget/ProgressBar;

    const/16 v2, 0x8

    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    sget-object v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->H:Landroidx/cardview/widget/CardView;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClickable(Z)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h$b;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v2, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->F:Landroid/graphics/Bitmap;

    iget v0, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->G:I

    invoke-static {v2, v0, v0, v1}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v0

    sget-object v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->K:Landroid/widget/ImageView;

    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    :cond_0
    return-void
.end method
