.class public Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ltech/maryandrew/mangacolorizer/TrySampleActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public b:Z

.field public final synthetic c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x1

    iput-boolean p1, p0, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->b:Z

    return-void
.end method


# virtual methods
.method public run()V
    .locals 21

    move-object/from16 v1, p0

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    new-instance v2, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h$a;

    invoke-direct {v2, v1}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h$a;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v2, 0x200

    const/16 v3, 0x500

    invoke-static {v2, v3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v2, v2, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    const/4 v12, 0x0

    :try_start_0
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-boolean v4, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->B:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    const-string v13, ".png"

    if-nez v4, :cond_0

    :try_start_1
    invoke-virtual {v0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "pellets/"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v5, Ljava/text/DecimalFormat;

    const-string v6, "000"

    invoke-direct {v5, v6}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v6, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v6, v6, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->q:Le/a/a/r;

    .line 1
    iget v6, v6, Le/a/a/r;->d:I

    int-to-long v6, v6

    .line 2
    invoke-virtual {v5, v6, v7}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->y:Landroid/graphics/Bitmap;

    :goto_0
    invoke-static {v0, v2, v2, v12}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v0

    move-object v4, v0

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v5, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->u:[I

    const/4 v6, 0x0

    const/16 v7, 0x200

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/16 v11, 0x200

    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v5, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->u:[I

    const/4 v6, 0x0

    const/16 v7, 0x200

    const/4 v8, 0x0

    const/16 v9, 0x200

    const/16 v10, 0x200

    const/16 v11, 0x200

    move-object v4, v3

    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "sample_images/"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v5, Ljava/text/DecimalFormat;

    const-string v6, "00"

    invoke-direct {v5, v6}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v6, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v6, v6, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->r:Le/a/a/r;

    .line 3
    iget v6, v6, Le/a/a/r;->d:I

    int-to-long v6, v6

    .line 4
    invoke-virtual {v5, v6, v7}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-static {v0, v2, v2, v12}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v4

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v5, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->u:[I

    const/4 v6, 0x0

    const/16 v7, 0x200

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/16 v11, 0x200

    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v5, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->u:[I

    const/4 v6, 0x0

    const/16 v7, 0x200

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/16 v11, 0x200

    move-object v4, v3

    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    :goto_1
    const/4 v2, 0x1

    :try_start_2
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    const-string v4, "tflite_model_dir/new_josef.png"

    invoke-virtual {v0, v4}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v4

    invoke-virtual {v0, v4, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v4, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-static {v4}, Ltech/maryandrew/mangacolorizer/Utils;->d(Landroid/content/Context;)[I

    move-result-object v5

    iput-object v5, v4, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->x:[I

    iget-object v4, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v14, v4, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->x:[I

    const/4 v15, 0x0

    array-length v4, v14

    const/16 v17, 0x0

    const/16 v18, 0x0

    array-length v5, v14

    const/16 v20, 0x1

    move-object v13, v0

    move/from16 v16, v4

    move/from16 v19, v5

    invoke-virtual/range {v13 .. v20}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    iget-object v4, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v4, v4, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->x:[I

    array-length v5, v4

    move v6, v12

    :goto_2
    if-ge v6, v5, :cond_1

    aget v7, v4, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_1
    const/high16 v4, 0x20000

    new-array v5, v4, [I

    const/4 v15, 0x0

    const/16 v16, 0x200

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x200

    const/16 v20, 0x100

    move-object v13, v0

    move-object v14, v5

    invoke-virtual/range {v13 .. v20}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    const/4 v6, 0x0

    const/16 v7, 0x200

    const/4 v8, 0x0

    const/16 v9, 0x400

    const/16 v10, 0x200

    const/16 v11, 0x100

    move-object v4, v3

    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_3

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    :goto_3
    :try_start_3
    new-instance v0, Ld/a/a/d;

    iget-object v4, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-static {v4}, Ltech/maryandrew/mangacolorizer/Utils;->n(Landroid/content/Context;)Ljava/nio/MappedByteBuffer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/nio/MappedByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-direct {v0, v4}, Ld/a/a/d;-><init>(Ljava/nio/ByteBuffer;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_4

    :catch_2
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    const/4 v0, 0x0

    :goto_4
    invoke-virtual {v0, v12}, Ld/a/a/f;->c(I)Ld/a/a/h;

    move-result-object v4

    check-cast v4, Lorg/tensorflow/lite/TensorImpl;

    .line 5
    iget-object v4, v4, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    .line 6
    new-instance v5, Ld/a/a/j/a/c;

    invoke-direct {v5, v4}, Ld/a/a/j/a/c;-><init>(Ld/a/a/a;)V

    invoke-virtual {v5, v3}, Ld/a/a/j/a/c;->b(Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v12}, Ld/a/a/f;->d(I)Ld/a/a/h;

    move-result-object v4

    check-cast v4, Lorg/tensorflow/lite/TensorImpl;

    .line 7
    iget-object v4, v4, Lorg/tensorflow/lite/TensorImpl;->c:[I

    .line 8
    invoke-virtual {v0, v12}, Ld/a/a/f;->d(I)Ld/a/a/h;

    move-result-object v6

    check-cast v6, Lorg/tensorflow/lite/TensorImpl;

    .line 9
    iget-object v6, v6, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    .line 10
    invoke-static {v4, v6}, Ld/a/a/j/b/a;->d([ILd/a/a/a;)Ld/a/a/j/b/a;

    move-result-object v4

    invoke-virtual {v5, v3}, Ld/a/a/j/a/c;->b(Landroid/graphics/Bitmap;)V

    invoke-virtual {v5}, Ld/a/a/j/a/c;->a()Ljava/nio/ByteBuffer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    move-result-object v3

    .line 11
    iget-object v5, v4, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    .line 12
    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    move-result-object v5

    invoke-virtual {v0, v3, v5}, Ld/a/a/f;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-virtual {v4}, Ld/a/a/j/b/a;->f()[I

    move-result-object v3

    iput-object v3, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->u:[I

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->F:Landroid/graphics/Bitmap;

    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v3, v4, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v2

    iput-object v2, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->F:Landroid/graphics/Bitmap;

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    iget-object v2, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->F:Landroid/graphics/Bitmap;

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->u:[I

    const/4 v4, 0x0

    const/16 v5, 0x200

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x200

    const/16 v9, 0x200

    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->c:Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    new-instance v2, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h$b;

    invoke-direct {v2, v1}, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h$b;-><init>(Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
