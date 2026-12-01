.class public Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;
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
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 5

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->M:Landroid/widget/TextView;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    const v1, 0x7f1200b3

    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->H:Landroidx/cardview/widget/CardView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setClickable(Z)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v1, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->q:Le/a/a/r;

    .line 1
    iget v1, v1, Le/a/a/r;->d:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    const v1, 0x7f1200b1

    .line 2
    :goto_0
    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :cond_0
    iget-object v1, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->r:Le/a/a/r;

    .line 3
    iget v1, v1, Le/a/a/r;->d:I

    if-ne v1, v2, :cond_1

    const v1, 0x7f1200b0

    goto :goto_0

    .line 4
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "sample_images/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v2, Ljava/text/DecimalFormat;

    const-string v3, "00"

    invoke-direct {v2, v3}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v3, v3, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->r:Le/a/a/r;

    .line 5
    iget v3, v3, Le/a/a/r;->d:I

    int-to-long v3, v3

    .line 6
    invoke-virtual {v2, v3, v4}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".png"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget v1, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->G:I

    const/4 v2, 0x1

    invoke-static {v0, v1, v1, v2}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :goto_1
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-static {p1}, Ltech/maryandrew/mangacolorizer/Utils;->d(Landroid/content/Context;)[I

    move-result-object v0

    iput-object v0, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->x:[I

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$e;->b:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    .line 7
    iget-object v0, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->w:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J(I)V

    new-instance v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;

    invoke-direct {v0, p1}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V

    sput-object v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->I:Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;

    new-instance p1, Ljava/lang/Thread;

    sget-object v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->I:Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;

    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void
.end method
